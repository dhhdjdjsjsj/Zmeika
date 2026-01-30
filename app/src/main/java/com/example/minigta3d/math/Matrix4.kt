package com.example.minigta3d.math

class Matrix4 {
    private val values = FloatArray(16)

    init {
        setIdentity()
    }

    fun setIdentity(): Matrix4 {
        for (i in 0..15) {
            values[i] = 0f
        }
        values[0] = 1f
        values[5] = 1f
        values[10] = 1f
        values[15] = 1f
        return this
    }

    fun set(other: Matrix4): Matrix4 {
        System.arraycopy(other.values, 0, values, 0, 16)
        return this
    }

    fun setPerspective(fovDeg: Float, aspect: Float, near: Float, far: Float): Matrix4 {
        val f = 1f / kotlin.math.tan(MathUtils.degToRad(fovDeg) / 2f)
        setIdentity()
        values[0] = f / aspect
        values[5] = f
        values[10] = (far + near) / (near - far)
        values[11] = -1f
        values[14] = (2f * far * near) / (near - far)
        values[15] = 0f
        return this
    }

    fun setLookAt(eye: Vector3, center: Vector3, up: Vector3): Matrix4 {
        val f = Vector3(center.x - eye.x, center.y - eye.y, center.z - eye.z).normalize()
        val upNorm = up.copy().normalize()
        val s = cross(f, upNorm).normalize()
        val u = cross(s, f)

        setIdentity()
        values[0] = s.x
        values[4] = s.y
        values[8] = s.z
        values[1] = u.x
        values[5] = u.y
        values[9] = u.z
        values[2] = -f.x
        values[6] = -f.y
        values[10] = -f.z
        values[12] = -dot(s, eye)
        values[13] = -dot(u, eye)
        values[14] = dot(f, eye)
        return this
    }

    fun multiply(other: Matrix4): Matrix4 {
        val result = FloatArray(16)
        for (row in 0..3) {
            for (col in 0..3) {
                result[col + row * 4] =
                    values[row * 4] * other.values[col] +
                        values[row * 4 + 1] * other.values[col + 4] +
                        values[row * 4 + 2] * other.values[col + 8] +
                        values[row * 4 + 3] * other.values[col + 12]
            }
        }
        System.arraycopy(result, 0, values, 0, 16)
        return this
    }

    fun toFloatArray(): FloatArray = values

    private fun dot(a: Vector3, b: Vector3): Float = a.x * b.x + a.y * b.y + a.z * b.z

    private fun cross(a: Vector3, b: Vector3): Vector3 {
        return Vector3(
            a.y * b.z - a.z * b.y,
            a.z * b.x - a.x * b.z,
            a.x * b.y - a.y * b.x
        )
    }
}
