package com.example.pictureapi.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pictureapi.R
import com.example.pictureapi.ui.unit.Dimens

@Composable
fun ProductDetailScreen(
    productName: String = stringResource(R.string.default_product_name),
    productPrice: String = stringResource(R.string.default_product_price)
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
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
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens.spacingMedium)
                    .border(
                        width = Dimens.borderWidthThin,
                        color = colorResource(R.color.gray),
                        shape = RoundedCornerShape(Dimens.cornerRadiusMedium)
                    )
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(Dimens.imageHeightLarge)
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
                            .background(Color.White)
                            .padding(Dimens.spacingLarge)
                    ) {
                        Text(
                            text = productName,
                            fontSize = Dimens.textSizeLarge.value.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(R.color.black),
                            modifier = Modifier.padding(bottom = Dimens.spacingLarge)
                        )

                        Text(
                            text = stringResource(R.string.composition_title),
                            fontSize = Dimens.textSizeMedium.value.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(R.color.black),
                            modifier = Modifier.padding(bottom = Dimens.spacingSmall)
                        )
                        Text(
                            text = stringResource(R.string.composition_items),
                            fontSize = Dimens.textSizeNormal.value.sp,
                            color = colorResource(R.color.black),
                            modifier = Modifier.padding(bottom = Dimens.spacingLarge)
                        )

                        Text(
                            text = stringResource(R.string.packaging_title),
                            fontSize = Dimens.textSizeMedium.value.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(R.color.black),
                            modifier = Modifier.padding(bottom = Dimens.spacingSmall)
                        )
                        Text(
                            text = stringResource(R.string.packaging_value),
                            fontSize = Dimens.textSizeNormal.value.sp,
                            color = colorResource(R.color.black),
                            modifier = Modifier.padding(bottom = Dimens.spacingLarge)
                        )

                        Text(
                            text = stringResource(R.string.additional_title),
                            fontSize = Dimens.textSizeMedium.value.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(R.color.black),
                            modifier = Modifier.padding(bottom = Dimens.spacingSmall)
                        )
                        Text(
                            text = stringResource(R.string.additional_value),
                            fontSize = Dimens.textSizeNormal.value.sp,
                            color = colorResource(R.color.black),
                            modifier = Modifier.padding(bottom = Dimens.spacingExtraLarge)
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = productPrice,
                                fontSize = Dimens.textSizeExtraLarge.value.sp,
                                fontWeight = FontWeight.Bold,
                                color = colorResource(R.color.black)
                            )

                            Button(
                                onClick = { },
                                modifier = Modifier
                                    .height(Dimens.buttonHeightStandard)
                                    .width(Dimens.buttonWidthWide),
                                shape = RoundedCornerShape(Dimens.cornerRadiusLarge),
                                contentPadding = PaddingValues(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = colorResource(R.color.main_pink)
                                )
                            ) {
                                Text(
                                    text = stringResource(R.string.add_to_cart),
                                    color = Color.White,
                                    fontSize = Dimens.textSizeNormal.value.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview (
    showBackground = true,
    showSystemUi = true
)
@Composable
private fun PreviewScreen() {
    ProductDetailScreen()
}