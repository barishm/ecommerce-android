package com.example.e_commerce_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import com.example.e_commerce_app.ui.theme.EcommerceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EcommerceTheme {
                EcommerceApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun EcommerceApp() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.PRODUCTS) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            it.icon,
                            contentDescription = it.label
                        )
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
        ) {
            when (currentDestination) {
                AppDestinations.PRODUCTS -> {
                    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                        ScreenTitle()
                        ProductCardList()
                    }
                }
                AppDestinations.COMPARE -> {
                    Text("Compare your items here", modifier = Modifier.padding(16.dp))
                }
                AppDestinations.PROFILE -> {
                    MessageCard(Message("User", "Welcome to your profile"))
                }
            }
        }
    }
}

@Composable
fun ScreenTitle() {
    Text(
        text = "Our Products",
        style = MaterialTheme.typography.displaySmall,
        modifier = Modifier.padding(16.dp)
    )
}

@Composable
fun ProductCardList() {
    Column(modifier = Modifier.padding(horizontal = 8.dp)) {
        // First Row
        Row(modifier = Modifier.fillMaxWidth()) {
            ProductCard(
                productName = "Keyboard",
                price = "$100",
                modifier = Modifier.weight(1f)
            )
            ProductCard(
                productName = "Mouse",
                price = "$50",
                modifier = Modifier.weight(1f)
            )
        }

        // Second Row
        Row(modifier = Modifier.fillMaxWidth()) {
            ProductCard(
                productName = "Monitor",
                price = "$450",
                modifier = Modifier.weight(1f)
            )
            ProductCard(
                productName = "Headphones",
                price = "$200",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun ProductCard(productName: String, price: String, modifier: Modifier = Modifier) {
    Card(
        // Use the passed modifier here
        modifier = modifier.padding(8.dp),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp), // Reduced height to fit better in a grid
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = MaterialTheme.shapes.small
            ) { }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = productName,
                style = MaterialTheme.typography.titleMedium, // Smaller font for grid
                maxLines = 1,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = price,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: ImageVector,
) {
    PRODUCTS("Products", Icons.Default.Home),
    COMPARE("Compare", Icons.Default.Favorite),
    PROFILE("Profile", Icons.Default.AccountBox),
}


@Composable
fun MessageCard(msg: Message) {
    // Add padding around our message
    Row(modifier = Modifier.padding(all = 8.dp)) {
        Image(
            painter = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = "Contact profile picture",
            modifier = Modifier
                // Set image size to 40 dp
                .size(40.dp)
                // Clip image to be shaped as a circle
                .clip(CircleShape)
                .border(1.5.dp, MaterialTheme.colorScheme.secondary)
        )

        // Add a horizontal space between the image and the column
        Spacer(modifier = Modifier.width(8.dp))

        Column {
            Text(text = msg.author,style = MaterialTheme.typography.titleMedium,color = MaterialTheme.colorScheme.secondary)
            // Add a vertical space between the author and message texts
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = msg.body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

class Message {
    val author: String
    val body: String

    constructor(author: String, body: String) {
        this.author = author
        this.body = body
    }
}
