package io.branch.referral;

import java.io.UnsupportedEncodingException;

/* compiled from: Base64.java */
/* renamed from: io.branch.referral.b */
/* loaded from: classes11.dex */
public class C35120b {

    /* compiled from: Base64.java */
    /* renamed from: io.branch.referral.b$a */
    public static abstract class a {

        /* renamed from: a */
        public byte[] f133651a;

        /* renamed from: b */
        public int f133652b;
    }

    /* compiled from: Base64.java */
    /* renamed from: io.branch.referral.b$b */
    public static class b extends a {

        /* renamed from: f */
        public static final int[] f133653f = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: g */
        public static final int[] f133654g = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: c */
        public int f133655c;

        /* renamed from: d */
        public int f133656d;

        /* renamed from: e */
        public final int[] f133657e;

        public b(int i14, byte[] bArr) {
            this.f133651a = bArr;
            this.f133657e = (i14 & 8) == 0 ? f133653f : f133654g;
            this.f133655c = 0;
            this.f133656d = 0;
        }

        /* renamed from: a */
        public boolean m104782a(byte[] bArr, int i14, int i15, boolean z14) {
            int i16 = this.f133655c;
            if (i16 == 6) {
                return false;
            }
            int i17 = i15 + i14;
            int i18 = this.f133656d;
            byte[] bArr2 = this.f133651a;
            int[] iArr = this.f133657e;
            int i19 = 0;
            int i24 = i18;
            int i25 = i16;
            int i26 = i14;
            while (i26 < i17) {
                if (i25 == 0) {
                    while (true) {
                        int i27 = i26 + 4;
                        if (i27 > i17 || (i24 = (iArr[bArr[i26] & 255] << 18) | (iArr[bArr[i26 + 1] & 255] << 12) | (iArr[bArr[i26 + 2] & 255] << 6) | iArr[bArr[i26 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr2[i19 + 2] = (byte) i24;
                        bArr2[i19 + 1] = (byte) (i24 >> 8);
                        bArr2[i19] = (byte) (i24 >> 16);
                        i19 += 3;
                        i26 = i27;
                    }
                    if (i26 >= i17) {
                        break;
                    }
                }
                int i28 = i26 + 1;
                int i29 = iArr[bArr[i26] & 255];
                if (i25 != 0) {
                    if (i25 == 1) {
                        if (i29 < 0) {
                            if (i29 != -1) {
                                this.f133655c = 6;
                                return false;
                            }
                        }
                        i29 |= i24 << 6;
                    } else if (i25 == 2) {
                        if (i29 < 0) {
                            if (i29 == -2) {
                                bArr2[i19] = (byte) (i24 >> 4);
                                i19++;
                                i25 = 4;
                            } else if (i29 != -1) {
                                this.f133655c = 6;
                                return false;
                            }
                        }
                        i29 |= i24 << 6;
                    } else if (i25 != 3) {
                        if (i25 != 4) {
                            if (i25 == 5 && i29 != -1) {
                                this.f133655c = 6;
                                return false;
                            }
                        } else if (i29 == -2) {
                            i25++;
                        } else if (i29 != -1) {
                            this.f133655c = 6;
                            return false;
                        }
                    } else if (i29 >= 0) {
                        int i34 = i29 | (i24 << 6);
                        bArr2[i19 + 2] = (byte) i34;
                        bArr2[i19 + 1] = (byte) (i34 >> 8);
                        bArr2[i19] = (byte) (i34 >> 16);
                        i19 += 3;
                        i24 = i34;
                        i25 = 0;
                    } else if (i29 == -2) {
                        bArr2[i19 + 1] = (byte) (i24 >> 2);
                        bArr2[i19] = (byte) (i24 >> 10);
                        i19 += 2;
                        i25 = 5;
                    } else if (i29 != -1) {
                        this.f133655c = 6;
                        return false;
                    }
                    i25++;
                    i24 = i29;
                } else if (i29 >= 0) {
                    i25++;
                    i24 = i29;
                } else if (i29 != -1) {
                    this.f133655c = 6;
                    return false;
                }
                i26 = i28;
            }
            if (!z14) {
                this.f133655c = i25;
                this.f133656d = i24;
                this.f133652b = i19;
                return true;
            }
            if (i25 == 1) {
                this.f133655c = 6;
                return false;
            }
            if (i25 == 2) {
                bArr2[i19] = (byte) (i24 >> 4);
                i19++;
            } else if (i25 == 3) {
                int i35 = i19 + 1;
                bArr2[i19] = (byte) (i24 >> 10);
                i19 += 2;
                bArr2[i35] = (byte) (i24 >> 2);
            } else if (i25 == 4) {
                this.f133655c = 6;
                return false;
            }
            this.f133655c = i25;
            this.f133652b = i19;
            return true;
        }
    }

    /* compiled from: Base64.java */
    /* renamed from: io.branch.referral.b$c */
    public static class c extends a {

        /* renamed from: j */
        public static final byte[] f133658j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* renamed from: k */
        public static final byte[] f133659k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* renamed from: c */
        public final byte[] f133660c;

        /* renamed from: d */
        public int f133661d;

        /* renamed from: e */
        public int f133662e;

        /* renamed from: f */
        public final boolean f133663f;

        /* renamed from: g */
        public final boolean f133664g;

        /* renamed from: h */
        public final boolean f133665h;

        /* renamed from: i */
        public final byte[] f133666i;

        public c(int i14, byte[] bArr) {
            this.f133651a = bArr;
            this.f133663f = (i14 & 1) == 0;
            boolean z14 = (i14 & 2) == 0;
            this.f133664g = z14;
            this.f133665h = (i14 & 4) != 0;
            this.f133666i = (i14 & 8) == 0 ? f133658j : f133659k;
            this.f133660c = new byte[2];
            this.f133661d = 0;
            this.f133662e = z14 ? 19 : -1;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean m104783a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 490
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.branch.referral.C35120b.c.m104783a(byte[], int, int, boolean):boolean");
        }
    }

    /* renamed from: a */
    public static byte[] m104777a(byte[] bArr, int i14) {
        return m104778b(bArr, 0, bArr.length, i14);
    }

    /* renamed from: b */
    public static byte[] m104778b(byte[] bArr, int i14, int i15, int i16) {
        b bVar = new b(i16, new byte[(i15 * 3) / 4]);
        if (!bVar.m104782a(bArr, i14, i15, true)) {
            throw new IllegalArgumentException("bad base-64");
        }
        int i17 = bVar.f133652b;
        byte[] bArr2 = bVar.f133651a;
        if (i17 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i17];
        System.arraycopy(bArr2, 0, bArr3, 0, i17);
        return bArr3;
    }

    /* renamed from: c */
    public static byte[] m104779c(byte[] bArr, int i14) {
        return m104780d(bArr, 0, bArr.length, i14);
    }

    /* renamed from: d */
    public static byte[] m104780d(byte[] bArr, int i14, int i15, int i16) {
        c cVar = new c(i16, null);
        int i17 = (i15 / 3) * 4;
        if (!cVar.f133663f) {
            int i18 = i15 % 3;
            if (i18 == 1) {
                i17 += 2;
            } else if (i18 == 2) {
                i17 += 3;
            }
        } else if (i15 % 3 > 0) {
            i17 += 4;
        }
        if (cVar.f133664g && i15 > 0) {
            i17 += (((i15 - 1) / 57) + 1) * (cVar.f133665h ? 2 : 1);
        }
        cVar.f133651a = new byte[i17];
        cVar.m104783a(bArr, i14, i15, true);
        return cVar.f133651a;
    }

    /* renamed from: e */
    public static String m104781e(byte[] bArr, int i14) {
        try {
            return new String(m104779c(bArr, i14), "US-ASCII");
        } catch (UnsupportedEncodingException e14) {
            throw new AssertionError(e14);
        }
    }
}
