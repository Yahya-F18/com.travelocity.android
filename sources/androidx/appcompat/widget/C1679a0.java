package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import p052c3.C7441b;

/* compiled from: ThemeUtils.java */
/* renamed from: androidx.appcompat.widget.a0 */
/* loaded from: classes.dex */
public class C1679a0 {

    /* renamed from: a */
    public static final ThreadLocal<TypedValue> f8248a = new ThreadLocal<>();

    /* renamed from: b */
    public static final int[] f8249b = {-16842910};

    /* renamed from: c */
    public static final int[] f8250c = {R.attr.state_focused};

    /* renamed from: d */
    public static final int[] f8251d = {R.attr.state_activated};

    /* renamed from: e */
    public static final int[] f8252e = {R.attr.state_pressed};

    /* renamed from: f */
    public static final int[] f8253f = {R.attr.state_checked};

    /* renamed from: g */
    public static final int[] f8254g = {R.attr.state_selected};

    /* renamed from: h */
    public static final int[] f8255h = {-16842919, -16842908};

    /* renamed from: i */
    public static final int[] f8256i = new int[0];

    /* renamed from: j */
    public static final int[] f8257j = new int[1];

    /* renamed from: a */
    public static void m5598a(@NonNull View view, @NonNull Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C1533R.styleable.AppCompatTheme);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(C1533R.styleable.AppCompatTheme_windowActionBar)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public static int m5599b(@NonNull Context context, int i14) {
        ColorStateList colorStateListM5602e = m5602e(context, i14);
        if (colorStateListM5602e != null && colorStateListM5602e.isStateful()) {
            return colorStateListM5602e.getColorForState(f8249b, colorStateListM5602e.getDefaultColor());
        }
        TypedValue typedValueM5603f = m5603f();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueM5603f, true);
        return m5601d(context, i14, typedValueM5603f.getFloat());
    }

    /* renamed from: c */
    public static int m5600c(@NonNull Context context, int i14) {
        int[] iArr = f8257j;
        iArr[0] = i14;
        C1689f0 c1689f0M5656u = C1689f0.m5656u(context, null, iArr);
        try {
            return c1689f0M5656u.m5659b(0, 0);
        } finally {
            c1689f0M5656u.m5678x();
        }
    }

    /* renamed from: d */
    public static int m5601d(@NonNull Context context, int i14, float f14) {
        return C7441b.m31279q(m5600c(context, i14), Math.round(Color.alpha(r0) * f14));
    }

    /* renamed from: e */
    public static ColorStateList m5602e(@NonNull Context context, int i14) {
        int[] iArr = f8257j;
        iArr[0] = i14;
        C1689f0 c1689f0M5656u = C1689f0.m5656u(context, null, iArr);
        try {
            return c1689f0M5656u.m5660c(0);
        } finally {
            c1689f0M5656u.m5678x();
        }
    }

    /* renamed from: f */
    public static TypedValue m5603f() {
        ThreadLocal<TypedValue> threadLocal = f8248a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
