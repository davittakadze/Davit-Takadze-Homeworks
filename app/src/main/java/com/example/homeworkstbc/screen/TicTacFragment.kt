package com.example.homeworkstbc.screen

import android.widget.GridLayout
import android.widget.ImageButton
import android.widget.ImageView
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.toDrawable
import androidx.core.view.children
import androidx.core.view.setMargins
import androidx.navigation.fragment.navArgs
import com.example.homeworkstbc.Player
import com.example.homeworkstbc.R
import com.example.homeworkstbc.TicTacToeGame
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentTicTacBinding

class TicTacFragment : BaseFragment<FragmentTicTacBinding>(FragmentTicTacBinding::inflate) {
    private val args: TicTacFragmentArgs by navArgs()

    private lateinit var gameModel: TicTacToeGame

    override fun bind() {
        gameModel = TicTacToeGame(args.GRIDSIZE)

        setupBoard(args.GRIDSIZE)
    }

    override fun listeners() = with(binding) {
        btnReset.setOnClickListener {
            resetGame()
        }
    }
    private fun setupBoard(gridSize: Int) = with(binding) {
        gameGrid.removeAllViews()
        gameGrid.rowCount = gridSize
        gameGrid.columnCount = gridSize

        for (i in 0 until gridSize) {
            for (j in 0 until gridSize) {
                val button = ImageButton(requireContext()).apply {
                    layoutParams = GridLayout.LayoutParams().apply {
                        width = 0
                        height = 0
                        rowSpec = GridLayout.spec(i, 1f)
                        columnSpec = GridLayout.spec(j, 1f)
                        setMargins(4)
                    }
                    ContextCompat.getColor(requireContext(), R.color.gray).toDrawable()
                    scaleType = ImageView.ScaleType.FIT_CENTER

                    setOnClickListener { onCellClicked(this, i, j) }
                }
                gameGrid.addView(button)
            }
        }
        tvStatus.text = getString(R.string.player_s_turn, gameModel.currentPlayer)
    }

    private fun onCellClicked(button: ImageButton, row: Int, col: Int) = with(binding) {
        val movingPlayer = gameModel.currentPlayer

        if (!gameModel.makeMove(row, col)) return

        button.setImageResource(if (movingPlayer == Player.X) R.drawable.ic_x else R.drawable.ic_o)
        button.contentDescription = movingPlayer.name
        button.isEnabled = false

        // check winner
        val winner = gameModel.checkWin()
        if (winner != null) {
            tvStatus.text = getString(R.string.player_wins, winner)
            gameGrid.children.forEach { it.isEnabled = false }
            return
        }

        // check draw
        if (gameModel.checkDraw()) {
            tvStatus.text = getString(R.string.it_s_a_draw)
            gameGrid.children.forEach { it.isEnabled = false }
            return
        }

        gameModel.switchPlayer()
        tvStatus.text = getString(R.string.change_player, gameModel.currentPlayer)
    }

    private fun resetGame() = with(binding) {
        gameModel.reset()

        gameGrid.children.forEach { view ->
            (view as? ImageButton)?.apply {
                setImageResource(0)
                isEnabled = true
                contentDescription = "Empty"
            }
        }
        tvStatus.text = getString(R.string.player_x_turn, gameModel.currentPlayer)
    }
}