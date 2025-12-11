package com.example.cartaoparaomeuaniversario

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.cartaoparaomeuaniversario.ui.theme.CartaoParaOMeuAniversarioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CartaoParaOMeuAniversarioTheme {
                CarteirinhaScreen(
                    nomeAluno = "Beatriz Andreos Bezerra",
                    nomeCurso = "Desenvolvimento de Sistemas",
                    fotoAluno = R.drawable.profile_stitch,
                    qrCodeImage = R.drawable.qrcode_image
                )
            }
        }
    }
}