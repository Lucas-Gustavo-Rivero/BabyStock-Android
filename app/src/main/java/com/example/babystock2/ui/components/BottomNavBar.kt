package com.example.babystock2.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip

@Composable
fun BabyStockBottomBar(
    currentRoute: String,
    onNavigateToProductos: () -> Unit,
    onNavigateToCategorias: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(vertical = 12.dp, horizontal = 24.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        val isProductos = currentRoute == "Productos"
        
        // Item Productos
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .clickable { onNavigateToProductos() }
                .padding(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        if (isProductos) Color(0xFFE2EFE9) else Color.Transparent, 
                        RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Inventory2,
                    contentDescription = "Productos",
                    tint = if (isProductos) Color(0xFF233B35) else Color(0xFF64736D)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Productos",
                fontSize = 12.sp,
                fontWeight = if (isProductos) FontWeight.Bold else FontWeight.Normal,
                color = if (isProductos) Color(0xFF233B35) else Color(0xFF64736D)
            )
        }

        // Item Categorías
        val isCategorias = currentRoute == "Categorías"
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .clickable { onNavigateToCategorias() }
                .padding(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        if (isCategorias) Color(0xFFE2EFE9) else Color.Transparent, 
                        RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Category,
                    contentDescription = "Categorías",
                    tint = if (isCategorias) Color(0xFF233B35) else Color(0xFF64736D)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Categorías",
                fontSize = 12.sp,
                fontWeight = if (isCategorias) FontWeight.Bold else FontWeight.Normal,
                color = if (isCategorias) Color(0xFF233B35) else Color(0xFF64736D)
            )
        }
    }
}
