package fq3;

/* compiled from: CodaBarWriter.java */
/* renamed from: fq3.b */
/* loaded from: classes11.dex */
public final class C27888b extends AbstractC27900n {

    /* renamed from: a */
    public static final char[] f103259a;

    /* renamed from: b */
    public static final char[] f103260b = {'T', 'N', '*', 'E'};

    /* renamed from: c */
    public static final char[] f103261c = {'/', ':', '+', '.'};

    /* renamed from: d */
    public static final char f103262d;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f103259a = cArr;
        f103262d = cArr[0];
    }

    @Override // fq3.AbstractC27900n
    /* renamed from: c */
    public boolean[] mo83083c(String str) {
        int i14;
        if (str.length() < 2) {
            StringBuilder sb4 = new StringBuilder();
            char c14 = f103262d;
            sb4.append(c14);
            sb4.append(str);
            sb4.append(c14);
            str = sb4.toString();
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = f103259a;
            boolean zM83082a = C27887a.m83082a(cArr, upperCase);
            boolean zM83082a2 = C27887a.m83082a(cArr, upperCase2);
            char[] cArr2 = f103260b;
            boolean zM83082a3 = C27887a.m83082a(cArr2, upperCase);
            boolean zM83082a4 = C27887a.m83082a(cArr2, upperCase2);
            if (zM83082a) {
                if (!zM83082a2) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
            } else if (!zM83082a3) {
                if (zM83082a2 || zM83082a4) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
                StringBuilder sb5 = new StringBuilder();
                char c15 = f103262d;
                sb5.append(c15);
                sb5.append(str);
                sb5.append(c15);
                str = sb5.toString();
            } else if (!zM83082a4) {
                throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
            }
        }
        int i15 = 20;
        for (int i16 = 1; i16 < str.length() - 1; i16++) {
            if (Character.isDigit(str.charAt(i16)) || str.charAt(i16) == '-' || str.charAt(i16) == '$') {
                i15 += 9;
            } else {
                if (!C27887a.m83082a(f103261c, str.charAt(i16))) {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i16) + '\'');
                }
                i15 += 10;
            }
        }
        boolean[] zArr = new boolean[i15 + (str.length() - 1)];
        int i17 = 0;
        for (int i18 = 0; i18 < str.length(); i18++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i18));
            if (i18 == 0 || i18 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = 'D';
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i19 = 0;
            while (true) {
                char[] cArr3 = C27887a.f103256a;
                if (i19 >= cArr3.length) {
                    i14 = 0;
                    break;
                }
                if (upperCase3 == cArr3[i19]) {
                    i14 = C27887a.f103257b[i19];
                    break;
                }
                i19++;
            }
            int i24 = 0;
            int i25 = 0;
            boolean z14 = true;
            while (i24 < 7) {
                zArr[i17] = z14;
                i17++;
                if (((i14 >> (6 - i24)) & 1) == 0 || i25 == 1) {
                    z14 = !z14;
                    i24++;
                    i25 = 0;
                } else {
                    i25++;
                }
            }
            if (i18 < str.length() - 1) {
                zArr[i17] = false;
                i17++;
            }
        }
        return zArr;
    }
}
