package com.masido.masaassistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme(colorScheme = lightColorScheme()) { MasaAssistantScreen() } }
    }
}

@Composable
private fun MasaAssistantScreen() {
    Surface(Modifier.fillMaxSize(), color = Color(0xFF080D18)) {
        Column(
            Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                Modifier.size(184.dp).background(
                    Brush.radialGradient(listOf(Color(0xFF6EE7F9), Color(0xFF3157C8), Color(0xFF111A38))),
                    CircleShape
                ),
                contentAlignment = Alignment.Center
            ) {
                Text("M", color = Color.White, fontSize = 72.sp, fontWeight = FontWeight.Light)
            }
            Spacer(Modifier.height(28.dp))
            Text("MASA", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
            Text("مساعدك الصوتي الذكي", color = Color(0xFFB8C6E3), fontSize = 17.sp)
            Spacer(Modifier.height(24.dp))
            Text("واجهة تأسيسية — التفاعل الصوتي قيد التطوير", color = Color(0xFF8191B2), fontSize = 12.sp)
        }
    }
}
