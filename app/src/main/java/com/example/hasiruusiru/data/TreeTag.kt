package com.example.hasiruusiru.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tree_tags")
data class TreeTag(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val latitude: Double,
    val longitude: Double,
    val type: TagType,
    val species: String?,
    val girth: Double,
    val health: TreeHealth,
    val oxygenScore: Double,
    val photoUri: String?
)

enum class TagType {
    TREE,
    EMPTY_PIT
}

enum class TreeHealth {
    HEALTHY,
    WEAK,
    DEAD,
    MISSING
}
