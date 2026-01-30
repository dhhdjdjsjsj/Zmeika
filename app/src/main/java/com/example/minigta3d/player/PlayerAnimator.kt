package com.example.minigta3d.player

import com.example.minigta3d.math.MathUtils

class PlayerAnimator {
    fun update(player: PlayerModel, speed: Float) {
        player.state = when {
            speed > 3f -> PlayerState.RUN
            speed > 0.1f -> PlayerState.WALK
            else -> PlayerState.IDLE
        }
        player.stamina = MathUtils.clamp(player.stamina + if (player.state == PlayerState.RUN) -10f else 5f, 0f, 100f)
    }
}
