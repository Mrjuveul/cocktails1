package data.database

import data.entity.Cocktail
import data.entity.Ingredient
import data.entity.CocktailIngredient
import data.local.dao.CocktailDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import data.relation.CocktailWithIngredients

class DatabaseInitializer(private val cocktailDao: CocktailDao) {

    suspend fun initialize() {
        withContext(Dispatchers.IO) {
            val existingCocktails = cocktailDao.getCocktailsWithIngredients()
            val cocktailsList = mutableListOf<CocktailWithIngredients>()
            existingCocktails.collect { cocktails ->
                cocktailsList.addAll(cocktails)
            }

            if (cocktailsList.isNotEmpty()) return@withContext

            val ingredients = listOf(
                Ingredient(name = "Водка"),
                Ingredient(name = "Ром"),
                Ingredient(name = "Текила"),
                Ingredient(name = "Джин"),
                Ingredient(name = "Виски"),
                Ingredient(name = "Апельсиновый сок"),
                Ingredient(name = "Лаймовый сок"),
                Ingredient(name = "Лимонный сок"),
                Ingredient(name = "Кола"),
                Ingredient(name = "Мята"),
                Ingredient(name = "Сахар"),
                Ingredient(name = "Содовая"),
                Ingredient(name = "Тоник"),
                Ingredient(name = "Кофейный ликер"),
                Ingredient(name = "Сливки"),
                Ingredient(name = "Лед")
            )

            val ingredientIds = mutableMapOf<String, Long>()
            ingredients.forEach { ingredient ->
                cocktailDao.insertIngredient(ingredient)

                ingredientIds[ingredient.name] = when (ingredient.name) {
                    "Водка" -> 1L
                    "Ром" -> 2L
                    "Текила" -> 3L
                    "Джин" -> 4L
                    "Виски" -> 5L
                    "Апельсиновый сок" -> 6L
                    "Лаймовый сок" -> 7L
                    "Лимонный сок" -> 8L
                    "Кола" -> 9L
                    "Мята" -> 10L
                    "Сахар" -> 11L
                    "Содовая" -> 12L
                    "Тоник" -> 13L
                    "Кофейный ликер" -> 14L
                    "Сливки" -> 15L
                    "Лед" -> 16L
                    else -> 0L
                }
            }

            val cocktails = listOf(
                Cocktail(
                    name = "Отвертка",
                    description = "Простой и освежающий коктейль",
                    recipe = "1. Наполни хайбол льдом.\n2. Налей 50 мл водки.\n3. Долей 150 мл апельсинового сока.\n4. Аккуратно размешай."
                ),
                Cocktail(
                    name = "Мохито",
                    description = "Классический кубинский коктейль",
                    recipe = "1. В хайболе разомни 6 листиков мяты с 20 мл лаймового сока и 2 ч.л. сахара.\n2. Наполни бокал дробленым льдом.\n3. Налей 50 мл белого рома.\n4. Долей содовую и аккуратно размешай."
                ),
                Cocktail(
                    name = "Маргарита",
                    description = "Популярный коктейль с текилой",
                    recipe = "1. Ободок бокала смочи и обмакни в соль.\n2. В шейкере смешай 50 мл текилы, 25 мл апельсинового ликера, 15 мл лаймового сока.\n3. Наполни шейкер льдом и взбей.\n4. Процеди в бокал."
                ),
                Cocktail(
                    name = "Джин-тоник",
                    description = "Классический освежающий коктейль",
                    recipe = "1. Наполни бокал хайбол льдом.\n2. Налей 50 мл джина.\n3. Долей тоник доверху.\n4. Укрась долькой лайма."
                ),
                Cocktail(
                    name = "Б-52",
                    description = "Слоеный шот-коктейль",
                    recipe = "1. Аккуратно налей 20 мл кофейного ликера в стопку.\n2. По ложке добавь 20 мл ирландских сливок.\n3. Заверши слоем 20 мл апельсинового ликера.\n4. Подожги и пей через трубочку."
                )
            )

            cocktails.forEachIndexed { index, cocktail ->
                cocktailDao.insertCocktail(cocktail)
                val cocktailId = (index + 1).toLong()

                when (cocktail.name) {
                    "Отвертка" -> {
                        createCrossRef(cocktailId, ingredientIds["Водка"]!!)
                        createCrossRef(cocktailId, ingredientIds["Апельсиновый сок"]!!)
                        createCrossRef(cocktailId, ingredientIds["Лед"]!!)
                    }
                    "Мохито" -> {
                        createCrossRef(cocktailId, ingredientIds["Ром"]!!)
                        createCrossRef(cocktailId, ingredientIds["Лаймовый сок"]!!)
                        createCrossRef(cocktailId, ingredientIds["Мята"]!!)
                        createCrossRef(cocktailId, ingredientIds["Сахар"]!!)
                        createCrossRef(cocktailId, ingredientIds["Содовая"]!!)
                        createCrossRef(cocktailId, ingredientIds["Лед"]!!)
                    }
                    "Маргарита" -> {
                        createCrossRef(cocktailId, ingredientIds["Текила"]!!)
                        createCrossRef(cocktailId, ingredientIds["Лаймовый сок"]!!)
                        createCrossRef(cocktailId, ingredientIds["Лед"]!!)
                    }
                    "Джин-тоник" -> {
                        createCrossRef(cocktailId, ingredientIds["Джин"]!!)
                        createCrossRef(cocktailId, ingredientIds["Тоник"]!!)
                        createCrossRef(cocktailId, ingredientIds["Лаймовый сок"]!!)
                        createCrossRef(cocktailId, ingredientIds["Лед"]!!)
                    }
                    "Б-52" -> {
                        createCrossRef(cocktailId, ingredientIds["Кофейный ликер"]!!)
                        createCrossRef(cocktailId, ingredientIds["Сливки"]!!)
                    }
                }
            }
        }
    }

    private suspend fun createCrossRef(cocktailId: Long, ingredientId: Long) {
        cocktailDao.insertCrossRef(CocktailIngredient(cocktailId, ingredientId))
    }
}