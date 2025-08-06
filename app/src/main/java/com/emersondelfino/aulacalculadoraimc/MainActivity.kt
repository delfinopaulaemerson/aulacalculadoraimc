package com.emersondelfino.aulacalculadoraimc

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    lateinit var botaoCalcular : Button
    lateinit var textInputPeso : TextInputLayout
    lateinit var textInputAltura : TextInputLayout
    lateinit var textEditPeso : TextInputEditText
    lateinit var textEditAltura : TextInputEditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        this.botaoCalcular = this.findViewById(R.id.btn_calcular)
        this.textEditAltura = this.findViewById(R.id.edit_altura)
        this.textEditPeso = this.findViewById(R.id.edit_peso)
        this.textInputPeso = this.findViewById(R.id.textInputLayout_peso)
        this.textInputAltura = this.findViewById(R.id.textInputLayout_altura)

        this.botaoCalcular.setOnClickListener {
            val peso = this.textEditPeso.text.toString()
            val altura = this.textEditAltura.text.toString()

            this.valid(peso,altura)

            if(peso.isNotEmpty() && altura.isNotEmpty()) {
                val intent = Intent(this, ResultadoActivity :: class.java)
                intent.putExtra("peso", peso)
                intent.putExtra("altura", altura)
                startActivity(intent)
            }

        }

    }

    private fun valid(peso: String, altura: String) {
        if(peso.isEmpty()){
            textInputPeso.error = "Digite seu peso"
        }
        if(altura.isEmpty()){
            textInputAltura.error = "Digite a sua altura"
        }
    }

}