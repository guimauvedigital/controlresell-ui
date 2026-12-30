package com.controlresell.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertContentDescriptionEquals
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource
import java.util.Locale
import kotlin.test.Test
import kotlin.test.assertEquals

/** The texts of the library follow the language of the system, with the plural rules of that language. */
@OptIn(ExperimentalTestApi::class)
class LocalizationTest {

    private fun <T> withSystemLanguage(language: String, block: () -> T): T {
        val previous = Locale.getDefault()
        Locale.setDefault(Locale.forLanguageTag(language))
        try {
            return block()
        } finally {
            Locale.setDefault(previous)
        }
    }

    private fun read(language: String, text: @Composable () -> String): String = withSystemLanguage(language) {
        var value = ""
        runComposeUiTest {
            setContent { value = text() }
            waitForIdle()
        }
        value
    }

    @Test
    fun stringsFollowTheSystemLanguage() {
        val back = @Composable { stringResource(Res.string.back_button_description) }
        assertEquals("Back", read("en", back))
        assertEquals("Retour", read("fr", back))
        assertEquals("Zurück", read("de", back))
        assertEquals("Volver", read("es", back))
        assertEquals("Indietro", read("it", back))
        assertEquals("Terug", read("nl", back))
        assertEquals("Wstecz", read("pl", back))
        assertEquals("Voltar", read("pt", back))
        // A language without translation falls back to English.
        assertEquals("Back", read("ja", back))
    }

    @Test
    fun polishUsesItsFourPluralForms() {
        fun max(count: Int) = read("pl") {
            pluralStringResource(Res.plurals.dropdown_menu_maximum_choices_number, count, count)
        }
        assertEquals("Maksymalnie 1 wybór", max(1))
        assertEquals("Maksymalnie 2 wybory", max(2))
        assertEquals("Maksymalnie 5 wyborów", max(5))
        assertEquals("Maksymalnie 22 wybory", max(22))
    }

    @Test
    fun polishStatesDoNotDependOnTheGenderOfTheItem() {
        // Item names come from the screen (marka, kategoria, rozmiar…): the state reads right after any of them.
        assertEquals("Wykluczono", read("pl") { stringResource(Res.string.dropdown_menu_excluded) })
        assertEquals("Opcja niedostępna", read("pl") { stringResource(Res.string.dropdown_menu_blocked) })
        assertEquals("Zaznaczono", read("pl") { stringResource(Res.string.option_button_selected) })
    }

    @Test
    fun germanSingularAndPlural() {
        fun max(count: Int) = read("de") {
            pluralStringResource(Res.plurals.dropdown_menu_maximum_choices_number, count, count)
        }
        assertEquals("Maximal 1 Option", max(1))
        assertEquals("Maximal 2 Optionen", max(2))
    }

    @Test
    fun componentsReadTheTranslatedDescription() = withSystemLanguage("de") {
        runComposeUiTest {
            setContent {
                ControlResellTheme { ActivityIndicator(size = Spacing.s20, modifier = Modifier.testTag("loading")) }
            }
            onNodeWithTag("loading").assertContentDescriptionEquals("Wird geladen")
        }
    }
}
