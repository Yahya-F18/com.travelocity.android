package hq3;

import bq3.EnumC6901c;
import com.google.zxing.WriterException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import okio.Utf8;

/* compiled from: PDF417HighLevelEncoder.java */
/* renamed from: hq3.g */
/* loaded from: classes11.dex */
public final class C32751g {

    /* renamed from: c */
    public static final byte[] f123244c;

    /* renamed from: a */
    public static final byte[] f123242a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* renamed from: b */
    public static final byte[] f123243b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, Utf8.REPLACEMENT_BYTE, 123, 125, 39, 0};

    /* renamed from: d */
    public static final byte[] f123245d = new byte[128];

    /* renamed from: e */
    public static final Charset f123246e = StandardCharsets.ISO_8859_1;

    /* compiled from: PDF417HighLevelEncoder.java */
    /* renamed from: hq3.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f123247a;

        static {
            int[] iArr = new int[EnumC32747c.values().length];
            f123247a = iArr;
            try {
                iArr[EnumC32747c.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f123247a[EnumC32747c.BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f123247a[EnumC32747c.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        byte[] bArr = new byte[128];
        f123244c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i14 = 0;
        int i15 = 0;
        while (true) {
            byte[] bArr2 = f123242a;
            if (i15 >= bArr2.length) {
                break;
            }
            byte b14 = bArr2[i15];
            if (b14 > 0) {
                f123244c[b14] = (byte) i15;
            }
            i15++;
        }
        Arrays.fill(f123245d, (byte) -1);
        while (true) {
            byte[] bArr3 = f123243b;
            if (i14 >= bArr3.length) {
                return;
            }
            byte b15 = bArr3[i14];
            if (b15 > 0) {
                f123245d[b15] = (byte) i14;
            }
            i14++;
        }
    }

    /* renamed from: a */
    public static int m97157a(String str, int i14, Charset charset) throws WriterException {
        int i15;
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        int length = str.length();
        int i16 = i14;
        while (i16 < length) {
            char cCharAt = str.charAt(i16);
            int i17 = 0;
            while (i17 < 13 && m97167k(cCharAt) && (i15 = i16 + (i17 = i17 + 1)) < length) {
                cCharAt = str.charAt(i15);
            }
            if (i17 >= 13) {
                return i16 - i14;
            }
            char cCharAt2 = str.charAt(i16);
            if (!charsetEncoderNewEncoder.canEncode(cCharAt2)) {
                throw new WriterException("Non-encodable character detected: " + cCharAt2 + " (Unicode: " + ((int) cCharAt2) + ')');
            }
            i16++;
        }
        return i16 - i14;
    }

    /* renamed from: b */
    public static int m97158b(CharSequence charSequence, int i14) {
        int length = charSequence.length();
        int i15 = 0;
        if (i14 < length) {
            char cCharAt = charSequence.charAt(i14);
            while (m97167k(cCharAt) && i14 < length) {
                i15++;
                i14++;
                if (i14 < length) {
                    cCharAt = charSequence.charAt(i14);
                }
            }
        }
        return i15;
    }

    /* renamed from: c */
    public static int m97159c(CharSequence charSequence, int i14) {
        int length = charSequence.length();
        int i15 = i14;
        while (i15 < length) {
            char cCharAt = charSequence.charAt(i15);
            int i16 = 0;
            while (i16 < 13 && m97167k(cCharAt) && i15 < length) {
                i16++;
                i15++;
                if (i15 < length) {
                    cCharAt = charSequence.charAt(i15);
                }
            }
            if (i16 < 13) {
                if (i16 <= 0) {
                    if (!m97170n(charSequence.charAt(i15))) {
                        break;
                    }
                    i15++;
                }
            } else {
                return (i15 - i14) - i16;
            }
        }
        return i15 - i14;
    }

    /* renamed from: d */
    public static void m97160d(byte[] bArr, int i14, int i15, int i16, StringBuilder sb4) {
        int i17;
        if (i15 == 1 && i16 == 0) {
            sb4.append((char) 913);
        } else if (i15 % 6 == 0) {
            sb4.append((char) 924);
        } else {
            sb4.append((char) 901);
        }
        if (i15 >= 6) {
            char[] cArr = new char[5];
            i17 = i14;
            while ((i14 + i15) - i17 >= 6) {
                long j14 = 0;
                for (int i18 = 0; i18 < 6; i18++) {
                    j14 = (j14 << 8) + (bArr[i17 + i18] & 255);
                }
                for (int i19 = 0; i19 < 5; i19++) {
                    cArr[i19] = (char) (j14 % 900);
                    j14 /= 900;
                }
                for (int i24 = 4; i24 >= 0; i24--) {
                    sb4.append(cArr[i24]);
                }
                i17 += 6;
            }
        } else {
            i17 = i14;
        }
        while (i17 < i14 + i15) {
            sb4.append((char) (bArr[i17] & 255));
            i17++;
        }
    }

    /* renamed from: e */
    public static String m97161e(String str, EnumC32747c enumC32747c, Charset charset) throws WriterException {
        EnumC6901c enumC6901cM29667a;
        StringBuilder sb4 = new StringBuilder(str.length());
        if (charset == null) {
            charset = f123246e;
        } else if (!f123246e.equals(charset) && (enumC6901cM29667a = EnumC6901c.m29667a(charset.name())) != null) {
            m97164h(enumC6901cM29667a.m29668b(), sb4);
        }
        int length = str.length();
        int i14 = a.f123247a[enumC32747c.ordinal()];
        if (i14 == 1) {
            m97163g(str, 0, length, sb4, 0);
        } else if (i14 == 2) {
            byte[] bytes = str.getBytes(charset);
            m97160d(bytes, 0, bytes.length, 1, sb4);
        } else if (i14 != 3) {
            int i15 = 0;
            int iM97163g = 0;
            int i16 = 0;
            while (i15 < length) {
                int iM97158b = m97158b(str, i15);
                if (iM97158b >= 13) {
                    sb4.append((char) 902);
                    m97162f(str, i15, iM97158b, sb4);
                    i15 += iM97158b;
                    iM97163g = 0;
                    i16 = 2;
                } else {
                    int iM97159c = m97159c(str, i15);
                    if (iM97159c >= 5 || iM97158b == length) {
                        if (i16 != 0) {
                            sb4.append((char) 900);
                            iM97163g = 0;
                            i16 = 0;
                        }
                        iM97163g = m97163g(str, i15, iM97159c, sb4, iM97163g);
                        i15 += iM97159c;
                    } else {
                        int iM97157a = m97157a(str, i15, charset);
                        if (iM97157a == 0) {
                            iM97157a = 1;
                        }
                        int i17 = iM97157a + i15;
                        byte[] bytes2 = str.substring(i15, i17).getBytes(charset);
                        if (bytes2.length == 1 && i16 == 0) {
                            m97160d(bytes2, 0, 1, 0, sb4);
                        } else {
                            m97160d(bytes2, 0, bytes2.length, i16, sb4);
                            i16 = 1;
                            iM97163g = 0;
                        }
                        i15 = i17;
                    }
                }
            }
        } else {
            sb4.append((char) 902);
            m97162f(str, 0, length, sb4);
        }
        return sb4.toString();
    }

    /* renamed from: f */
    public static void m97162f(String str, int i14, int i15, StringBuilder sb4) {
        StringBuilder sb5 = new StringBuilder((i15 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i16 = 0;
        while (i16 < i15) {
            sb5.setLength(0);
            int iMin = Math.min(44, i15 - i16);
            StringBuilder sb6 = new StringBuilder("1");
            int i17 = i14 + i16;
            sb6.append(str.substring(i17, i17 + iMin));
            BigInteger bigInteger = new BigInteger(sb6.toString());
            do {
                sb5.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb5.length() - 1; length >= 0; length--) {
                sb4.append(sb5.charAt(length));
            }
            i16 += iMin;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00f4 A[EDGE_INSN: B:73:0x00f4->B:55:0x00f4 BREAK  A[LOOP:0: B:3:0x000f->B:90:0x000f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x000f A[SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m97163g(java.lang.CharSequence r16, int r17, int r18, java.lang.StringBuilder r19, int r20) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hq3.C32751g.m97163g(java.lang.CharSequence, int, int, java.lang.StringBuilder, int):int");
    }

    /* renamed from: h */
    public static void m97164h(int i14, StringBuilder sb4) throws WriterException {
        if (i14 >= 0 && i14 < 900) {
            sb4.append((char) 927);
            sb4.append((char) i14);
        } else if (i14 < 810900) {
            sb4.append((char) 926);
            sb4.append((char) ((i14 / 900) - 1));
            sb4.append((char) (i14 % 900));
        } else {
            if (i14 >= 811800) {
                throw new WriterException("ECI number not in valid range from 0..811799, but was ".concat(String.valueOf(i14)));
            }
            sb4.append((char) 925);
            sb4.append((char) (810900 - i14));
        }
    }

    /* renamed from: i */
    public static boolean m97165i(char c14) {
        if (c14 != ' ') {
            return c14 >= 'a' && c14 <= 'z';
        }
        return true;
    }

    /* renamed from: j */
    public static boolean m97166j(char c14) {
        if (c14 != ' ') {
            return c14 >= 'A' && c14 <= 'Z';
        }
        return true;
    }

    /* renamed from: k */
    public static boolean m97167k(char c14) {
        return c14 >= '0' && c14 <= '9';
    }

    /* renamed from: l */
    public static boolean m97168l(char c14) {
        return f123244c[c14] != -1;
    }

    /* renamed from: m */
    public static boolean m97169m(char c14) {
        return f123245d[c14] != -1;
    }

    /* renamed from: n */
    public static boolean m97170n(char c14) {
        if (c14 == '\t' || c14 == '\n' || c14 == '\r') {
            return true;
        }
        return c14 >= ' ' && c14 <= '~';
    }
}
