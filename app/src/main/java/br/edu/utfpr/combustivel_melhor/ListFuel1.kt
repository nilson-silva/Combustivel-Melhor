package br.edu.utfpr.combustivel_melhor

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import br.edu.utfpr.combustivel_melhor.databinding.ActivityListFuel1Binding

 class ListFuel1 : AppCompatActivity(), CustomAdapter.OnItemClickListener  {
    private lateinit var binding: ActivityListFuel1Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityListFuel1Binding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val dataset = arrayOf(
            Fuel1(
                name = "Álcool",
                consume = 8.6
            ),
            Fuel1(
                name = "Gasolina",
                consume = 10.1
            )
        )

        val customAdapter = CustomAdapter(dataset, this)

        binding.listFuel1.layoutManager = LinearLayoutManager(this)
        binding.listFuel1.adapter = customAdapter
    }

    override fun onItemClick(fuel1: Fuel1) {
        val resultIntent = Intent()
        resultIntent.putExtra("fuel", fuel1)
        setResult(RESULT_OK, resultIntent)
        finish()
    }
}






