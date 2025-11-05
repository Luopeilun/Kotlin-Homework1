package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.widget.*
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var edName: EditText
    private lateinit var tvText: TextView
    private lateinit var tvName: TextView
    private lateinit var tvWinner: TextView
    private lateinit var tvMmora: TextView
    private lateinit var tvCmora: TextView
    private lateinit var btnScissor: RadioButton
    private lateinit var btnStone: RadioButton
    private lateinit var btnPaper: RadioButton
    private lateinit var btnMora: Button

    enum class Mora { 剪刀, 石頭, 布 }

    // 勝負規則 Map
    private val beats = mapOf(
        Mora.剪刀 to Mora.布,
        Mora.石頭 to Mora.剪刀,
        Mora.布 to Mora.石頭
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        // 連結 xml 元件
        edName = findViewById(R.id.ed_name)
        tvText = findViewById(R.id.tv_text)
        tvName = findViewById(R.id.tv_name)
        tvWinner = findViewById(R.id.tv_winner)
        tvMmora = findViewById(R.id.tv_mmora)
        tvCmora = findViewById(R.id.tv_cmora)
        btnScissor = findViewById(R.id.btn_scissor)
        btnStone = findViewById(R.id.btn_stone)
        btnPaper = findViewById(R.id.btn_paper)
        btnMora = findViewById(R.id.btn_mora)

        btnMora.setOnClickListener {
            val playerName = edName.text.toString()
            if (playerName.isEmpty()) {
                tvText.text = "請輸入玩家姓名"
                return@setOnClickListener
            }

            val playerMora = getPlayerMora()
            val computerMora = getComputerMora()
            val winner = determineWinner(playerMora, computerMora)

            updateUI(playerName, playerMora, computerMora, winner)
        }
    }

    // 取得玩家出拳
    private fun getPlayerMora(): Mora = when {
        btnScissor.isChecked -> Mora.剪刀
        btnStone.isChecked -> Mora.石頭
        else -> Mora.布
    }

    // 電腦隨機出拳
    private fun getComputerMora(): Mora = Mora.values()[Random.nextInt(3)]

    // 判斷勝負
    private fun determineWinner(player: Mora, computer: Mora): String = when {
        player == computer -> "平手"
        beats[player] == computer -> "玩家"
        else -> "電腦"
    }

    // 更新 UI
    private fun updateUI(playerName: String, player: Mora, computer: Mora, winner: String) {
        tvName.text = "名字\n$playerName"
        tvMmora.text = "我方出拳\n$player"
        tvCmora.text = "電腦出拳\n$computer"
        tvWinner.text = "勝利者\n${if (winner == "平手") "平手" else if (winner == "玩家") playerName else "電腦"}"
        tvText.text = when (winner) {
            "玩家" -> "恭喜您獲勝了!!!"
            "電腦" -> "可惜，電腦獲勝了!"
            else -> "平局，請再試一次!"
        }

    }


}
