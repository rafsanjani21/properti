package com.example.properti.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.properti.R
import com.example.properti.ui.components.CategoriesRow
import com.example.properti.ui.components.HeaderSection
import com.example.properti.ui.components.PropertyCard
import com.example.properti.ui.components.SearchRow


@Composable
@Preview
fun MainScreen() {
    val items = remember { sampleProperties() }
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .background(color = colorResource(id = R.color.lightGrey)),
        contentPadding = PaddingValues(bottom = 100.dp)
    ) {
        item { HeaderSection() }
        item { Spacer(Modifier.height(0.dp)) }
        item { SearchRow() }
        item { Spacer(Modifier.height(16.dp)) }
        item { CategoriesRow() }
        item { Spacer(Modifier.height(16.dp)) }
        items(items){property-> PropertyCard(property) }
        item { Spacer(Modifier.height(16.dp)) }
    }
}