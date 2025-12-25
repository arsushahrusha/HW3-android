package com.example.pictureapi.ui.screens

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.pictureapi.ui.theme.PictureApiTheme

class ProductDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val productName = intent.getStringExtra(PRODUCT_NAME) ?: "Букет"
        val productPrice = intent.getStringExtra(PRODUCT_PRICE) ?: "0₽"

        setContent {
            PictureApiTheme {
                Surface(
                    modifier = Modifier.Companion.fillMaxSize()
                ) {
                    ProductDetailScreen(
                        productName = productName,
                        productPrice = productPrice
                    )
                }
            }
        }
    }

    companion object {
        const val PRODUCT_NAME = "product_name"
        const val PRODUCT_PRICE = "product_price"

        fun createIntent(
            context: Context,
            name: String,
            price: String
        ): Intent {
            return Intent(context, ProductDetailActivity::class.java).apply {
                putExtra(PRODUCT_NAME, name)
                putExtra(PRODUCT_PRICE, price)
            }
        }
    }
}