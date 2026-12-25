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
import org.junit.Assert.assertFalse
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(manifest = Config.NONE)
class PixelateTransformationTest {

  @Test
  fun `pixelation preserves dimensions and produces uniform blocks`() {
    val source = Bitmap.createBitmap(8, 8, Bitmap.Config.ARGB_8888)

    for (y in 0 until 8) {
      for (x in 0 until 8) {
        source.setPixel(x, y, if (x < 4 && y < 4) Color.RED else Color.BLUE)
      }
    }

    val result = PixelateTransformation(pixelSize = 4).transform(LruBitmapPool(1024), source, 8, 8)

    assertEquals(8, result.width)
    assertEquals(8, result.height)
    assertEquals(result.getPixel(0, 0), result.getPixel(3, 3))
    assertEquals(result.getPixel(4, 4), result.getPixel(7, 7))
    assertFalse(result.getPixel(0, 0) == result.getPixel(4, 4))
  }

  @Test
  fun `cache key includes pixel size`() {
    val first = MessageDigest.getInstance("SHA-256")
    val second = MessageDigest.getInstance("SHA-256")

    PixelateTransformation(pixelSize = 4).updateDiskCacheKey(first)
    PixelateTransformation(pixelSize = 8).updateDiskCacheKey(second)

    assertFalse(first.digest().contentEquals(second.digest()))
  }
}
