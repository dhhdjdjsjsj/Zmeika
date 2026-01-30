package com.example.minigta3d.math

data class Vector3(var x: Float, var y: Float, var z: Float) {
    fun set(other: Vector3): Vector3 {
        x = other.x
        y = other.y
        z = other.z
        return this
    }

    fun add(other: Vector3): Vector3 {
        x += other.x
        y += other.y
        z += other.z
        return this
    }

    fun scale(value: Float): Vector3 {
        x *= value
        y *= value
        z *= value
        return this
    }

    fun length(): Float = kotlin.math.sqrt(x * x + y * y + z * z)

    fun normalize(): Vector3 {
        val len = length().coerceAtLeast(0.0001f)
        return scale(1f / len)
    }

    fun copy(): Vector3 = Vector3(x, y, z)

    companion object {
        fun lerp(a: Vector3, b: Vector3, t: Float): Vector3 {
            return Vector3(
                a.x + (b.x - a.x) * t,
                a.y + (b.y - a.y) * t,
                a.z + (b.z - a.z) * t
            )
        }
    }
}
