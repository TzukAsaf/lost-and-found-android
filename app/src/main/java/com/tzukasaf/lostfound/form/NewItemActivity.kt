package com.tzukasaf.lostfound.form

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.res.stringResource
import com.tzukasaf.lostfound.R
import com.tzukasaf.lostfound.model.Item
import com.tzukasaf.lostfound.model.ItemModel
import com.tzukasaf.lostfound.ui.theme.LostFoundTheme

/** An empty form that adds an item to the list. */
class NewItemActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LostFoundTheme {
                ItemFormScreen(
                    title = stringResource(R.string.new_title),
                    saveLabel = stringResource(R.string.new_save),
                    original = null,
                    items = ItemModel.shared.items,
                    onBack = ::finish,
                    onSave = ::save,
                )
            }
        }
    }

    private fun save(item: Item) {
        if (isFinishing) return // a second tap on Save
        ItemModel.shared.add(item)
        finish()
    }
}
