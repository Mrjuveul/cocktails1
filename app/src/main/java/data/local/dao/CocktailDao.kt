package data.local.dao

import androidx.room.*
import data.entity.Cocktail
import data.entity.CocktailIngredient
import data.entity.Ingredient
import data.relation.CocktailWithIngredients
import kotlinx.coroutines.flow.Flow

@Dao
interface CocktailDao {

    @Transaction
    @Query("SELECT * FROM cocktails")
    fun getCocktailsWithIngredients(): Flow<List<CocktailWithIngredients>>

    @Transaction
    @Query("""
        SELECT DISTINCT c.* FROM cocktails c
        INNER JOIN cocktail_ingredient_join ci ON c.id = ci.cocktailId
        INNER JOIN ingredients i ON ci.ingredientId = i.id
        WHERE i.name IN (:ingredientNames)
    """)
    fun findCocktailsByIngredients(ingredientNames: List<String>): Flow<List<CocktailWithIngredients>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCocktail(cocktail: Cocktail)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIngredient(ingredient: Ingredient)

    @Insert
    suspend fun insertCrossRef(crossRef: CocktailIngredient)
}