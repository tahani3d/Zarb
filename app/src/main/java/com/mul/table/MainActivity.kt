package com.mul.table

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.min
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF121212)
private val Box0 = Color(0xFF1A1A1A)
private val Line = Color(0xFF3A3A3A)
private val BlueSel = Color(0xFF1B2B3E)
private val BlueLine = Color(0xFF4A7BA8)
private val OrangeSel = Color(0xFF3A281A)
private val OrangeLine = Color(0xFFB8824A)
private val Green = Color(0xFF4CD964)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { App() }
    }
}

@Composable
fun App() {
    var top by remember { mutableStateOf<Int?>(null) }
    var bottom by remember { mutableStateOf<Int?>(null) }

    fun tap(isTop: Boolean, n: Int) {
        if (top != null && bottom != null) { top = null; bottom = null }
        if (isTop) top = n else bottom = n
    }

    Column(
        Modifier.fillMaxSize().background(Bg).systemBarsPadding().padding(12.dp)
    ) {
        Box(
            Modifier.fillMaxWidth().height(150.dp)
                .clip(RoundedCornerShape(16.dp)).background(Box0)
                .border(1.dp, Line, RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            val t = top; val b = bottom
            if (t != null && b != null) {
                Text("${t * b}", color = Green, fontSize = 80.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(12.dp))
        Section(Modifier.weight(1f), top, BlueSel, BlueLine) { tap(true, it) }
        Box(Modifier.fillMaxWidth().padding(vertical = 4.dp).height(2.dp).background(Line))
        Section(Modifier.weight(1f), bottom, OrangeSel, OrangeLine) { tap(false, it) }
    }
}

@Composable
fun Section(modifier: Modifier, selected: Int?, selBg: Color, selLine: Color, onTap: (Int) -> Unit) {
    BoxWithConstraints(modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        val gap = 8.dp
        val cell = min((maxWidth - gap * 5) / 6, (maxHeight - gap) / 2)
        Column(verticalArrangement = Arrangement.spacedBy(gap)) {
            for (row in 0..1) {
                Row(horizontalArrangement = Arrangement.spacedBy(gap)) {
                    for (col in 0..5) {
                        val n = row * 6 + col
                        if (n <= 10) {
                            val sel = selected == n
                            Box(
                                Modifier.size(cell)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (sel) selBg else Box0)
                                    .border(BorderStroke(if (sel) 2.dp else 1.dp, if (sel) selLine else Line), RoundedCornerShape(12.dp))
                                    .clickable { onTap(n) },
                                contentAlignment = Alignment.Center
                            ) {
                                Text("$n", color = Color(0xFFEDEDED), fontSize = 30.sp, fontWeight = FontWeight.Bold)
                            }
                        } else Spacer(Modifier.size(cell))
                    }
                }
            }
        }
    }
}
