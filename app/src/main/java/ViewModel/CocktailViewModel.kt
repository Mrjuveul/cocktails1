package ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import data.entity.Cocktail
import data.entity.Ingredient
import data.local.dao.CocktailDao
import data.relation.CocktailWithIngredients
import kotlinx.coroutines.launch

class CocktailViewModel(private val cocktailDao: CocktailDao) : ViewModel() {


    private val _searchResults = MutableLiveData<List<CocktailWithIngredients>>()
    val searchResults: LiveData<List<CocktailWithIngredients>> = _searchResults

    private val _selectedIngredients = MutableLiveData<Set<Ingredient>>()
    val selectedIngredients: LiveData<Set<Ingredient>> = _selectedIngredients

    private val _quizResult = MutableLiveData<Cocktail?>()
    val quizResult: LiveData<Cocktail?> = _quizResult

    init {
        _selectedIngredients.value = emptySet()
    }

    fun searchCocktailsByIngredients(ingredientNames: List<String>) {
        viewModelScope.launch {
            cocktailDao.findCocktailsByIngredients(ingredientNames).collect { cocktails ->
                _searchResults.postValue(cocktails)
            }
        }
    }

    fun addIngredient(ingredient: Ingredient) {
        val currentSet = _selectedIngredients.value ?: emptySet()
        _selectedIngredients.value = currentSet + ingredient
    }

    fun removeIngredient(ingredient: Ingredient) {
        val currentSet = _selectedIngredients.value ?: emptySet()
        _selectedIngredients.value = currentSet - ingredient
    }

    fun setQuizResult(cocktail: Cocktail) {
        _quizResult.value = cocktail
    }
}


class CocktailViewModelFactory(private val cocktailDao: CocktailDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CocktailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CocktailViewModel(cocktailDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}