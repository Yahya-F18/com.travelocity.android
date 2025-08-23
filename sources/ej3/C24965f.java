package ej3;

import com.expedia.bookings.data.SuggestionResultType;
import hj3.C32259c;
import java.util.Arrays;
import okio.Utf8;

/* compiled from: JsonStringEncoder.java */
/* renamed from: ej3.f */
/* loaded from: classes9.dex */
public final class C24965f {

    /* renamed from: a */
    public static final char[] f89810a = C24961b.m74134d();

    /* renamed from: b */
    public static final byte[] f89811b = C24961b.m74133c();

    /* renamed from: c */
    public static final C24965f f89812c = new C24965f();

    /* renamed from: d */
    public static int m74183d(int i14, int i15) {
        if (i15 >= 56320 && i15 <= 57343) {
            return ((i14 - 55296) << 10) + 65536 + (i15 - Utf8.LOG_SURROGATE_HEADER);
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i14) + ", second 0x" + Integer.toHexString(i15) + "; illegal combination");
    }

    /* renamed from: e */
    public static void m74184e(int i14) {
        throw new IllegalArgumentException(C24972m.m74240c(i14));
    }

    /* renamed from: f */
    public static int m74185f(int i14) {
        return Math.min(Math.max(24, i14 + 6 + (i14 >> 1)), 32000);
    }

    /* renamed from: g */
    public static int m74186g(int i14) {
        return Math.min(Math.max(16, i14 + Math.min((i14 >> 3) + 6, 1000)), 32000);
    }

    /* renamed from: j */
    public static C24965f m74187j() {
        return f89812c;
    }

    /* renamed from: a */
    public final int m74188a(int i14, int i15, C32259c c32259c, int i16) {
        c32259c.m95549s(i16);
        c32259c.m95540b(92);
        if (i15 < 0) {
            c32259c.m95540b(117);
            if (i14 > 255) {
                byte[] bArr = f89811b;
                c32259c.m95540b(bArr[i14 >> 12]);
                c32259c.m95540b(bArr[(i14 >> 8) & 15]);
                i14 &= SuggestionResultType.REGION;
            } else {
                c32259c.m95540b(48);
                c32259c.m95540b(48);
            }
            byte[] bArr2 = f89811b;
            c32259c.m95540b(bArr2[i14 >> 4]);
            c32259c.m95540b(bArr2[i14 & 15]);
        } else {
            c32259c.m95540b((byte) i15);
        }
        return c32259c.m95546l();
    }

    /* renamed from: b */
    public final int m74189b(int i14, char[] cArr) {
        cArr[1] = (char) i14;
        return 2;
    }

    /* renamed from: c */
    public final int m74190c(int i14, char[] cArr) {
        cArr[1] = 'u';
        char[] cArr2 = f89810a;
        cArr[4] = cArr2[i14 >> 4];
        cArr[5] = cArr2[i14 & 15];
        return 6;
    }

    /* renamed from: h */
    public final char[] m74191h() {
        return new char[]{'\\', 0, '0', '0', 0, 0};
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8 A[SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] m74192i(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ej3.C24965f.m74192i(java.lang.String):byte[]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        r9 = r7 + 1;
        r7 = r13.charAt(r7);
        r10 = r2[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (r10 >= 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        r7 = m74190c(r7, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        r7 = m74189b(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        r10 = r8 + r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        if (r10 <= r1.length) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        r10 = r1.length - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        if (r10 <= 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        java.lang.System.arraycopy(r6, 0, r1, r8, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r5 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        r5 = hj3.C32271o.m95567q(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        r1 = r5.m95587p();
        r7 = r7 - r10;
        java.lang.System.arraycopy(r6, r10, r1, 0, r7);
        r8 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
    
        java.lang.System.arraycopy(r6, 0, r1, r8, r7);
        r8 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        if (r6 != null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        r6 = m74191h();
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public char[] m74193k(java.lang.String r13) {
        /*
            r12 = this;
            int r0 = r13.length()
            int r1 = m74186g(r0)
            char[] r1 = new char[r1]
            int[] r2 = ej3.C24961b.m74135e()
            int r3 = r2.length
            r4 = 0
            r5 = 0
            r7 = r4
            r8 = r7
            r6 = r5
        L14:
            if (r7 >= r0) goto L75
        L16:
            char r9 = r13.charAt(r7)
            if (r9 >= r3) goto L5b
            r10 = r2[r9]
            if (r10 == 0) goto L5b
            if (r6 != 0) goto L26
            char[] r6 = r12.m74191h()
        L26:
            int r9 = r7 + 1
            char r7 = r13.charAt(r7)
            r10 = r2[r7]
            if (r10 >= 0) goto L35
            int r7 = r12.m74190c(r7, r6)
            goto L39
        L35:
            int r7 = r12.m74189b(r10, r6)
        L39:
            int r10 = r8 + r7
            int r11 = r1.length
            if (r10 <= r11) goto L55
            int r10 = r1.length
            int r10 = r10 - r8
            if (r10 <= 0) goto L45
            java.lang.System.arraycopy(r6, r4, r1, r8, r10)
        L45:
            if (r5 != 0) goto L4b
            hj3.o r5 = hj3.C32271o.m95567q(r1)
        L4b:
            char[] r1 = r5.m95587p()
            int r7 = r7 - r10
            java.lang.System.arraycopy(r6, r10, r1, r4, r7)
            r8 = r7
            goto L59
        L55:
            java.lang.System.arraycopy(r6, r4, r1, r8, r7)
            r8 = r10
        L59:
            r7 = r9
            goto L14
        L5b:
            int r10 = r1.length
            if (r8 < r10) goto L69
            if (r5 != 0) goto L64
            hj3.o r5 = hj3.C32271o.m95567q(r1)
        L64:
            char[] r1 = r5.m95587p()
            r8 = r4
        L69:
            int r10 = r8 + 1
            r1[r8] = r9
            int r7 = r7 + 1
            if (r7 < r0) goto L73
            r8 = r10
            goto L75
        L73:
            r8 = r10
            goto L16
        L75:
            if (r5 != 0) goto L7c
            char[] r12 = java.util.Arrays.copyOfRange(r1, r4, r8)
            return r12
        L7c:
            r5.m95569B(r8)
            char[] r12 = r5.m95578g()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ej3.C24965f.m74193k(java.lang.String):char[]");
    }

    /* renamed from: l */
    public byte[] m74194l(String str) {
        int i14;
        int i15;
        int i16;
        int length = str.length();
        byte[] bArrM95544f = new byte[m74185f(length)];
        C32259c c32259cM95538g = null;
        int i17 = 0;
        int iM74188a = 0;
        loop0: while (true) {
            if (i17 >= length) {
                break;
            }
            int[] iArrM74135e = C24961b.m74135e();
            while (true) {
                char cCharAt = str.charAt(i17);
                if (cCharAt > 127 || iArrM74135e[cCharAt] != 0) {
                    break;
                }
                if (iM74188a >= bArrM95544f.length) {
                    if (c32259cM95538g == null) {
                        c32259cM95538g = C32259c.m95538g(bArrM95544f, iM74188a);
                    }
                    bArrM95544f = c32259cM95538g.m95544f();
                    iM74188a = 0;
                }
                int i18 = iM74188a + 1;
                bArrM95544f[iM74188a] = (byte) cCharAt;
                i17++;
                if (i17 >= length) {
                    iM74188a = i18;
                    break loop0;
                }
                iM74188a = i18;
            }
            if (c32259cM95538g == null) {
                c32259cM95538g = C32259c.m95538g(bArrM95544f, iM74188a);
            }
            if (iM74188a >= bArrM95544f.length) {
                bArrM95544f = c32259cM95538g.m95544f();
                iM74188a = 0;
            }
            int i19 = i17 + 1;
            char cCharAt2 = str.charAt(i17);
            if (cCharAt2 <= 127) {
                iM74188a = m74188a(cCharAt2, iArrM74135e[cCharAt2], c32259cM95538g, iM74188a);
                bArrM95544f = c32259cM95538g.m95545h();
            } else {
                if (cCharAt2 <= 2047) {
                    i16 = iM74188a + 1;
                    bArrM95544f[iM74188a] = (byte) ((cCharAt2 >> 6) | 192);
                    i15 = (cCharAt2 & '?') | 128;
                } else {
                    if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                        int i24 = iM74188a + 1;
                        bArrM95544f[iM74188a] = (byte) ((cCharAt2 >> '\f') | 224);
                        if (i24 >= bArrM95544f.length) {
                            bArrM95544f = c32259cM95538g.m95544f();
                            i24 = 0;
                        }
                        bArrM95544f[i24] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                        i14 = i24 + 1;
                        i15 = (cCharAt2 & '?') | 128;
                    } else {
                        if (cCharAt2 > 56319) {
                            m74184e(cCharAt2);
                        }
                        if (i19 >= length) {
                            m74184e(cCharAt2);
                        }
                        int i25 = i17 + 2;
                        int iM74183d = m74183d(cCharAt2, str.charAt(i19));
                        if (iM74183d > 1114111) {
                            m74184e(iM74183d);
                        }
                        int i26 = iM74188a + 1;
                        bArrM95544f[iM74188a] = (byte) ((iM74183d >> 18) | 240);
                        if (i26 >= bArrM95544f.length) {
                            bArrM95544f = c32259cM95538g.m95544f();
                            i26 = 0;
                        }
                        int i27 = i26 + 1;
                        bArrM95544f[i26] = (byte) (((iM74183d >> 12) & 63) | 128);
                        if (i27 >= bArrM95544f.length) {
                            bArrM95544f = c32259cM95538g.m95544f();
                            i27 = 0;
                        }
                        int i28 = i27 + 1;
                        bArrM95544f[i27] = (byte) (((iM74183d >> 6) & 63) | 128);
                        i15 = (iM74183d & 63) | 128;
                        i14 = i28;
                        i19 = i25;
                    }
                    i16 = i14;
                }
                if (i16 >= bArrM95544f.length) {
                    bArrM95544f = c32259cM95538g.m95544f();
                    i16 = 0;
                }
                bArrM95544f[i16] = (byte) i15;
                iM74188a = i16 + 1;
            }
            i17 = i19;
        }
        return c32259cM95538g == null ? Arrays.copyOfRange(bArrM95544f, 0, iM74188a) : c32259cM95538g.m95543e(iM74188a);
    }
}
