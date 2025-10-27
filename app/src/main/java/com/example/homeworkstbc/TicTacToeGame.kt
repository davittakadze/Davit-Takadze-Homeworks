package com.example.homeworkstbc

enum class Player { X, O }


class TicTacToeGame(private val size: Int) {
    val board: Array<Array<Player?>> = Array(size) { arrayOfNulls(size) }

    var currentPlayer: Player = Player.X
        private set
    private var movesMade = 0

    fun makeMove(row: Int, col: Int): Boolean {
        if (board[row][col] != null) {
            return false
        }
        board[row][col] = currentPlayer
        movesMade++
        return true
    }

    fun switchPlayer() {
        currentPlayer = if (currentPlayer == Player.X) Player.O else Player.X
    }

    fun checkWin(): Player? {
        for (i in 0 until size) {
            val first = board[i][0]
            if (first != null && (1 until size).all { j -> board[i][j] == first }) {
                return first
            }
        }

        for (j in 0 until size) {
            val first = board[0][j]
            if (first != null && (1 until size).all { i -> board[i][j] == first }) {
                return first
            }
        }

        val mainDiag = board[0][0]
        if (mainDiag != null && (1 until size).all { i -> board[i][i] == mainDiag }) {
            return mainDiag
        }

        val antiDiag = board[0][size - 1]
        if (antiDiag != null && (1 until size).all { i -> board[i][size - 1 - i] == antiDiag }) {
            return antiDiag
        }

        return null
    }

    fun checkDraw(): Boolean {
        return movesMade == size * size && checkWin() == null
    }

    fun reset() {
        for (i in 0 until size) {
            for (j in 0 until size) {
                board[i][j] = null
            }
        }
        currentPlayer = Player.X
        movesMade = 0
    }
}