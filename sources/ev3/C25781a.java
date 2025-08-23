package ev3;

/* compiled from: Utf8.java */
/* renamed from: ev3.a */
/* loaded from: classes11.dex */
public final class C25781a {
    /* renamed from: a */
    public static int m76545a(int i14) {
        if (i14 > -12) {
            return -1;
        }
        return i14;
    }

    /* renamed from: b */
    public static int m76546b(int i14, int i15) {
        if (i14 > -12 || i15 > -65) {
            return -1;
        }
        return i14 ^ (i15 << 8);
    }

    /* renamed from: c */
    public static int m76547c(int i14, int i15, int i16) {
        if (i14 > -12 || i15 > -65 || i16 > -65) {
            return -1;
        }
        return (i14 ^ (i15 << 8)) ^ (i16 << 16);
    }

    /* renamed from: d */
    public static int m76548d(byte[] bArr, int i14, int i15) {
        byte b14 = bArr[i14 - 1];
        int i16 = i15 - i14;
        if (i16 == 0) {
            return m76545a(b14);
        }
        if (i16 == 1) {
            return m76546b(b14, bArr[i14]);
        }
        if (i16 == 2) {
            return m76547c(b14, bArr[i14], bArr[i14 + 1]);
        }
        throw new AssertionError();
    }

    /* renamed from: e */
    public static boolean m76549e(byte[] bArr) {
        return m76550f(bArr, 0, bArr.length);
    }

    /* renamed from: f */
    public static boolean m76550f(byte[] bArr, int i14, int i15) {
        return m76552h(bArr, i14, i15) == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
    
        if (r7[r8] > (-65)) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
    
        if (r7[r8] > (-65)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
    
        if (r7[r6] > (-65)) goto L53;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m76551g(int r6, byte[] r7, int r8, int r9) {
        /*
            if (r6 == 0) goto L86
            if (r8 < r9) goto L5
            return r6
        L5:
            byte r0 = (byte) r6
            r1 = -32
            r2 = -1
            r3 = -65
            if (r0 >= r1) goto L1c
            r6 = -62
            if (r0 < r6) goto L1b
            int r6 = r8 + 1
            r8 = r7[r8]
            if (r8 <= r3) goto L18
            goto L1b
        L18:
            r8 = r6
            goto L86
        L1b:
            return r2
        L1c:
            r4 = -16
            if (r0 >= r4) goto L49
            int r6 = r6 >> 8
            int r6 = ~r6
            byte r6 = (byte) r6
            if (r6 != 0) goto L34
            int r6 = r8 + 1
            r8 = r7[r8]
            if (r6 < r9) goto L31
            int r6 = m76546b(r0, r8)
            return r6
        L31:
            r5 = r8
            r8 = r6
            r6 = r5
        L34:
            if (r6 > r3) goto L48
            r4 = -96
            if (r0 != r1) goto L3c
            if (r6 < r4) goto L48
        L3c:
            r1 = -19
            if (r0 != r1) goto L42
            if (r6 >= r4) goto L48
        L42:
            int r6 = r8 + 1
            r8 = r7[r8]
            if (r8 <= r3) goto L18
        L48:
            return r2
        L49:
            int r1 = r6 >> 8
            int r1 = ~r1
            byte r1 = (byte) r1
            if (r1 != 0) goto L5c
            int r6 = r8 + 1
            r1 = r7[r8]
            if (r6 < r9) goto L5a
            int r6 = m76546b(r0, r1)
            return r6
        L5a:
            r8 = 0
            goto L62
        L5c:
            int r6 = r6 >> 16
            byte r6 = (byte) r6
            r5 = r8
            r8 = r6
            r6 = r5
        L62:
            if (r8 != 0) goto L72
            int r8 = r6 + 1
            r6 = r7[r6]
            if (r8 < r9) goto L6f
            int r6 = m76547c(r0, r1, r6)
            return r6
        L6f:
            r5 = r8
            r8 = r6
            r6 = r5
        L72:
            if (r1 > r3) goto L85
            int r0 = r0 << 28
            int r1 = r1 + 112
            int r0 = r0 + r1
            int r0 = r0 >> 30
            if (r0 != 0) goto L85
            if (r8 > r3) goto L85
            int r8 = r6 + 1
            r6 = r7[r6]
            if (r6 <= r3) goto L86
        L85:
            return r2
        L86:
            int r6 = m76552h(r7, r8, r9)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ev3.C25781a.m76551g(int, byte[], int, int):int");
    }

    /* renamed from: h */
    public static int m76552h(byte[] bArr, int i14, int i15) {
        while (i14 < i15 && bArr[i14] >= 0) {
            i14++;
        }
        if (i14 >= i15) {
            return 0;
        }
        return m76553i(bArr, i14, i15);
    }

    /* renamed from: i */
    public static int m76553i(byte[] bArr, int i14, int i15) {
        while (i14 < i15) {
            int i16 = i14 + 1;
            byte b14 = bArr[i14];
            if (b14 < 0) {
                if (b14 < -32) {
                    if (i16 >= i15) {
                        return b14;
                    }
                    if (b14 >= -62) {
                        i14 += 2;
                        if (bArr[i16] > -65) {
                        }
                    }
                    return -1;
                }
                if (b14 >= -16) {
                    if (i16 >= i15 - 2) {
                        return m76548d(bArr, i16, i15);
                    }
                    int i17 = i14 + 2;
                    byte b15 = bArr[i16];
                    if (b15 <= -65 && (((b14 << 28) + (b15 + 112)) >> 30) == 0) {
                        int i18 = i14 + 3;
                        if (bArr[i17] <= -65) {
                            i14 += 4;
                            if (bArr[i18] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i16 >= i15 - 1) {
                    return m76548d(bArr, i16, i15);
                }
                int i19 = i14 + 2;
                byte b16 = bArr[i16];
                if (b16 <= -65 && ((b14 != -32 || b16 >= -96) && (b14 != -19 || b16 < -96))) {
                    i14 += 3;
                    if (bArr[i19] > -65) {
                    }
                }
                return -1;
            }
            i14 = i16;
        }
        return 0;
    }
}
