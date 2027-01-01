package com.tzukasaf.lostfound.ui.preview

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview

/** The configurations the screen is checked in (CLAUDE.md, Design rules). */
@Preview(name = "Light")
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL)
@Preview(name = "Hebrew", locale = "iw")
@Preview(name = "Font 200%", fontScale = 2f)
@Preview(name = "Small phone", widthDp = 320)
@Preview(name = "Tablet", device = "spec:width=1280dp,height=800dp,dpi=240")
annotation class ThemePreviews
