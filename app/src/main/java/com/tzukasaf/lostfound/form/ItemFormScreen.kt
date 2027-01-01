package com.tzukasaf.lostfound.form

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import com.tzukasaf.lostfound.R
import com.tzukasaf.lostfound.model.FieldError
import com.tzukasaf.lostfound.model.Item
import com.tzukasaf.lostfound.model.idError
import com.tzukasaf.lostfound.model.textError
import com.tzukasaf.lostfound.ui.components.BackTopBar
import com.tzukasaf.lostfound.ui.preview.SampleItems
import com.tzukasaf.lostfound.ui.preview.ThemePreviews
import com.tzukasaf.lostfound.ui.theme.ContentMaxWidth
import com.tzukasaf.lostfound.ui.theme.LostFoundTheme
import com.tzukasaf.lostfound.ui.theme.spacing

/**
 * The form of the New and Edit screens. It owns what the user typed until Save.
 * [original] is the item being edited, or null for a new one. Without [onDelete] there is no delete button.
 */
@Composable
fun ItemFormScreen(
    title: String,
    saveLabel: String,
    original: Item?,
    items: List<Item>,
    onBack: () -> Unit,
    onSave: (Item) -> Unit,
    onDelete: (() -> Unit)? = null,
) {
    var itemTitle by rememberSaveable { mutableStateOf(original?.title.orEmpty()) }
    var id by rememberSaveable { mutableStateOf(original?.id.orEmpty()) }
    var phone by rememberSaveable { mutableStateOf(original?.phone.orEmpty()) }
    var location by rememberSaveable { mutableStateOf(original?.location.orEmpty()) }
    var returned by rememberSaveable { mutableStateOf(original?.returned ?: false) }
    var showErrors by rememberSaveable { mutableStateOf(false) } // errors wait for the first tap on Save

    val titleError = textError(itemTitle)
    val idError = idError(id, original?.id, items)
    val phoneError = textError(phone)
    val locationError = textError(location)
    val valid = listOf(titleError, idError, phoneError, locationError).all { it == null }

    Scaffold(topBar = { BackTopBar(title, onBack) }) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding) // or the keyboard padding counts the navigation bar twice
                .imePadding()
                .fillMaxSize(),
            contentAlignment = Alignment.TopCenter,
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = ContentMaxWidth)
                    .verticalScroll(rememberScrollState())
                    .padding(MaterialTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.m),
            ) {
                FormField(R.string.field_title, itemTitle, { itemTitle = it }, titleError.takeIf { showErrors })
                FormField(R.string.field_id, id, { id = it }, idError.takeIf { showErrors })
                FormField(R.string.field_location, location, { location = it }, locationError.takeIf { showErrors })
                FormField(
                    R.string.field_phone, phone, { phone = it }, phoneError.takeIf { showErrors },
                    KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Done),
                    TextDirection.Ltr, // a phone number is never mirrored
                )
                if (original != null) ReturnedField(returned, onChange = { returned = it })
                if (showErrors && !valid) FormError()
                Button(
                    onClick = {
                        showErrors = !valid
                        if (valid) onSave(Item(id.trim(), itemTitle.trim(), phone.trim(), location.trim(), returned))
                    },
                    modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
                ) { Text(saveLabel) }
                if (onDelete != null) DeleteButton(original?.title.orEmpty(), onDelete)
            }
        }
    }
}

@Composable
private fun FormField(
    label: Int,
    value: String,
    onValueChange: (String) -> Unit,
    error: FieldError?,
    keyboard: KeyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
    direction: TextDirection = TextDirection.Unspecified,
) {
    val message = when (error) {
        FieldError.Empty -> stringResource(R.string.error_empty)
        FieldError.IdTaken -> stringResource(R.string.error_id_taken)
        null -> null
    }
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(stringResource(label)) },
        isError = message != null,
        supportingText = message?.let { { Text(it) } },
        keyboardOptions = keyboard,
        textStyle = MaterialTheme.typography.bodyLarge.copy(textDirection = direction),
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
    )
}

/** Next to Save, because the field with the error can be scrolled off the screen. Screen readers announce it. */
@Composable
private fun FormError() {
    Text(
        stringResource(R.string.form_error),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.error,
        modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
    )
}

/** The whole row is one touch target, so the label can be tapped too. */
@Composable
private fun ReturnedField(returned: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .toggleable(value = returned, role = Role.Checkbox, onValueChange = onChange)
            .padding(vertical = MaterialTheme.spacing.m),
        horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.m),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Checkbox(checked = returned, onCheckedChange = null) // the row handles the tap
        Text(stringResource(R.string.returned), style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun DeleteButton(title: String, onDelete: () -> Unit) {
    var asking by rememberSaveable { mutableStateOf(false) }
    val red = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
    TextButton(onClick = { asking = true }, colors = red, modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(R.string.edit_delete))
    }
    if (asking) {
        AlertDialog(
            onDismissRequest = { asking = false },
            title = { Text(stringResource(R.string.delete_question)) },
            text = { Text(stringResource(R.string.delete_text, title)) },
            confirmButton = {
                TextButton(onClick = onDelete, colors = red) { Text(stringResource(R.string.delete_confirm)) }
            },
            dismissButton = {
                TextButton(onClick = { asking = false }) { Text(stringResource(R.string.delete_cancel)) }
            },
        )
    }
}

@ThemePreviews
@Composable
private fun NewItemPreview() {
    LostFoundTheme {
        ItemFormScreen(
            title = stringResource(R.string.new_title),
            saveLabel = stringResource(R.string.new_save),
            original = null,
            items = SampleItems.all,
            onBack = {},
            onSave = {},
        )
    }
}

@ThemePreviews
@Composable
private fun EditItemPreview() {
    LostFoundTheme {
        ItemFormScreen(
            title = stringResource(R.string.edit_title),
            saveLabel = stringResource(R.string.edit_save),
            original = SampleItems.longest,
            items = SampleItems.all,
            onBack = {},
            onSave = {},
            onDelete = {},
        )
    }
}
