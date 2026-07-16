package com.example.orderdrink

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OrderDrinkTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    OrderApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderApp() {
    // id đồ uống -> số lượng trong giỏ
    val cart = remember { mutableStateMapOf<Int, Int>() }
    var showCart by remember { mutableStateOf(false) }
    var showSuccessDialog by remember { mutableStateOf(false) }

    val totalItems = cart.values.sum()
    val totalPrice = cart.entries.sumOf { (id, qty) ->
        (sampleDrinks.find { it.id == id }?.price ?: 0) * qty
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (showCart) "Giỏ hàng" else "Order Nước",
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    if (showCart) {
                        IconButton(onClick = { showCart = false }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Quay lại")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            AnimatedVisibility(visible = totalItems > 0 && !showCart) {
                CartBar(
                    totalItems = totalItems,
                    totalPrice = totalPrice,
                    onClick = { showCart = true }
                )
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            if (showCart) {
                CartScreen(
                    cart = cart,
                    onIncrease = { id -> cart[id] = (cart[id] ?: 0) + 1 },
                    onDecrease = { id ->
                        val qty = (cart[id] ?: 0) - 1
                        if (qty <= 0) cart.remove(id) else cart[id] = qty
                    },
                    onRemove = { id -> cart.remove(id) },
                    onCheckout = {
                        showSuccessDialog = true
                    }
                )
            } else {
                MenuScreen(
                    cart = cart,
                    onIncrease = { id -> cart[id] = (cart[id] ?: 0) + 1 },
                    onDecrease = { id ->
                        val qty = (cart[id] ?: 0) - 1
                        if (qty <= 0) cart.remove(id) else cart[id] = qty
                    }
                )
            }
        }
    }

    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = { },
            confirmButton = {
                TextButton(onClick = {
                    showSuccessDialog = false
                    showCart = false
                    cart.clear()
                }) {
                    Text("OK")
                }
            },
            title = { Text("Đặt hàng thành công! 🎉") },
            text = { Text("Cảm ơn bạn đã đặt nước. Đơn hàng đang được chuẩn bị.") }
        )
    }
}

@Composable
fun MenuScreen(
    cart: Map<Int, Int>,
    onIncrease: (Int) -> Unit,
    onDecrease: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(sampleDrinks) { drink ->
            DrinkCard(
                drink = drink,
                quantity = cart[drink.id] ?: 0,
                onIncrease = { onIncrease(drink.id) },
                onDecrease = { onDecrease(drink.id) }
            )
        }
        item { Spacer(modifier = Modifier.height(72.dp)) }
    }
}

@Composable
fun DrinkCard(
    drink: Drink,
    quantity: Int,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(drink.emoji, fontSize = 32.sp)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(drink.name, fontWeight = FontWeight.Medium, fontSize = 16.sp)
                Text(
                    formatPrice(drink.price),
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 14.sp
                )
            }
            if (quantity == 0) {
                FilledTonalButton(onClick = onIncrease) {
                    Icon(Icons.Default.Add, contentDescription = "Thêm", modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Thêm")
                }
            } else {
                QuantityStepper(
                    quantity = quantity,
                    onIncrease = onIncrease,
                    onDecrease = onDecrease
                )
            }
        }
    }
}

@Composable
fun QuantityStepper(
    quantity: Int,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(
            onClick = onDecrease,
            modifier = Modifier.size(32.dp)
        ) {
            Icon(Icons.Default.Remove, contentDescription = "Giảm")
        }
        Text(
            "$quantity",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
        IconButton(
            onClick = onIncrease,
            modifier = Modifier.size(32.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Tăng")
        }
    }
}

@Composable
fun CartBar(
    totalItems: Int,
    totalPrice: Int,
    onClick: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.ShoppingCart,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "$totalItems món • ${formatPrice(totalPrice)}",
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Text(
                "Xem giỏ hàng",
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun CartScreen(
    cart: Map<Int, Int>,
    onIncrease: (Int) -> Unit,
    onDecrease: (Int) -> Unit,
    onRemove: (Int) -> Unit,
    onCheckout: () -> Unit
) {
    val cartDrinks = cart.entries.mapNotNull { (id, qty) ->
        sampleDrinks.find { it.id == id }?.let { it to qty }
    }
    val total = cartDrinks.sumOf { (drink, qty) -> drink.price * qty }

    if (cartDrinks.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Giỏ hàng trống 🛒", color = Color.Gray, fontSize = 16.sp)
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(cartDrinks) { (drink, qty) ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(drink.emoji, fontSize = 28.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(drink.name, fontWeight = FontWeight.Medium)
                            Text(
                                formatPrice(drink.price * qty),
                                color = MaterialTheme.colorScheme.primary,
                                fontSize = 14.sp
                            )
                        }
                        QuantityStepper(
                            quantity = qty,
                            onIncrease = { onIncrease(drink.id) },
                            onDecrease = { onDecrease(drink.id) }
                        )
                        IconButton(onClick = { onRemove(drink.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Xóa", tint = Color.Gray)
                        }
                    }
                }
            }
        }

        Surface(shadowElevation = 8.dp, color = MaterialTheme.colorScheme.surface) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Tổng cộng", fontSize = 16.sp)
                    Text(
                        formatPrice(total),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = onCheckout,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text("Đặt hàng", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
