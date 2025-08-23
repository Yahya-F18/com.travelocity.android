package androidx.media3.common.util;

import java.nio.charset.Charset;
import java.util.Arrays;
import mm3.C52597e;
import nm3.AbstractC55519p0;
import okhttp3.internal.http2.Settings;
import okio.Utf8;
import org.msgpack.core.MessagePack;
import qm3.C62652b;
import qm3.C62658h;

/* compiled from: ParsableByteArray.java */
/* renamed from: androidx.media3.common.util.y */
/* loaded from: classes.dex */
public final class C4212y {

    /* renamed from: d */
    public static final char[] f23072d = {'\r', '\n'};

    /* renamed from: e */
    public static final char[] f23073e = {'\n'};

    /* renamed from: f */
    public static final AbstractC55519p0<Charset> f23074f = AbstractC55519p0.m172974H(C52597e.f210588a, C52597e.f210590c, C52597e.f210593f, C52597e.f210591d, C52597e.f210592e);

    /* renamed from: a */
    public byte[] f23075a;

    /* renamed from: b */
    public int f23076b;

    /* renamed from: c */
    public int f23077c;

    public C4212y() {
        this.f23075a = C4197k0.f23025f;
    }

    /* renamed from: A */
    public long m19381A() {
        byte[] bArr = this.f23075a;
        int i14 = this.f23076b;
        this.f23076b = i14 + 1;
        this.f23076b = i14 + 2;
        this.f23076b = i14 + 3;
        long j14 = ((bArr[i14] & 255) << 56) | ((bArr[r2] & 255) << 48) | ((bArr[r7] & 255) << 40);
        this.f23076b = i14 + 4;
        long j15 = j14 | ((bArr[r4] & 255) << 32);
        this.f23076b = i14 + 5;
        long j16 = j15 | ((bArr[r7] & 255) << 24);
        this.f23076b = i14 + 6;
        long j17 = j16 | ((bArr[r4] & 255) << 16);
        this.f23076b = i14 + 7;
        long j18 = j17 | ((bArr[r7] & 255) << 8);
        this.f23076b = i14 + 8;
        return (bArr[r4] & 255) | j18;
    }

    /* renamed from: B */
    public String m19382B() {
        return m19417n((char) 0);
    }

    /* renamed from: C */
    public String m19383C(int i14) {
        if (i14 == 0) {
            return "";
        }
        int i15 = this.f23076b;
        int i16 = (i15 + i14) - 1;
        String strM19200I = C4197k0.m19200I(this.f23075a, i15, (i16 >= this.f23077c || this.f23075a[i16] != 0) ? i14 : i14 - 1);
        this.f23076b += i14;
        return strM19200I;
    }

    /* renamed from: D */
    public short m19384D() {
        byte[] bArr = this.f23075a;
        int i14 = this.f23076b;
        int i15 = i14 + 1;
        this.f23076b = i15;
        int i16 = (bArr[i14] & 255) << 8;
        this.f23076b = i14 + 2;
        return (short) ((bArr[i15] & 255) | i16);
    }

    /* renamed from: E */
    public String m19385E(int i14) {
        return m19386F(i14, C52597e.f210590c);
    }

    /* renamed from: F */
    public String m19386F(int i14, Charset charset) {
        String str = new String(this.f23075a, this.f23076b, i14, charset);
        this.f23076b += i14;
        return str;
    }

    /* renamed from: G */
    public int m19387G() {
        return m19388H() | (m19388H() << 21) | (m19388H() << 14) | (m19388H() << 7);
    }

    /* renamed from: H */
    public int m19388H() {
        byte[] bArr = this.f23075a;
        int i14 = this.f23076b;
        this.f23076b = i14 + 1;
        return bArr[i14] & 255;
    }

    /* renamed from: I */
    public int m19389I() {
        byte[] bArr = this.f23075a;
        int i14 = this.f23076b;
        int i15 = i14 + 1;
        this.f23076b = i15;
        int i16 = (bArr[i14] & 255) << 8;
        this.f23076b = i14 + 2;
        int i17 = (bArr[i15] & 255) | i16;
        this.f23076b = i14 + 4;
        return i17;
    }

