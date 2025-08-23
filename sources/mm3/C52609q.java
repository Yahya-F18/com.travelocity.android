package mm3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;

/* compiled from: Preconditions.java */
/* renamed from: mm3.q */
/* loaded from: classes10.dex */
public final class C52609q {
    /* renamed from: a */
    public static String m165280a(int i14, int i15, String str) {
        if (i14 < 0) {
            return C52615w.m165335c("%s (%s) must not be negative", str, Integer.valueOf(i14));
        }
        if (i15 >= 0) {
            return C52615w.m165335c("%s (%s) must be less than size (%s)", str, Integer.valueOf(i14), Integer.valueOf(i15));
        }
        throw new IllegalArgumentException("negative size: " + i15);
    }

    /* renamed from: b */
    public static String m165281b(int i14, int i15, String str) {
        if (i14 < 0) {
            return C52615w.m165335c("%s (%s) must not be negative", str, Integer.valueOf(i14));
        }
        if (i15 >= 0) {
            return C52615w.m165335c("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i14), Integer.valueOf(i15));
        }
        throw new IllegalArgumentException("negative size: " + i15);
    }

    /* renamed from: c */
    public static String m165282c(int i14, int i15, int i16) {
        return (i14 < 0 || i14 > i16) ? m165281b(i14, i16, "start index") : (i15 < 0 || i15 > i16) ? m165281b(i15, i16, "end index") : C52615w.m165335c("end index (%s) must not be less than start index (%s)", Integer.valueOf(i15), Integer.valueOf(i14));
    }

    /* renamed from: d */
    public static void m165283d(boolean z14) {
        if (!z14) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: e */
    public static void m165284e(boolean z14, Object obj) {
        if (!z14) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* renamed from: f */
    public static void m165285f(boolean z14, String str, char c14) {
        if (!z14) {
            throw new IllegalArgumentException(C52615w.m165335c(str, Character.valueOf(c14)));
        }
    }

    /* renamed from: g */
    public static void m165286g(boolean z14, String str, char c14, Object obj) {
        if (!z14) {
            throw new IllegalArgumentException(C52615w.m165335c(str, Character.valueOf(c14), obj));
        }
    }

    /* renamed from: h */
    public static void m165287h(boolean z14, String str, int i14) {
        if (!z14) {
            throw new IllegalArgumentException(C52615w.m165335c(str, Integer.valueOf(i14)));
        }
    }

    /* renamed from: i */
    public static void m165288i(boolean z14, String str, int i14, int i15) {
        if (!z14) {
            throw new IllegalArgumentException(C52615w.m165335c(str, Integer.valueOf(i14), Integer.valueOf(i15)));
        }
    }

    /* renamed from: j */
    public static void m165289j(boolean z14, String str, int i14, Object obj) {
        if (!z14) {
            throw new IllegalArgumentException(C52615w.m165335c(str, Integer.valueOf(i14), obj));
        }
    }

    /* renamed from: k */
    public static void m165290k(boolean z14, String str, long j14) {
        if (!z14) {
            throw new IllegalArgumentException(C52615w.m165335c(str, Long.valueOf(j14)));
        }
    }

    /* renamed from: l */
    public static void m165291l(boolean z14, String str, Object obj) {
        if (!z14) {
            throw new IllegalArgumentException(C52615w.m165335c(str, obj));
        }
    }

    /* renamed from: m */
    public static void m165292m(boolean z14, String str, Object obj, Object obj2) {
        if (!z14) {
            throw new IllegalArgumentException(C52615w.m165335c(str, obj, obj2));
        }
    }

    /* renamed from: n */
    public static void m165293n(boolean z14, String str, Object obj, Object obj2, Object obj3) {
        if (!z14) {
            throw new IllegalArgumentException(C52615w.m165335c(str, obj, obj2, obj3));
        }
    }

    /* renamed from: o */
    public static int m165294o(int i14, int i15) {
        return m165295p(i14, i15, LocalStatePropertyMutation.JSON_PROPERTY_INDEX);
    }

    /* renamed from: p */
    public static int m165295p(int i14, int i15, String str) {
        if (i14 < 0 || i14 >= i15) {
            throw new IndexOutOfBoundsException(m165280a(i14, i15, str));
        }
        return i14;
    }

    /* renamed from: q */
    public static <T> T m165296q(T t14) {
        t14.getClass();
        return t14;
    }

    /* renamed from: r */
    public static <T> T m165297r(T t14, Object obj) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* renamed from: s */
    public static <T> T m165298s(T t14, String str, Object obj) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(C52615w.m165335c(str, obj));
    }

    /* renamed from: t */
    public static int m165299t(int i14, int i15) {
        return m165300u(i14, i15, LocalStatePropertyMutation.JSON_PROPERTY_INDEX);
    }

    /* renamed from: u */
    public static int m165300u(int i14, int i15, String str) {
        if (i14 < 0 || i14 > i15) {
            throw new IndexOutOfBoundsException(m165281b(i14, i15, str));
        }
        return i14;
    }

    /* renamed from: v */
    public static void m165301v(int i14, int i15, int i16) {
        if (i14 < 0 || i15 < i14 || i15 > i16) {
            throw new IndexOutOfBoundsException(m165282c(i14, i15, i16));
        }
    }

    /* renamed from: w */
    public static void m165302w(boolean z14) {
        if (!z14) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: x */
    public static void m165303x(boolean z14, Object obj) {
        if (!z14) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* renamed from: y */
    public static void m165304y(boolean z14, String str, int i14) {
        if (!z14) {
            throw new IllegalStateException(C52615w.m165335c(str, Integer.valueOf(i14)));
        }
    }

    /* renamed from: z */
    public static void m165305z(boolean z14, String str, Object obj) {
        if (!z14) {
            throw new IllegalStateException(C52615w.m165335c(str, obj));
        }
    }
}
