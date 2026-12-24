package com.example.finanticaapp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ExportCSV(modifier: Modifier = Modifier,
onExportClick: () -> Unit = {}){
    val cardBg = Color(0xFF11121C)
    val cardBorder = Color(0xFF1E2030)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .background(cardBg, shape = RoundedCornerShape(24.dp))
            .border(width = 1.dp,cardBorder, shape = RoundedCornerShape(24.dp) )
    ) { }
}
@Preview(showBackground = true)
@Composable
fun ShowExport(){
    ExportCSV (){}
}