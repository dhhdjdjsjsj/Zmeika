package com.example.minigta3d.math

object MathUtils {
    fun clamp(value: Float, min: Float, max: Float): Float {
        return kotlin.math.max(min, kotlin.math.min(max, value))
    }

    fun lerp(a: Float, b: Float, t: Float): Float {
        return a + (b - a) * t
    }

    fun degToRad(deg: Float): Float {
        return deg * (Math.PI.toFloat() / 180f)
    }
}
