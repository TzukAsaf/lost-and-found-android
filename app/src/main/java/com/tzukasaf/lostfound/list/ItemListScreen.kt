package com.tzukasaf.lostfound.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FabPosition
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.tzukasaf.lostfound.R
import com.tzukasaf.lostfound.model.Item
import com.tzukasaf.lostfound.ui.preview.SampleItems
import com.tzukasaf.lostfound.ui.preview.ThemePreviews
import com.tzukasaf.lostfound.ui.theme.ContentMaxWidth
import com.tzukasaf.lostfound.ui.theme.LostFoundTheme
import com.tzukasaf.lostfound.ui.theme.spacing

/** The height of the Report button with its margins, so the content can scroll out from under it. */
private val SpaceUnderButton = 96.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemListScreen(
    items: List<Item>,
    onItemClick: (String) -> Unit,
    onReturnedClick: (String) -> Unit,
    onReportClick: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.app_name)) },
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onReportClick,
                // Screen readers skip the text of this button and read the icon, so the icon carries the name.
                icon = { Icon(painterResource(R.drawable.ic_add), stringResource(R.string.list_report)) },
                text = { Text(stringResource(R.string.list_report)) },
                containerColor = MaterialTheme.colorScheme.primary,
            )
        },
        floatingActionButtonPosition = FabPosition.Center,
    ) { innerPadding ->
        Box(Modifier.padding(innerPadding).fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            if (items.isEmpty()) {
                EmptyList(Modifier.align(Alignment.Center))
            } else {
                ItemList(items, onItemClick, onReturnedClick)
            }
        }
    }
}

@Composable
private fun ItemList(items: List<Item>, onItemClick: (String) -> Unit, onReturnedClick: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier.widthIn(max = ContentMaxWidth).fillMaxSize(),
        contentPadding = PaddingValues(bottom = SpaceUnderButton),
    ) {
        items(items, key = { it.id }) { item ->
            ItemRow(item, onClick = { onItemClick(item.id) }, onReturnedClick = { onReturnedClick(item.id) })
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        }
    }
}

@Composable
private fun EmptyList(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .widthIn(max = ContentMaxWidth)
            .verticalScroll(rememberScrollState())
            .padding(MaterialTheme.spacing.xxl)
            .padding(bottom = SpaceUnderButton),
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.s),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            stringResource(R.string.list_empty_title),
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center,
        )
        Text(
            stringResource(R.string.list_empty_text),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@ThemePreviews
@Composable
private fun ItemListPreview() {
    LostFoundTheme { ItemListScreen(SampleItems.all, {}, {}, {}) }
}

@ThemePreviews
@Composable
private fun EmptyListPreview() {
    LostFoundTheme { ItemListScreen(emptyList(), {}, {}, {}) }
}
