package com.google.common.p155io;

import com.expedia.bookings.data.SuggestionResultType;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;
import mm3.C52609q;
import pm3.C60600c;

/* loaded from: classes10.dex */
public abstract class BaseEncoding {

    /* renamed from: a */
    public static final BaseEncoding f63350a = new C19188c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* renamed from: b */
    public static final BaseEncoding f63351b = new C19188c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* renamed from: c */
    public static final BaseEncoding f63352c = new C19189d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');

    /* renamed from: d */
    public static final BaseEncoding f63353d = new C19189d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');

    /* renamed from: e */
    public static final BaseEncoding f63354e = new C19187b("base16()", "0123456789ABCDEF");

    public static final class DecodingException extends IOException {
        public DecodingException(String str) {
            super(str);
        }
    }

    /* renamed from: com.google.common.io.BaseEncoding$a */
    public static final class C19186a {

        /* renamed from: a */
        public final String f63355a;

        /* renamed from: b */
        public final char[] f63356b;

        /* renamed from: c */
        public final int f63357c;

        /* renamed from: d */
        public final int f63358d;

        /* renamed from: e */
        public final int f63359e;

        /* renamed from: f */
        public final int f63360f;

        /* renamed from: g */
        public final byte[] f63361g;

        /* renamed from: h */
        public final boolean[] f63362h;

        /* renamed from: i */
        public final boolean f63363i;

        public C19186a(String str, char[] cArr) {
            this(str, cArr, m52236b(cArr), false);
        }

        /* renamed from: b */
        public static byte[] m52236b(char[] cArr) {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i14 = 0; i14 < cArr.length; i14++) {
                char c14 = cArr[i14];
                boolean z14 = true;
                C52609q.m165285f(c14 < 128, "Non-ASCII character: %s", c14);
                if (bArr[c14] != -1) {
                    z14 = false;
                }
                C52609q.m165285f(z14, "Duplicate character: %s", c14);
                bArr[c14] = (byte) i14;
            }
            return bArr;
        }

        /* renamed from: c */
        public int m52237c(char c14) throws DecodingException {
            if (c14 > 127) {
                throw new DecodingException("Unrecognized character: 0x" + Integer.toHexString(c14));
            }
            byte b14 = this.f63361g[c14];
            if (b14 != -1) {
                return b14;
            }
            if (c14 <= ' ' || c14 == 127) {
                throw new DecodingException("Unrecognized character: 0x" + Integer.toHexString(c14));
            }
            throw new DecodingException("Unrecognized character: " + c14);
        }

        /* renamed from: d */
        public char m52238d(int i14) {
            return this.f63356b[i14];
        }

        /* renamed from: e */
        public boolean m52239e(int i14) {
            return this.f63362h[i14 % this.f63359e];
        }

