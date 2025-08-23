package kq3;

/* compiled from: MaskUtil.java */
/* renamed from: kq3.d */
/* loaded from: classes11.dex */
public final class C41559d {
    /* renamed from: a */
    public static int m130993a(C41557b c41557b) {
        return m130994b(c41557b, true) + m130994b(c41557b, false);
    }

    /* renamed from: b */
    public static int m130994b(C41557b c41557b, boolean z14) {
        int iM130967d = z14 ? c41557b.m130967d() : c41557b.m130968e();
        int iM130968e = z14 ? c41557b.m130968e() : c41557b.m130967d();
        byte[][] bArrM130966c = c41557b.m130966c();
        int i14 = 0;
        for (int i15 = 0; i15 < iM130967d; i15++) {
            byte b14 = -1;
            int i16 = 0;
            for (int i17 = 0; i17 < iM130968e; i17++) {
                byte b15 = z14 ? bArrM130966c[i15][i17] : bArrM130966c[i17][i15];
                if (b15 == b14) {
                    i16++;
                } else {
                    if (i16 >= 5) {
                        i14 += i16 - 2;
                    }
                    i16 = 1;
                    b14 = b15;
                }
            }
            if (i16 >= 5) {
                i14 += i16 - 2;
            }
        }
        return i14;
    }

    /* renamed from: c */
    public static int m130995c(C41557b c41557b) {
        byte[][] bArrM130966c = c41557b.m130966c();
        int iM130968e = c41557b.m130968e();
        int iM130967d = c41557b.m130967d();
        int i14 = 0;
        for (int i15 = 0; i15 < iM130967d - 1; i15++) {
            byte[] bArr = bArrM130966c[i15];
            int i16 = 0;
            while (i16 < iM130968e - 1) {
                byte b14 = bArr[i16];
                int i17 = i16 + 1;
                if (b14 == bArr[i17]) {
                    byte[] bArr2 = bArrM130966c[i15 + 1];
                    if (b14 == bArr2[i16] && b14 == bArr2[i17]) {
                        i14++;
                    }
                }
                i16 = i17;
            }
        }
        return i14 * 3;
    }

    /* renamed from: d */
    public static int m130996d(C41557b c41557b) {
        byte[][] bArrM130966c = c41557b.m130966c();
        int iM130968e = c41557b.m130968e();
        int iM130967d = c41557b.m130967d();
        int i14 = 0;
        for (int i15 = 0; i15 < iM130967d; i15++) {
            for (int i16 = 0; i16 < iM130968e; i16++) {
                byte[] bArr = bArrM130966c[i15];
                int i17 = i16 + 6;
                if (i17 < iM130968e && bArr[i16] == 1 && bArr[i16 + 1] == 0 && bArr[i16 + 2] == 1 && bArr[i16 + 3] == 1 && bArr[i16 + 4] == 1 && bArr[i16 + 5] == 0 && bArr[i17] == 1 && (m130999g(bArr, i16 - 4, i16) || m130999g(bArr, i16 + 7, i16 + 11))) {
                    i14++;
                }
                int i18 = i15 + 6;
                if (i18 < iM130967d && bArrM130966c[i15][i16] == 1 && bArrM130966c[i15 + 1][i16] == 0 && bArrM130966c[i15 + 2][i16] == 1 && bArrM130966c[i15 + 3][i16] == 1 && bArrM130966c[i15 + 4][i16] == 1 && bArrM130966c[i15 + 5][i16] == 0 && bArrM130966c[i18][i16] == 1 && (m131000h(bArrM130966c, i16, i15 - 4, i15) || m131000h(bArrM130966c, i16, i15 + 7, i15 + 11))) {
                    i14++;
                }
            }
        }
        return i14 * 40;
    }

    /* renamed from: e */
    public static int m130997e(C41557b c41557b) {
        byte[][] bArrM130966c = c41557b.m130966c();
        int iM130968e = c41557b.m130968e();
        int iM130967d = c41557b.m130967d();
        int i14 = 0;
        for (int i15 = 0; i15 < iM130967d; i15++) {
            byte[] bArr = bArrM130966c[i15];
            for (int i16 = 0; i16 < iM130968e; i16++) {
                if (bArr[i16] == 1) {
                    i14++;
                }
            }
        }
        int iM130967d2 = c41557b.m130967d() * c41557b.m130968e();
        return ((Math.abs((i14 << 1) - iM130967d2) * 10) / iM130967d2) * 10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d A[RETURN] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m130998f(int r1, int r2, int r3) {
        /*
            r0 = 1
            switch(r1) {
                case 0: goto L30;
                case 1: goto L31;
                case 2: goto L38;
                case 3: goto L34;
                case 4: goto L2c;
                case 5: goto L25;
                case 6: goto L1e;
                case 7: goto L14;
                default: goto L4;
            }
        L4:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Invalid mask pattern: "
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r1 = r3.concat(r1)
            r2.<init>(r1)
            throw r2
        L14:
            int r1 = r3 * r2
            int r1 = r1 % 3
            int r3 = r3 + r2
            r2 = r3 & 1
            int r1 = r1 + r2
        L1c:
            r1 = r1 & r0
            goto L3a
        L1e:
            int r3 = r3 * r2
            r1 = r3 & 1
            int r3 = r3 % 3
            int r1 = r1 + r3
            goto L1c
        L25:
            int r3 = r3 * r2
            r1 = r3 & 1
            int r3 = r3 % 3
            int r1 = r1 + r3
            goto L3a
        L2c:
            int r3 = r3 / 2
            int r2 = r2 / 3
        L30:
            int r3 = r3 + r2
        L31:
            r1 = r3 & 1
            goto L3a
        L34:
            int r3 = r3 + r2
            int r1 = r3 % 3
            goto L3a
        L38:
            int r1 = r2 % 3
        L3a:
            if (r1 != 0) goto L3d
            return r0
        L3d:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kq3.C41559d.m130998f(int, int, int):boolean");
    }

    /* renamed from: g */
    public static boolean m130999g(byte[] bArr, int i14, int i15) {
        int iMin = Math.min(i15, bArr.length);
        for (int iMax = Math.max(i14, 0); iMax < iMin; iMax++) {
            if (bArr[iMax] == 1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public static boolean m131000h(byte[][] bArr, int i14, int i15, int i16) {
        int iMin = Math.min(i16, bArr.length);
        for (int iMax = Math.max(i15, 0); iMax < iMin; iMax++) {
            if (bArr[iMax][i14] == 1) {
                return false;
            }
        }
        return true;
    }
}
