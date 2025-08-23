package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Arrays;
import p167d3.C21209a;
import p423m3.C46023c1;

/* compiled from: IconHelper.java */
/* renamed from: com.google.android.material.textfield.r */
/* loaded from: classes10.dex */
public class C19084r {
    /* renamed from: a */
    public static void m51975a(@NonNull TextInputLayout textInputLayout, @NonNull CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = C21209a.m62335r(drawable).mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                C21209a.m62332o(drawable, colorStateList);
            } else {
                C21209a.m62332o(drawable, ColorStateList.valueOf(colorStateList.getColorForState(m51977c(textInputLayout, checkableImageButton), colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                C21209a.m62333p(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* renamed from: b */
    public static ImageView.ScaleType m51976b(int i14) {
        return i14 != 0 ? i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 5 ? i14 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    /* renamed from: c */
    public static int[] m51977c(@NonNull TextInputLayout textInputLayout, @NonNull CheckableImageButton checkableImageButton) {
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        return iArrCopyOf;
    }

    /* renamed from: d */
    public static void m51978d(@NonNull TextInputLayout textInputLayout, @NonNull CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(m51977c(textInputLayout, checkableImageButton), colorStateList.getDefaultColor());
        Drawable drawableMutate = C21209a.m62335r(drawable).mutate();
        C21209a.m62332o(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    /* renamed from: f */
    public static void m51980f(@NonNull CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zM144981N = C46023c1.m144981N(checkableImageButton);
        boolean z14 = onLongClickListener != null;
        boolean z15 = zM144981N || z14;
        checkableImageButton.setFocusable(z15);
        checkableImageButton.setClickable(zM144981N);
        checkableImageButton.setPressable(zM144981N);
        checkableImageButton.setLongClickable(z14);
        C46023c1.m145043y0(checkableImageButton, z15 ? 1 : 2);
    }

    /* renamed from: g */
    public static void m51981g(@NonNull CheckableImageButton checkableImageButton, int i14) {
        checkableImageButton.setMinimumWidth(i14);
        checkableImageButton.setMinimumHeight(i14);
    }

    /* renamed from: h */
    public static void m51982h(@NonNull CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        m51980f(checkableImageButton, onLongClickListener);
    }

    /* renamed from: i */
    public static void m51983i(@NonNull CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        m51980f(checkableImageButton, onLongClickListener);
    }

    /* renamed from: j */
    public static void m51984j(@NonNull CheckableImageButton checkableImageButton, @NonNull ImageView.ScaleType scaleType) {
        checkableImageButton.setScaleType(scaleType);
    }

    /* renamed from: e */
    public static void m51979e(@NonNull CheckableImageButton checkableImageButton) {
    }
}
