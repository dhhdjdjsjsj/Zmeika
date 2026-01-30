package com.example.minigta3d.input

import android.view.MotionEvent
import com.example.minigta3d.math.Vector3

class InputManager {
    private val joystick = VirtualJoystick(150f, 150f, 120f)
    private val fireButton = TouchButton(900f, 500f, 100f)
    private val jumpButton = TouchButton(900f, 650f, 100f)
    private val runButton = TouchButton(900f, 350f, 100f)
    private val vehicleButton = TouchButton(900f, 200f, 100f)

    val moveVector = Vector3(0f, 0f, 0f)
    var firePressed = false
    var jumpPressed = false
    var runPressed = false
    var vehiclePressed = false
    var cameraDragX = 0f
    var cameraDragY = 0f

    fun onTouchEvent(event: MotionEvent): Boolean {
        val handled = joystick.onTouchEvent(event)
        moveVector.x = joystick.vector.x
        moveVector.z = joystick.vector.y

        firePressed = fireButton.onTouchEvent(event)
        jumpPressed = jumpButton.onTouchEvent(event)
        runPressed = runButton.onTouchEvent(event)
        vehiclePressed = vehicleButton.onTouchEvent(event)

        if (event.pointerCount == 1 && !handled) {
            val prevX = if (event.historySize > 0) event.getHistoricalX(0) else event.x
            val prevY = if (event.historySize > 0) event.getHistoricalY(0) else event.y
            cameraDragX = event.x - prevX
            cameraDragY = event.y - prevY
        }
        state.moveX = moveVector.x
        state.moveY = moveVector.z
        state.firePressed = firePressed
        state.jumpPressed = jumpPressed
        state.runPressed = runPressed
        state.vehiclePressed = vehiclePressed
        state.cameraDragX = cameraDragX
        state.cameraDragY = cameraDragY
        return handled || firePressed || jumpPressed || runPressed || vehiclePressed
    }

    data class InputState(
        var moveX: Float = 0f,
        var moveY: Float = 0f,
        var firePressed: Boolean = false,
        var jumpPressed: Boolean = false,
        var runPressed: Boolean = false,
        var vehiclePressed: Boolean = false,
        var cameraDragX: Float = 0f,
        var cameraDragY: Float = 0f
    )

    companion object {
        val state = InputState()
    }
}