    /* renamed from: J */
    public long m19390J() {
        byte[] bArr = this.f23075a;
        int i14 = this.f23076b;
        this.f23076b = i14 + 1;
        this.f23076b = i14 + 2;
        this.f23076b = i14 + 3;
        long j14 = ((bArr[i14] & 255) << 24) | ((bArr[r2] & 255) << 16) | ((bArr[r7] & 255) << 8);
        this.f23076b = i14 + 4;
        return (bArr[r4] & 255) | j14;
    }

    /* renamed from: K */
    public int m19391K() {
        byte[] bArr = this.f23075a;
        int i14 = this.f23076b;
        int i15 = i14 + 1;
        this.f23076b = i15;
        int i16 = (bArr[i14] & 255) << 16;
        int i17 = i14 + 2;
        this.f23076b = i17;
        int i18 = ((bArr[i15] & 255) << 8) | i16;
        this.f23076b = i14 + 3;
        return (bArr[i17] & 255) | i18;
    }

    /* renamed from: L */
    public int m19392L() {
        int iM19420q = m19420q();
        if (iM19420q >= 0) {
            return iM19420q;
        }
        throw new IllegalStateException("Top bit not zero: " + iM19420q);
    }

    /* renamed from: M */
    public long m19393M() {
        long jM19381A = m19381A();
        if (jM19381A >= 0) {
            return jM19381A;
        }
        throw new IllegalStateException("Top bit not zero: " + jM19381A);
    }

    /* renamed from: N */
    public int m19394N() {
        byte[] bArr = this.f23075a;
        int i14 = this.f23076b;
        int i15 = i14 + 1;
        this.f23076b = i15;
        int i16 = (bArr[i14] & 255) << 8;
        this.f23076b = i14 + 2;
        return (bArr[i15] & 255) | i16;
    }

