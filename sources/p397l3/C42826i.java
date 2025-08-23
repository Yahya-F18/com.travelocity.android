package p397l3;

import androidx.annotation.NonNull;
import java.util.Locale;

/* compiled from: Preconditions.java */
/* renamed from: l3.i */
/* loaded from: classes.dex */
public final class C42826i {
    /* renamed from: a */
    public static void m135054a(boolean z14) {
        if (!z14) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: b */
    public static void m135055b(boolean z14, @NonNull Object obj) {
        if (!z14) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* renamed from: c */
    public static int m135056c(int i14, int i15, int i16, @NonNull String str) {
        if (i14 < i15) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", str, Integer.valueOf(i15), Integer.valueOf(i16)));
        }
        if (i14 <= i16) {
            return i14;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", str, Integer.valueOf(i15), Integer.valueOf(i16)));
    }

    /* renamed from: d */
    public static int m135057d(int i14) {
        if (i14 >= 0) {
            return i14;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: e */
    public static int m135058e(int i14, String str) {
        if (i14 >= 0) {
            return i14;
        }
        throw new IllegalArgumentException(str);
    }

    /* renamed from: f */
    public static int m135059f(int i14, int i15) {
        if ((i14 & i15) == i14) {
            return i14;
        }
        throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i14) + ", but only 0x" + Integer.toHexString(i15) + " are allowed");
    }

    @NonNull
    /* renamed from: g */
    public static <T> T m135060g(T t14) {
        t14.getClass();
        return t14;
    }

    @NonNull
    /* renamed from: h */
    public static <T> T m135061h(T t14, @NonNull Object obj) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* renamed from: i */
    public static void m135062i(boolean z14, String str) {
        if (!z14) {
            throw new IllegalStateException(str);
        }
    }
}
