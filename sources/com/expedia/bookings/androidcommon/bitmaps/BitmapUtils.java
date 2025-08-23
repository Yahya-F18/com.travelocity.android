package com.expedia.bookings.androidcommon.bitmaps;

import android.graphics.Matrix;

/* loaded from: classes3.dex */
public class BitmapUtils {
    public static Matrix createTopCropMatrix(int i14, int i15, int i16, int i17) {
        Matrix matrix = new Matrix();
        float f14 = i14 * i17 > i16 * i15 ? i17 / i15 : i16 / i14;
        matrix.setScale(f14, f14);
        return matrix;
    }
}
