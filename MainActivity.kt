package com.example.meuprojeto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.meuprojeto.ui.theme.MeuProjetoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MeuProjetoTheme {
                MinhaTela()
            }
        }
    }
}

@Composable
fun MinhaTela(){
    Row (
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(16.dp)
    ) {
        Column(
           verticalArrangement = Arrangement.spacedBy( 8.dp )
        ){
            Text( "Brasil", style = MaterialTheme.typography.titleMedium )
            Text( "Pernamabuco")
        }
        Column (
            verticalArrangement = Arrangement.spacedBy( 8.dp )
        ) {
            Text("IFPE", style = MaterialTheme.typography.titleMedium)
            Text("Palmares")
        }
    }

}

data class Message(
    val author: String,
    val body: String
)

@Composable
fun MessageCard(msg: Message) {
    Row {
        Image(
            painter = painterResource(R.drawable.shrek),
            contentDescription = "Imagem do perfil",
            modifier = Modifier
                .size(45.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.width(10.dp))

        Column {
            Text(text = msg.author)
            Text(text = msg.body)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMessageCard() {
    Column {
        MessageCard(
            Message("Maria Eduarda", "Oi Hélio")
        )
        MessageCard(
            Message("Maria Eduarda", "Tudo bem?")
        )
        MessageCard(
            Message("Maria Eduarda", "Como vai?")
        )
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MinhaTela()
}
