package com.example.minigta3d.input

import android.view.MotionEvent
import com.example.minigta3d.math.MathUtils
import com.example.minigta3d.math.Vector3

class VirtualJoystick(private val centerX: Float, private val centerY: Float, private val radius: Float) {
    val vector = Vector3(0f, 0f, 0f)
    private var pointerId = -1

    fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN, MotionEvent.ACTION_POINTER_DOWN -> {
                val index = event.actionIndex
                val x = event.getX(index)
                val y = event.getY(index)
                if (isInside(x, y)) {
                    pointerId = event.getPointerId(index)
                    updateVector(x, y)
                    return true
                }
            }
            MotionEvent.ACTION_MOVE -> {
                val index = event.findPointerIndex(pointerId)
                if (index >= 0) {
                    updateVector(event.getX(index), event.getY(index))
                    return true
                }
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_POINTER_UP, MotionEvent.ACTION_CANCEL -> {
                val index = event.actionIndex
                if (event.getPointerId(index) == pointerId) {
                    pointerId = -1
                    vector.x = 0f
                    vector.y = 0f
                    return true
                }
            }
        }
        return false
    }

    private fun updateVector(x: Float, y: Float) {
        val dx = x - centerX
        val dy = y - centerY
        val dist = kotlin.math.sqrt(dx * dx + dy * dy)
        val clamped = MathUtils.clamp(dist, 0f, radius)
        val scale = if (dist == 0f) 0f else clamped / dist
        vector.x = (dx * scale) / radius
        vector.y = (dy * scale) / radius
    }

    private fun isInside(x: Float, y: Float): Boolean {
        val dx = x - centerX
        val dy = y - centerY
        return dx * dx + dy * dy <= radius * radius
    }
}
