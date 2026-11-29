package com.bistrio.ds.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import com.bistrio.ds.theme.BistrioTheme

@Composable
fun LoadingView(modifier: Modifier = Modifier, message: String? = null) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(BistrioTheme.spacing.extraLarge)
            .semantics { liveRegion = LiveRegionMode.Polite },
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        if (message != null) {
            Spacer(Modifier.height(BistrioTheme.spacing.large))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun EmptyView(
    title: String,
    modifier: Modifier = Modifier,
    message: String? = null,
    actionText: String? = null,
    onAction: (() -> Unit)? = null
) {
    StateLayout(title, message, modifier, LiveRegionMode.Polite, actionText, onAction)
}

@Composable
fun ErrorView(
    title: String,
    message: String,
    retryText: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    StateLayout(title, message, modifier, LiveRegionMode.Assertive, retryText, onRetry)
}

@Composable
private fun StateLayout(
    title: String,
    message: String?,
    modifier: Modifier,
    liveRegion: LiveRegionMode,
    actionText: String?,
    onAction: (() -> Unit)?
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(BistrioTheme.spacing.extraLarge)
            .semantics { this.liveRegion = liveRegion },
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
        if (message != null) {
            Spacer(Modifier.height(BistrioTheme.spacing.medium))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
        if (actionText != null && onAction != null) {
            Spacer(Modifier.height(BistrioTheme.spacing.large))
            PrimaryButton(text = actionText, onClick = onAction)
        }
    }
}
