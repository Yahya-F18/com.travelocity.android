package mm3;

import java.util.Locale;

/* compiled from: Platform.java */
/* renamed from: mm3.p */
/* loaded from: classes10.dex */
public final class C52608p {

    /* renamed from: a */
    public static final InterfaceC52607o f210608a = m165277c();

    /* compiled from: Platform.java */
    /* renamed from: mm3.p$b */
    public static final class b implements InterfaceC52607o {
        public b() {
        }
    }

    /* renamed from: a */
    public static String m165275a(String str) {
        if (m165279e(str)) {
            return null;
        }
        return str;
    }

    /* renamed from: b */
    public static String m165276b(double d14) {
        return String.format(Locale.ROOT, "%.4g", Double.valueOf(d14));
    }

    /* renamed from: c */
    public static InterfaceC52607o m165277c() {
        return new b();
    }

    /* renamed from: d */
    public static String m165278d(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: e */
    public static boolean m165279e(String str) {
        return str == null || str.isEmpty();
    }
}
