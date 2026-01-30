package com.example.minigta3d.engine

import com.example.minigta3d.math.Matrix4
import com.example.minigta3d.math.Vector3

class Camera3D {
    private val view = Matrix4()
    private val projection = Matrix4()
    private val position = Vector3(0f, 5f, 10f)
    private val target = Vector3(0f, 0f, 0f)

    fun update(delta: Float, followTarget: Vector3) {
        target.set(followTarget)
        position.x = followTarget.x
        position.z = followTarget.z + 10f
        position.y = followTarget.y + 5f
        view.setLookAt(position, target, Vector3(0f, 1f, 0f))
    }

    fun setProjection(matrix: Matrix4) {
        projection.set(matrix)
    }

    fun getViewProjection(): Matrix4 {
        return Matrix4().set(projection).multiply(view)
    }
}
