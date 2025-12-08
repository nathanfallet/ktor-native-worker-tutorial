package me.nathanfallet.ktornativeworkertutorial

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.UnsafeNumber
import kotlinx.cinterop.refTo
import kotlinx.cinterop.toKString
import platform.posix.*

@OptIn(ExperimentalForeignApi::class)
actual fun getEnv(name: String): String? {
    return getenv(name)?.toKString()
}

@OptIn(ExperimentalForeignApi::class, UnsafeNumber::class)
actual fun readFile(path: String): String {
    val file = fopen(path, "r") ?: throw IllegalArgumentException("Cannot open file: $path")
    try {
        fseek(file, 0, SEEK_END)
        val size = ftell(file)
        fseek(file, 0, SEEK_SET)

        return buildString {
            val buffer = ByteArray(1024)
            while (true) {
                val read = fread(buffer.refTo(0), 1u, buffer.size.toULong(), file).toInt()
                if (read <= 0) break
                append(buffer.decodeToString(0, read))
            }
        }
    } finally {
        fclose(file)
    }
}
