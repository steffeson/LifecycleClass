package br.com.ppi.android.lifecycleclass

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import br.com.ppi.android.lifecycleclass.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var counter = 0

    private val KEY_CONTADOR = "CONTADOR_SALVO"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        applyInsets(binding)

        configureComponents(savedInstanceState)
    }

    private fun configureComponents(savedInstanceState: Bundle?) {

        counter = savedInstanceState?.getInt(KEY_CONTADOR) ?: 0
        binding.txtExample.text = "Contador: $counter"

        binding.btnCounter.setOnClickListener {
            counter++
            binding.txtExample.text = "Contador: $counter"
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("Ciclo de vida", "On onStart chamado")
    }

    override fun onResume() {
        super.onResume()
        Log.d("Ciclo de vida", "On resume chamado")
    }

    override fun onPause() {
        super.onPause()
        Log.d("Ciclo de vida", "On pause chamado")
    }

    override fun onStop() {
        super.onStop()
        Log.d("Ciclo de vida", "On stop chamado")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("Ciclo de vida", "On destroy chamado")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_CONTADOR, counter)
    }
}