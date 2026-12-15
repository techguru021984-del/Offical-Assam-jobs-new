package com.example

import org.junit.Assert.assertEquals
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun addition_isCorrect() {
    assertEquals(4, 2 + 2)
  }

  @Test
  fun testDateFormattingLogic() {
    val iso = "2026-12-14T18:05:19.158-08:00"
    val datePart = iso.substringBefore("T")
    val parts = datePart.split("-")
    assertEquals(3, parts.size)
    assertEquals("2026", parts[0])
    assertEquals("12", parts[1])
    assertEquals("14", parts[2])
  }
}
