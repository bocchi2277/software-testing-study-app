package com.example

import com.example.data.CardsData
import com.example.data.CareerData
import com.example.ui.screens.SKILL_SECTIONS
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CareerAndSkillsTest {

    @Test
    fun `interview bank has 25 categorized unique questions across all categories`() {
        val all = CareerData.INTERVIEW
        assertEquals(25, all.size)
        assertEquals(all.size, all.map { it.id }.toSet().size)

        val validCats = CareerData.INTERVIEW_CATEGORIES.filter { it != "الكل" }.toSet()
        all.forEach { qa ->
            assertTrue("${qa.id} blank id/q/a", qa.id.isNotBlank() && qa.q.isNotBlank() && qa.a.isNotBlank())
            assertTrue("${qa.id} unknown category '${qa.category}'", qa.category in validCats)
        }
        validCats.forEach { cat ->
            assertTrue("Category '$cat' has no interview questions", all.any { it.category == cat })
        }
    }

    @Test
    fun `skills catalog includes practical tracks and valid templates`() {
        assertEquals(12, SKILL_SECTIONS.size)
        assertEquals(SKILL_SECTIONS.size, SKILL_SECTIONS.map { it.id }.toSet().size)

        val ids = SKILL_SECTIONS.map { it.id }.toSet()
        assertTrue("api" in ids)
        assertTrue("agile_jira" in ids)
        assertTrue("mobile" in ids)

        CareerData.TEMPLATES.forEach { (key, tpl) ->
            assertTrue("Template '$key' must map to a skill section", key in ids)
            assertFalse("Template '$key' must not be blank", tpl.isBlank())
        }
    }

    @Test
    fun `glossary examples map to existing card ids and practical terms are valid`() {
        val cardIds = CardsData.CARDS.map { it.id }.toSet()
        assertEquals(68, CardsData.CARDS.size)
        CardsData.GLOSSARY_EXAMPLES.forEach { (id, example) ->
            assertTrue("Example key '$id' not found in CardsData.CARDS", id in cardIds)
            assertTrue("Example for '$id' is blank", example.isNotBlank())
        }

        val practical = CardsData.PRACTICAL_TERMS
        assertEquals(12, practical.size)
        assertEquals(practical.size, practical.map { it.id }.toSet().size)
        practical.forEach { p ->
            assertTrue("Practical term '${p.id}' has blank field", p.term.isNotBlank() && p.def.isNotBlank() && p.example.isNotBlank())
        }
    }
}
