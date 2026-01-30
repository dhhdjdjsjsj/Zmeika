package com.example.minigta3d.world

import com.example.minigta3d.engine.Camera3D
import com.example.minigta3d.math.Vector3

class CityGenerator {
    fun generate(): CityScene {
        val buildings = mutableListOf<Building>()
        val roads = mutableListOf<Road>()
        for (i in -3..3) {
            buildings.add(Building(Vector3(i * 4f, 1f, -6f), Vector3(2f, 3f, 2f)))
            buildings.add(Building(Vector3(i * 4f, 1f, 6f), Vector3(2f, 2f, 2f)))
        }
        for (i in -2..2) {
            roads.add(Road(Vector3(0f, 0f, i * 4f), 12f))
        }
        return CityScene(buildings, roads)
    }
}

class CityScene(private val buildings: List<Building>, private val roads: List<Road>) {
    fun render(camera: Camera3D) {
        roads.forEach { it.render(camera) }
        buildings.forEach { it.render(camera) }
    }
}
