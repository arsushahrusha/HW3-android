package com.example.pictureapi.ui.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.migration.Migration
import androidx.room.util.copy
import com.example.pictureapi.ui.screens.ProductDetailActivity
import com.example.pictureapi.R
import com.example.pictureapi.ui.screens.HomeScreen
import com.example.pictureapi.ui.screens.PhotoViewModel
import com.example.pictureapi.ui.screens.stringPadding
import com.example.pictureapi.ui.theme.PictureApiTheme
import com.example.pictureapi.ui.unit.Dimens

@Composable
fun Screen(retryAction: () -> Unit, modifier: Modifier = Modifier) {
    val products = listOf(
        Product(
            price = stringResource(R.string.product_1_price),
            rating = stringResource(R.string.product_1_rating),
            title = stringResource(R.string.product_1_name),
            reviews = stringResource(R.string.product_1_reviews)
        ),
        Product(
            price = stringResource(R.string.product_2_price),
            rating = stringResource(R.string.product_2_rating),
            title = stringResource(R.string.product_2_name),
            reviews = stringResource(R.string.product_2_reviews)
        ),
        Product(
            price = stringResource(R.string.product_3_price),
            rating = stringResource(R.string.product_3_rating),
            title = stringResource(R.string.product_3_name),
            reviews = stringResource(R.string.product_3_reviews)
        ),
        Product(
            price = stringResource(R.string.product_4_price),
            rating = stringResource(R.string.product_4_rating),
            title = stringResource(R.string.product_4_name),
            reviews = stringResource(R.string.product_4_reviews)
        ),
        Product(
            price = stringResource(R.string.product_5_price),
            rating = stringResource(R.string.product_5_rating),
            title = stringResource(R.string.product_5_name),
            reviews = stringResource(R.string.product_5_reviews)
        ),
        Product(
            price = stringResource(R.string.product_6_price),
            rating = stringResource(R.string.product_6_rating),
            title = stringResource(R.string.product_6_name),
            reviews = stringResource(R.string.product_6_reviews)
        )
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = Dimens.spacingVerticalLarge),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.app_name),
                    modifier = Modifier.padding(top = Dimens.spacingTopLarge),
                    fontSize = Dimens.textSizeExtraLarge.value.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.black)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.address),
                        fontSize = Dimens.textSizeSmall.value.sp,
                        color = colorResource(R.color.gray)
                    )

                    Text(
                        text = stringResource(R.string.address_chevron),
                        fontSize = Dimens.textSizeMediumLarge.value.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(R.color.gray)
                    )
                }
            }
        }

        item {
            SearchBar()
        }

        item {
            ConstructorButton { }
        }

        item {
            CatalogButton()
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.popular),
                    modifier = Modifier.padding(top = Dimens.spacingLarge),
                    fontSize = Dimens.textSizeMedium.value.sp,
                    fontWeight = FontWeight.Normal,
                    color = colorResource(R.color.black)
                )
            }
        }
        item {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(Dimens.productGridHeight),
                contentPadding = PaddingValues(
                    start = Dimens.spacingMedium,
                    end = Dimens.spacingMedium,
                    top = Dimens.spacingLarge,
                    bottom = Dimens.spacingSmall
                ),
                horizontalArrangement = Arrangement.spacedBy(Dimens.spacingBetweenRows),
                verticalArrangement = Arrangement.spacedBy(Dimens.spacingBetweenItems)
            ) {
                items(products) { product ->
                    ProductCard(product)
                }
            }
        }
    }
}

@Composable
fun SearchBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.spacingMedium)
            .height(Dimens.searchBarHeight)
            .border(
                width = Dimens.borderWidthThin,
                color = colorResource(R.color.gray),
                shape = RoundedCornerShape(Dimens.cornerRadiusExtraLarge)
            )
            .background(colorResource(R.color.white), RoundedCornerShape(Dimens.cornerRadiusMedium)),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = Dimens.spacingMedium),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.zoom),
                contentDescription = stringResource(R.string.search_hint),
                modifier = Modifier.size(Dimens.iconSizeLarge)
            )

            Text(
                text = stringResource(R.string.search_hint),
                fontSize = Dimens.textSizeNormal.value.sp,
                color = colorResource(R.color.gray),
                modifier = Modifier
                    .weight(1f)
                    .padding(start = Dimens.spacingMedium)
            )

            Image(
                painter = painterResource(R.drawable.filter),
                contentDescription = stringResource(R.string.search_hint),
                modifier = Modifier.size(Dimens.iconSizeSmall)
            )
        }
    }
}

@Composable
fun ProductGrid(products: List<Product>) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = Dimens.spacingMedium,
            end = Dimens.spacingMedium,
            top = Dimens.spacingLarge,
            bottom = Dimens.spacingSmall
        ),
        horizontalArrangement = Arrangement.spacedBy(Dimens.spacingBetweenRows),
        verticalArrangement = Arrangement.spacedBy(Dimens.spacingBetweenItems)
    ) {
        items(products) { product ->
            ProductCard(product)
        }
    }
}

