package com.example.hw1.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.hw1.R
import com.example.hw1.models.HighScore

class HighScoreAdapter(
    private val highScores: List<HighScore>
) : RecyclerView.Adapter<HighScoreAdapter.HighScoreViewHolder>() {

    var highScoreClicked: ((HighScore) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HighScoreViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_highscore, parent, false)
        return HighScoreViewHolder(view)
    }

    override fun onBindViewHolder(holder: HighScoreViewHolder, position: Int) {
        val item = highScores[position]
        holder.bind(item, position)
    }

    override fun getItemCount(): Int = highScores.size

    inner class HighScoreViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val item_LBL_rank: TextView = itemView.findViewById(R.id.item_LBL_rank)
        private val item_LBL_score: TextView = itemView.findViewById(R.id.item_LBL_score)

        init {
            itemView.setOnClickListener {
                val pos = adapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    highScoreClicked?.invoke(highScores[pos])
                }
            }
        }

        fun bind(highScore: HighScore, position: Int) {
            item_LBL_rank.text = "#${position + 1}"
            item_LBL_score.text = "${highScore.score}"
        }
    }
}