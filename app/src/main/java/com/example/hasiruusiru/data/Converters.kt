package com.example.hasiruusiru.data

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun toTagType(value: String): TagType = TagType.valueOf(value)

    @TypeConverter
    fun fromTagType(value: TagType): String = value.name

    @TypeConverter
    fun toTreeHealth(value: String): TreeHealth = TreeHealth.valueOf(value)

    @TypeConverter
    fun fromTreeHealth(value: TreeHealth): String = value.name
}
