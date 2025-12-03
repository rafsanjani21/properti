package com.example.properti.ui.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

@Composable
fun getDrawableId(name: String): Int {
    val context = LocalContext.current
    return remember(key1 = name) {
        context.resources.getIdentifier(name, "drawable", context.packageName)
    }
}