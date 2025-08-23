package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.C1689f0;
import com.google.android.material.C18818R;
import vl3.C78027b;

/* compiled from: ThemeEnforcement.java */
/* renamed from: com.google.android.material.internal.m */
/* loaded from: classes10.dex */
public final class C18975m {

    /* renamed from: a */
    public static final int[] f62403a = {C18818R.attr.colorPrimary};

    /* renamed from: b */
    public static final int[] f62404b = {C18818R.attr.colorPrimaryVariant};

    /* renamed from: a */
    public static void m51100a(@NonNull Context context) {
        m51104e(context, f62403a, "Theme.AppCompat");
    }

    /* renamed from: b */
    public static void m51101b(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18818R.styleable.ThemeEnforcement, i14, i15);
        boolean z14 = typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.ThemeEnforcement_enforceMaterialTheme, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z14) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(C18818R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m51102c(context);
            }
        }
        m51100a(context);
    }

    /* renamed from: c */
    public static void m51102c(@NonNull Context context) {
        m51104e(context, f62404b, "Theme.MaterialComponents");
    }

    /* renamed from: d */
    public static void m51103d(@NonNull Context context, AttributeSet attributeSet, @NonNull int[] iArr, int i14, int i15, int... iArr2) {
        boolean zM51105f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18818R.styleable.ThemeEnforcement, i14, i15);
        if (!typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.ThemeEnforcement_enforceTextAppearance, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            zM51105f = typedArrayObtainStyledAttributes.getResourceId(C18818R.styleable.ThemeEnforcement_android_textAppearance, -1) != -1;
        } else {
            zM51105f = m51105f(context, attributeSet, iArr, i14, i15, iArr2);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!zM51105f) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* renamed from: e */
    public static void m51104e(@NonNull Context context, @NonNull int[] iArr, String str) {
        if (m51107h(context, iArr)) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    /* renamed from: f */
    public static boolean m51105f(@NonNull Context context, AttributeSet attributeSet, @NonNull int[] iArr, int i14, int i15, @NonNull int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i14, i15);
        for (int i16 : iArr2) {
            if (typedArrayObtainStyledAttributes.getResourceId(i16, -1) == -1) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    /* renamed from: g */
    public static boolean m51106g(@NonNull Context context) {
        return C78027b.m245185b(context, C18818R.attr.isMaterial3Theme, false);
    }

    /* renamed from: h */
    public static boolean m51107h(@NonNull Context context, @NonNull int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i14 = 0; i14 < iArr.length; i14++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i14)) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    @NonNull
    /* renamed from: i */
    public static TypedArray m51108i(@NonNull Context context, AttributeSet attributeSet, @NonNull int[] iArr, int i14, int i15, int... iArr2) {
        m51101b(context, attributeSet, i14, i15);
        m51103d(context, attributeSet, iArr, i14, i15, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i14, i15);
    }

    /* renamed from: j */
    public static C1689f0 m51109j(@NonNull Context context, AttributeSet attributeSet, @NonNull int[] iArr, int i14, int i15, int... iArr2) {
        m51101b(context, attributeSet, i14, i15);
        m51103d(context, attributeSet, iArr, i14, i15, iArr2);
        return C1689f0.m5657v(context, attributeSet, iArr, i14, i15);
    }
}
