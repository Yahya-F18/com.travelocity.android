package ij3;

import java.io.Serializable;
import kj3.AbstractC40607m;
import pj3.C60347h;
import pj3.C60353k;
import pj3.C60356n;

/* compiled from: PropertyNamingStrategy.java */
/* renamed from: ij3.x */
/* loaded from: classes10.dex */
public class C34835x implements Serializable {

    /* renamed from: d */
    @Deprecated
    public static final C34835x f132511d = new C34835x();

    /* renamed from: e */
    @Deprecated
    public static final C34835x f132512e;

    /* renamed from: f */
    @Deprecated
    public static final C34835x f132513f;

    /* renamed from: g */
    @Deprecated
    public static final C34835x f132514g;

    /* renamed from: h */
    @Deprecated
    public static final C34835x f132515h;

    /* renamed from: i */
    @Deprecated
    public static final C34835x f132516i;

    /* renamed from: j */
    @Deprecated
    public static final C34835x f132517j;

    /* renamed from: k */
    @Deprecated
    public static final C34835x f132518k;
    private static final long serialVersionUID = 2;

    /* compiled from: PropertyNamingStrategy.java */
    @Deprecated
    /* renamed from: ij3.x$a */
    public static class a extends d {
        @Override // ij3.C34835x.d
        /* renamed from: e */
        public String mo104200e(String str) {
            return d.m104201f(str, '-');
        }
    }

    /* compiled from: PropertyNamingStrategy.java */
    @Deprecated
    /* renamed from: ij3.x$b */
    public static class b extends d {
        @Override // ij3.C34835x.d
        /* renamed from: e */
        public String mo104200e(String str) {
            return str.toLowerCase();
        }
    }

    /* compiled from: PropertyNamingStrategy.java */
    @Deprecated
    /* renamed from: ij3.x$c */
    public static class c extends d {
        @Override // ij3.C34835x.d
        /* renamed from: e */
        public String mo104200e(String str) {
            return d.m104201f(str, '.');
        }
    }

    /* compiled from: PropertyNamingStrategy.java */
    @Deprecated
    /* renamed from: ij3.x$d */
    public static abstract class d extends C34835x {
        /* renamed from: f */
        public static String m104201f(String str, char c14) {
            int length;
            if (str == null || (length = str.length()) == 0) {
                return str;
            }
            StringBuilder sb4 = new StringBuilder((length >> 1) + length);
            int i14 = 0;
            for (int i15 = 0; i15 < length; i15++) {
                char cCharAt = str.charAt(i15);
                char lowerCase = Character.toLowerCase(cCharAt);
                if (lowerCase == cCharAt) {
                    if (i14 > 1) {
                        sb4.insert(sb4.length() - 1, c14);
                    }
                    i14 = 0;
                } else {
                    if (i14 == 0 && i15 > 0) {
                        sb4.append(c14);
                    }
                    i14++;
                }
                sb4.append(lowerCase);
            }
            return sb4.toString();
        }

        @Override // ij3.C34835x
        /* renamed from: a */
        public String mo104196a(AbstractC40607m<?> abstractC40607m, C60356n c60356n, String str) {
            return mo104200e(str);
        }

        @Override // ij3.C34835x
        /* renamed from: b */
        public String mo104197b(AbstractC40607m<?> abstractC40607m, C60347h c60347h, String str) {
            return mo104200e(str);
        }

        @Override // ij3.C34835x
        /* renamed from: c */
        public String mo104198c(AbstractC40607m<?> abstractC40607m, C60353k c60353k, String str) {
            return mo104200e(str);
        }

        @Override // ij3.C34835x
        /* renamed from: d */
        public String mo104199d(AbstractC40607m<?> abstractC40607m, C60353k c60353k, String str) {
            return mo104200e(str);
        }

        /* renamed from: e */
        public abstract String mo104200e(String str);
    }

    /* compiled from: PropertyNamingStrategy.java */
    @Deprecated
    /* renamed from: ij3.x$e */
    public static class e extends d {
        @Override // ij3.C34835x.d
        /* renamed from: e */
        public String mo104200e(String str) {
            if (str == null) {
                return str;
            }
            int length = str.length();
            StringBuilder sb4 = new StringBuilder(length * 2);
            int i14 = 0;
            boolean z14 = false;
            for (int i15 = 0; i15 < length; i15++) {
                char cCharAt = str.charAt(i15);
                if (i15 > 0 || cCharAt != '_') {
                    if (Character.isUpperCase(cCharAt)) {
                        if (!z14 && i14 > 0 && sb4.charAt(i14 - 1) != '_') {
                            sb4.append('_');
                            i14++;
                        }
                        cCharAt = Character.toLowerCase(cCharAt);
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    sb4.append(cCharAt);
                    i14++;
                }
            }
            return i14 > 0 ? sb4.toString() : str;
        }
    }

    /* compiled from: PropertyNamingStrategy.java */
    @Deprecated
    /* renamed from: ij3.x$f */
    public static class f extends d {
        @Override // ij3.C34835x.d
        /* renamed from: e */
        public String mo104200e(String str) {
            char cCharAt;
            char upperCase;
            if (str == null || str.isEmpty() || cCharAt == (upperCase = Character.toUpperCase((cCharAt = str.charAt(0))))) {
                return str;
            }
            StringBuilder sb4 = new StringBuilder(str);
            sb4.setCharAt(0, upperCase);
            return sb4.toString();
        }
    }

    static {
        f fVar = new f();
        f132512e = fVar;
        e eVar = new e();
        f132513f = eVar;
        f132514g = new b();
        f132515h = new a();
        f132516i = new c();
        f132517j = eVar;
        f132518k = fVar;
    }

    /* renamed from: a */
    public String mo104196a(AbstractC40607m<?> abstractC40607m, C60356n c60356n, String str) {
        return str;
    }

    /* renamed from: b */
    public String mo104197b(AbstractC40607m<?> abstractC40607m, C60347h c60347h, String str) {
        return str;
    }

    /* renamed from: c */
    public String mo104198c(AbstractC40607m<?> abstractC40607m, C60353k c60353k, String str) {
        return str;
    }

    /* renamed from: d */
    public String mo104199d(AbstractC40607m<?> abstractC40607m, C60353k c60353k, String str) {
        return str;
    }
}
