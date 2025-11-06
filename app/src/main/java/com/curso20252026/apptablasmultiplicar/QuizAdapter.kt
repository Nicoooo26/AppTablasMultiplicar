package com.curso20252026.apptablasmultiplicar


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.tablas.Pregunta

class QuizAdapter(private val preguntas: List<Pregunta>) :
    RecyclerView.Adapter<QuizAdapter.PreguntaViewHolder>() {

    inner class PreguntaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvEnunciado: TextView = view.findViewById(R.id.tvEnunciado)
        val etRespuesta: EditText = view.findViewById(R.id.etRespuesta)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PreguntaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pregunta, parent, false)
        return PreguntaViewHolder(view)
    }

    override fun getItemCount(): Int{
        return preguntas.size
    }

    override fun onBindViewHolder(holder: PreguntaViewHolder, position: Int) {
        val pregunta = preguntas[position]

        holder.tvEnunciado.text = "${pregunta.a} x ${pregunta.b} ="
        holder.etRespuesta.setText(pregunta.respuestaUsuario?.toString() ?: "")

        // Color según corrección
        pregunta.esCorrecta?.let { esCorrecta ->
            if(esCorrecta==true){
                holder.etRespuesta.setTextColor(
                    ContextCompat.getColor(holder.itemView.context,R.color.verde_ok)
                )
            }else{
                holder.etRespuesta.setTextColor(
                    ContextCompat.getColor(holder.itemView.context,R.color.rojo_error)
                )
            }
        } ?: run {
            // Sin corregir aún → texto negro por defecto
            holder.etRespuesta.setTextColor(
                ContextCompat.getColor(holder.itemView.context, android.R.color.black)
            )
        }

        // Actualiza la respuesta cuando el usuario escriba
        holder.etRespuesta.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                val texto = holder.etRespuesta.text.toString()
                pregunta.respuestaUsuario = texto.toIntOrNull()
            }
        }
    }

    fun calcularAciertos(): Int {
        return preguntas.count { it.esCorrecta() }
    }
}