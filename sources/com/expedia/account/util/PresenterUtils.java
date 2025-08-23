package com.expedia.account.util;

import android.view.View;

/* loaded from: classes3.dex */
public class PresenterUtils {
    public static float calculateStep(float f14, float f15, float f16) {
        return f14 + (f16 * (f15 - f14));
    }

    public static float getTranslationXForCenter(View view, View view2) {
        return ((view2.getWidth() / 2) - (view.getWidth() / 2)) - view.getX();
    }
}
