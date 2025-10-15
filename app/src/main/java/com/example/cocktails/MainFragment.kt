import ViewModel.CocktailViewModel
import ViewModel.CocktailViewModelFactory
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.NavHostFragment.Companion.findNavController
import data.database.AppDatabase

class MainFragment<FragmentMainBinding> : Fragment() {

    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: CocktailViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Инициализация ViewModel
        val dao = AppDatabase.getInstance(requireContext()).cocktailDao()
        viewModel = ViewModelProvider(this, CocktailViewModelFactory(dao))[CocktailViewModel::class.java]

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.btnLearning.setOnClickListener {
            findNavController().navigate(R.id.action_mainFragment_to_learningFragment)
        }

        binding.btnByIngredients.setOnClickListener {
            findNavController().navigate(R.id.action_mainFragment_to_byIngredientsFragment)
        }

        binding.btnQuiz.setOnClickListener {
            findNavController().navigate(R.id.action_mainFragment_to_quizFragment)
        }

        binding.btnIngredientsList.setOnClickListener {
            findNavController().navigate(R.id.action_mainFragment_to_ingredientsListFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}