@Composable
fun ProductCard(product: Product) {
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = Dimens.borderWidthThin,
                color = colorResource(R.color.gray),
                shape = RoundedCornerShape(Dimens.cornerRadiusExtraLarge)
            )
            .clickable {
                val intent = ProductDetailActivity.createIntent(
                    context = context,
                    name = product.title,
                    price = product.price
                )
                context.startActivity(intent)
            },
        shape = RoundedCornerShape(Dimens.cornerRadiusExtraLarge),
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(Dimens.productImageHeight)
                    .clip(RoundedCornerShape(
                        topStart = Dimens.cornerRadiusMedium,
                        topEnd = Dimens.cornerRadiusMedium
                    ))
            ) {
                Image(
                    painter = painterResource(R.drawable.bouquet),
                    contentDescription = stringResource(R.string.bouquet_description),
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(Dimens.productCardContentHeight)
                    .background(color = colorResource(R.color.white))
                    .padding(
                        top = Dimens.spacingSmall,
                        start = Dimens.spacingBetweenRows,
                        end = Dimens.spacingBetweenRows,
                        bottom = Dimens.spacingSmall
                    )
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = product.price,
                        fontSize = Dimens.textSizeLarge.value.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(R.color.black)
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(R.drawable.star),
                            contentDescription = stringResource(R.string.search_hint),
                            modifier = Modifier.size(Dimens.iconSizeMedium)
                        )
                        Spacer(modifier = Modifier.width(Dimens.spacingSmall))
                        Text(
                            text = product.rating,
                            fontSize = Dimens.textSizeSmall.value.sp,
                            fontWeight = FontWeight.Medium,
                            color = colorResource(R.color.gray)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(Dimens.spacingSmall / 4))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = product.title,
                        fontSize = Dimens.textSizeSmall.value.sp,
                        fontWeight = FontWeight.Medium,
                        color = colorResource(R.color.gray),
                        modifier = Modifier.weight(1f)
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(R.drawable.star),
                            contentDescription = stringResource(R.string.search_hint),
                            modifier = Modifier.size(Dimens.iconSizeSmall)
                        )
                        Spacer(modifier = Modifier.width(Dimens.spacingSmall))
                        Text(
                            text = product.reviews,
                            fontWeight = FontWeight.Medium,
                            fontSize = Dimens.textSizeSmall.value.sp,
                            color = colorResource(R.color.gray)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CatalogButton() {
    Column(
        verticalArrangement = Arrangement.spacedBy(Dimens.spacingBetweenRows)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(Dimens.spacingBetweenRows),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = Dimens.spacingMedium)
            ) {
                CatalogButtonItem(stringResource(R.string.mono_bouquets), { })
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = Dimens.spacingMedium)
            ) {
                CatalogButtonItem(stringResource(R.string.author_bouquets), { })
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(Dimens.spacingBetweenRows),
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = Dimens.spacingMedium)
            ) {
                CatalogButtonItem(stringResource(R.string.flowers_in_box), { })
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = Dimens.spacingMedium)
            ) {
                CatalogButtonItem(stringResource(R.string.flowers_by_piece), { })
            }
        }
    }
}

@Composable
fun ConstructorButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = Dimens.spacingMedium,
                end = Dimens.spacingMedium,
                top = Dimens.spacingLarge,
                bottom = Dimens.spacingLarge
            )
            .height(Dimens.constructorButtonHeight),
        shape = RoundedCornerShape(Dimens.cornerRadiusLarge),
        contentPadding = PaddingValues(),
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterStart
        ) {
            Image(
                painter = painterResource(R.drawable.button_bg),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colorResource(R.color.white).copy(alpha = 0.25f))
            )
            Text(
                text = stringResource(R.string.build_your_bouquet),
                modifier = Modifier.padding(start = Dimens.spacingMedium),
                color = colorResource(R.color.white),
                fontSize = Dimens.buttonTextSizeLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun CatalogButtonItem(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(Dimens.catalogButtonHeight),
        shape = RoundedCornerShape(Dimens.cornerRadiusLarge),
        contentPadding = PaddingValues(),
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colorResource(R.color.main_pink)),
            )
            Text(
                text = text,
                textAlign = TextAlign.Justify,
                color = colorResource(R.color.white),
                fontSize = Dimens.buttonTextSizeMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

data class Product(
    val price: String,
    val rating: String,
    val title: String,
    val reviews: String
)

@Preview (
    showBackground = true,
    showSystemUi = true
)
@Composable
private fun PreviewScreen() {
    Screen(
        retryAction = { },
    )
}