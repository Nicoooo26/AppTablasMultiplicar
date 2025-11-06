package com.curso20252026.apptablasmultiplicar


import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText

import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tablas.Pregunta
import kotlin.math.roundToLong
import kotlin.random.Random

class QuizActivity : AppCompatActivity() {

    private lateinit var rvPreguntas: RecyclerView
    private lateinit var btnCorregir: Button
    private lateinit var tvResultado: TextView


    private var numQuizs = 5

    private var preguntas = mutableListOf<Pregunta>()
    private lateinit var adapter: QuizAdapter

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        rvPreguntas = findViewById(R.id.rvPreguntas)
        btnCorregir = findViewById(R.id.btnCorregir)
        tvResultado = findViewById(R.id.tvResultado)

        generarPreguntas()

        initUi()



        btnCorregir.setOnClickListener {
            preguntas.forEach { pregunta ->
                if (pregunta.a * pregunta.b == pregunta.respuestaUsuario) {
                    pregunta.esCorrecta = true
                } else {
                    pregunta.esCorrecta = false
                }
            }
            this.adapter.notifyDataSetChanged()
            crearRespuesta()
        }
    }

    private fun generarPreguntas() {
        preguntas.clear()
        repeat(numQuizs) {
            val a = Random.nextInt(1, 10)
            val b = Random.nextInt(1, 10)
            preguntas.add(Pregunta(a, b))
        }
    }
    private fun crearRespuesta(){
        var aciertos = this.adapter.calcularAciertos()
        var resultado = aciertos*10/numQuizs
        tvResultado.text="Has sacado un ${resultado} ($aciertos/$numQuizs)"
    }
    private fun initUi() {
        this.adapter = QuizAdapter(preguntas)
        rvPreguntas.layoutManager = LinearLayoutManager(this)
        rvPreguntas.adapter = this.adapter
    }
}