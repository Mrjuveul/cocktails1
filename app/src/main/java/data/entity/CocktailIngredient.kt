package data.entity

import androidx.room.Entity

@Entity(
    primaryKeys = ["cocktailId", "ingredientId"],
    tableName = "cocktail_ingredient_join"
)

data class CocktailIngredient(
    val cocktailId: Long,
    val ingredientId: Long
)