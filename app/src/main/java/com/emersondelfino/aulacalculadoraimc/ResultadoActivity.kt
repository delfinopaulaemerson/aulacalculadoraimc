package com.emersondelfino.aulacalculadoraimc

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class ResultadoActivity : AppCompatActivity() {

    lateinit var textViewPeso: TextView
    lateinit var textViewAltura: TextView
    lateinit var textViewResultado: TextView
    lateinit var textViewDiagnostico: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        this.textViewAltura = this.findViewById(R.id.text_altura)
        this.textViewPeso = this.findViewById(R.id.text_peso)
        this.textViewDiagnostico = this.findViewById(R.id.text_diagnostico)
        this.textViewDiagnostico = this.findViewById(R.id.text_resultado)

        val bundle = intent.extras

        if(bundle != null){
            val peso = bundle.getString("peso").toString()
            val altura = bundle.getString("altura").toString()

            this.textViewPeso.text = "Peso informado :  $peso kg"
            this.textViewAltura.text = "Altura informada: $altura m"
            this.textViewDiagnostico.text = this.resultadoImc(peso, altura)
        }

    }

    fun resultadoImc(peso:String , altura:String) : String? {
        var diagnostico : String = ""
        val imc = peso.toDouble() / (altura.toDouble() * altura.toDouble())
        if(imc < 18.5){
             diagnostico = "Baixo"
        }else if(imc in 18.5..24.9){
            diagnostico = "Normal"
        }else if(imc in 25.0..29.9){
            diagnostico = "Sobre Peso"
        }else{
            diagnostico = "Obeso"
        }
        return diagnostico
    }

}