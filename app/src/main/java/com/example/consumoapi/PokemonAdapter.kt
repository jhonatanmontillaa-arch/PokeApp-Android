package com.example.consumoapi

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PokemonAdapter(private val pokemonList: List<Pokemon>) :
    RecyclerView.Adapter<PokemonAdapter.PokemonViewHolder>() {

    // Colores que se asignan en orden (igual que en la imagen)
    private val colors = listOf(
        "#4CAF50", // verde
        "#8BC34A", // verde claro
        "#4CAF50", // verde
        "#FF9800", // naranja
        "#FFC107", // amarillo-naranja
        "#F44336", // rojo
        "#2196F3", // azul
        "#03A9F4", // azul claro
        "#009688", // teal
        "#9C27B0"  // morado
    )

    inner class PokemonViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val colorCircle: View = itemView.findViewById(R.id.colorCircle)
        val tvName: TextView = itemView.findViewById(R.id.tvName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PokemonViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pokemon, parent, false)
        return PokemonViewHolder(view)
    }

    override fun onBindViewHolder(holder: PokemonViewHolder, position: Int) {
        val pokemon = pokemonList[position]
        // Capitaliza el nombre: "bulbasaur" -> "Bulbasaur"
        holder.tvName.text = pokemon.name.replaceFirstChar { it.uppercase() }
        // Asigna color según posición (cicla si hay más de 10)
        val color = colors[position % colors.size]
        holder.colorCircle.backgroundTintList =
            android.content.res.ColorStateList.valueOf(Color.parseColor(color))
    }

    override fun getItemCount() = pokemonList.size
}