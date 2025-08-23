package bj3;

import hj3.C32259c;
import java.io.Serializable;
import java.util.Arrays;

/* compiled from: Base64Variant.java */
/* renamed from: bj3.a */
/* loaded from: classes9.dex */
public final class C6650a implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final transient int[] f34879d;

    /* renamed from: e */
    public final transient char[] f34880e;

    /* renamed from: f */
    public final transient byte[] f34881f;

    /* renamed from: g */
    public final String f34882g;

    /* renamed from: h */
    public final char f34883h;

    /* renamed from: i */
    public final int f34884i;

    /* renamed from: j */
    public final boolean f34885j;

    /* renamed from: k */
    public final a f34886k;

    /* compiled from: Base64Variant.java */
    /* renamed from: bj3.a$a */
    public enum a {
        PADDING_FORBIDDEN,
        PADDING_REQUIRED,
        PADDING_ALLOWED
    }

    public C6650a(String str, String str2, boolean z14, char c14, int i14) {
        int[] iArr = new int[128];
        this.f34879d = iArr;
        char[] cArr = new char[64];
        this.f34880e = cArr;
        this.f34881f = new byte[64];
        this.f34882g = str;
        this.f34885j = z14;
        this.f34883h = c14;
        this.f34884i = i14;
        int length = str2.length();
        if (length != 64) {
            throw new IllegalArgumentException("Base64Alphabet length must be exactly 64 (was " + length + ")");
        }
        str2.getChars(0, length, cArr, 0);
        Arrays.fill(iArr, -1);
        for (int i15 = 0; i15 < length; i15++) {
            char c15 = this.f34880e[i15];
            this.f34881f[i15] = (byte) c15;
            this.f34879d[c15] = i15;
        }
        if (z14) {
            this.f34879d[c14] = -2;
        }
        this.f34886k = z14 ? a.PADDING_REQUIRED : a.PADDING_FORBIDDEN;
    }

    /* renamed from: a */
    public void m28822a() throws IllegalArgumentException {
        throw new IllegalArgumentException(m28841u());
    }

    /* renamed from: b */
    public void m28823b() throws IllegalArgumentException {
        throw new IllegalArgumentException(m28843w());
    }

    /* renamed from: c */
    public void m28824c(char c14, int i14, String str) throws IllegalArgumentException {
        String str2;
        if (c14 <= ' ') {
            str2 = "Illegal white space character (code 0x" + Integer.toHexString(c14) + ") as character #" + (i14 + 1) + " of 4-char base64 unit: can only used between units";
        } else if (m28845y(c14)) {
            str2 = "Unexpected padding character ('" + m28840t() + "') as character #" + (i14 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else if (!Character.isDefined(c14) || Character.isISOControl(c14)) {
            str2 = "Illegal character (code 0x" + Integer.toHexString(c14) + ") in base64 content";
        } else {
            str2 = "Illegal character '" + c14 + "' (code 0x" + Integer.toHexString(c14) + ") in base64 content";
        }
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        throw new IllegalArgumentException(str2);
    }

    /* renamed from: d */
    public boolean m28825d() {
        return this.f34886k != a.PADDING_FORBIDDEN;
    }

    /* renamed from: e */
    public void m28826e(String str, C32259c c32259c) throws IllegalArgumentException {
        int length = str.length();
        int i14 = 0;
        while (i14 < length) {
            int i15 = i14 + 1;
            char cCharAt = str.charAt(i14);
            if (cCharAt > ' ') {
                int iM28828g = m28828g(cCharAt);
                if (iM28828g < 0) {
                    m28824c(cCharAt, 0, null);
                }
                if (i15 >= length) {
                    m28822a();
                }
                int i16 = i14 + 2;
                char cCharAt2 = str.charAt(i15);
                int iM28828g2 = m28828g(cCharAt2);
                if (iM28828g2 < 0) {
                    m28824c(cCharAt2, 1, null);
                }
                int i17 = (iM28828g << 6) | iM28828g2;
                if (i16 >= length) {
                    if (!m28842v()) {
                        c32259c.m95540b(i17 >> 4);
                        return;
                    }
                    m28822a();
                }
                int i18 = i14 + 3;
                char cCharAt3 = str.charAt(i16);
                int iM28828g3 = m28828g(cCharAt3);
                if (iM28828g3 < 0) {
                    if (iM28828g3 != -2) {
                        m28824c(cCharAt3, 2, null);
                    }
                    if (!m28825d()) {
                        m28823b();
                    }
                    if (i18 >= length) {
                        m28822a();
                    }
                    i14 += 4;
                    char cCharAt4 = str.charAt(i18);
                    if (!m28845y(cCharAt4)) {
                        m28824c(cCharAt4, 3, "expected padding character '" + m28840t() + "'");
                    }
                    c32259c.m95540b(i17 >> 4);
                } else {
                    int i19 = (i17 << 6) | iM28828g3;
                    if (i18 >= length) {
                        if (!m28842v()) {
                            c32259c.m95542d(i19 >> 2);
                            return;
                        }
                        m28822a();
                    }
                    i14 += 4;
                    char cCharAt5 = str.charAt(i18);
                    int iM28828g4 = m28828g(cCharAt5);
                    if (iM28828g4 < 0) {
                        if (iM28828g4 != -2) {
                            m28824c(cCharAt5, 3, null);
                        }
                        if (!m28825d()) {
                            m28823b();
                        }
                        c32259c.m95542d(i19 >> 2);
                    } else {
                        c32259c.m95541c((i19 << 6) | iM28828g4);
                    }
                }
            } else {
                i14 = i15;
            }
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == C6650a.class) {
            C6650a c6650a = (C6650a) obj;
            if (c6650a.f34883h == this.f34883h && c6650a.f34884i == this.f34884i && c6650a.f34885j == this.f34885j && c6650a.f34886k == this.f34886k && this.f34882g.equals(c6650a.f34882g)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public byte[] m28827f(String str) throws IllegalArgumentException {
        C32259c c32259c = new C32259c();
        m28826e(str, c32259c);
        return c32259c.m95550v();
    }

    /* renamed from: g */
    public int m28828g(char c14) {
        if (c14 <= 127) {
            return this.f34879d[c14];
        }
        return -1;
    }

    /* renamed from: h */
    public int m28829h(int i14) {
        if (i14 <= 127) {
            return this.f34879d[i14];
        }
        return -1;
    }

    public int hashCode() {
        return this.f34882g.hashCode();
    }

    /* renamed from: i */
    public String m28830i(byte[] bArr) {
        return m28831j(bArr, false);
    }

    /* renamed from: j */
    public String m28831j(byte[] bArr, boolean z14) {
        int length = bArr.length;
        StringBuilder sb4 = new StringBuilder((length >> 2) + length + (length >> 3));
        if (z14) {
            sb4.append('\"');
        }
        int iM28838r = m28838r() >> 2;
        int i14 = length - 3;
        int i15 = 0;
        while (i15 <= i14) {
            int i16 = i15 + 2;
            int i17 = ((bArr[i15 + 1] & 255) | (bArr[i15] << 8)) << 8;
            i15 += 3;
            m28834n(sb4, i17 | (bArr[i16] & 255));
            iM28838r--;
            if (iM28838r <= 0) {
                sb4.append('\\');
                sb4.append('n');
                iM28838r = m28838r() >> 2;
            }
        }
        int i18 = length - i15;
        if (i18 > 0) {
            int i19 = i15 + 1;
            int i24 = bArr[i15] << 16;
            if (i18 == 2) {
                i24 |= (bArr[i19] & 255) << 8;
            }
            m28837q(sb4, i24, i18);
        }
        if (z14) {
            sb4.append('\"');
        }
        return sb4.toString();
    }

    /* renamed from: l */
    public int m28832l(int i14, byte[] bArr, int i15) {
        byte[] bArr2 = this.f34881f;
        bArr[i15] = bArr2[(i14 >> 18) & 63];
        bArr[i15 + 1] = bArr2[(i14 >> 12) & 63];
        int i16 = i15 + 3;
        bArr[i15 + 2] = bArr2[(i14 >> 6) & 63];
        int i17 = i15 + 4;
        bArr[i16] = bArr2[i14 & 63];
        return i17;
    }

    /* renamed from: m */
    public int m28833m(int i14, char[] cArr, int i15) {
        char[] cArr2 = this.f34880e;
        cArr[i15] = cArr2[(i14 >> 18) & 63];
        cArr[i15 + 1] = cArr2[(i14 >> 12) & 63];
        int i16 = i15 + 3;
        cArr[i15 + 2] = cArr2[(i14 >> 6) & 63];
        int i17 = i15 + 4;
        cArr[i16] = cArr2[i14 & 63];
        return i17;
    }

    /* renamed from: n */
    public void m28834n(StringBuilder sb4, int i14) {
        sb4.append(this.f34880e[(i14 >> 18) & 63]);
        sb4.append(this.f34880e[(i14 >> 12) & 63]);
        sb4.append(this.f34880e[(i14 >> 6) & 63]);
        sb4.append(this.f34880e[i14 & 63]);
    }

    /* renamed from: o */
    public int m28835o(int i14, int i15, byte[] bArr, int i16) {
        byte[] bArr2 = this.f34881f;
        bArr[i16] = bArr2[(i14 >> 18) & 63];
        int i17 = i16 + 2;
        bArr[i16 + 1] = bArr2[(i14 >> 12) & 63];
        if (!m28844x()) {
            if (i15 != 2) {
                return i17;
            }
            int i18 = i16 + 3;
            bArr[i17] = this.f34881f[(i14 >> 6) & 63];
            return i18;
        }
        byte b14 = (byte) this.f34883h;
        int i19 = i16 + 3;
        bArr[i17] = i15 == 2 ? this.f34881f[(i14 >> 6) & 63] : b14;
        int i24 = i16 + 4;
        bArr[i19] = b14;
        return i24;
    }

    /* renamed from: p */
    public int m28836p(int i14, int i15, char[] cArr, int i16) {
        char[] cArr2 = this.f34880e;
        cArr[i16] = cArr2[(i14 >> 18) & 63];
        int i17 = i16 + 2;
        cArr[i16 + 1] = cArr2[(i14 >> 12) & 63];
        if (m28844x()) {
            int i18 = i16 + 3;
            cArr[i17] = i15 == 2 ? this.f34880e[(i14 >> 6) & 63] : this.f34883h;
            int i19 = i16 + 4;
            cArr[i18] = this.f34883h;
            return i19;
        }
        if (i15 != 2) {
            return i17;
        }
        int i24 = i16 + 3;
        cArr[i17] = this.f34880e[(i14 >> 6) & 63];
        return i24;
    }

    /* renamed from: q */
    public void m28837q(StringBuilder sb4, int i14, int i15) {
        sb4.append(this.f34880e[(i14 >> 18) & 63]);
        sb4.append(this.f34880e[(i14 >> 12) & 63]);
        if (m28844x()) {
            sb4.append(i15 == 2 ? this.f34880e[(i14 >> 6) & 63] : this.f34883h);
            sb4.append(this.f34883h);
        } else if (i15 == 2) {
            sb4.append(this.f34880e[(i14 >> 6) & 63]);
        }
    }

    /* renamed from: r */
    public int m28838r() {
        return this.f34884i;
    }

    public Object readResolve() throws IllegalArgumentException {
        C6650a c6650aM28848b = C6651b.m28848b(this.f34882g);
        boolean z14 = this.f34885j;
        boolean z15 = c6650aM28848b.f34885j;
        return (z14 == z15 && this.f34883h == c6650aM28848b.f34883h && this.f34886k == c6650aM28848b.f34886k && this.f34884i == c6650aM28848b.f34884i && z14 == z15) ? c6650aM28848b : new C6650a(c6650aM28848b, this.f34882g, z14, this.f34883h, this.f34886k, this.f34884i);
    }

    /* renamed from: s */
    public String m28839s() {
        return this.f34882g;
    }

    /* renamed from: t */
    public char m28840t() {
        return this.f34883h;
    }

    public String toString() {
        return this.f34882g;
    }

    /* renamed from: u */
    public String m28841u() {
        return String.format("Unexpected end of base64-encoded String: base64 variant '%s' expects padding (one or more '%c' characters) at the end. This Base64Variant might have been incorrectly configured", m28839s(), Character.valueOf(m28840t()));
    }

    /* renamed from: v */
    public boolean m28842v() {
        return this.f34886k == a.PADDING_REQUIRED;
    }

    /* renamed from: w */
    public String m28843w() {
        return String.format("Unexpected end of base64-encoded String: base64 variant '%s' expects no padding at the end while decoding. This Base64Variant might have been incorrectly configured", m28839s());
    }

    /* renamed from: x */
    public boolean m28844x() {
        return this.f34885j;
    }

    /* renamed from: y */
    public boolean m28845y(char c14) {
        return c14 == this.f34883h;
    }

    /* renamed from: z */
    public boolean m28846z(int i14) {
        return i14 == this.f34883h;
    }

    public C6650a(C6650a c6650a, String str, int i14) {
        this(c6650a, str, c6650a.f34885j, c6650a.f34883h, i14);
    }

    public C6650a(C6650a c6650a, String str, boolean z14, char c14, int i14) {
        this(c6650a, str, z14, c14, c6650a.f34886k, i14);
    }

    public C6650a(C6650a c6650a, String str, boolean z14, char c14, a aVar, int i14) {
        int[] iArr = new int[128];
        this.f34879d = iArr;
        char[] cArr = new char[64];
        this.f34880e = cArr;
        byte[] bArr = new byte[64];
        this.f34881f = bArr;
        this.f34882g = str;
        byte[] bArr2 = c6650a.f34881f;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        char[] cArr2 = c6650a.f34880e;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        int[] iArr2 = c6650a.f34879d;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this.f34885j = z14;
        this.f34883h = c14;
        this.f34884i = i14;
        this.f34886k = aVar;
    }
}
