/*
 * Copyright 2026 Molly Instant Messenger
 * SPDX-License-Identifier: AGPL-3.0-only
 */

package org.signal.glide.load.resource.bitmap

import android.graphics.Bitmap
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation
import java.security.MessageDigest

class PixelateTransformation(
  private val pixelSize: Int = DEFAULT_PIXEL_SIZE
) : BitmapTransformation() {

  init {
    require(pixelSize > 0)
  }

  public override fun transform(pool: BitmapPool, toTransform: Bitmap, outWidth: Int, outHeight: Int): Bitmap {
    val smallWidth = (toTransform.width / pixelSize).coerceAtLeast(1)
    val smallHeight = (toTransform.height / pixelSize).coerceAtLeast(1)
    val small = Bitmap.createScaledBitmap(toTransform, smallWidth, smallHeight, false)

    return Bitmap.createScaledBitmap(small, toTransform.width, toTransform.height, false)
  }

  override fun updateDiskCacheKey(messageDigest: MessageDigest) {
    messageDigest.update("$ID:$pixelSize".toByteArray(Charsets.UTF_8))
  }

  override fun equals(other: Any?): Boolean {
    return other is PixelateTransformation && pixelSize == other.pixelSize
  }

  override fun hashCode(): Int {
    return 31 * ID.hashCode() + pixelSize
  }

  companion object {
    const val DEFAULT_PIXEL_SIZE = 12
    private const val ID = "org.signal.glide.load.resource.bitmap.PixelateTransformation"
  }
}
