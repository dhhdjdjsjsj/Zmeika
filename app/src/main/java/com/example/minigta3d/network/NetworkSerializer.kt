package com.example.minigta3d.network

import com.example.minigta3d.math.Vector3
import java.nio.ByteBuffer

object NetworkSerializer {
    fun encodePosition(id: String, position: Vector3): ByteArray {
        val bytes = id.toByteArray(Charsets.UTF_8)
        val buffer = ByteBuffer.allocate(4 + bytes.size + 12)
        buffer.putInt(bytes.size)
        buffer.put(bytes)
        buffer.putFloat(position.x)
        buffer.putFloat(position.y)
        buffer.putFloat(position.z)
        return buffer.array()
    }

    fun decodePosition(data: ByteArray): Pair<String, Vector3> {
        val buffer = ByteBuffer.wrap(data)
        val size = buffer.int
        val idBytes = ByteArray(size)
        buffer.get(idBytes)
        val id = String(idBytes, Charsets.UTF_8)
        val pos = Vector3(buffer.float, buffer.float, buffer.float)
        return id to pos
    }
}
