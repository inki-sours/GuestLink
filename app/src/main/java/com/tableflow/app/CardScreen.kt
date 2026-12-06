package com.tableflow.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

const val color = 0xFFD9D3C9


@Composable
fun CardScreen(
cardManager: CardManager
) {
    Column  (
    modifier = Modifier
        .fillMaxSize()
        .padding(horizontal = 20.dp)

) {


        Column (
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp, bottom = 18.dp)
        ) {
            Text(
                text = "Корзина", fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Cтолик 12", color = Color(0xFF827E77),
                fontSize = 12.sp
            )


        }


        val cardItems = cardManager.cardItems
        if (cardItems.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Вы еще ничего не выбрали")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()

            ) {
                items(cardItems, key = { it.dish.id }) { item ->
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically)
                    {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFFD9D3C9))
                        )


                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = item.dish.name)

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = { cardManager.removeDish(item.dish) }
                                ) {
                                    Text(text = "−")
                                }

                                Text(text = "${item.quantity}")

                                IconButton(
                                    onClick = { cardManager.addDish(item.dish) }
                                ) {
                                    Text(text = "+")
                                }
                            }
                        }

                        }

                    }
                }

            }
        }
    }
