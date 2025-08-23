package p052c3;

import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import p397l3.C42822e;

/* compiled from: PaintCompat.java */
/* renamed from: c3.d */
/* loaded from: classes.dex */
public final class C7443d {

    /* renamed from: a */
    public static final ThreadLocal<C42822e<Rect, Rect>> f38456a = new ThreadLocal<>();

    /* compiled from: PaintCompat.java */
    /* renamed from: c3.d$a */
    public static class a {
        /* renamed from: a */
        public static boolean m31287a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    /* renamed from: a */
    public static boolean m31286a(@NonNull Paint paint, @NonNull String str) {
        return a.m31287a(paint, str);
    }
}
