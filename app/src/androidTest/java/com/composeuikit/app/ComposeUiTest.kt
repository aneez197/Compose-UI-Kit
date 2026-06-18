package com.composeuikit.app

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.composeuikit.coreui.theme.AppTheme
import com.composeuikit.feature.components.ComponentsShowcaseScreen
import org.junit.Rule
import org.junit.Test

/**
 * Example Compose UI test demonstrating the testing setup.
 */
class ComposeUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun componentsShowcase_displaysTitle() {
        composeTestRule.setContent {
            AppTheme(dynamicColor = false) {
                ComponentsShowcaseScreen()
            }
        }
        composeTestRule.onNodeWithText("Component Library").assertIsDisplayed()
    }
}
