package com.tzukasaf.lostfound.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.tzukasaf.lostfound.ui.preview.ThemePreviews
import com.tzukasaf.lostfound.ui.theme.LostFoundTheme
import com.tzukasaf.lostfound.ui.theme.TagShape
import com.tzukasaf.lostfound.ui.theme.spacing

/** An item's id, drawn as the paper tag a lost property desk ties to it. */
@Composable
fun IdTag(id: String, modifier: Modifier = Modifier, maxLines: Int = Int.MAX_VALUE) {
    val colors = MaterialTheme.colorScheme
    val spacing = MaterialTheme.spacing
    Surface(
        modifier = modifier,
        color = colors.tertiaryContainer,
        contentColor = colors.onTertiaryContainer,
        shape = TagShape,
    ) {
        Row(
            modifier = Modifier.padding(start = spacing.s, end = spacing.m, top = spacing.xs, bottom = spacing.xs),
            horizontalArrangement = Arrangement.spacedBy(spacing.s),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(Modifier.size(6.dp).background(colors.surface, CircleShape))
            Text(id, style = MaterialTheme.typography.labelLarge, maxLines = maxLines, overflow = TextOverflow.Ellipsis)
        }
    }
}

@ThemePreviews
@Composable
private fun IdTagPreview() {
    LostFoundTheme { Surface { IdTag("A-12", Modifier.padding(MaterialTheme.spacing.l)) } }
}
