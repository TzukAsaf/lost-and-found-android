package com.tzukasaf.lostfound.list

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.tzukasaf.lostfound.R
import com.tzukasaf.lostfound.model.Item
import com.tzukasaf.lostfound.ui.components.IdTag
import com.tzukasaf.lostfound.ui.preview.SampleItems
import com.tzukasaf.lostfound.ui.preview.ThemePreviews
import com.tzukasaf.lostfound.ui.theme.LostFoundTheme
import com.tzukasaf.lostfound.ui.theme.spacing

/** One item in the list. The row opens the item; the checkbox only changes whether it was returned. */
@Composable
fun ItemRow(item: Item, onClick: () -> Unit, onReturnedClick: () -> Unit, modifier: Modifier = Modifier) {
    val spacing = MaterialTheme.spacing
    // An item that was returned steps back, so the ones still waiting stand out.
    val colors = MaterialTheme.colorScheme
    val titleColor by animateColorAsState(if (item.returned) colors.onSurfaceVariant else colors.onSurface)
    val pictureAlpha by animateFloatAsState(if (item.returned) 0.5f else 1f)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(start = spacing.l, end = spacing.s, top = spacing.m, bottom = spacing.m),
        horizontalArrangement = Arrangement.spacedBy(spacing.l),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painterResource(R.drawable.item_picture),
            contentDescription = null, // the same picture for every item says nothing about this one
            modifier = Modifier.size(64.dp).clip(MaterialTheme.shapes.medium).alpha(pictureAlpha),
        )
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(spacing.s)) {
            Text(
                item.title,
                // An English title in Hebrew runs left to right, or its "..." covers the wrong end of the line.
                color = titleColor,
                style = MaterialTheme.typography.titleMedium.copy(textDirection = TextDirection.Content),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            IdTag(item.id, maxLines = 1)
        }
        ReturnedCheckbox(item, onReturnedClick)
    }
}

/** The checkbox and its label are one touch target. A screen reader hears the item's title with it. */
@Composable
private fun ReturnedCheckbox(item: Item, onClick: () -> Unit) {
    val description = stringResource(R.string.list_returned_description, item.title)
    Column(
        modifier = Modifier
            .clip(MaterialTheme.shapes.medium)
            .toggleable(value = item.returned, role = Role.Checkbox, onValueChange = { onClick() })
            .semantics { contentDescription = description }
            .padding(MaterialTheme.spacing.s),
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.xs),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Checkbox(checked = item.returned, onCheckedChange = null) // the column handles the tap
        Text(
            stringResource(R.string.returned),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.clearAndSetSemantics {}, // the description already says it
        )
    }
}

@ThemePreviews
@Composable
private fun ItemRowPreview() {
    LostFoundTheme { Surface { ItemRow(SampleItems.longest, onClick = {}, onReturnedClick = {}) } }
}
