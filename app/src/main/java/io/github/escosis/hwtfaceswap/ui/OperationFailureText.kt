package io.github.escosis.hwtfaceswap.ui

import io.github.escosis.hwtfaceswap.protocol.DeviceRefusal

/**
 * 将已知的设备拒绝和协议数据异常转换为可读提示。
 * 不把未解释的码说成容量问题，也不把无法解析的回包当作成功。
 */
object OperationFailureText {
    @JvmStatic
    fun forReason(reason: String): String? {
        if (reason.contains("WIRE_FACE_LIST_OVERLONG_TEXT")) {
            return "The watch returned an excessively long watch face ID or version. The operation result cannot be confirmed. Check the watch before retrying."
        }
        if (reason.contains("LEGACY_BR_APP_ENVELOPE_UNSUPPORTED")) {
            return "The watch returned a legacy encrypted response that WristMirror cannot interpret. The operation is unconfirmed. Reconnect and check the list."
        }
        // 界面拿到的可能是操作摘要而非裸码串；两种情况都要能识别已知码。
        val trailing = DeviceRefusal.codeOf(reason)
        val code = if (DeviceRefusal.known(trailing)) trailing else DeviceRefusal.knownCodeIn(reason)
        return when {
            DeviceRefusal.limited(code) -> "The watch has reached its watch face or file count limit. Remove an unused watch face or music, then refresh and retry."
            DeviceRefusal.noSpace(code) -> "Not enough watch storage. Remove watch faces or music, then refresh and retry."
            else -> null
        }
    }
}