        public boolean equals(Object obj) {
            if (obj instanceof C19186a) {
                C19186a c19186a = (C19186a) obj;
                if (this.f63363i == c19186a.f63363i && Arrays.equals(this.f63356b, c19186a.f63356b)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: f */
        public boolean m52240f(char c14) {
            byte[] bArr = this.f63361g;
            return c14 < bArr.length && bArr[c14] != -1;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f63356b) + (this.f63363i ? 1231 : 1237);
        }

        public String toString() {
            return this.f63355a;
        }

        public C19186a(String str, char[] cArr, byte[] bArr, boolean z14) {
            this.f63355a = (String) C52609q.m165296q(str);
            this.f63356b = (char[]) C52609q.m165296q(cArr);
            try {
                int iM189240d = C60600c.m189240d(cArr.length, RoundingMode.UNNECESSARY);
                this.f63358d = iM189240d;
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iM189240d);
                int i14 = 1 << (3 - iNumberOfTrailingZeros);
                this.f63359e = i14;
                this.f63360f = iM189240d >> iNumberOfTrailingZeros;
                this.f63357c = cArr.length - 1;
                this.f63361g = bArr;
                boolean[] zArr = new boolean[i14];
                for (int i15 = 0; i15 < this.f63360f; i15++) {
                    zArr[C60600c.m189237a(i15 * 8, this.f63358d, RoundingMode.CEILING)] = true;
                }
                this.f63362h = zArr;
                this.f63363i = z14;
            } catch (ArithmeticException e14) {
                throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e14);
            }
        }
    }

    /* renamed from: com.google.common.io.BaseEncoding$b */
    public static final class C19187b extends C19189d {

        /* renamed from: h */
        public final char[] f63364h;

        public C19187b(String str, String str2) {
            this(new C19186a(str, str2.toCharArray()));
        }

        @Override // com.google.common.p155io.BaseEncoding.C19189d, com.google.common.p155io.BaseEncoding
        /* renamed from: e */
        public int mo52227e(byte[] bArr, CharSequence charSequence) throws DecodingException {
            C52609q.m165296q(bArr);
            if (charSequence.length() % 2 == 1) {
                throw new DecodingException("Invalid input length " + charSequence.length());
            }
            int i14 = 0;
            int i15 = 0;
            while (i14 < charSequence.length()) {
                bArr[i15] = (byte) ((this.f63365f.m52237c(charSequence.charAt(i14)) << 4) | this.f63365f.m52237c(charSequence.charAt(i14 + 1)));
                i14 += 2;
                i15++;
            }
            return i15;
        }

        @Override // com.google.common.p155io.BaseEncoding.C19189d, com.google.common.p155io.BaseEncoding
        /* renamed from: h */
        public void mo52230h(Appendable appendable, byte[] bArr, int i14, int i15) throws IOException {
            C52609q.m165296q(appendable);
            C52609q.m165301v(i14, i14 + i15, bArr.length);
            for (int i16 = 0; i16 < i15; i16++) {
                int i17 = bArr[i14 + i16] & 255;
                appendable.append(this.f63364h[i17]);
                appendable.append(this.f63364h[i17 | 256]);
            }
        }

        @Override // com.google.common.p155io.BaseEncoding.C19189d
        /* renamed from: o */
        public BaseEncoding mo52241o(C19186a c19186a, Character ch4) {
            return new C19187b(c19186a);
        }

        public C19187b(C19186a c19186a) {
            super(c19186a, null);
            this.f63364h = new char[512];
            C52609q.m165283d(c19186a.f63356b.length == 16);
            for (int i14 = 0; i14 < 256; i14++) {
                this.f63364h[i14] = c19186a.m52238d(i14 >>> 4);
                this.f63364h[i14 | 256] = c19186a.m52238d(i14 & 15);
            }
        }
    }

    /* renamed from: com.google.common.io.BaseEncoding$c */
    public static final class C19188c extends C19189d {
        public C19188c(String str, String str2, Character ch4) {
            this(new C19186a(str, str2.toCharArray()), ch4);
        }

        @Override // com.google.common.p155io.BaseEncoding.C19189d, com.google.common.p155io.BaseEncoding
        /* renamed from: e */
        public int mo52227e(byte[] bArr, CharSequence charSequence) throws DecodingException {
            C52609q.m165296q(bArr);
            CharSequence charSequenceMo52234m = mo52234m(charSequence);
            if (!this.f63365f.m52239e(charSequenceMo52234m.length())) {
                throw new DecodingException("Invalid input length " + charSequenceMo52234m.length());
            }
            int i14 = 0;
            int i15 = 0;
            while (i14 < charSequenceMo52234m.length()) {
                int i16 = i14 + 2;
                int iM52237c = (this.f63365f.m52237c(charSequenceMo52234m.charAt(i14)) << 18) | (this.f63365f.m52237c(charSequenceMo52234m.charAt(i14 + 1)) << 12);
                int i17 = i15 + 1;
                bArr[i15] = (byte) (iM52237c >>> 16);
                if (i16 < charSequenceMo52234m.length()) {
                    int i18 = i14 + 3;
                    int iM52237c2 = iM52237c | (this.f63365f.m52237c(charSequenceMo52234m.charAt(i16)) << 6);
                    int i19 = i15 + 2;
                    bArr[i17] = (byte) ((iM52237c2 >>> 8) & SuggestionResultType.REGION);
                    if (i18 < charSequenceMo52234m.length()) {
                        i14 += 4;
                        i15 += 3;
                        bArr[i19] = (byte) ((iM52237c2 | this.f63365f.m52237c(charSequenceMo52234m.charAt(i18))) & SuggestionResultType.REGION);
                    } else {
                        i15 = i19;
                        i14 = i18;
                    }
                } else {
                    i15 = i17;
                    i14 = i16;
                }
            }
            return i15;
        }

        @Override // com.google.common.p155io.BaseEncoding.C19189d, com.google.common.p155io.BaseEncoding
        /* renamed from: h */
        public void mo52230h(Appendable appendable, byte[] bArr, int i14, int i15) throws IOException {
            C52609q.m165296q(appendable);
            int i16 = i14 + i15;
            C52609q.m165301v(i14, i16, bArr.length);
            while (i15 >= 3) {
                int i17 = i14 + 2;
                int i18 = ((bArr[i14 + 1] & 255) << 8) | ((bArr[i14] & 255) << 16);
                i14 += 3;
                int i19 = i18 | (bArr[i17] & 255);
                appendable.append(this.f63365f.m52238d(i19 >>> 18));
                appendable.append(this.f63365f.m52238d((i19 >>> 12) & 63));
                appendable.append(this.f63365f.m52238d((i19 >>> 6) & 63));
                appendable.append(this.f63365f.m52238d(i19 & 63));
                i15 -= 3;
            }
            if (i14 < i16) {
                m52242n(appendable, bArr, i14, i16 - i14);
            }
        }

        @Override // com.google.common.p155io.BaseEncoding.C19189d
        /* renamed from: o */
        public BaseEncoding mo52241o(C19186a c19186a, Character ch4) {
            return new C19188c(c19186a, ch4);
        }

        public C19188c(C19186a c19186a, Character ch4) {
            super(c19186a, ch4);
            C52609q.m165283d(c19186a.f63356b.length == 64);
        }
    }

    /* renamed from: com.google.common.io.BaseEncoding$d */
    public static class C19189d extends BaseEncoding {

        /* renamed from: f */
        public final C19186a f63365f;

        /* renamed from: g */
        public final Character f63366g;

        public C19189d(String str, String str2, Character ch4) {
            this(new C19186a(str, str2.toCharArray()), ch4);
        }

        @Override // com.google.common.p155io.BaseEncoding
        /* renamed from: e */
        public int mo52227e(byte[] bArr, CharSequence charSequence) throws DecodingException {
            C19186a c19186a;
            C52609q.m165296q(bArr);
            CharSequence charSequenceMo52234m = mo52234m(charSequence);
            if (!this.f63365f.m52239e(charSequenceMo52234m.length())) {
                throw new DecodingException("Invalid input length " + charSequenceMo52234m.length());
            }
            int i14 = 0;
            int i15 = 0;
            while (i14 < charSequenceMo52234m.length()) {
                long jM52237c = 0;
                int i16 = 0;
                int i17 = 0;
                while (true) {
                    c19186a = this.f63365f;
                    if (i16 >= c19186a.f63359e) {
                        break;
                    }
                    jM52237c <<= c19186a.f63358d;
                    if (i14 + i16 < charSequenceMo52234m.length()) {
                        jM52237c |= this.f63365f.m52237c(charSequenceMo52234m.charAt(i17 + i14));
                        i17++;
                    }
                    i16++;
                }
                int i18 = c19186a.f63360f;
                int i19 = (i18 * 8) - (i17 * c19186a.f63358d);
                int i24 = (i18 - 1) * 8;
                while (i24 >= i19) {
                    bArr[i15] = (byte) ((jM52237c >>> i24) & 255);
                    i24 -= 8;
                    i15++;
                }
                i14 += this.f63365f.f63359e;
            }
            return i15;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C19189d) {
                C19189d c19189d = (C19189d) obj;
                if (this.f63365f.equals(c19189d.f63365f) && Objects.equals(this.f63366g, c19189d.f63366g)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.p155io.BaseEncoding
        /* renamed from: h */
        public void mo52230h(Appendable appendable, byte[] bArr, int i14, int i15) throws IOException {
            C52609q.m165296q(appendable);
            C52609q.m165301v(i14, i14 + i15, bArr.length);
            int i16 = 0;
            while (i16 < i15) {
                m52242n(appendable, bArr, i14 + i16, Math.min(this.f63365f.f63360f, i15 - i16));
                i16 += this.f63365f.f63360f;
            }
        }

        public int hashCode() {
            return Objects.hashCode(this.f63366g) ^ this.f63365f.hashCode();
        }

        @Override // com.google.common.p155io.BaseEncoding
        /* renamed from: j */
        public int mo52231j(int i14) {
            return (int) (((this.f63365f.f63358d * i14) + 7) / 8);
        }

        @Override // com.google.common.p155io.BaseEncoding
        /* renamed from: k */
        public int mo52232k(int i14) {
            C19186a c19186a = this.f63365f;
            return c19186a.f63359e * C60600c.m189237a(i14, c19186a.f63360f, RoundingMode.CEILING);
        }

        @Override // com.google.common.p155io.BaseEncoding
        /* renamed from: l */
        public BaseEncoding mo52233l() {
            return this.f63366g == null ? this : mo52241o(this.f63365f, null);
        }

        @Override // com.google.common.p155io.BaseEncoding
        /* renamed from: m */
        public CharSequence mo52234m(CharSequence charSequence) {
            C52609q.m165296q(charSequence);
            Character ch4 = this.f63366g;
            if (ch4 == null) {
                return charSequence;
            }
            char cCharValue = ch4.charValue();
            int length = charSequence.length() - 1;
            while (length >= 0 && charSequence.charAt(length) == cCharValue) {
                length--;
            }
            return charSequence.subSequence(0, length + 1);
        }

        /* renamed from: n */
        public void m52242n(Appendable appendable, byte[] bArr, int i14, int i15) throws IOException {
            C52609q.m165296q(appendable);
            C52609q.m165301v(i14, i14 + i15, bArr.length);
            int i16 = 0;
            C52609q.m165283d(i15 <= this.f63365f.f63360f);
            long j14 = 0;
            for (int i17 = 0; i17 < i15; i17++) {
                j14 = (j14 | (bArr[i14 + i17] & 255)) << 8;
            }
            int i18 = ((i15 + 1) * 8) - this.f63365f.f63358d;
            while (i16 < i15 * 8) {
                C19186a c19186a = this.f63365f;
                appendable.append(c19186a.m52238d(((int) (j14 >>> (i18 - i16))) & c19186a.f63357c));
                i16 += this.f63365f.f63358d;
            }
            if (this.f63366g != null) {
                while (i16 < this.f63365f.f63360f * 8) {
                    appendable.append(this.f63366g.charValue());
                    i16 += this.f63365f.f63358d;
                }
            }
        }

        /* renamed from: o */
        public BaseEncoding mo52241o(C19186a c19186a, Character ch4) {
            return new C19189d(c19186a, ch4);
        }

        public String toString() {
            StringBuilder sb4 = new StringBuilder("BaseEncoding.");
            sb4.append(this.f63365f);
            if (8 % this.f63365f.f63358d != 0) {
                if (this.f63366g == null) {
                    sb4.append(".omitPadding()");
                } else {
                    sb4.append(".withPadChar('");
                    sb4.append(this.f63366g);
                    sb4.append("')");
                }
            }
            return sb4.toString();
        }

        public C19189d(C19186a c19186a, Character ch4) {
            this.f63365f = (C19186a) C52609q.m165296q(c19186a);
            C52609q.m165291l(ch4 == null || !c19186a.m52240f(ch4.charValue()), "Padding character %s was already in alphabet", ch4);
            this.f63366g = ch4;
        }
    }

    /* renamed from: a */
    public static BaseEncoding m52222a() {
        return f63354e;
    }

    /* renamed from: b */
    public static BaseEncoding m52223b() {
        return f63350a;
    }

    /* renamed from: i */
    public static byte[] m52224i(byte[] bArr, int i14) {
        if (i14 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i14];
        System.arraycopy(bArr, 0, bArr2, 0, i14);
        return bArr2;
    }

    /* renamed from: c */
    public final byte[] m52225c(CharSequence charSequence) {
        try {
            return m52226d(charSequence);
        } catch (DecodingException e14) {
            throw new IllegalArgumentException(e14);
        }
    }

    /* renamed from: d */
    public final byte[] m52226d(CharSequence charSequence) throws DecodingException {
        CharSequence charSequenceMo52234m = mo52234m(charSequence);
        byte[] bArr = new byte[mo52231j(charSequenceMo52234m.length())];
        return m52224i(bArr, mo52227e(bArr, charSequenceMo52234m));
    }

    /* renamed from: e */
    public abstract int mo52227e(byte[] bArr, CharSequence charSequence) throws DecodingException;

    /* renamed from: f */
    public String m52228f(byte[] bArr) {
        return m52229g(bArr, 0, bArr.length);
    }

    /* renamed from: g */
    public final String m52229g(byte[] bArr, int i14, int i15) {
        C52609q.m165301v(i14, i14 + i15, bArr.length);
        StringBuilder sb4 = new StringBuilder(mo52232k(i15));
        try {
            mo52230h(sb4, bArr, i14, i15);
            return sb4.toString();
        } catch (IOException e14) {
            throw new AssertionError(e14);
        }
    }

    /* renamed from: h */
    public abstract void mo52230h(Appendable appendable, byte[] bArr, int i14, int i15) throws IOException;

    /* renamed from: j */
    public abstract int mo52231j(int i14);

    /* renamed from: k */
    public abstract int mo52232k(int i14);

    /* renamed from: l */
    public abstract BaseEncoding mo52233l();

    /* renamed from: m */
    public abstract CharSequence mo52234m(CharSequence charSequence);
}
