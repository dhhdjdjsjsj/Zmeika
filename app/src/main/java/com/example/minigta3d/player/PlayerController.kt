package com.example.minigta3d.player

import com.example.minigta3d.engine.Camera3D
import com.example.minigta3d.input.InputManager
import com.example.minigta3d.math.MathUtils
import com.example.minigta3d.math.Vector3

class PlayerController(private val player: PlayerModel, private val camera: Camera3D) {
    private val animator = PlayerAnimator()
    private val velocity = Vector3(0f, 0f, 0f)
    private var grounded = true

    fun update(delta: Float) {
        val input = InputManager.state
        val move = Vector3(input.moveX, 0f, input.moveY)
        val speed = if (input.runPressed && player.stamina > 0f) 6f else 3f
        if (move.length() > 0.01f) {
            move.normalize().scale(speed)
            player.rotationY = MathUtils.lerp(player.rotationY, kotlin.math.atan2(move.x, move.z), 0.15f)
        }

        velocity.x = move.x
        velocity.z = move.z

        if (input.jumpPressed && grounded) {
            velocity.y = 6f
            grounded = false
        }

        velocity.y -= 9.8f * delta
        player.position.add(velocity.copy().scale(delta))

        if (player.position.y <= 0f) {
            player.position.y = 0f
            grounded = true
            velocity.y = 0f
        }

        animator.update(player, move.length())
    }
}
