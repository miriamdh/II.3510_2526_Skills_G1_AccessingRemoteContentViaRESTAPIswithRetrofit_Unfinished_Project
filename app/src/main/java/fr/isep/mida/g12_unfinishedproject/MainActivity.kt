package fr.isep.mida.g12_unfinishedproject

import android.os.Bundle
import android.view.View
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import fr.isep.mida.g12_unfinishedproject.databinding.ActivityMainBinding

class MainActivity : ComponentActivity() {

    private lateinit var binding: ActivityMainBinding
    private val adapter = PostAdapter()

    // TODO: créer un PostViewModel (factory avec RetrofitInstance & PostRepository)
    // private val vm: PostViewModel by viewModels { ... }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recycler.layoutManager = LinearLayoutManager(this)
        binding.recycler.adapter = adapter

        // TODO: observer vm.state et appeler showLoading/showData/showError
        // TODO: vm.load()
    }

    private fun showLoading() {
        binding.progress.visibility = View.VISIBLE
        binding.recycler.visibility = View.GONE
        binding.errorText.visibility = View.GONE
    }
    private fun showData() {
        binding.progress.visibility = View.GONE
        binding.recycler.visibility = View.VISIBLE
        binding.errorText.visibility = View.GONE
    }
    private fun showError(msg: String) {
        binding.progress.visibility = View.GONE
        binding.recycler.visibility = View.GONE
        binding.errorText.visibility = View.VISIBLE
        binding.errorText.text = msg
    }
}
