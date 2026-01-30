package com.example.minigta3d.engine

class GameLoop(private val world: GameWorld) {
    private var lastTimeNs: Long = 0L
    private val targetDelta = 1f / 60f
    private var accumulator = 0f

    fun reset() {
        lastTimeNs = System.nanoTime()
        accumulator = 0f
    }

    fun tick() {
        val now = System.nanoTime()
        val deltaSec = ((now - lastTimeNs) / 1_000_000_000.0).toFloat().coerceAtMost(0.05f)
        lastTimeNs = now
        accumulator += deltaSec
        while (accumulator >= targetDelta) {
            world.update(targetDelta)
            accumulator -= targetDelta
        }
    }
}
