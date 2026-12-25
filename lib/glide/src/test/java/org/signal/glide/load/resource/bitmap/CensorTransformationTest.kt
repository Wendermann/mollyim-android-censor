/*
 * Copyright 2026 Molly Instant Messenger
 * SPDX-License-Identifier: AGPL-3.0-only
 */

package org.signal.glide.load.resource.bitmap

import android.graphics.Bitmap
import android.graphics.Color
import com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool
import java.security.MessageDigest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(manifest = Config.NONE)
class CensorTransformationTest {

  @Test
  fun `censor preserves dimensions and fills the entire bitmap gray`() {
    val source = Bitmap.createBitmap(8, 8, Bitmap.Config.ARGB_8888)

    for (y in 0 until 8) {
      for (x in 0 until 8) {
        source.setPixel(x, y, if (x < 4 && y < 4) Color.RED else Color.BLUE)
      }
    }

    val result = CensorTransformation().transform(LruBitmapPool(1024), source, 8, 8)

    assertEquals(8, result.width)
    assertEquals(8, result.height)
    for (y in 0 until 8) {
      for (x in 0 until 8) {
        assertEquals(Color.LTGRAY, result.getPixel(x, y))
      }
    }
  }

  @Test
  fun `cache key is stable`() {
    val first = MessageDigest.getInstance("SHA-256")
    val second = MessageDigest.getInstance("SHA-256")

    CensorTransformation().updateDiskCacheKey(first)
    CensorTransformation().updateDiskCacheKey(second)

    assertTrue(first.digest().contentEquals(second.digest()))
  }
}
