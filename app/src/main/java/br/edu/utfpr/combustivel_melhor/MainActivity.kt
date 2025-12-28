package br.edu.utfpr.combustivel_melhor

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.utfpr.combustivel_melhor.databinding.ActivityMainBinding
import kotlin.jvm.java




class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val getFuelForConsumeOne = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val fuel = getFuelFromResult(result.data)
            fuel?.let {
                fuelOne = fuel
                binding.txtConsumeOne.text = getString(R.string.consume, it.name)
                binding.txtValueOne.text = getString(R.string.value, it.name)

                binding.edtConsumeOne.setText(it.consume.toString())

            }
        }
    }

    private val getFuelForConsumeTwo = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val fuel = getFuelFromResult(result.data)
            fuel?.let {
                fuelTwo = fuel
                binding.txtConsumeTwo.text = getString(R.string.consume, it.name)
                binding.txtValueTwo.text = getString(R.string.value, it.name)

                binding.edtConsumeTwo.setText(it.consume.toString())
            }
        }
    }



    var fuelOne: Fuel1? = null
    var fuelTwo: Fuel1? = null



    private fun getFuelFromResult(data: Intent?): Fuel1? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            data?.getParcelableExtra("fuel", Fuel1::class.java)
        } else {
            @Suppress("DEPRECATION")
            data?.getParcelableExtra("fuel1")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.txtConsumeOne.text = getString(R.string.consume, "Combustível 1 ")
        binding.txtConsumeTwo.text = getString(R.string.consume,  "Combustível 2")


        binding.txtValueOne.text =  getString(R.string.value, "Combustível 1")
        binding.txtValueTwo.text = getString(R.string.value, "Combustível 2")


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnConsumeOne.setOnClickListener {
            getFuelForConsumeOne.launch(Intent(this, ListFuel1::class.java))
        }

        binding.btnConsumeTwo.setOnClickListener {
            getFuelForConsumeTwo.launch(Intent(this, ListFuel1::class.java))
        }


        val textWatcher = object  : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                checkFields()
            }

        }
        binding.edtConsumeOne.addTextChangedListener(textWatcher)
        binding.edtConsumeTwo.addTextChangedListener(textWatcher)

        binding.edtValueOne.addTextChangedListener(textWatcher)
        binding.edtValueTwo.addTextChangedListener(textWatcher)

    }
    fun checkFields() {
        if (binding.edtConsumeOne.text.isNotEmpty() && binding.edtConsumeTwo.text.isNotEmpty()
            && binding.edtValueOne.text.isNotEmpty() && binding.edtValueTwo.text.isNotEmpty()){
            val consumeOne = binding.edtConsumeOne.text.toString().toDouble()
            val consumeTwo = binding.edtConsumeTwo.text.toString().toDouble()

            val valueOne = binding.edtValueOne.text.toString().toDouble()
            val valueTwo = binding.edtValueTwo.text.toString().toDouble()


            val proportionOne = consumeOne / valueOne
            val proportionTwo = consumeTwo / valueTwo

            if (proportionOne > proportionTwo) {
                binding.txtResult.text = getString(R.string.result, fuelOne?.name)
            } else if (proportionTwo > proportionOne) {
                binding.txtResult.text = getString(R.string.result, fuelTwo?.name)
            } else {    
                binding.txtResult.text = getString(R.string.equality)
            }
        } else {
            binding.txtResult.text = getString(R.string.waiting_values)
        }
    }
}




