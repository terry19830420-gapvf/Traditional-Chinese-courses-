package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.RadicalsCurriculumRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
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
    assertEquals("HoaNgữ Đài", appName)
  }

  @Test
  fun `zhuyin raw audio resources are packaged and readable`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    for (i in 1..37) {
      val name = String.format("zy_%02d", i)
      val resId = context.resources.getIdentifier(name, "raw", context.packageName)
      assert(resId != 0) { "Missing R.raw.$name" }
      context.resources.openRawResourceFd(resId).use { afd ->
        assert(afd.length > 4096) { "R.raw.$name too small: ${afd.length}" }
      }
    }
  }

  @Test
  fun `radicals repository loads 10 lessons and 214 kangxi radicals`() = runBlocking {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val lessons = RadicalsCurriculumRepository(context).getRadicalLessons()
    assertEquals(10, lessons.size)
    assertEquals(214, lessons.sumOf { it.radicals.size })
  }
}
