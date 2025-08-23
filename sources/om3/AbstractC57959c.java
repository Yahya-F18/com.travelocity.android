package om3;

/* compiled from: CharEscaper.java */
/* renamed from: om3.c */
/* loaded from: classes10.dex */
public abstract class AbstractC57959c extends AbstractC57961e {
    /* renamed from: d */
    public static char[] m181259d(char[] cArr, int i14, int i15) {
        if (i15 < 0) {
            throw new AssertionError("Cannot increase internal buffer any further");
        }
        char[] cArr2 = new char[i15];
        if (i14 > 0) {
            System.arraycopy(cArr, 0, cArr2, 0, i14);
        }
        return cArr2;
    }

    /* renamed from: b */
    public abstract char[] mo181254b(char c14);

    /* renamed from: c */
    public final String m181260c(String str, int i14) {
        int length = str.length();
        char[] cArrM181265a = C57963g.m181265a();
        int length2 = cArrM181265a.length;
        int i15 = 0;
        int i16 = 0;
        while (i14 < length) {
            char[] cArrMo181254b = mo181254b(str.charAt(i14));
            if (cArrMo181254b != null) {
                int length3 = cArrMo181254b.length;
                int i17 = i14 - i15;
                int i18 = i16 + i17;
                int i19 = i18 + length3;
                if (length2 < i19) {
                    length2 = ((length - i14) * 2) + i19;
                    cArrM181265a = m181259d(cArrM181265a, i16, length2);
                }
                if (i17 > 0) {
                    str.getChars(i15, i14, cArrM181265a, i16);
                    i16 = i18;
                }
                if (length3 > 0) {
                    System.arraycopy(cArrMo181254b, 0, cArrM181265a, i16, length3);
                    i16 += length3;
                }
                i15 = i14 + 1;
            }
            i14++;
        }
        int i24 = length - i15;
        if (i24 > 0) {
            int i25 = i24 + i16;
            if (length2 < i25) {
                cArrM181265a = m181259d(cArrM181265a, i16, i25);
            }
            str.getChars(i15, length, cArrM181265a, i16);
            i16 = i25;
        }
        return new String(cArrM181265a, 0, i16);
    }
}
