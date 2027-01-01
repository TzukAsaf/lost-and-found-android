package com.tzukasaf.lostfound.details

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import com.tzukasaf.lostfound.R
import com.tzukasaf.lostfound.model.Item
import com.tzukasaf.lostfound.ui.components.BackTopBar
import com.tzukasaf.lostfound.ui.components.SwingingIdTag
import com.tzukasaf.lostfound.ui.preview.SampleItems
import com.tzukasaf.lostfound.ui.preview.ThemePreviews
import com.tzukasaf.lostfound.ui.theme.ContentMaxWidth
import com.tzukasaf.lostfound.ui.theme.LostFoundTheme
import com.tzukasaf.lostfound.ui.theme.spacing

@Composable
fun ItemDetailsScreen(item: Item, onBack: () -> Unit, onEditClick: () -> Unit) {
    val spacing = MaterialTheme.spacing
    Scaffold(topBar = { BackTopBar(stringResource(R.string.details_title), onBack) }) { innerPadding ->
        Box(Modifier.padding(innerPadding).fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            Column(
                modifier = Modifier
                    .widthIn(max = ContentMaxWidth)
                    .verticalScroll(rememberScrollState())
                    .padding(spacing.l),
                verticalArrangement = Arrangement.spacedBy(spacing.xl),
            ) {
                Image(
                    painterResource(R.drawable.item_picture),
                    contentDescription = null, // the same picture for every item says nothing about this one
                    modifier = Modifier.size(160.dp).clip(MaterialTheme.shapes.large),
                )
                Column(verticalArrangement = Arrangement.spacedBy(spacing.m)) {
                    Text(item.title, style = MaterialTheme.typography.headlineMedium)
                    SwingingIdTag(item.id)
                }
                ItemFields(item)
                Button(onClick = onEditClick, modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)) {
                    Text(stringResource(R.string.details_edit))
                }
            }
        }
    }
}

/** Everything there is to know about the item, as one group. */
@Composable
private fun ItemFields(item: Item) {
    Surface(color = MaterialTheme.colorScheme.surfaceContainer, shape = MaterialTheme.shapes.large) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(MaterialTheme.spacing.l),
            verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.l),
        ) {
            Field(R.string.field_location, item.location)
            Field(R.string.field_phone, item.phone, TextDirection.Ltr) // a phone number is never mirrored
            Text(
                stringResource(if (item.returned) R.string.returned else R.string.details_waiting),
                style = MaterialTheme.typography.titleMedium,
            )
        }
    }
}

@Composable
private fun Field(label: Int, value: String, direction: TextDirection = TextDirection.Unspecified) {
    Column {
        Text(
            stringResource(label),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(value, style = MaterialTheme.typography.bodyLarge.copy(textDirection = direction))
    }
}

@ThemePreviews
@Composable
private fun ItemDetailsPreview() {
    LostFoundTheme { ItemDetailsScreen(SampleItems.longest, onBack = {}, onEditClick = {}) }
}
