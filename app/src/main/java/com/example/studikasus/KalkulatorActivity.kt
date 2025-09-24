package com.example.studikasus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class KalkulatorActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF5F5F5)
                ) {
                    TampilanKalkulator()
                }
            }
        }
    }
}

@Composable
fun TampilanKalkulator() {
    var display by remember { mutableStateOf("0") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        // Header
        Text(
            text = "Kalkulator Simple",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            textAlign = TextAlign.Center
        )

        // Display/Layar
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.CenterEnd
            ) {
                Text(
                    text = display,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(16.dp),
                    color = Color.Black
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Tombol-tombol Kalkulator
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Baris 1: C, ±, %, ÷
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TombolKalkulator("C", Color(0xFFFF6B6B), modifier = Modifier.weight(1f)) {
                    display = "0"
                }
                TombolKalkulator("±", Color(0xFF4ECDC4), modifier = Modifier.weight(1f)) {
                    // Fungsi plus/minus
                }
                TombolKalkulator("%", Color(0xFF4ECDC4), modifier = Modifier.weight(1f)) {
                    // Fungsi persen
                }
                TombolKalkulator("÷", Color(0xFFFFBE0B), modifier = Modifier.weight(1f)) {
                    // Fungsi bagi
                }
            }

            // Baris 2: 7, 8, 9, ×
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TombolKalkulator("7", Color(0xFFE8E8E8), modifier = Modifier.weight(1f)) {
                    display = if (display == "0") "7" else display + "7"
                }
                TombolKalkulator("8", Color(0xFFE8E8E8), modifier = Modifier.weight(1f)) {
                    display = if (display == "0") "8" else display + "8"
                }
                TombolKalkulator("9", Color(0xFFE8E8E8), modifier = Modifier.weight(1f)) {
                    display = if (display == "0") "9" else display + "9"
                }
                TombolKalkulator("×", Color(0xFFFFBE0B), modifier = Modifier.weight(1f)) {
                    // Fungsi kali
                }
            }

            // Baris 3: 4, 5, 6, -
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TombolKalkulator("4", Color(0xFFE8E8E8), modifier = Modifier.weight(1f)) {
                    display = if (display == "0") "4" else display + "4"
                }
                TombolKalkulator("5", Color(0xFFE8E8E8), modifier = Modifier.weight(1f)) {
                    display = if (display == "0") "5" else display + "5"
                }
                TombolKalkulator("6", Color(0xFFE8E8E8), modifier = Modifier.weight(1f)) {
                    display = if (display == "0") "6" else display + "6"
                }
                TombolKalkulator("-", Color(0xFFFFBE0B), modifier = Modifier.weight(1f)) {
                    // Fungsi kurang
                }
            }

            // Baris 4: 1, 2, 3, +
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TombolKalkulator("1", Color(0xFFE8E8E8), modifier = Modifier.weight(1f)) {
                    display = if (display == "0") "1" else display + "1"
                }
                TombolKalkulator("2", Color(0xFFE8E8E8), modifier = Modifier.weight(1f)) {
                    display = if (display == "0") "2" else display + "2"
                }
                TombolKalkulator("3", Color(0xFFE8E8E8), modifier = Modifier.weight(1f)) {
                    display = if (display == "0") "3" else display + "3"
                }
                TombolKalkulator("+", Color(0xFFFFBE0B), modifier = Modifier.weight(1f)) {
                    // Fungsi tambah
                }
            }

            // Baris 5: 0, ., =
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TombolKalkulator("0", Color(0xFFE8E8E8), modifier = Modifier.weight(2f)) {
                    display = if (display == "0") "0" else display + "0"
                }
                TombolKalkulator(".", Color(0xFFE8E8E8), modifier = Modifier.weight(1f)) {
                    if (!display.contains(".")) {
                        display += "."
                    }
                }
                TombolKalkulator("=", Color(0xFF45B7D1), modifier = Modifier.weight(1f)) {
                    // Fungsi sama dengan (hasil)
                }
            }
        }
    }
}

@Composable
fun TombolKalkulator(
    text: String,
    backgroundColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(60.dp),
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor),
        shape = RoundedCornerShape(8.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
    ) {
        Text(
            text = text,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = if (backgroundColor == Color(0xFFE8E8E8)) Color.Black else Color.White
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TampilanKalkulatorPreview() {
    MaterialTheme {
        TampilanKalkulator()
    }
}