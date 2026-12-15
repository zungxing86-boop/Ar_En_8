package com.example.data.curriculum

import com.example.data.model.CurriculumUnit
import com.example.data.model.VocabWord

object Prospect2Catalog {
    val units: List<CurriculumUnit> = prospect2Lessons1To4Units + prospect2Lessons5To7Units
    val allWords: List<VocabWord> = prospect2Vocab

    fun wordsForUnit(unitId: Int): List<VocabWord> = when (unitId) {
        101 -> allWords.filter { it.lessonId in 1..2 }
        102 -> allWords.filter { it.lessonId in 3..4 }
        103 -> allWords.filter { it.lessonId in 5..7 }
        else -> allWords.filter { it.lessonId == unitId }
    }
}
