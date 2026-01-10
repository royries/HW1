package com.example.hw1.ui.fragments

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.hw1.R
import com.example.hw1.interfaces.Callback_HighScoreClicked
import com.example.hw1.ui.adapters.HighScoreAdapter
import com.example.hw1.utilities.HighScoreManager

class HighscoresTableFragment : Fragment() {

    private var callbackHighScoreClicked: Callback_HighScoreClicked? = null

    private lateinit var highscores_LST_scores: RecyclerView
    private lateinit var adapter: HighScoreAdapter

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is Callback_HighScoreClicked) {
            callbackHighScoreClicked = context
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_highscores_table, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        findViews(view)
        initViews()
    }

    private fun findViews(view: View) {
        highscores_LST_scores = view.findViewById(R.id.highscores_LST_scores)
    }

    private fun initViews() {
        val highs = HighScoreManager.getHighScores()

        adapter = HighScoreAdapter(highs)
        adapter.highScoreClicked = { highScore ->
            callbackHighScoreClicked?.highScoreClicked(highScore)
        }

        highscores_LST_scores.layoutManager = LinearLayoutManager(requireContext())
        highscores_LST_scores.adapter = adapter
    }
}