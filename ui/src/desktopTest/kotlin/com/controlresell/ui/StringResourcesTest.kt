package com.controlresell.ui

import org.w3c.dom.Element
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/** Every language has every text of values/, complete and written the way Compose resources read it. */
class StringResourcesTest {

    private val resources = File("src/commonMain/composeResources")
    private val languages = setOf("fr", "de", "es", "it", "nl", "pl", "pt")

    private class Texts(val strings: Map<String, String>, val plurals: Map<String, Map<String, String>>)

    private fun read(folder: String): Texts {
        val file = File(resources, "$folder/strings.xml")
        val root = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file).documentElement
        fun Element.children(tag: String) = getElementsByTagName(tag).let { list -> (0 until list.length).map { list.item(it) as Element } }
        return Texts(
            strings = root.children("string").associate { it.getAttribute("name") to it.textContent },
            plurals = root.children("plurals").associate { plural ->
                plural.getAttribute("name") to plural.children("item").associate { it.getAttribute("quantity") to it.textContent }
            },
        )
    }

    @Test
    fun eachLanguageHasItsFolder() {
        val folders = resources.listFiles().orEmpty().map { it.name }.filter { it.startsWith("values-") }
        assertEquals(languages, folders.map { it.removePrefix("values-") }.toSet())
    }

    @Test
    fun everyLanguageHasTheKeysOfEnglish() {
        val english = read("values")
        for (language in languages) {
            val texts = read("values-$language")
            assertEquals(english.strings.keys, texts.strings.keys, "strings of $language")
            assertEquals(english.plurals.keys, texts.plurals.keys, "plurals of $language")
            for ((name, value) in texts.strings) assertTrue(value.isNotBlank(), "$language $name is empty")
            for ((name, items) in texts.plurals) {
                assertTrue("other" in items, "$language $name has no other form")
                for ((quantity, value) in items) assertTrue("%1\$d" in value, "$language $name $quantity loses the number")
            }
        }
    }

    @Test
    fun polishHasItsFourPluralForms() {
        for ((name, items) in read("values-pl").plurals) {
            assertEquals(setOf("one", "few", "many", "other"), items.keys, name)
        }
    }

    @Test
    fun apostrophesAreNeverEscaped() {
        for (folder in listOf("values") + languages.map { "values-$it" }) {
            val raw = File(resources, "$folder/strings.xml").readText()
            assertFalse("\\'" in raw, "$folder escapes an apostrophe: Compose resources show the backslash")
            assertFalse("..." in raw, "$folder writes ... instead of …")
        }
    }
}
