package com.tzukasaf.lostfound.list

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tzukasaf.lostfound.details.ItemDetailsActivity
import com.tzukasaf.lostfound.form.NewItemActivity
import com.tzukasaf.lostfound.model.EXTRA_ITEM_ID
import com.tzukasaf.lostfound.model.ItemModel
import com.tzukasaf.lostfound.ui.theme.LostFoundTheme

/** The first screen: every reported item. */
class ItemListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LostFoundTheme {
                ItemListScreen(
                    items = ItemModel.shared.items,
                    onItemClick = ::openDetails,
                    onReturnedClick = ItemModel.shared::toggleReturned,
                    onReportClick = { startActivity(Intent(this, NewItemActivity::class.java)) },
                )
            }
        }
    }

    private fun openDetails(id: String) {
        startActivity(Intent(this, ItemDetailsActivity::class.java).putExtra(EXTRA_ITEM_ID, id))
    }
}
