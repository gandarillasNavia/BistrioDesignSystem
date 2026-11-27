package com.bistrio.ds.components

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.bistrio.ds.theme.BistrioTheme

@Composable
fun BistrioCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    val elevation = CardDefaults.cardElevation(defaultElevation = BistrioTheme.spacing.small / 2)
    val inner: @Composable ColumnScope.() -> Unit = {
        androidx.compose.foundation.layout.Column(Modifier.padding(BistrioTheme.spacing.large)) { content() }
    }
    if (onClick == null) {
        Card(modifier = modifier, shape = MaterialTheme.shapes.medium, colors = colors, elevation = elevation, content = inner)
    } else {
        Card(onClick = onClick, modifier = modifier, shape = MaterialTheme.shapes.medium, colors = colors, elevation = elevation, content = inner)
    }
}
