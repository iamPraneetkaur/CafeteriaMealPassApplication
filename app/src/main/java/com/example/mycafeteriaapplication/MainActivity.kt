package com.example.mycafeteriaapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycafeteriaapplication.ui.theme.MyCafeteriaApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Column (horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(30.dp,),
                ){
                Image(
                    painter = painterResource(R.drawable.mypic),
                    " ",
                    modifier = Modifier
                        .size(150.dp)
                        .padding(top = 50.dp)
                )
                Details("Student Name", "Praneet Kaur")
                Details("Registration Number", "12304268")
                Details("Meal Plan Type", "Daily/Weekly/Monthly")
                Details("Fee Amount", " ")

                Button( onClick = {}) {
                    Text("Get Meal Pass")
                }
            }
        }
    }
}
@Preview(showBackground = true, heightDp = 200, widthDp = 200)
@Composable
fun Details(var1: String = "Name", var2: String = "Name"){
    Column(Modifier.padding(15.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(var1,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp)
        val state = remember { mutableStateOf(var2) }
        TextField(state.value,
            {state.value = it}
        )
    }

}