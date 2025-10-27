package com.example.finalsummary3

import android.app.AlertDialog
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.GridLayout
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.finalsummary3.databinding.FragmentGameBinding

class GameFragment : Fragment() {

    private var _binding: FragmentGameBinding? = null
    private val binding get() = _binding!!

    private var dimension: Int = 3
    private lateinit var board: Array<Array<Char>>
    private lateinit var buttons: Array<Array<ImageButton>>
    private var isPlayerXTurn = true
    private var movesCount = 0

    companion object {
        private const val ARG_DIMENSION = "dimension"

        @JvmStatic
        fun newInstance(dimension: Int) =
            GameFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_DIMENSION, dimension)
                }
            }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dimension = arguments?.getInt(ARG_DIMENSION) ?: 3
        board = Array(dimension) { Array(dimension) { ' ' } }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGameBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupGameBoard()
        binding.tvTurn.text = getString(R.string.turn_x)
        binding.btnReset.text = getString(R.string.reset_game)
        binding.btnReset.setOnClickListener { resetGame() }
    }

    private fun setupGameBoard() {
        val gridLayout = binding.gridLayout
        gridLayout.columnCount = dimension
        gridLayout.rowCount = dimension
        gridLayout.removeAllViews()

        buttons = Array(dimension) { Array(dimension) { ImageButton(requireContext()) } }

        val density = resources.displayMetrics.density
        val totalPaddingPx = (16 * 2 * density)
        val totalMarginPx = (2 * density * (dimension - 1))
        val totalSize = resources.displayMetrics.widthPixels - totalPaddingPx - totalMarginPx
        val buttonSize = (totalSize / dimension).toInt()

        for (i in 0 until dimension) {
            for (j in 0 until dimension) {
                val button = ImageButton(requireContext()).apply {
                    setBackgroundResource(android.R.drawable.btn_default)
                    scaleType = ImageView.ScaleType.FIT_CENTER
                    setPadding(10, 10, 10, 10)

                    layoutParams = GridLayout.LayoutParams().apply {
                        width = buttonSize
                        height = buttonSize
                        rightMargin = if (j < dimension - 1) (2 * density).toInt() else 0
                        bottomMargin = if (i < dimension - 1) (2 * density).toInt() else 0
                        columnSpec = GridLayout.spec(j)
                        rowSpec = GridLayout.spec(i)
                        setGravity(Gravity.CENTER)
                    }
                    setOnClickListener { onCellClicked(this, i, j) }
                }
                buttons[i][j] = button
                gridLayout.addView(button)
            }
        }
    }

    private fun onCellClicked(button: ImageButton, row: Int, col: Int) {
        if (board[row][col] != ' ') {
            Toast.makeText(
                requireContext(),
                getString(R.string.cell_already_selected),
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val playerSymbol = if (isPlayerXTurn) 'X' else 'O'
        val imageRes = if (isPlayerXTurn) R.drawable.ic_x else R.drawable.ic_o

        board[row][col] = playerSymbol
        button.setImageResource(imageRes)
        button.isEnabled = false
        movesCount++

        if (checkWinner(row, col, playerSymbol)) {
            showResultDialog(getString(R.string.winner_message, playerSymbol.toString()))
            return
        }

        if (movesCount == dimension * dimension) {
            showResultDialog(getString(R.string.draw_message))
            return
        }

        isPlayerXTurn = !isPlayerXTurn
        binding.tvTurn.text =
            if (isPlayerXTurn) getString(R.string.turn_x) else getString(R.string.turn_o)
    }

    private fun checkWinner(r: Int, c: Int, player: Char): Boolean {
        if ((0 until dimension).all { board[r][it] == player }) return true
        if ((0 until dimension).all { board[it][c] == player }) return true
        if (r == c && (0 until dimension).all { board[it][it] == player }) return true
        if (r + c == dimension - 1 && (0 until dimension).all { board[it][dimension - 1 - it] == player }) return true
        return false
    }

    private fun showResultDialog(message: String) {
        buttons.flatten().forEach { it.isEnabled = false }

        AlertDialog.Builder(requireContext())
            .setTitle(getString(R.string.game_over))
            .setMessage(message)
            .setCancelable(false)
            .setPositiveButton(getString(R.string.new_game)) { _, _ -> resetGame() }
            .setNegativeButton(getString(R.string.configuration)) { _, _ ->
                (activity as? MainActivity)?.navigateToConfiguration()
            }
            .show()
    }

    private fun resetGame() {
        board = Array(dimension) { Array(dimension) { ' ' } }
        isPlayerXTurn = true
        movesCount = 0
        binding.tvTurn.text = getString(R.string.turn_x)

        for (i in 0 until dimension) {
            for (j in 0 until dimension) {
                buttons[i][j].setImageResource(0)
                buttons[i][j].isEnabled = true
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
