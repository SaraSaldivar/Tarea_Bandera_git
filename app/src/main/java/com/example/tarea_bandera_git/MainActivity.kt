package com.example.tarea_bandera_git

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.tarea_bandera_git.ui.theme.Tarea_Bandera_gitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
         MyTexts()


        }

    }
}
@Composable
fun MyTexts(){
    MyText("hola papu" )
    MyText("kmo estas papu" )
}
@Composable
fun MyText(text: String){
    Text(text)
}
@Preview
@Composable
fun vertextos(){
    MyTexts()
}



