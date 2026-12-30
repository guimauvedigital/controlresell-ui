package com.controlresell.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertContentDescriptionEquals
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.click
import androidx.compose.ui.test.longClick
import androidx.compose.ui.test.performKeyInput
import androidx.compose.ui.test.pressKey
import androidx.compose.ui.test.requestFocus
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.test.isHeading
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import com.adamglin.PhosphorIcons
import com.adamglin.phosphoricons.Bold
import com.adamglin.phosphoricons.bold.House
import com.adamglin.phosphoricons.bold.PaperPlaneTilt
import java.util.Locale
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Role, state, description and touch zone of each interactive component, read from the semantics tree.
 *
 * A touch zone is proven by a tap that lands outside the drawn bounds of the element, half a dp inside a 44 dp
 * square centred on it. Compose UI gives the zone itself: a touch near an element that has a pointer input reaches
 * it, up to `ViewConfiguration.minimumTouchTargetSize` (48 dp by default on every target), without changing the
 * layout. This test fails if a change of layout or of Compose takes it away.
 */
@OptIn(ExperimentalTestApi::class)
class SemanticsTest {

    private lateinit var locale: Locale

    @BeforeTest
    fun englishSystem() {
        locale = Locale.getDefault()
        Locale.setDefault(Locale.ENGLISH)
    }

    @AfterTest
    fun restoreSystem() {
        Locale.setDefault(locale)
    }

    private fun hasRole(role: Role) = SemanticsMatcher.expectValue(SemanticsProperties.Role, role)

    private fun ComposeUiTest.themed(content: @Composable () -> Unit) = setContent {
        ControlResellTheme(darkTheme = true) {
            // Room around the element, so that taps outside its bounds land on nothing else.
            Box(Modifier.padding(48.dp)) { content() }
        }
    }

    @Test
    fun buttonIsAButton() = runComposeUiTest {
        var clicks = 0
        themed { Button(text = "Save", modifier = Modifier.testTag("button"), onClick = { clicks++ }) }
        onNodeWithTag("button")
            .assert(hasRole(Role.Button))
            .assertHasClickAction()
            .assert(SemanticsMatcher.keyNotDefined(SemanticsProperties.Disabled))
            .assert(SemanticsMatcher("click has no label") { it.config.getOrNull(SemanticsActions.OnClick)?.label == null })
            .performClick()
        assertEquals(1, clicks)
        // The text is the name of the button, not a second label of its action.
        onNodeWithText("Save").assertIsDisplayed()
    }

