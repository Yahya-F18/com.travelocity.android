package com.qualtrics.digital;

import android.content.res.Resources;

/* loaded from: classes11.dex */
class DisplayUtils {
    public static int convertDpToPixel(float f14, Resources resources) {
        return (int) (f14 * (resources.getDisplayMetrics().densityDpi / 160.0f));
    }
}
