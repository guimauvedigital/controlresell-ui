package com.controlresell.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

/** The window size that the theme root gives its content, in the hosts where the library is embedded. */
@OptIn(ExperimentalTestApi::class)
class ThemeRootTest {
    // The test window is 1024 x 768 dp: every size below fits in it.


    @Test
    fun rootThemeMeasuresTheComposeView() = runComposeUiTest {
        var seen: WindowSize? = null
        setContent {
            Box(Modifier.size(900.dp, 700.dp)) {
                ControlResellTheme { seen = ControlResellTheme.windowSize }
            }
        }
        waitForIdle()
        assertEquals(WindowSize(900.dp, 700.dp), seen)
        assertEquals(WindowWidthClass.Expanded, seen?.widthClass)
    }

    @Test
    fun nestedThemeKeepsTheOuterSize() = runComposeUiTest {
        var inner: WindowSize? = null
        setContent {
            Box(Modifier.size(900.dp, 700.dp)) {
                ControlResellTheme {
                    // A theme around one small part of the screen still reports the window, not the part.
                    Box(Modifier.size(300.dp, 500.dp)) {
                        ControlResellTheme(darkTheme = false) { inner = ControlResellTheme.windowSize }
                    }
                }
            }
        }
        waitForIdle()
        assertEquals(WindowSize(900.dp, 700.dp), inner)
    }

    @Test
    fun overrideInsideTheThemeSurvivesANestedTheme() = runComposeUiTest {
        var inner: WindowSize? = null
        setContent {
            Box(Modifier.size(900.dp, 700.dp)) {
                ControlResellTheme {
                    CompositionLocalProvider(LocalWindowSize provides WindowSize(360.dp, 640.dp)) {
                        ControlResellTheme { inner = ControlResellTheme.windowSize }
                    }
                }
            }
        }
        waitForIdle()
        assertEquals(WindowSize(360.dp, 640.dp), inner)
    }

    @Test
    fun verticalScrollingParentGivesNoInfiniteHeight() = runComposeUiTest {
        var seen: WindowSize? = null
        setContent {
            Column(Modifier.size(400.dp, 600.dp).verticalScroll(rememberScrollState())) {
                ControlResellTheme { seen = ControlResellTheme.windowSize }
            }
        }
        waitForIdle()
        val size = checkNotNull(seen)
        assertEquals(400.dp, size.width)
        // The height is unbounded there: the value from outside the theme is kept (none here).
        assertEquals(0.dp, size.height)
        assertNotEquals(WindowHeightClass.Expanded, size.heightClass)
    }

    @Test
    fun horizontalScrollingParentKeepsTheOutsideWidth() = runComposeUiTest {
        var seen: WindowSize? = null
        setContent {
            CompositionLocalProvider(LocalWindowSize provides WindowSize(1200.dp, 900.dp)) {
                Row(Modifier.size(400.dp, 600.dp).horizontalScroll(rememberScrollState())) {
                    ControlResellTheme { seen = ControlResellTheme.windowSize }
                }
            }
        }
        waitForIdle()
        // Unbounded width: the size provided by the host is kept, never an infinite width.
        assertEquals(WindowSize(1200.dp, 600.dp), seen)
    }
}
