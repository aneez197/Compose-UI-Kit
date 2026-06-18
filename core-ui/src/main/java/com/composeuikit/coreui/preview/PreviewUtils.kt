package com.composeuikit.coreui.preview

import android.content.res.Configuration
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import com.composeuikit.coreui.theme.AppDimens
import com.composeuikit.coreui.theme.AppTheme

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(name = "Phone", device = Devices.PIXEL_7, showBackground = true)
@Preview(name = "Tablet", device = Devices.PIXEL_TABLET, showBackground = true)
annotation class AppPreview

/**
 * Wraps composable previews with AppTheme and standard padding.
 */
@Composable
fun PreviewContainer(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    AppTheme(darkTheme = darkTheme, dynamicColor = false) {
        Surface {
            content()
        }
    }
}

@Composable
fun PreviewScreen(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    AppTheme(darkTheme = darkTheme, dynamicColor = false) {
        Surface(
            modifier = Modifier.padding(AppDimens.screenPaddingHorizontal),
        ) {
            content()
        }
    }
}
