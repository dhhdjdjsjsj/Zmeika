package com.example.minigta3d.combat

class Weapon(val type: WeaponType) {
    private var cooldown = 0f
    var ammo = type.magazineSize
    var reloading = false
    private var reloadTimer = 0f

    fun update(delta: Float) {
        if (cooldown > 0f) {
            cooldown -= delta
        }
        if (reloading) {
            reloadTimer -= delta
            if (reloadTimer <= 0f) {
                ammo = type.magazineSize
                reloading = false
            }
        }
    }

    fun canFire(): Boolean = !reloading && cooldown <= 0f && ammo > 0

    fun fire() {
        if (!canFire()) return
        ammo--
        cooldown = type.cooldown
        if (ammo == 0) {
            reload()
        }
    }

    fun reload() {
        reloading = true
        reloadTimer = type.reloadTime
    }
}

enum class WeaponType(val damage: Int, val cooldown: Float, val magazineSize: Int, val reloadTime: Float, val pellets: Int = 1) {
    PISTOL(25, 0.4f, 12, 1.2f, 1),
    RIFLE(15, 0.08f, 30, 1.6f, 1),
    SHOTGUN(80, 0.08f, 6, 2.0f, 6)
}
