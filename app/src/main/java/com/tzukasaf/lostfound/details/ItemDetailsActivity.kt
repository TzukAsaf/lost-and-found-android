package com.tzukasaf.lostfound.details

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.Lifecycle
import com.tzukasaf.lostfound.form.EditItemActivity
import com.tzukasaf.lostfound.model.EXTRA_ITEM_ID
import com.tzukasaf.lostfound.model.ItemModel
import com.tzukasaf.lostfound.ui.theme.LostFoundTheme

/** Shows the item whose id came in the Intent. */
class ItemDetailsActivity : ComponentActivity() {
    private var itemId by mutableStateOf("")

    // Editing can change the id, so the edit screen sends back the id to show from now on.
    private val editItem = registerForActivityResult(StartActivityForResult()) { result ->
        result.data?.getStringExtra(EXTRA_ITEM_ID)?.let { newId -> itemId = newId }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        itemId = savedInstanceState?.getString(EXTRA_ITEM_ID) ?: intent.getStringExtra(EXTRA_ITEM_ID).orEmpty()
        enableEdgeToEdge()
        setContent {
            val item = ItemModel.shared.find(itemId)
            LostFoundTheme {
                if (item != null) ItemDetailsScreen(item, onBack = ::finish, onEditClick = ::openEdit)
            }
        }
    }

    /** The item is gone when it was deleted, or when Android killed the app and the list in memory with it. */
    override fun onResume() {
        super.onResume()
        if (ItemModel.shared.find(itemId) == null) finish()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(EXTRA_ITEM_ID, itemId)
    }

    private fun openEdit() {
        if (!lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) return // a second tap: Edit is already opening
        editItem.launch(Intent(this, EditItemActivity::class.java).putExtra(EXTRA_ITEM_ID, itemId))
    }
}
