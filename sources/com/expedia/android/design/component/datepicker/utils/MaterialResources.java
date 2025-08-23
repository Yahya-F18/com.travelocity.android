package com.expedia.android.design.component.datepicker.utils;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import androidx.annotation.NonNull;
import p273h.C31123a;

/* loaded from: classes3.dex */
public class MaterialResources {
    private MaterialResources() {
    }

    public static ColorStateList getColorStateList(@NonNull Context context, @NonNull TypedArray typedArray, int i14) {
        int resourceId;
        ColorStateList colorStateListM92801a;
        return (!typedArray.hasValue(i14) || (resourceId = typedArray.getResourceId(i14, 0)) == 0 || (colorStateListM92801a = C31123a.m92801a(context, resourceId)) == null) ? typedArray.getColorStateList(i14) : colorStateListM92801a;
    }
}
