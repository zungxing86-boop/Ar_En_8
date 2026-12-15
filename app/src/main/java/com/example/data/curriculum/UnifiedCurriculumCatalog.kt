package com.example.data.curriculum

import com.example.data.model.CurriculumUnit
import com.example.data.model.SubjectBook
import com.example.data.model.VocabWord

object UnifiedCurriculumCatalog {

    val allUnits: List<CurriculumUnit>
        get() = Arabic8Units.units + Prospect2Catalog.units

    val allWords: List<VocabWord>
        get() = Arabic8VocabData.allWords + Prospect2Catalog.allWords

    fun unitsFor(subject: SubjectBook): List<CurriculumUnit> = when (subject) {
        SubjectBook.ARABIC_8 -> Arabic8Units.units
        SubjectBook.ENGLISH_8 -> Prospect2Catalog.units
    }

    fun wordsFor(subject: SubjectBook): List<VocabWord> = when (subject) {
        SubjectBook.ARABIC_8 -> Arabic8VocabData.allWords
        SubjectBook.ENGLISH_8 -> Prospect2Catalog.allWords
    }

    fun unitById(id: Int): CurriculumUnit =
        allUnits.firstOrNull { it.id == id } ?: Arabic8Units.units.first()

    fun defaultUnitIdFor(subject: SubjectBook): Int = when (subject) {
        SubjectBook.ARABIC_8 -> Arabic8Units.units.first().id
        SubjectBook.ENGLISH_8 -> Prospect2Catalog.units.first().id
    }

    fun wordsForUnit(unitId: Int): List<VocabWord> {
        return if (unitId >= 200) {
            Arabic8VocabData.allWords.filter { it.lessonId == unitId }
        } else {
            Prospect2Catalog.wordsForUnit(unitId)
        }
    }

    fun nextUnitId(currentId: Int): Int? {
        val subject = unitById(currentId).subject
        val list = unitsFor(subject)
        val idx = list.indexOfFirst { it.id == currentId }
        return if (idx in 0 until list.lastIndex) list[idx + 1].id else null
    }
}
