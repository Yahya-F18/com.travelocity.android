package ej3;

import com.expedia.bookings.data.SuggestionResultType;
import java.util.Arrays;

/* compiled from: CharTypes.java */
/* renamed from: ej3.b */
/* loaded from: classes9.dex */
public final class C24961b {

    /* renamed from: a */
    public static final char[] f89782a;

    /* renamed from: b */
    public static final byte[] f89783b;

    /* renamed from: c */
    public static final int[] f89784c;

    /* renamed from: d */
    public static final int[] f89785d;

    /* renamed from: e */
    public static final int[] f89786e;

    /* renamed from: f */
    public static final int[] f89787f;

    /* renamed from: g */
    public static final int[] f89788g;

    /* renamed from: h */
    public static final int[] f89789h;

    /* renamed from: i */
    public static final int[] f89790i;

    /* renamed from: j */
    public static final int[] f89791j;

    /* compiled from: CharTypes.java */
    /* renamed from: ej3.b$a */
    public static class a {

        /* renamed from: b */
        public static final a f89792b = new a();

        /* renamed from: a */
        public int[][] f89793a = new int[128][];

        /* renamed from: a */
        public int[] m74143a(int i14) {
            int[] iArrCopyOf = this.f89793a[i14];
            if (iArrCopyOf == null) {
                iArrCopyOf = Arrays.copyOf(C24961b.f89790i, 128);
                if (iArrCopyOf[i14] == 0) {
                    iArrCopyOf[i14] = -1;
                }
                this.f89793a[i14] = iArrCopyOf;
            }
            return iArrCopyOf;
        }
    }

    static {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        f89782a = charArray;
        int length = charArray.length;
        f89783b = new byte[length];
        for (int i14 = 0; i14 < length; i14++) {
            f89783b[i14] = (byte) f89782a[i14];
        }
        int[] iArr = new int[256];
        for (int i15 = 0; i15 < 32; i15++) {
            iArr[i15] = -1;
        }
        iArr[34] = 1;
        iArr[92] = 1;
        f89784c = iArr;
        int length2 = iArr.length;
        int[] iArr2 = new int[length2];
        System.arraycopy(iArr, 0, iArr2, 0, length2);
        for (int i16 = 128; i16 < 256; i16++) {
            iArr2[i16] = (i16 & 224) == 192 ? 2 : (i16 & 240) == 224 ? 3 : (i16 & 248) == 240 ? 4 : -1;
        }
        f89785d = iArr2;
        int[] iArr3 = new int[256];
        Arrays.fill(iArr3, -1);
        for (int i17 = 33; i17 < 256; i17++) {
            if (Character.isJavaIdentifierPart((char) i17)) {
                iArr3[i17] = 0;
            }
        }
        iArr3[64] = 0;
        iArr3[35] = 0;
        iArr3[42] = 0;
        iArr3[45] = 0;
        iArr3[43] = 0;
        f89786e = iArr3;
        int[] iArr4 = new int[256];
        System.arraycopy(iArr3, 0, iArr4, 0, 256);
        Arrays.fill(iArr4, 128, 128, 0);
        f89787f = iArr4;
        int[] iArr5 = new int[256];
        int[] iArr6 = f89785d;
        System.arraycopy(iArr6, 128, iArr5, 128, 128);
        Arrays.fill(iArr5, 0, 32, -1);
        iArr5[9] = 0;
        iArr5[10] = 10;
        iArr5[13] = 13;
        iArr5[42] = 42;
        f89788g = iArr5;
        int[] iArr7 = new int[256];
        System.arraycopy(iArr6, 128, iArr7, 128, 128);
        Arrays.fill(iArr7, 0, 32, -1);
        iArr7[32] = 1;
        iArr7[9] = 1;
        iArr7[10] = 10;
        iArr7[13] = 13;
        iArr7[47] = 47;
        iArr7[35] = 35;
        f89789h = iArr7;
        int[] iArr8 = new int[128];
        for (int i18 = 0; i18 < 32; i18++) {
            iArr8[i18] = -1;
        }
        iArr8[34] = 34;
        iArr8[92] = 92;
        iArr8[8] = 98;
        iArr8[9] = 116;
        iArr8[12] = 102;
        iArr8[10] = 110;
        iArr8[13] = 114;
        f89790i = iArr8;
        int[] iArr9 = new int[256];
        f89791j = iArr9;
        Arrays.fill(iArr9, -1);
        for (int i19 = 0; i19 < 10; i19++) {
            f89791j[i19 + 48] = i19;
        }
        for (int i24 = 0; i24 < 6; i24++) {
            int[] iArr10 = f89791j;
            int i25 = i24 + 10;
            iArr10[i24 + 97] = i25;
            iArr10[i24 + 65] = i25;
        }
    }

    /* renamed from: a */
    public static void m74131a(StringBuilder sb4, String str) {
        int[] iArr = f89790i;
        int length = iArr.length;
        int length2 = str.length();
        for (int i14 = 0; i14 < length2; i14++) {
            char cCharAt = str.charAt(i14);
            if (cCharAt >= length || iArr[cCharAt] == 0) {
                sb4.append(cCharAt);
            } else {
                sb4.append('\\');
                int i15 = iArr[cCharAt];
                if (i15 < 0) {
                    sb4.append('u');
                    sb4.append('0');
                    sb4.append('0');
                    char[] cArr = f89782a;
                    sb4.append(cArr[cCharAt >> 4]);
                    sb4.append(cArr[cCharAt & 15]);
                } else {
                    sb4.append((char) i15);
                }
            }
        }
    }

    /* renamed from: b */
    public static int m74132b(int i14) {
        return f89791j[i14 & SuggestionResultType.REGION];
    }

    /* renamed from: c */
    public static byte[] m74133c() {
        return (byte[]) f89783b.clone();
    }

    /* renamed from: d */
    public static char[] m74134d() {
        return (char[]) f89782a.clone();
    }

    /* renamed from: e */
    public static int[] m74135e() {
        return f89790i;
    }

    /* renamed from: f */
    public static int[] m74136f(int i14) {
        return i14 == 34 ? f89790i : a.f89792b.m74143a(i14);
    }

    /* renamed from: g */
    public static int[] m74137g() {
        return f89788g;
    }

    /* renamed from: h */
    public static int[] m74138h() {
        return f89784c;
    }

    /* renamed from: i */
    public static int[] m74139i() {
        return f89786e;
    }

    /* renamed from: j */
    public static int[] m74140j() {
        return f89785d;
    }

    /* renamed from: k */
    public static int[] m74141k() {
        return f89787f;
    }

    /* renamed from: l */
    public static char m74142l(int i14) {
        return f89782a[i14];
    }
}
