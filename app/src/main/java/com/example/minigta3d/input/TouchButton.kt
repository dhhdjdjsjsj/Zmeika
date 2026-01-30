package com.example.minigta3d.input

import android.view.MotionEvent

class TouchButton(private val centerX: Float, private val centerY: Float, private val radius: Float) {
    private var pressed = false

    fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN, MotionEvent.ACTION_POINTER_DOWN, MotionEvent.ACTION_MOVE -> {
                for (i in 0 until event.pointerCount) {
                    if (isInside(event.getX(i), event.getY(i))) {
                        pressed = true
                        return true
                    }
                }
                pressed = false
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_POINTER_UP, MotionEvent.ACTION_CANCEL -> {
                pressed = false
            }
        }
        return pressed
    }

    private fun isInside(x: Float, y: Float): Boolean {
        val dx = x - centerX
        val dy = y - centerY
        return dx * dx + dy * dy <= radius * radius
    }
}
