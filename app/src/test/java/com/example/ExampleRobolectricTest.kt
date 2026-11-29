package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.SamacheerSeedData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Audio Paadam", appName)
  }

  @Test
  fun `samacheer seed data covers all five 10th subjects in order`() {
    val lessons = SamacheerSeedData.initialLessons()
    val tamilLessons = lessons.filter { it.subjectId == "tamil" }
    val englishLessons = lessons.filter { it.subjectId == "english" }
    val mathsLessons = lessons.filter { it.subjectId == "maths" }
    val scienceLessons = lessons.filter { it.subjectId == "science" }
    val socialLessons = lessons.filter { it.subjectId == "social" }

    assertEquals(9, tamilLessons.size)
    assertEquals(1, tamilLessons.map { it.category }.distinct().size)
    assertEquals(8, englishLessons.size)
    assertEquals(8, mathsLessons.size)
    assertTrue(scienceLessons.isNotEmpty())
    assertTrue(socialLessons.isNotEmpty())
    assertTrue(SamacheerSeedData.initialQuizQuestions().size >= 20)
  }
}