    /* renamed from: O */
    public long m19395O() {
        int i14;
        int i15;
        long j14 = this.f23075a[this.f23076b];
        int i16 = 7;
        while (true) {
            if (i16 < 0) {
                break;
            }
            if (((1 << i16) & j14) != 0) {
                i16--;
            } else if (i16 < 6) {
                j14 &= r6 - 1;
                i15 = 7 - i16;
            } else if (i16 == 7) {
                i15 = 1;
            }
        }
        i15 = 0;
        if (i15 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j14);
        }
        for (i14 = 1; i14 < i15; i14++) {
            if ((this.f23075a[this.f23076b + i14] & MessagePack.Code.NIL) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j14);
            }
            j14 = (j14 << 6) | (r3 & Utf8.REPLACEMENT_BYTE);
        }
        this.f23076b += i15;
        return j14;
    }

    /* renamed from: P */
    public Charset m19396P() {
        if (m19404a() >= 3) {
            byte[] bArr = this.f23075a;
            int i14 = this.f23076b;
            if (bArr[i14] == -17 && bArr[i14 + 1] == -69 && bArr[i14 + 2] == -65) {
                this.f23076b = i14 + 3;
                return C52597e.f210590c;
            }
        }
        if (m19404a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f23075a;
        int i15 = this.f23076b;
        byte b14 = bArr2[i15];
        if (b14 == -2 && bArr2[i15 + 1] == -1) {
            this.f23076b = i15 + 2;
            return C52597e.f210591d;
        }
        if (b14 != -1 || bArr2[i15 + 1] != -2) {
            return null;
        }
        this.f23076b = i15 + 2;
        return C52597e.f210592e;
    }

    /* renamed from: Q */
    public void m19397Q(int i14) {
        m19399S(m19405b() < i14 ? new byte[i14] : this.f23075a, i14);
    }

    /* renamed from: R */
    public void m19398R(byte[] bArr) {
        m19399S(bArr, bArr.length);
    }

    /* renamed from: S */
    public void m19399S(byte[] bArr, int i14) {
        this.f23075a = bArr;
        this.f23077c = i14;
        this.f23076b = 0;
    }

    /* renamed from: T */
    public void m19400T(int i14) {
        C4176a.m19070a(i14 >= 0 && i14 <= this.f23075a.length);
        this.f23077c = i14;
    }

    /* renamed from: U */
    public void m19401U(int i14) {
        C4176a.m19070a(i14 >= 0 && i14 <= this.f23077c);
        this.f23076b = i14;
    }

    /* renamed from: V */
    public void m19402V(int i14) {
        m19401U(this.f23076b + i14);
    }

    /* renamed from: W */
    public final void m19403W(Charset charset) {
        if (m19416m(charset, f23072d) == '\r') {
            m19416m(charset, f23073e);
        }
    }

    /* renamed from: a */
    public int m19404a() {
        return this.f23077c - this.f23076b;
    }

    /* renamed from: b */
    public int m19405b() {
        return this.f23075a.length;
    }

    /* renamed from: c */
    public void m19406c(int i14) {
        if (i14 > m19405b()) {
            this.f23075a = Arrays.copyOf(this.f23075a, i14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m19407d(java.nio.charset.Charset r5) {
        /*
            r4 = this;
            java.nio.charset.Charset r0 = mm3.C52597e.f210590c
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L43
            java.nio.charset.Charset r0 = mm3.C52597e.f210588a
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L11
            goto L43
        L11:
            java.nio.charset.Charset r0 = mm3.C52597e.f210593f
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L41
            java.nio.charset.Charset r0 = mm3.C52597e.f210592e
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L41
            java.nio.charset.Charset r0 = mm3.C52597e.f210591d
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L2a
            goto L41
        L2a:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unsupported charset: "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        L41:
            r0 = 2
            goto L44
        L43:
            r0 = 1
        L44:
            int r1 = r4.f23076b
        L46:
            int r2 = r4.f23077c
            int r3 = r0 + (-1)
            int r3 = r2 - r3
            if (r1 >= r3) goto La5
            java.nio.charset.Charset r2 = mm3.C52597e.f210590c
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L5e
            java.nio.charset.Charset r2 = mm3.C52597e.f210588a
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L69
        L5e:
            byte[] r2 = r4.f23075a
            r2 = r2[r1]
            boolean r2 = androidx.media3.common.util.C4197k0.m19205K0(r2)
            if (r2 == 0) goto L69
            goto La2
        L69:
            java.nio.charset.Charset r2 = mm3.C52597e.f210593f
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L79
            java.nio.charset.Charset r2 = mm3.C52597e.f210591d
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L8a
        L79:
            byte[] r2 = r4.f23075a
            r3 = r2[r1]
            if (r3 != 0) goto L8a
            int r3 = r1 + 1
            r2 = r2[r3]
            boolean r2 = androidx.media3.common.util.C4197k0.m19205K0(r2)
            if (r2 == 0) goto L8a
            goto La2
        L8a:
            java.nio.charset.Charset r2 = mm3.C52597e.f210592e
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto La3
            byte[] r2 = r4.f23075a
            int r3 = r1 + 1
            r3 = r2[r3]
            if (r3 != 0) goto La3
            r2 = r2[r1]
            boolean r2 = androidx.media3.common.util.C4197k0.m19205K0(r2)
            if (r2 == 0) goto La3
        La2:
            return r1
        La3:
            int r1 = r1 + r0
            goto L46
        La5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.common.util.C4212y.m19407d(java.nio.charset.Charset):int");
    }

    /* renamed from: e */
    public byte[] m19408e() {
        return this.f23075a;
    }

    /* renamed from: f */
    public int m19409f() {
        return this.f23076b;
    }

    /* renamed from: g */
    public int m19410g() {
        return this.f23077c;
    }

    /* renamed from: h */
    public char m19411h(Charset charset) {
        C4176a.m19071b(f23074f.contains(charset), "Unsupported charset: " + charset);
        return (char) (m19412i(charset) >> 16);
    }

    /* renamed from: i */
    public final int m19412i(Charset charset) {
        byte bM194973a;
        char cM194975c;
        int i14 = 1;
        if ((charset.equals(C52597e.f210590c) || charset.equals(C52597e.f210588a)) && m19404a() >= 1) {
            bM194973a = (byte) C62652b.m194973a(C62658h.m194994b(this.f23075a[this.f23076b]));
        } else {
            if ((charset.equals(C52597e.f210593f) || charset.equals(C52597e.f210591d)) && m19404a() >= 2) {
                byte[] bArr = this.f23075a;
                int i15 = this.f23076b;
                cM194975c = C62652b.m194975c(bArr[i15], bArr[i15 + 1]);
            } else {
                if (!charset.equals(C52597e.f210592e) || m19404a() < 2) {
                    return 0;
                }
                byte[] bArr2 = this.f23075a;
                int i16 = this.f23076b;
                cM194975c = C62652b.m194975c(bArr2[i16 + 1], bArr2[i16]);
            }
            bM194973a = (byte) cM194975c;
            i14 = 2;
        }
        return (C62652b.m194973a(bM194973a) << 16) + i14;
    }

    /* renamed from: j */
    public int m19413j() {
        return this.f23075a[this.f23076b] & 255;
    }

    /* renamed from: k */
    public void m19414k(C4211x c4211x, int i14) {
        m19415l(c4211x.f23068a, 0, i14);
        c4211x.m19377p(0);
    }

    /* renamed from: l */
    public void m19415l(byte[] bArr, int i14, int i15) {
        System.arraycopy(this.f23075a, this.f23076b, bArr, i14, i15);
        this.f23076b += i15;
    }

    /* renamed from: m */
    public final char m19416m(Charset charset, char[] cArr) {
        int iM19412i = m19412i(charset);
        if (iM19412i == 0) {
            return (char) 0;
        }
        char c14 = (char) (iM19412i >> 16);
        if (!C62652b.m194974b(cArr, c14)) {
            return (char) 0;
        }
        this.f23076b += iM19412i & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        return c14;
    }

    /* renamed from: n */
    public String m19417n(char c14) {
        if (m19404a() == 0) {
            return null;
        }
        int i14 = this.f23076b;
        while (i14 < this.f23077c && this.f23075a[i14] != c14) {
            i14++;
        }
        byte[] bArr = this.f23075a;
        int i15 = this.f23076b;
        String strM19200I = C4197k0.m19200I(bArr, i15, i14 - i15);
        this.f23076b = i14;
        if (i14 < this.f23077c) {
            this.f23076b = i14 + 1;
        }
        return strM19200I;
    }

    /* renamed from: o */
    public double m19418o() {
        return Double.longBitsToDouble(m19381A());
    }

    /* renamed from: p */
    public float m19419p() {
        return Float.intBitsToFloat(m19420q());
    }

    /* renamed from: q */
    public int m19420q() {
        byte[] bArr = this.f23075a;
        int i14 = this.f23076b;
        int i15 = i14 + 1;
        this.f23076b = i15;
        int i16 = (bArr[i14] & 255) << 24;
        int i17 = i14 + 2;
        this.f23076b = i17;
        int i18 = ((bArr[i15] & 255) << 16) | i16;
        int i19 = i14 + 3;
        this.f23076b = i19;
        int i24 = i18 | ((bArr[i17] & 255) << 8);
        this.f23076b = i14 + 4;
        return (bArr[i19] & 255) | i24;
    }

    /* renamed from: r */
    public int m19421r() {
        byte[] bArr = this.f23075a;
        int i14 = this.f23076b;
        int i15 = i14 + 1;
        this.f23076b = i15;
        int i16 = ((bArr[i14] & 255) << 24) >> 8;
        int i17 = i14 + 2;
        this.f23076b = i17;
        int i18 = ((bArr[i15] & 255) << 8) | i16;
        this.f23076b = i14 + 3;
        return (bArr[i17] & 255) | i18;
    }

    /* renamed from: s */
    public String m19422s() {
        return m19423t(C52597e.f210590c);
    }

    /* renamed from: t */
    public String m19423t(Charset charset) {
        C4176a.m19071b(f23074f.contains(charset), "Unsupported charset: " + charset);
        if (m19404a() == 0) {
            return null;
        }
        if (!charset.equals(C52597e.f210588a)) {
            m19396P();
        }
        String strM19386F = m19386F(m19407d(charset) - this.f23076b, charset);
        if (this.f23076b == this.f23077c) {
            return strM19386F;
        }
        m19403W(charset);
        return strM19386F;
    }

    /* renamed from: u */
    public int m19424u() {
        byte[] bArr = this.f23075a;
        int i14 = this.f23076b;
        int i15 = i14 + 1;
        this.f23076b = i15;
        int i16 = bArr[i14] & 255;
        int i17 = i14 + 2;
        this.f23076b = i17;
        int i18 = ((bArr[i15] & 255) << 8) | i16;
        int i19 = i14 + 3;
        this.f23076b = i19;
        int i24 = i18 | ((bArr[i17] & 255) << 16);
        this.f23076b = i14 + 4;
        return ((bArr[i19] & 255) << 24) | i24;
    }

    /* renamed from: v */
    public long m19425v() {
        byte[] bArr = this.f23075a;
        int i14 = this.f23076b;
        this.f23076b = i14 + 1;
        this.f23076b = i14 + 2;
        this.f23076b = i14 + 3;
        long j14 = (bArr[i14] & 255) | ((bArr[r2] & 255) << 8) | ((bArr[r7] & 255) << 16);
        this.f23076b = i14 + 4;
        long j15 = j14 | ((bArr[r8] & 255) << 24);
        this.f23076b = i14 + 5;
        long j16 = j15 | ((bArr[r7] & 255) << 32);
        this.f23076b = i14 + 6;
        long j17 = j16 | ((bArr[r8] & 255) << 40);
        this.f23076b = i14 + 7;
        long j18 = j17 | ((bArr[r7] & 255) << 48);
        this.f23076b = i14 + 8;
        return ((bArr[r8] & 255) << 56) | j18;
    }

    /* renamed from: w */
    public short m19426w() {
        byte[] bArr = this.f23075a;
        int i14 = this.f23076b;
        int i15 = i14 + 1;
        this.f23076b = i15;
        int i16 = bArr[i14] & 255;
        this.f23076b = i14 + 2;
        return (short) (((bArr[i15] & 255) << 8) | i16);
    }

    /* renamed from: x */
    public long m19427x() {
        byte[] bArr = this.f23075a;
        int i14 = this.f23076b;
        this.f23076b = i14 + 1;
        this.f23076b = i14 + 2;
        this.f23076b = i14 + 3;
        long j14 = (bArr[i14] & 255) | ((bArr[r2] & 255) << 8) | ((bArr[r7] & 255) << 16);
        this.f23076b = i14 + 4;
        return ((bArr[r4] & 255) << 24) | j14;
    }

    /* renamed from: y */
    public int m19428y() {
        int iM19424u = m19424u();
        if (iM19424u >= 0) {
            return iM19424u;
        }
        throw new IllegalStateException("Top bit not zero: " + iM19424u);
    }

    /* renamed from: z */
    public int m19429z() {
        byte[] bArr = this.f23075a;
        int i14 = this.f23076b;
        int i15 = i14 + 1;
        this.f23076b = i15;
        int i16 = bArr[i14] & 255;
        this.f23076b = i14 + 2;
        return ((bArr[i15] & 255) << 8) | i16;
    }

    public C4212y(int i14) {
        this.f23075a = new byte[i14];
        this.f23077c = i14;
    }

    public C4212y(byte[] bArr) {
        this.f23075a = bArr;
        this.f23077c = bArr.length;
    }

    public C4212y(byte[] bArr, int i14) {
        this.f23075a = bArr;
        this.f23077c = i14;
    }
}
