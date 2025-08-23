package fr3;

/* compiled from: HeaderParser.java */
/* renamed from: fr3.d */
/* loaded from: classes11.dex */
public final class C27925d {
    /* renamed from: a */
    public static int m83131a(String str, int i14) throws NumberFormatException {
        try {
            long j14 = Long.parseLong(str);
            if (j14 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j14 < 0) {
                return 0;
            }
            return (int) j14;
        } catch (NumberFormatException unused) {
            return i14;
        }
    }

    /* renamed from: b */
    public static int m83132b(String str, int i14, String str2) {
        while (i14 < str.length() && str2.indexOf(str.charAt(i14)) == -1) {
            i14++;
        }
        return i14;
    }

    /* renamed from: c */
    public static int m83133c(String str, int i14) {
        char cCharAt;
        while (i14 < str.length() && ((cCharAt = str.charAt(i14)) == ' ' || cCharAt == '\t')) {
            i14++;
        }
        return i14;
    }
}
