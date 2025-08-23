package androidx.core.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;
import androidx.annotation.NonNull;

/* compiled from: EdgeEffectCompat.java */
/* renamed from: androidx.core.widget.d */
/* loaded from: classes.dex */
public final class C3773d {

    /* compiled from: EdgeEffectCompat.java */
    /* renamed from: androidx.core.widget.d$a */
    public static class a {
        /* renamed from: a */
        public static void m16605a(EdgeEffect edgeEffect, float f14, float f15) {
            edgeEffect.onPull(f14, f15);
        }
    }

    /* compiled from: EdgeEffectCompat.java */
    /* renamed from: androidx.core.widget.d$b */
    public static class b {
        /* renamed from: a */
        public static EdgeEffect m16606a(Context context, AttributeSet attributeSet) {
            try {
                return new EdgeEffect(context, attributeSet);
            } catch (Throwable unused) {
                return new EdgeEffect(context);
            }
        }

        /* renamed from: b */
        public static float m16607b(EdgeEffect edgeEffect) {
            try {
                return edgeEffect.getDistance();
            } catch (Throwable unused) {
                return 0.0f;
            }
        }

        /* renamed from: c */
        public static float m16608c(EdgeEffect edgeEffect, float f14, float f15) {
            try {
                return edgeEffect.onPullDistance(f14, f15);
            } catch (Throwable unused) {
                edgeEffect.onPull(f14, f15);
                return 0.0f;
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public static EdgeEffect m16601a(@NonNull Context context, AttributeSet attributeSet) {
        return Build.VERSION.SDK_INT >= 31 ? b.m16606a(context, attributeSet) : new EdgeEffect(context);
    }

    /* renamed from: b */
    public static float m16602b(@NonNull EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return b.m16607b(edgeEffect);
        }
        return 0.0f;
    }

    /* renamed from: c */
    public static void m16603c(@NonNull EdgeEffect edgeEffect, float f14, float f15) {
        a.m16605a(edgeEffect, f14, f15);
    }

    /* renamed from: d */
    public static float m16604d(@NonNull EdgeEffect edgeEffect, float f14, float f15) {
        if (Build.VERSION.SDK_INT >= 31) {
            return b.m16608c(edgeEffect, f14, f15);
        }
        m16603c(edgeEffect, f14, f15);
        return f14;
    }
}
