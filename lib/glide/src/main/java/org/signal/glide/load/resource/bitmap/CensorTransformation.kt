/*
 * Copyright 2026 Molly Instant Messenger
 * SPDX-License-Identifier: AGPL-3.0-only
 */

package org.signal.glide.load.resource.bitmap

import android.graphics.Bitmap
import android.graphics.Color
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation
import java.security.MessageDigest

class CensorTransformation : BitmapTransformation() {

  public override fun transform(pool: BitmapPool, toTransform: Bitmap, outWidth: Int, outHeight: Int): Bitmap {
    return Bitmap.createBitmap(toTransform.width, toTransform.height, Bitmap.Config.ARGB_8888).apply {
      eraseColor(Color.LTGRAY)
    }
  }

  override fun updateDiskCacheKey(messageDigest: MessageDigest) {
    messageDigest.update(ID.toByteArray(Charsets.UTF_8))
  }

  override fun equals(other: Any?): Boolean {
    return other is CensorTransformation
  }

  override fun hashCode(): Int {
    return ID.hashCode()
  }

  companion object {
    private const val ID = "org.signal.glide.load.resource.bitmap.CensorTransformation"
  }
}
