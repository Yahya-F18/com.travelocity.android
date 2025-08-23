package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class ViewUtils {
    private static final Canvas sTextResizeCanvas = new Canvas();
    private static TransformationMethod sAllCapsTransformationMethod = new TransformationMethod() { // from class: com.expedia.bookings.androidcommon.utils.ViewUtils.1
        @Override // android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            return ViewUtils.toUpper(view.getContext(), charSequence);
        }

        @Override // android.text.method.TransformationMethod
        public void onFocusChanged(View view, CharSequence charSequence, boolean z14, int i14, Rect rect) {
        }
    };

    public static float getTextSizeForMaxLines(Context context, CharSequence charSequence, TextPaint textPaint, float f14, int i14, float f15, float f16) {
        TextPaint textPaint2;
        if (textPaint == null) {
            textPaint2 = new TextPaint();
        } else {
            TextPaint textPaint3 = new TextPaint();
            textPaint3.set(textPaint);
            textPaint2 = textPaint3;
        }
        float f17 = context.getResources().getDisplayMetrics().density;
        float f18 = context.getResources().getDisplayMetrics().scaledDensity;
        textPaint2.density = f18;
        float f19 = f15 * f18;
        float f24 = f16 * f18;
        int iFloor = (int) Math.floor(f14 * f17);
        while (f19 > f24) {
            textPaint2.setTextSize(f19);
            CharSequence charSequence2 = charSequence;
            StaticLayout staticLayout = new StaticLayout(charSequence2, textPaint2, iFloor, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
            staticLayout.draw(sTextResizeCanvas);
            if (staticLayout.getLineCount() <= i14) {
                return f19 / f18;
            }
            f19 = (float) (f19 - 0.5d);
            charSequence = charSequence2;
        }
        return f16;
    }

    @Deprecated
    public static void setAllCaps(ViewGroup viewGroup) {
        for (int i14 = 0; i14 < viewGroup.getChildCount(); i14++) {
            View childAt = viewGroup.getChildAt(i14);
            if (childAt instanceof TextView) {
                ((TextView) childAt).setTransformationMethod(sAllCapsTransformationMethod);
            }
        }
    }

    @Deprecated
    public static CharSequence toUpper(Context context, CharSequence charSequence) {
        return charSequence.toString().toUpperCase(context.getResources().getConfiguration().locale);
    }

    @Deprecated
    public static void setAllCaps(TextView textView) {
        textView.setTransformationMethod(sAllCapsTransformationMethod);
    }
}
