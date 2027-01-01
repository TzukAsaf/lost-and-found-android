package com.tzukasaf.lostfound.form

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.res.stringResource
import com.tzukasaf.lostfound.R
import com.tzukasaf.lostfound.model.EXTRA_ITEM_ID
import com.tzukasaf.lostfound.model.Item
import com.tzukasaf.lostfound.model.ItemModel
import com.tzukasaf.lostfound.ui.theme.LostFoundTheme

/** A form that changes or deletes the item whose id came in the Intent. */
class EditItemActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val item = ItemModel.shared.find(intent.getStringExtra(EXTRA_ITEM_ID).orEmpty())
        if (item == null) { // Android killed the app in the background, and the list in memory with it
            finish()
            return
        }
        enableEdgeToEdge()
        setContent {
            LostFoundTheme {
                ItemFormScreen(
                    title = stringResource(R.string.edit_title),
                    saveLabel = stringResource(R.string.edit_save),
                    original = item,
                    items = ItemModel.shared.items,
                    onBack = ::finish,
                    onSave = { changed -> save(item.id, changed) },
                    onDelete = { delete(item.id) },
                )
            }
        }
    }

    private fun save(oldId: String, changed: Item) {
        if (isFinishing) return // a second tap on Save
        ItemModel.shared.update(oldId, changed)
        setResult(RESULT_OK, Intent().putExtra(EXTRA_ITEM_ID, changed.id))
        finish()
    }

    private fun delete(id: String) {
        ItemModel.shared.delete(id)
        finish()
    }
}
