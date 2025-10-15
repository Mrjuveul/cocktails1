package data.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import data.entity.Cocktail
import data.entity.CocktailIngredient
import data.entity.Ingredient

data class CocktailWithIngredients(
    @Embedded val cocktail: Cocktail,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            value = CocktailIngredient::class,
            parentColumn = "cocktailId",
            entityColumn = "ingredientId"
        )
    )
    val ingredients: List<Ingredient>
)