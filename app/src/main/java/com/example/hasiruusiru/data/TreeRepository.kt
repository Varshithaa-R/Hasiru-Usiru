package com.example.hasiruusiru.data

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow

class TreeRepository(private val treeDao: TreeDao) {
    val trees: Flow<List<TreeTag>> = treeDao.observeAll()
    val totalOxygenScore: Flow<Double> = treeDao.observeTotalOxygenScore()

    suspend fun save(treeTag: TreeTag) {
        treeDao.insert(treeTag)
        uploadToFirebase(treeTag)
    }

    private fun uploadToFirebase(treeTag: TreeTag) {
        runCatching {
            FirebaseFirestore.getInstance()
                .collection("tree_tags")
                .add(
                    mapOf(
                        "latitude" to treeTag.latitude,
                        "longitude" to treeTag.longitude,
                        "type" to treeTag.type.name,
                        "species" to treeTag.species,
                        "girth" to treeTag.girth,
                        "health" to treeTag.health.name,
                        "oxygenScore" to treeTag.oxygenScore,
                        "photoUri" to treeTag.photoUri
                    )
                )
        }
    }
}
