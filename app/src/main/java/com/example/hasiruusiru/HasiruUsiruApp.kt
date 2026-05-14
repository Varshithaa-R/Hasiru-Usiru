package com.example.hasiruusiru

import android.app.Application
import com.example.hasiruusiru.data.AppDatabase
import com.example.hasiruusiru.data.TreeRepository

class HasiruUsiruApp : Application() {
    val database: AppDatabase by lazy { AppDatabase.create(this) }
    val repository: TreeRepository by lazy { TreeRepository(database.treeDao()) }
}
