package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;

/* compiled from: DrawableUtils.java */
/* renamed from: androidx.appcompat.widget.r */
/* loaded from: classes.dex */
public class C1709r {

    /* renamed from: a */
    public static final int[] f8374a = {R.attr.state_checked};

    /* renamed from: b */
    public static final int[] f8375b = new int[0];

    /* renamed from: c */
    public static final Rect f8376c = new Rect();

    /* compiled from: DrawableUtils.java */
    /* renamed from: androidx.appcompat.widget.r$a */
    public static class a {
        /* renamed from: a */
        public static Insets m5828a(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m5823a(@NonNull Drawable drawable) {
        return true;
    }

    /* renamed from: b */
    public static void m5824b(@NonNull Drawable drawable) {
        String name = drawable.getClass().getName();
        if (Build.VERSION.SDK_INT >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        m5825c(drawable);
    }

    /* renamed from: c */
    public static void m5825c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f8374a);
        } else {
            drawable.setState(f8375b);
        }
        drawable.setState(state);
    }

    @NonNull
    /* renamed from: d */
    public static Rect m5826d(@NonNull Drawable drawable) {
        Insets insetsM5828a = a.m5828a(drawable);
        return new Rect(insetsM5828a.left, insetsM5828a.top, insetsM5828a.right, insetsM5828a.bottom);
    }

    /* renamed from: e */
    public static PorterDuff.Mode m5827e(int i14, PorterDuff.Mode mode) {
        if (i14 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i14 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i14 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i14) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
