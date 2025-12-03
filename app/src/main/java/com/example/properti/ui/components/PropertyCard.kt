package com.example.properti.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.properti.R
import com.example.properti.core.model.Property
import com.example.properti.ui.util.getDrawableId

@Composable
fun PropertyCard( item: Property) {
    val white = colorResource(id = R.color.white)
    val black = colorResource(id = R.color.black)
    val grey = colorResource(id = R.color.grey)
    val blue = colorResource(id = R.color.blue)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .height(320.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(white)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(233.dp)
                .padding(12.dp)
                .clip(RoundedCornerShape(30.dp))
        ) {
            Image(
                painter = painterResource(id = getDrawableId(item.pickPath)),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(233.dp),
                contentScale = ContentScale.Crop
            )

            Text(
                text = "$${item.price}",
                color = colorResource(id = R.color.white),
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 16.dp, bottom = 16.dp)
                    .background(
                        color = blue,
                        shape = RoundedCornerShape(50.dp)
                    )
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }

        Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(30.dp))
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = item.title,
                    color = black,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = item.address,
                    color = grey,
                    fontSize = 13.sp,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    MetaChip(R.drawable.bed, "${item.bed} Beds")
                    MetaChip(R.drawable.bath, "${item.bath} Baths")
                    MetaChip(R.drawable.garage, if (item.isGarage) "Car Garage" else "non-Car Garage")
                    MetaChip(R.drawable.size, "${item.bed} m²")

                }
            }
        }
    }


@Preview
@Composable
fun PropertyCardPreview() {
    val property = Property(
        type = "House",
        title = "Modern House",
        address = "123 Main St",
        pickPath = "pic_1",
        price = 1000000,
        bed = 4,
        bath = 2,
        size = 200,
        isGarage = true,
        score = 4.5,
        description = "A modern house with 4 bedrooms and 2 bathrooms."
    )
    PropertyCard(item = property)
}
