package com.example.finanticaapp.components
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowOutward
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.finanticaapp.naviagtion.Routes


/**
 * A card component to display tracking information.
 */

@Composable
fun TrackingCard(

    modifier: Modifier = Modifier,
    navController: NavController
) {
    val cardBg = Color(0xFF11121C)
    val cardBorder = Color(0xFF1E2030)
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .background(cardBg, shape = RoundedCornerShape(32.dp))
            .border(width = 2.dp, color = cardBorder, shape = RoundedCornerShape(32.dp)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically

        ) {
            Text(
                text = "ALL OPERATIONS",
                color = Color.Gray,
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium
            )
            IconButton(
                onClick = { navController.navigate(Routes.TRANSACTION) }
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowOutward,
                    contentDescription = "All Operations",
                    tint = Color.Gray,
                    modifier = Modifier.size(12.dp)

                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CardPreview(){
    TrackingCard(
        navController = rememberNavController()
    )
}