    @Test
    fun loadingButtonKeepsItsNameAndSaysItLoads() = runComposeUiTest {
        themed { Button(text = "Save", loading = true, modifier = Modifier.testTag("button"), onClick = {}) }
        onNodeWithTag("button")
            .assert(hasRole(Role.Button))
            .assertTextEquals("Save")
            .assert(SemanticsMatcher.keyNotDefined(SemanticsProperties.ContentDescription))
            .assert(SemanticsMatcher.keyNotDefined(SemanticsProperties.ProgressBarRangeInfo))
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, "Loading"))
            .assertIsNotEnabled()
    }

    @Test
    fun disabledButtonIsDisabled() = runComposeUiTest {
        themed { Button(text = "Save", enabled = false, modifier = Modifier.testTag("button"), onClick = {}) }
        onNodeWithTag("button").assert(SemanticsMatcher.keyIsDefined(SemanticsProperties.Disabled))
    }

    @Test
    fun switchIsAToggleWithA44DpZone() = runComposeUiTest {
        themed {
            var on by remember { mutableStateOf(false) }
            Switch(value = on, onValueChange = { on = it }, modifier = Modifier.testTag("switch"))
        }
        val switch = onNodeWithTag("switch").assert(hasRole(Role.Switch)).assertIsOff()
        // 30 dp high: a tap 6.5 dp above the track still toggles it.
        switch.performTouchInput { click(Offset(width / 2f, -6.5.dp.toPx())) }
        switch.assertIsOn()
    }

    @Test
    fun checkboxIsAToggleWithoutIconDescription() = runComposeUiTest {
        themed {
            var checked by remember { mutableStateOf(false) }
            Checkbox(
                value = checked,
                onValueChange = { checked = it },
                shape = CheckboxShape.Square,
                modifier = Modifier.testTag("checkbox"),
            )
        }
        val checkbox = onNodeWithTag("checkbox").assert(hasRole(Role.Checkbox)).assertIsOff()
        // 20 dp wide: a tap 11.5 dp to its left still toggles it.
        checkbox.performTouchInput { click(Offset(-11.5.dp.toPx(), height / 2f)) }
        checkbox.assertIsOn()
        // The zone is bounded: 30 dp away, nothing happens.
        checkbox.performTouchInput { click(Offset(-30.dp.toPx(), height / 2f)) }
        checkbox.assertIsOn()
        checkbox.assert(SemanticsMatcher.expectValue(SemanticsProperties.ToggleableState, ToggleableState.On))
        onAllNodesWithContentDescription("Checked", useUnmergedTree = true).assertCountEquals(0)
    }

    @Test
    fun optionButtonAnnouncesItsSelection() = runComposeUiTest {
        var clicks = 0
        themed {
            Row {
                OptionButton(
                    icon = PhosphorIcons.Bold.PaperPlaneTilt,
                    selected = true,
                    onClick = { clicks++ },
                    bubbleModifier = Modifier.testTag("selected"),
                )
                OptionButton(text = "Plain", onClick = {}, bubbleModifier = Modifier.testTag("plain"))
                OptionButton(icon = PhosphorIcons.Bold.House, label = "Home", onClick = {}, bubbleModifier = Modifier.testTag("icon"))
                OptionButton(text = "Status", bubbleModifier = Modifier.testTag("status"))
            }
        }
        val selected = onNodeWithTag("selected").assert(hasRole(Role.Button)).assertIsSelected()
        onNodeWithTag("plain")
            .assert(hasRole(Role.Button))
            .assert(SemanticsMatcher.keyNotDefined(SemanticsProperties.Selected))
        // Icon only: the label below names the bubble, and is not read a second time.
        onNodeWithTag("icon").assert(hasRole(Role.Button)).assertContentDescriptionEquals("Home")
        onAllNodes(hasText("Home")).assertCountEquals(0)
        // Without action nor selection, a status label is no button.
        onNodeWithTag("status")
            .assert(SemanticsMatcher.keyNotDefined(SemanticsProperties.Role))
            .assert(SemanticsMatcher.keyNotDefined(SemanticsActions.OnClick))
        // Icon only, 40 dp: a tap 1.5 dp above the bubble still reaches it.
        selected.performTouchInput { click(Offset(width / 2f, -1.5.dp.toPx())) }
        assertEquals(1, clicks)
    }

    @Test
    fun navigationBarItemIsASelectedTab() = runComposeUiTest {
        themed {
            Row {
                NavigationBarItem(label = "Home", icon = PhosphorIcons.Bold.House, selected = true, onClick = {})
                NavigationBarItem(label = "Sales", icon = PhosphorIcons.Bold.House, selected = false, onClick = {})
            }
        }
        onNodeWithText("Home").assert(hasRole(Role.Tab)).assertIsSelected()
        onNodeWithText("Sales").assert(hasRole(Role.Tab)).assertIsNotSelected()
    }

    @Test
    fun navigationHeaderTitleIsAHeading() = runComposeUiTest {
        themed { NavigationHeader(title = "Settings") }
        onNodeWithText("Settings").assert(isHeading())
    }

    @Test
    fun backButtonIsAButtonWithA44DpZone() = runComposeUiTest {
        var backs = 0
        themed { BackButton(onBack = { backs++ }, modifier = Modifier.testTag("back")) }
        val back = onNodeWithTag("back").assert(hasRole(Role.Button)).assertContentDescriptionEquals("Back")
        // 40 dp high: a tap 1.5 dp above it still goes back.
        back.performTouchInput { click(Offset(width / 2f, -1.5.dp.toPx())) }
        assertEquals(1, backs)
    }

    @Test
    fun dropdownOptionsAreCheckboxesWithTheirState() = runComposeUiTest {
        themed {
            DropdownMenu(
                expanded = true,
                onExpandedChange = {},
                options = listOf("Shirt", "Shoes", "Coat", "Bag"),
                selectionState = SelectionState(selected = listOf("Shirt"), excluded = listOf("Shoes")),
                onSelectionChange = {},
                itemLabel = { it },
                itemIsBlocked = { it == "Bag" },
            )
        }
        onNodeWithText("Shirt").assert(hasRole(Role.Checkbox)).assertIsOn()
        onNodeWithText("Shoes").assert(hasRole(Role.Checkbox)).assertIsOff()
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, "Excluded"))
        onNodeWithText("Coat").assert(hasRole(Role.Checkbox)).assertIsOff()
            .assert(SemanticsMatcher.keyNotDefined(SemanticsProperties.StateDescription))
        onNodeWithText("Bag").assert(hasRole(Role.Checkbox))
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, "Unavailable"))
    }

    @Test
    fun timelineItemWithActionIsAButton() = runComposeUiTest {
        themed { TimelineItem(title = "Shipped", onClick = {}, modifier = Modifier.testTag("step")) }
        onNodeWithTag("step").assert(hasRole(Role.Button)).assertHasClickAction()
    }

    @Test
    fun cardOnlyWithLongClickIsNoButton() = runComposeUiTest {
        var longClicks = 0
        themed {
            Column {
                Card(onLongClick = { longClicks++ }, onLongClickLabel = "Rename", modifier = Modifier.testTag("long")) { Text("Hold") }
                Card(onLongClick = { longClicks++ }, enabled = false, modifier = Modifier.testTag("longDisabled")) { Text("Hold") }
                Card(onClick = {}, onLongClick = {}, onLongClickLabel = "Rename", modifier = Modifier.testTag("both")) { Text("Both") }
                Card(onClick = {}, enabled = false, modifier = Modifier.testTag("disabled")) { Text("Off") }
            }
        }
        // Only a long click: no role and no click action that would do nothing, the long click with its label.
        val long = onNodeWithTag("long")
            .assertTextEquals("Hold")
            .assert(SemanticsMatcher.keyNotDefined(SemanticsProperties.Role))
            .assert(SemanticsMatcher.keyNotDefined(SemanticsActions.OnClick))
            .assert(SemanticsMatcher("long click labelled Rename") { it.config.getOrNull(SemanticsActions.OnLongClick)?.label == "Rename" })
        long.performTouchInput { longClick() }
        assertEquals(1, longClicks)
        // A touch shorter than a long press does nothing, and the card is not left pressed.
        long.performTouchInput { click() }
        assertEquals(1, longClicks)
        // On a keyboard, Enter on the focused card runs its only action.
        long.requestFocus().performKeyInput { pressKey(Key.Enter) }
        assertEquals(2, longClicks)
        onNodeWithTag("longDisabled")
            .assertTextEquals("Hold")
            .assertIsNotEnabled()
            .assert(SemanticsMatcher.keyNotDefined(SemanticsActions.OnLongClick))
            .performTouchInput { longClick() }
        assertEquals(2, longClicks)
        onNodeWithTag("both")
            .assert(hasRole(Role.Button))
            .assertHasClickAction()
            .assert(SemanticsMatcher("long click labelled Rename") { it.config.getOrNull(SemanticsActions.OnLongClick)?.label == "Rename" })
        onNodeWithTag("disabled").assert(hasRole(Role.Button)).assertIsNotEnabled()
    }

    @Test
    fun loadingOptionButtonKeepsItsSelection() = runComposeUiTest {
        themed {
            Row {
                OptionButton(text = "On", selected = true, loading = true, onClick = {}, bubbleModifier = Modifier.testTag("on"))
                OptionButton(text = "Off", selected = false, loading = true, onClick = {}, bubbleModifier = Modifier.testTag("off"))
                OptionButton(text = "Plain", loading = true, onClick = {}, bubbleModifier = Modifier.testTag("plain"))
            }
        }
        onNodeWithTag("on").assertIsSelected()
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, "Selected, Loading"))
            .assert(SemanticsMatcher.keyNotDefined(SemanticsProperties.ProgressBarRangeInfo))
        onNodeWithTag("off").assertIsNotSelected()
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, "Not selected, Loading"))
        onNodeWithTag("plain")
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, "Loading"))
    }

    @Test
    fun blockedBadgeCannotBeDeleted() = runComposeUiTest {
        var deletes = 0
        themed { Badge(color = DarkColorScheme.primary, text = "Nike", deletable = { deletes++ }, blocked = true) }
        onNodeWithContentDescription("Delete badge").assertIsNotEnabled().performClick()
        assertEquals(0, deletes)
    }

    @Test
    fun badgeDeleteIsAButtonWithA44DpZone() = runComposeUiTest {
        var deletes = 0
        themed { Badge(color = DarkColorScheme.primary, text = "Nike", deletable = { deletes++ }) }
        val delete = onNodeWithContentDescription("Delete badge").assert(hasRole(Role.Button)).assertIsEnabled()
        // 20 dp icon: a tap 11.5 dp to its right, in the padding of the badge, still deletes.
        delete.performTouchInput { click(Offset(width + 11.5.dp.toPx(), height / 2f)) }
        assertEquals(1, deletes)
    }

    @Test
    fun inputClearIsAButtonWithA44DpZone() = runComposeUiTest {
        var clears = 0
        themed { Input(value = "Text", onValueChange = {}, onClear = { clears++ }) }
        val clear = onNodeWithContentDescription("Clear").assert(hasRole(Role.Button))
        // 20 dp icon: a tap 11.5 dp to its right, in the padding of the field, still clears.
        clear.performTouchInput { click(Offset(width + 11.5.dp.toPx(), height / 2f)) }
        assertEquals(1, clears)
    }

    @Test
    fun menuItemIsAButtonWithADecorativeChevron() = runComposeUiTest {
        themed { MenuItem(label = "Account", onClick = {}, modifier = Modifier.testTag("item")) }
        onNodeWithTag("item").assert(hasRole(Role.Button)).assertHasClickAction()
        onAllNodesWithContentDescription("Next", useUnmergedTree = true).assertCountEquals(0)
    }

    @Test
    fun activityIndicatorIsAnIndeterminateProgress() = runComposeUiTest {
        themed { ActivityIndicator(size = 20.dp, modifier = Modifier.testTag("loading")) }
        onNodeWithTag("loading")
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.ProgressBarRangeInfo, ProgressBarRangeInfo.Indeterminate))
            .assertContentDescriptionEquals("Loading")
    }

    @Test
    fun bannerIsAPoliteLiveRegion() = runComposeUiTest {
        themed { Banner(style = InfoBannerStyle, title = "Sync", description = "Done", modifier = Modifier.testTag("banner")) }
        onNodeWithTag("banner").assert(SemanticsMatcher.expectValue(SemanticsProperties.LiveRegion, LiveRegionMode.Polite))
    }
}
