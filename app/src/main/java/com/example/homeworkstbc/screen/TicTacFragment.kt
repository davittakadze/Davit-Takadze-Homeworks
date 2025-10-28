package com.example.homeworkstbc.screen

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.util.Log
import android.widget.Button // <<< შევცვალეთ იმპორტი
import androidx.core.content.ContextCompat
import androidx.core.view.children
import androidx.core.view.setMargins
import androidx.gridlayout.widget.GridLayout
import androidx.navigation.fragment.navArgs
import com.example.homeworkstbc.Player
import com.example.homeworkstbc.R
import com.example.homeworkstbc.TicTacToeGame
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentTicTacBinding
import androidx.core.graphics.drawable.toDrawable

class TicTacFragment : BaseFragment<FragmentTicTacBinding>(FragmentTicTacBinding::inflate) {

    private val args: TicTacFragmentArgs by navArgs()
    private lateinit var gameModel: TicTacToeGame

    override fun bind() {
        val gridSize = args.GRIDSIZE
        gameModel = TicTacToeGame(gridSize)

        binding.tvStatus.text = "Player ${gameModel.currentPlayer}'s Turn"

        binding.gameGrid.post {
            if (binding.gameGrid.width == 0) {
                Log.e("TicTacFragment", "ERROR: gameGrid.post ran but width is 0!")
                return@post
            }
            Log.d("TicTacFragment", "gameGrid.post running. Width: ${binding.gameGrid.width}")
            setupBoard(gridSize)
        }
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

        val density = resources.displayMetrics.density
        Log.d("taya", "density issss -> $density")

        val marginInPx = (4 * density).toInt()

        for (i in 0 until gridSize) {
            for (j in 0 until gridSize) {

                val button = Button(requireContext()).apply {
                    layoutParams = GridLayout.LayoutParams().apply {
                        width = 0
                        height = 0
                        rowSpec = GridLayout.spec(i, 1f)
                        columnSpec = GridLayout.spec(j, 1f)

                        setMargins(marginInPx)
                    }

                    this.background =
                        ContextCompat.getColor(requireContext(), R.color.gray).toDrawable()

                    this.textSize = 30f

                    setOnClickListener { onCellClicked(this, i, j) }
                }
                gameGrid.addView(button)
            }
        }

        tvStatus.text = "Player ${gameModel.currentPlayer}'s Turn"
    }
    private fun onCellClicked(button: Button, row: Int, col: Int) = with(binding) {
        val movingPlayer = gameModel.currentPlayer

        if (!gameModel.makeMove(row, col)) return
        // Log.d("taya", "${movingPlayer::class.java}")
        // Log.d("taya", "${movingPlayer.name::class.java}")
        button.text = movingPlayer.name

        if (movingPlayer == Player.X) {
            button.setTextColor(Color.RED)
        } else {
            button.setTextColor(Color.BLUE)
        }

        button.isEnabled = false

        val winner = gameModel.checkWin()
        if (winner != null) {
            tvStatus.text = "Player $winner Wins!"
            gameGrid.children.forEach { it.isEnabled = false }
            return
        }

        if (gameModel.checkDraw()) {
            tvStatus.text = "It's a Draw!"
            gameGrid.children.forEach { it.isEnabled = false }
            return
        }

        gameModel.switchPlayer()
        tvStatus.text = "Player ${gameModel.currentPlayer}'s Turn"
    }

    private fun resetGame() = with(binding) {
        gameModel.reset()

        gameGrid.children.forEach { view ->
            (view as? Button)?.apply {
                text = ""
                isEnabled = true
            }
        }

        tvStatus.text = "Player ${gameModel.currentPlayer}'s Turn"
    }
}