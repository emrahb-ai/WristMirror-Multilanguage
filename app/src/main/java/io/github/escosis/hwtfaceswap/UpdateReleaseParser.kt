package io.github.escosis.hwtfaceswap

import io.github.escosis.hwtfaceswap.protocol.MiniJson
import java.io.IOException
import java.net.URI
import java.net.URISyntaxException

/** 纯发布解析器，复用有大小、深度、节点数和重复键限制的 JSON 解析器。 */
internal object UpdateReleaseParser {
    const val MAX_RESPONSE_BYTES = MiniJson.MAX_BYTES

    fun parse(body: ByteArray): UpdateResult {
        if (body.size > MAX_RESPONSE_BYTES) return failure("Update response too large; check stopped")
        val release = try {
            MiniJson.parseObject(body)
        } catch (_: IOException) {
            return failure("Invalid release information. Try again later.")
        } catch (_: IllegalArgumentException) {
            return failure("Invalid release information. Try again later.")
        }

        val draft = release["draft"] as? Boolean
            ?: return failure("Release information lacks a stable release marker")
        val prerelease = release["prerelease"] as? Boolean
            ?: return failure("Release information lacks a stable release marker")
        if (draft) return failure("This release is a draft; no stable update is available")
        if (prerelease) return failure("This is a prerelease; no stable update is available")

        val tagName = release["tag_name"] as? String
            ?: return failure("Release information has no version number")
        val version = UpdateVersion.parse(tagName)
            ?: return failure("Invalid release version; check stopped")
        val releaseUrl = release["html_url"] as? String
            ?: return failure("Release page link is missing")
        if (!isSafeReleaseUrl(releaseUrl, tagName)) {
            return failure("Insecure release page link; check stopped")
        }

        val assets = release["assets"] as? List<*>
            ?: return failure("Release download list is missing")
        var downloadUrl = ""
        for (entry in assets) {
            val asset = entry as? Map<*, *>
                ?: return failure("Invalid release download information. Try again later.")
            val name = asset["name"] as? String
                ?: return failure("Release download filename is missing")
            if (!name.endsWith(".apk", ignoreCase = true)) continue
            val candidate = asset["browser_download_url"] as? String
                ?: return failure("Release download link is missing")
            if (!isSafeDownloadUrl(candidate, tagName, name)) {
                return failure("Insecure download link; check stopped")
            }
            // 所有 APK 链接都必须通过校验，避免资产排序掩盖不安全链接。
            if (downloadUrl.isEmpty()) downloadUrl = candidate
        }

        return UpdateResult.Available(
            UpdateInfo(
                tagName = tagName,
                version = version.version,
                downloadUrl = downloadUrl,
                releaseUrl = releaseUrl,
            ),
        )
    }

    private fun isSafeReleaseUrl(value: String, tagName: String): Boolean {
        val uri = safeGithubUri(value) ?: return false
        return uri.rawPath == "/emrahb-ai/WristMirror-Multilanguage/releases/tag/$tagName"
    }

    private fun isSafeDownloadUrl(value: String, tagName: String, name: String): Boolean {
        val uri = safeGithubUri(value) ?: return false
        val prefix = "/emrahb-ai/WristMirror-Multilanguage/releases/download/$tagName/"
        val rawPath = uri.rawPath ?: return false
        if (!rawPath.startsWith(prefix)) return false
        val rawName = rawPath.removePrefix(prefix)
        if (rawName.isEmpty() || '/' in rawName || '\\' in rawName) return false
        val decodedPath = uri.path ?: return false
        if (!decodedPath.startsWith(prefix)) return false
        val decodedName = decodedPath.removePrefix(prefix)
        if (decodedName != name || !decodedName.endsWith(".apk", ignoreCase = true)) return false
        // 拒绝残留百分号，避免二次解码把文件名变成跳转或路径分隔符。
        return decodedName.none { it == '/' || it == '\\' || it == '%' || it.code < 32 || it.code == 127 || it == '\uFFFD' }
    }

    private fun safeGithubUri(value: String): URI? {
        if (value.length !in 1..2048) return null
        val uri = try {
            URI(value)
        } catch (_: URISyntaxException) {
            return null
        }
        if (!uri.scheme.equals("https", ignoreCase = true) ||
            !uri.host.equals("github.com", ignoreCase = true) ||
            uri.rawUserInfo != null || (uri.port != -1 && uri.port != 443) ||
            uri.rawQuery != null || uri.rawFragment != null || uri.isOpaque
        ) return null
        return uri
    }

    private fun failure(message: String) = UpdateResult.Failure(message)
}
