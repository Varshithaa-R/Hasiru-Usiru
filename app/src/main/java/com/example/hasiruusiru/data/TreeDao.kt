package com.example.hasiruusiru.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TreeDao {
    @Insert
    suspend fun insert(treeTag: TreeTag)

    @Query("SELECT * FROM tree_tags ORDER BY id DESC")
    fun observeAll(): Flow<List<TreeTag>>

    @Query("SELECT * FROM tree_tags ORDER BY id DESC")
    suspend fun getAll(): List<TreeTag>

    @Query("SELECT COALESCE(SUM(oxygenScore), 0) FROM tree_tags WHERE type = 'TREE'")
    fun observeTotalOxygenScore(): Flow<Double>
}
