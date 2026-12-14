package io.github.escosis.hwtfaceswap.protocol;

import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import static org.junit.Assert.*;

public class FaceInventoryTest {
    private static byte[] join(byte[]... parts) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        for (byte[] part : parts) out.write(part);
        return out.toByteArray();
    }
    private static byte[] text(int tag, String value) throws Exception {
        return Core.tlv(tag, value.getBytes(StandardCharsets.UTF_8));
    }
    private static byte[] row(String id, String version, Integer type) throws Exception {
        return Core.tlv(0x82, join(id == null ? new byte[0] : text(3,id),
            version == null ? new byte[0] : text(4,version),
            type == null ? new byte[0] : Core.tlv(5,new byte[]{type.byteValue()})));
    }
    private static Wire.FaceListObservation parse(byte[]... rows) throws Exception {
        return Wire.observeFaces(TlvView.decode(Core.tlv(0x81,join(rows))),true);
    }
    @Test public void duplicateAliasesOnlyBlockTheirOwnTarget() throws Exception {
        Wire.FaceListObservation list = parse(row("00012","1.0",4),row("12","2.0",4),row("13","1.0",4));
        assertEquals(2,list.partialInventoryIds().size());
        assertTrue(list.ambiguousIds().contains("12"));
        assertFalse(list.ambiguousIds().contains("13"));
    }
    @Test public void incompleteRowReservesIdAndCollidesWithCompleteRow() throws Exception {
        Wire.FaceListObservation list = parse(row("12","1.0",4),row("012",null,4),row("13","1.0",4),row("14",null,4));
        assertFalse(list.complete());
        assertTrue(list.partialInventoryIds().containsAll(Arrays.asList("12","13","14")));
        assertTrue(list.ambiguousIds().contains("12"));
        assertTrue(list.incompleteTarget("00014"));
        assertFalse(list.incompleteTarget("13"));
        assertFalse(list.incompleteCurrentPossible());
    }
    @Test public void unknownIdentityOrUnknownContainerRejectsInventory() throws Exception {
        assertNull(parse(row(null,"1.0",4),row("13","1.0",4)).partialInventoryIds());
        assertNull(parse(Core.tlv(0x83,new byte[0])).partialInventoryIds());
        assertFalse(parse(Core.tlv(0x83,new byte[0])).complete());
        assertNull(parse(row("13","123456789012345678901234567890123",4)).partialInventoryIds());
    }
    @Test public void missingOrCurrentTypeCannotProveUniqueCurrent() throws Exception {
        assertTrue(parse(row("12",null,null)).incompleteCurrentPossible());
        assertTrue(parse(row("12",null,5)).incompleteCurrentPossible());
        assertTrue(parse().partialInventoryIds().isEmpty());
        assertEquals("000abc",Wire.resourceIdKey("000abc"));
    }
}
