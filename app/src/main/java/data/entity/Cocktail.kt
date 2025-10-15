package data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cocktails")

data class Cocktail (
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val description: String,
    val recipe : String,
    val imageUrl: String? = null
    )