package fj3;

import bj3.AbstractC6655f;
import bj3.AbstractC6658i;
import bj3.AbstractC6660k;
import bj3.C6650a;
import bj3.InterfaceC6661l;
import bj3.InterfaceC6662m;
import com.expedia.bookings.data.SuggestionResultType;
import ej3.C24961b;
import ej3.C24964e;
import ej3.C24968i;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: UTF8JsonGenerator.java */
/* renamed from: fj3.h */
/* loaded from: classes9.dex */
public class C27365h extends AbstractC27360c {

    /* renamed from: D */
    public static final byte[] f100669D = C24961b.m74133c();

    /* renamed from: E */
    public static final byte[] f100670E = {110, 117, 108, 108};

    /* renamed from: F */
    public static final byte[] f100671F = {116, 114, 117, 101};

    /* renamed from: G */
    public static final byte[] f100672G = {102, 97, 108, 115, 101};

    /* renamed from: A */
    public char[] f100673A;

    /* renamed from: B */
    public final int f100674B;

    /* renamed from: C */
    public boolean f100675C;

    /* renamed from: u */
    public final OutputStream f100676u;

    /* renamed from: v */
    public byte f100677v;

    /* renamed from: w */
    public byte[] f100678w;

    /* renamed from: x */
    public int f100679x;

    /* renamed from: y */
    public final int f100680y;

    /* renamed from: z */
    public final int f100681z;

    public C27365h(C24964e c24964e, int i14, AbstractC6660k abstractC6660k, OutputStream outputStream, char c14) {
        super(c24964e, i14, abstractC6660k);
        this.f100676u = outputStream;
        this.f100677v = (byte) c14;
        if (c14 != '\"') {
            this.f100618o = C24961b.m74136f(c14);
        }
        this.f100675C = true;
        byte[] bArrM74170j = c24964e.m74170j();
        this.f100678w = bArrM74170j;
        int length = bArrM74170j.length;
        this.f100680y = length;
        this.f100681z = length >> 3;
        char[] cArrM74165e = c24964e.m74165e();
        this.f100673A = cArrM74165e;
        this.f100674B = cArrM74165e.length;
        if (mo4097v(AbstractC6655f.b.ESCAPE_NON_ASCII)) {
            mo28882I(127);
        }
    }

    @Override // cj3.AbstractC8291a
    /* renamed from: B1 */
    public final void mo33992B1(String str) throws IOException {
        byte b14;
        int iM81358x = this.f42527k.m81358x();
        if (this.f34926d != null) {
            m81331D1(str, iM81358x);
            return;
        }
        if (iM81358x == 1) {
            b14 = 44;
        } else {
            if (iM81358x != 2) {
                if (iM81358x != 3) {
                    if (iM81358x != 5) {
                        return;
                    }
                    m81330C1(str);
                    return;
                }
                InterfaceC6662m interfaceC6662m = this.f100620q;
                if (interfaceC6662m != null) {
                    byte[] bArrMo28981g = interfaceC6662m.mo28981g();
                    if (bArrMo28981g.length > 0) {
                        m81418N1(bArrMo28981g);
                        return;
                    }
                    return;
                }
                return;
            }
            b14 = 58;
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i14 = this.f100679x;
        this.f100679x = i14 + 1;
        bArr[i14] = b14;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: C0 */
    public void mo4044C0() throws IOException {
        mo33992B1("write a null");
        m81420P1();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: E0 */
    public void mo4047E0(double d14) throws IOException {
        if (this.f42526j || (C24968i.m74222o(d14) && AbstractC6655f.b.QUOTE_NON_NUMERIC_NUMBERS.m28909i(this.f42525i))) {
            mo4094s1(String.valueOf(d14));
        } else {
            mo33992B1("write a number");
            mo4076g1(String.valueOf(d14));
        }
    }

    /* renamed from: E1 */
    public final void m81409E1() throws IOException {
        int i14 = this.f100679x;
        if (i14 > 0) {
            this.f100679x = 0;
            this.f100676u.write(this.f100678w, 0, i14);
        }
    }

    /* renamed from: F1 */
    public final int m81410F1(int i14, int i15) throws IOException {
        byte[] bArr = this.f100678w;
        if (i14 < 55296 || i14 > 57343) {
            bArr[i15] = (byte) ((i14 >> 12) | 224);
            int i16 = i15 + 2;
            bArr[i15 + 1] = (byte) (((i14 >> 6) & 63) | 128);
            int i17 = i15 + 3;
            bArr[i16] = (byte) ((i14 & 63) | 128);
            return i17;
        }
        bArr[i15] = 92;
        bArr[i15 + 1] = 117;
        byte[] bArr2 = f100669D;
        bArr[i15 + 2] = bArr2[(i14 >> 12) & 15];
        bArr[i15 + 3] = bArr2[(i14 >> 8) & 15];
        int i18 = i15 + 5;
        bArr[i15 + 4] = bArr2[(i14 >> 4) & 15];
        int i19 = i15 + 6;
        bArr[i18] = bArr2[i14 & 15];
        return i19;
    }

    /* renamed from: G1 */
    public final int m81411G1(int i14, char[] cArr, int i15, int i16) throws IOException {
        if (i14 >= 55296 && i14 <= 57343) {
            if (i15 >= i16 || cArr == null) {
                m28888a(String.format("Split surrogate on writeRaw() input (last character): first character 0x%4x", Integer.valueOf(i14)));
            } else {
                m81412H1(i14, cArr[i15]);
            }
            return i15 + 1;
        }
        byte[] bArr = this.f100678w;
        int i17 = this.f100679x;
        int i18 = i17 + 1;
        this.f100679x = i18;
        bArr[i17] = (byte) ((i14 >> 12) | 224);
        int i19 = i17 + 2;
        this.f100679x = i19;
        bArr[i18] = (byte) (((i14 >> 6) & 63) | 128);
        this.f100679x = i17 + 3;
        bArr[i19] = (byte) ((i14 & 63) | 128);
        return i15;
    }

    /* renamed from: H1 */
    public final void m81412H1(int i14, int i15) throws IOException {
        int iM33991A1 = m33991A1(i14, i15);
        if (this.f100679x + 4 > this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i16 = this.f100679x;
        int i17 = i16 + 1;
        this.f100679x = i17;
        bArr[i16] = (byte) ((iM33991A1 >> 18) | 240);
        int i18 = i16 + 2;
        this.f100679x = i18;
        bArr[i17] = (byte) (((iM33991A1 >> 12) & 63) | 128);
        int i19 = i16 + 3;
        this.f100679x = i19;
        bArr[i18] = (byte) (((iM33991A1 >> 6) & 63) | 128);
        this.f100679x = i16 + 4;
        bArr[i19] = (byte) ((iM33991A1 & 63) | 128);
    }

    /* renamed from: I1 */
    public final int m81413I1(InputStream inputStream, byte[] bArr, int i14, int i15, int i16) throws IOException {
        int i17;
        int i18 = 0;
        while (i14 < i15) {
            bArr[i18] = bArr[i14];
            i18++;
            i14++;
        }
        int iMin = Math.min(i16, bArr.length);
        do {
            int i19 = iMin - i18;
            if (i19 == 0 || (i17 = inputStream.read(bArr, i18, i19)) < 0) {
                return i18;
            }
            i18 += i17;
        } while (i18 < 3);
        return i18;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: J0 */
    public void mo4053J0(float f14) throws IOException {
        if (this.f42526j || (C24968i.m74223p(f14) && AbstractC6655f.b.QUOTE_NON_NUMERIC_NUMBERS.m28909i(this.f42525i))) {
            mo4094s1(String.valueOf(f14));
        } else {
            mo33992B1("write a number");
            mo4076g1(String.valueOf(f14));
        }
    }

    /* renamed from: J1 */
    public void m81414J1() {
        byte[] bArr = this.f100678w;
        if (bArr != null && this.f100675C) {
            this.f100678w = null;
            this.f100617n.m74180t(bArr);
        }
        char[] cArr = this.f100673A;
        if (cArr != null) {
            this.f100673A = null;
            this.f100617n.m74176p(cArr);
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: K0 */
    public void mo4055K0(int i14) throws IOException {
        mo33992B1("write a number");
        if (this.f100679x + 11 >= this.f100680y) {
            m81409E1();
        }
        if (this.f42526j) {
            m81423S1(i14);
        } else {
            this.f100679x = C24968i.m74224q(i14, this.f100678w, this.f100679x);
        }
    }

    /* renamed from: K1 */
    public final int m81415K1(C6650a c6650a, InputStream inputStream, byte[] bArr) throws IOException {
        byte[] bArr2 = bArr;
        int i14 = this.f100680y - 6;
        int i15 = 2;
        int i16 = -3;
        int iM28838r = c6650a.m28838r() >> 2;
        int i17 = 0;
        int iM81413I1 = 0;
        int i18 = 0;
        while (true) {
            if (i17 > i16) {
                iM81413I1 = m81413I1(inputStream, bArr2, i17, iM81413I1, bArr2.length);
                if (iM81413I1 < 3) {
                    break;
                }
                i16 = iM81413I1 - 3;
                i17 = 0;
            }
            if (this.f100679x > i14) {
                m81409E1();
            }
            int i19 = i17 + 2;
            int i24 = ((bArr[i17 + 1] & 255) | (bArr[i17] << 8)) << 8;
            i17 += 3;
            i18 += 3;
            int iM28832l = c6650a.m28832l(i24 | (bArr[i19] & 255), this.f100678w, this.f100679x);
            this.f100679x = iM28832l;
            iM28838r--;
            if (iM28838r <= 0) {
                byte[] bArr3 = this.f100678w;
                int i25 = iM28832l + 1;
                this.f100679x = i25;
                bArr3[iM28832l] = 92;
                this.f100679x = iM28832l + 2;
                bArr3[i25] = 110;
                iM28838r = c6650a.m28838r() >> 2;
            }
            bArr2 = bArr;
        }
        if (iM81413I1 <= 0) {
            return i18;
        }
        if (this.f100679x > i14) {
            m81409E1();
        }
        int i26 = bArr[0] << 16;
        if (1 < iM81413I1) {
            i26 |= (bArr[1] & 255) << 8;
        } else {
            i15 = 1;
        }
        int i27 = i18 + i15;
        this.f100679x = c6650a.m28835o(i26, i15, this.f100678w, this.f100679x);
        return i27;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: L0 */
    public void mo4057L0(long j14) throws IOException {
        mo33992B1("write a number");
        if (this.f42526j) {
            m81424T1(j14);
            return;
        }
        if (this.f100679x + 21 >= this.f100680y) {
            m81409E1();
        }
        this.f100679x = C24968i.m74226s(j14, this.f100678w, this.f100679x);
    }

    /* renamed from: L1 */
    public final int m81416L1(C6650a c6650a, InputStream inputStream, byte[] bArr, int i14) throws IOException {
        C27365h c27365h;
        InputStream inputStream2;
        byte[] bArr2;
        int iM81413I1;
        int i15 = this.f100680y - 6;
        int i16 = 2;
        int iM28838r = c6650a.m28838r() >> 2;
        int i17 = -3;
        int i18 = i14;
        int i19 = 0;
        int iM81413I12 = 0;
        while (true) {
            if (i18 <= 2) {
                c27365h = this;
                inputStream2 = inputStream;
                bArr2 = bArr;
                break;
            }
            c27365h = this;
            inputStream2 = inputStream;
            bArr2 = bArr;
            if (i19 > i17) {
                iM81413I12 = c27365h.m81413I1(inputStream2, bArr2, i19, iM81413I12, i18);
                if (iM81413I12 < 3) {
                    i19 = 0;
                    break;
                }
                i17 = iM81413I12 - 3;
                i19 = 0;
            }
            if (c27365h.f100679x > i15) {
                c27365h.m81409E1();
            }
            int i24 = i19 + 2;
            int i25 = ((bArr2[i19 + 1] & 255) | (bArr2[i19] << 8)) << 8;
            i19 += 3;
            i18 -= 3;
            int iM28832l = c6650a.m28832l(i25 | (bArr2[i24] & 255), c27365h.f100678w, c27365h.f100679x);
            c27365h.f100679x = iM28832l;
            iM28838r--;
            if (iM28838r <= 0) {
                byte[] bArr3 = c27365h.f100678w;
                int i26 = iM28832l + 1;
                c27365h.f100679x = i26;
                bArr3[iM28832l] = 92;
                c27365h.f100679x = iM28832l + 2;
                bArr3[i26] = 110;
                iM28838r = c6650a.m28838r() >> 2;
            }
            this = c27365h;
            inputStream = inputStream2;
            bArr = bArr2;
        }
        if (i18 <= 0 || (iM81413I1 = c27365h.m81413I1(inputStream2, bArr2, i19, iM81413I12, i18)) <= 0) {
            return i18;
        }
        if (c27365h.f100679x > i15) {
            c27365h.m81409E1();
        }
        int i27 = bArr2[0] << 16;
        if (1 < iM81413I1) {
            i27 |= (bArr2[1] & 255) << 8;
        } else {
            i16 = 1;
        }
        c27365h.f100679x = c6650a.m28835o(i27, i16, c27365h.f100678w, c27365h.f100679x);
        return i18 - i16;
    }

    /* renamed from: M1 */
    public final void m81417M1(C6650a c6650a, byte[] bArr, int i14, int i15) throws IOException {
        int iM28832l;
        int i16 = i15 - 3;
        int i17 = this.f100680y - 6;
        int iM28838r = c6650a.m28838r();
        loop0: while (true) {
            int i18 = iM28838r >> 2;
            while (i14 <= i16) {
                if (this.f100679x > i17) {
                    m81409E1();
                }
                int i19 = i14 + 2;
                int i24 = ((bArr[i14 + 1] & 255) | (bArr[i14] << 8)) << 8;
                i14 += 3;
                iM28832l = c6650a.m28832l(i24 | (bArr[i19] & 255), this.f100678w, this.f100679x);
                this.f100679x = iM28832l;
                i18--;
                if (i18 <= 0) {
                    break;
                }
            }
            byte[] bArr2 = this.f100678w;
            int i25 = iM28832l + 1;
            this.f100679x = i25;
            bArr2[iM28832l] = 92;
            this.f100679x = iM28832l + 2;
            bArr2[i25] = 110;
            iM28838r = c6650a.m28838r();
        }
        int i26 = i15 - i14;
        if (i26 > 0) {
            if (this.f100679x > i17) {
                m81409E1();
            }
            int i27 = i14 + 1;
            int i28 = bArr[i14] << 16;
            if (i26 == 2) {
                i28 |= (bArr[i27] & 255) << 8;
            }
            this.f100679x = c6650a.m28835o(i28, i26, this.f100678w, this.f100679x);
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: N0 */
    public void mo4060N0(String str) throws IOException {
        mo33992B1("write a number");
        if (str == null) {
            m81420P1();
        } else if (this.f42526j) {
            m81425U1(str);
        } else {
            mo4076g1(str);
        }
    }

    /* renamed from: N1 */
    public final void m81418N1(byte[] bArr) throws IOException {
        int length = bArr.length;
        if (this.f100679x + length > this.f100680y) {
            m81409E1();
            if (length > 512) {
                this.f100676u.write(bArr, 0, length);
                return;
            }
        }
        System.arraycopy(bArr, 0, this.f100678w, this.f100679x, length);
        this.f100679x += length;
    }

    /* renamed from: O1 */
    public final int m81419O1(int i14, int i15) throws IOException {
        int i16;
        byte[] bArr = this.f100678w;
        bArr[i15] = 92;
        int i17 = i15 + 2;
        bArr[i15 + 1] = 117;
        if (i14 > 255) {
            int i18 = i14 >> 8;
            int i19 = i18 & SuggestionResultType.REGION;
            int i24 = i15 + 3;
            byte[] bArr2 = f100669D;
            bArr[i17] = bArr2[i19 >> 4];
            i16 = i15 + 4;
            bArr[i24] = bArr2[i18 & 15];
            i14 &= SuggestionResultType.REGION;
        } else {
            int i25 = i15 + 3;
            bArr[i17] = 48;
            i16 = i15 + 4;
            bArr[i25] = 48;
        }
        int i26 = i16 + 1;
        byte[] bArr3 = f100669D;
        bArr[i16] = bArr3[i14 >> 4];
        int i27 = i16 + 2;
        bArr[i26] = bArr3[i14 & 15];
        return i27;
    }

    /* renamed from: P1 */
    public final void m81420P1() throws IOException {
        if (this.f100679x + 4 >= this.f100680y) {
            m81409E1();
        }
        System.arraycopy(f100670E, 0, this.f100678w, this.f100679x, 4);
        this.f100679x += 4;
    }

    /* renamed from: Q1 */
    public final void m81421Q1(InterfaceC6662m interfaceC6662m) throws IOException {
        int iM81357w = this.f42527k.m81357w(interfaceC6662m.getValue());
        if (iM81357w == 4) {
            m28888a("Can not write a field name, expecting a value");
        }
        if (iM81357w == 1) {
            this.f34926d.mo28973j(this);
        } else {
            this.f34926d.mo28972i(this);
        }
        boolean z14 = this.f100621r;
        if (!z14) {
            if (this.f100679x >= this.f100680y) {
                m81409E1();
            }
            byte[] bArr = this.f100678w;
            int i14 = this.f100679x;
            this.f100679x = i14 + 1;
            bArr[i14] = this.f100677v;
        }
        int iMo28977c = interfaceC6662m.mo28977c(this.f100678w, this.f100679x);
        if (iMo28977c < 0) {
            m81418N1(interfaceC6662m.mo28976b());
        } else {
            this.f100679x += iMo28977c;
        }
        if (z14) {
            return;
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr2 = this.f100678w;
        int i15 = this.f100679x;
        this.f100679x = i15 + 1;
        bArr2[i15] = this.f100677v;
    }

    /* renamed from: R1 */
    public final void m81422R1(String str) throws IOException {
        int iM81357w = this.f42527k.m81357w(str);
        if (iM81357w == 4) {
            m28888a("Can not write a field name, expecting a value");
        }
        if (iM81357w == 1) {
            this.f34926d.mo28973j(this);
        } else {
            this.f34926d.mo28972i(this);
        }
        if (this.f100621r) {
            m81436f2(str, false);
            return;
        }
        int length = str.length();
        if (length > this.f100674B) {
            m81436f2(str, true);
            return;
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i14 = this.f100679x;
        this.f100679x = i14 + 1;
        bArr[i14] = this.f100677v;
        str.getChars(0, length, this.f100673A, 0);
        if (length <= this.f100681z) {
            if (this.f100679x + length > this.f100680y) {
                m81409E1();
            }
            m81430Z1(this.f100673A, 0, length);
        } else {
            m81437g2(this.f100673A, 0, length);
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr2 = this.f100678w;
        int i15 = this.f100679x;
        this.f100679x = i15 + 1;
        bArr2[i15] = this.f100677v;
    }

    /* renamed from: S1 */
    public final void m81423S1(int i14) throws IOException {
        if (this.f100679x + 13 >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i15 = this.f100679x;
        int i16 = i15 + 1;
        this.f100679x = i16;
        bArr[i15] = this.f100677v;
        int iM74224q = C24968i.m74224q(i14, bArr, i16);
        byte[] bArr2 = this.f100678w;
        this.f100679x = iM74224q + 1;
        bArr2[iM74224q] = this.f100677v;
    }

    /* renamed from: T1 */
    public final void m81424T1(long j14) throws IOException {
        if (this.f100679x + 23 >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i14 = this.f100679x;
        int i15 = i14 + 1;
        this.f100679x = i15;
        bArr[i14] = this.f100677v;
        int iM74226s = C24968i.m74226s(j14, bArr, i15);
        byte[] bArr2 = this.f100678w;
        this.f100679x = iM74226s + 1;
        bArr2[iM74226s] = this.f100677v;
    }

    /* renamed from: U1 */
    public final void m81425U1(String str) throws IOException {
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i14 = this.f100679x;
        this.f100679x = i14 + 1;
        bArr[i14] = this.f100677v;
        mo4076g1(str);
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr2 = this.f100678w;
        int i15 = this.f100679x;
        this.f100679x = i15 + 1;
        bArr2[i15] = this.f100677v;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: V0 */
    public void mo4067V0(BigDecimal bigDecimal) throws IOException {
        mo33992B1("write a number");
        if (bigDecimal == null) {
            m81420P1();
        } else if (this.f42526j) {
            m81425U1(m33993y1(bigDecimal));
        } else {
            mo4076g1(m33993y1(bigDecimal));
        }
    }

    /* renamed from: V1 */
    public final void m81426V1(short s14) throws IOException {
        if (this.f100679x + 8 >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i14 = this.f100679x;
        int i15 = i14 + 1;
        this.f100679x = i15;
        bArr[i14] = this.f100677v;
        int iM74224q = C24968i.m74224q(s14, bArr, i15);
        byte[] bArr2 = this.f100678w;
        this.f100679x = iM74224q + 1;
        bArr2[iM74224q] = this.f100677v;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: W0 */
    public void mo4068W0(BigInteger bigInteger) throws IOException {
        mo33992B1("write a number");
        if (bigInteger == null) {
            m81420P1();
        } else if (this.f42526j) {
            m81425U1(bigInteger.toString());
        } else {
            mo4076g1(bigInteger.toString());
        }
    }

    /* renamed from: W1 */
    public final void m81427W1(char[] cArr, int i14, int i15) throws IOException {
        while (i14 < i15) {
            do {
                char c14 = cArr[i14];
                if (c14 > 127) {
                    i14++;
                    if (c14 < 2048) {
                        byte[] bArr = this.f100678w;
                        int i16 = this.f100679x;
                        int i17 = i16 + 1;
                        this.f100679x = i17;
                        bArr[i16] = (byte) ((c14 >> 6) | 192);
                        this.f100679x = i16 + 2;
                        bArr[i17] = (byte) ((c14 & '?') | 128);
                    } else {
                        i14 = m81411G1(c14, cArr, i14, i15);
                    }
                } else {
                    byte[] bArr2 = this.f100678w;
                    int i18 = this.f100679x;
                    this.f100679x = i18 + 1;
                    bArr2[i18] = (byte) c14;
                    i14++;
                }
            } while (i14 < i15);
            return;
        }
    }

    /* renamed from: X1 */
    public final void m81428X1(char[] cArr, int i14, int i15) throws IOException {
        int i16 = this.f100680y;
        byte[] bArr = this.f100678w;
        int i17 = i15 + i14;
        while (i14 < i17) {
            do {
                char c14 = cArr[i14];
                if (c14 >= 128) {
                    if (this.f100679x + 3 >= this.f100680y) {
                        m81409E1();
                    }
                    int i18 = i14 + 1;
                    char c15 = cArr[i14];
                    if (c15 < 2048) {
                        int i19 = this.f100679x;
                        int i24 = i19 + 1;
                        this.f100679x = i24;
                        bArr[i19] = (byte) ((c15 >> 6) | 192);
                        this.f100679x = i19 + 2;
                        bArr[i24] = (byte) ((c15 & '?') | 128);
                        i14 = i18;
                    } else {
                        i14 = m81411G1(c15, cArr, i18, i17);
                    }
                } else {
                    if (this.f100679x >= i16) {
                        m81409E1();
                    }
                    int i25 = this.f100679x;
                    this.f100679x = i25 + 1;
                    bArr[i25] = (byte) c14;
                    i14++;
                }
            } while (i14 < i17);
            return;
        }
    }

    /* renamed from: Y1 */
    public final void m81429Y1(String str, int i14, int i15) throws IOException {
        int i16 = i15 + i14;
        int i17 = this.f100679x;
        byte[] bArr = this.f100678w;
        int[] iArr = this.f100618o;
        while (i14 < i16) {
            char cCharAt = str.charAt(i14);
            if (cCharAt > 127 || iArr[cCharAt] != 0) {
                break;
            }
            bArr[i17] = (byte) cCharAt;
            i14++;
            i17++;
        }
        this.f100679x = i17;
        if (i14 < i16) {
            if (this.f100619p == 0) {
                m81431a2(str, i14, i16);
            } else {
                m81433c2(str, i14, i16);
            }
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: Z0 */
    public void mo4069Z0(short s14) throws IOException {
        mo33992B1("write a number");
        if (this.f100679x + 6 >= this.f100680y) {
            m81409E1();
        }
        if (this.f42526j) {
            m81426V1(s14);
        } else {
            this.f100679x = C24968i.m74224q(s14, this.f100678w, this.f100679x);
        }
    }

    /* renamed from: Z1 */
    public final void m81430Z1(char[] cArr, int i14, int i15) throws IOException {
        int i16 = i15 + i14;
        int i17 = this.f100679x;
        byte[] bArr = this.f100678w;
        int[] iArr = this.f100618o;
        while (i14 < i16) {
            char c14 = cArr[i14];
            if (c14 > 127 || iArr[c14] != 0) {
                break;
            }
            bArr[i17] = (byte) c14;
            i14++;
            i17++;
        }
        this.f100679x = i17;
        if (i14 < i16) {
            if (this.f100619p == 0) {
                m81432b2(cArr, i14, i16);
            } else {
                m81434d2(cArr, i14, i16);
            }
        }
    }

    /* renamed from: a2 */
    public final void m81431a2(String str, int i14, int i15) throws IOException {
        if (this.f100679x + ((i15 - i14) * 6) > this.f100680y) {
            m81409E1();
        }
        int iM81410F1 = this.f100679x;
        byte[] bArr = this.f100678w;
        int[] iArr = this.f100618o;
        while (i14 < i15) {
            int i16 = i14 + 1;
            char cCharAt = str.charAt(i14);
            if (cCharAt <= 127) {
                int i17 = iArr[cCharAt];
                if (i17 == 0) {
                    bArr[iM81410F1] = (byte) cCharAt;
                    i14 = i16;
                    iM81410F1++;
                } else if (i17 > 0) {
                    int i18 = iM81410F1 + 1;
                    bArr[iM81410F1] = 92;
                    iM81410F1 += 2;
                    bArr[i18] = (byte) i17;
                } else {
                    iM81410F1 = m81419O1(cCharAt, iM81410F1);
                }
            } else if (cCharAt <= 2047) {
                int i19 = iM81410F1 + 1;
                bArr[iM81410F1] = (byte) ((cCharAt >> 6) | 192);
                iM81410F1 += 2;
                bArr[i19] = (byte) ((cCharAt & '?') | 128);
            } else {
                iM81410F1 = m81410F1(cCharAt, iM81410F1);
            }
            i14 = i16;
        }
        this.f100679x = iM81410F1;
    }

    /* renamed from: b2 */
    public final void m81432b2(char[] cArr, int i14, int i15) throws IOException {
        if (this.f100679x + ((i15 - i14) * 6) > this.f100680y) {
            m81409E1();
        }
        int iM81410F1 = this.f100679x;
        byte[] bArr = this.f100678w;
        int[] iArr = this.f100618o;
        while (i14 < i15) {
            int i16 = i14 + 1;
            char c14 = cArr[i14];
            if (c14 <= 127) {
                int i17 = iArr[c14];
                if (i17 == 0) {
                    bArr[iM81410F1] = (byte) c14;
                    i14 = i16;
                    iM81410F1++;
                } else if (i17 > 0) {
                    int i18 = iM81410F1 + 1;
                    bArr[iM81410F1] = 92;
                    iM81410F1 += 2;
                    bArr[i18] = (byte) i17;
                } else {
                    iM81410F1 = m81419O1(c14, iM81410F1);
                }
            } else if (c14 <= 2047) {
                int i19 = iM81410F1 + 1;
                bArr[iM81410F1] = (byte) ((c14 >> 6) | 192);
                iM81410F1 += 2;
                bArr[i19] = (byte) ((c14 & '?') | 128);
            } else {
                iM81410F1 = m81410F1(c14, iM81410F1);
            }
            i14 = i16;
        }
        this.f100679x = iM81410F1;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: c0 */
    public int mo4071c0(C6650a c6650a, InputStream inputStream, int i14) throws IOException {
        mo33992B1("write a binary value");
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i15 = this.f100679x;
        this.f100679x = i15 + 1;
        bArr[i15] = this.f100677v;
        byte[] bArrM74164d = this.f100617n.m74164d();
        try {
            if (i14 < 0) {
                i14 = m81415K1(c6650a, inputStream, bArrM74164d);
            } else {
                int iM81416L1 = m81416L1(c6650a, inputStream, bArrM74164d, i14);
                if (iM81416L1 > 0) {
                    m28888a("Too few bytes available: missing " + iM81416L1 + " bytes (out of " + i14 + ")");
                }
            }
            this.f100617n.m74175o(bArrM74164d);
            if (this.f100679x >= this.f100680y) {
                m81409E1();
            }
            byte[] bArr2 = this.f100678w;
            int i16 = this.f100679x;
            this.f100679x = i16 + 1;
            bArr2[i16] = this.f100677v;
            return i14;
        } catch (Throwable th4) {
            this.f100617n.m74175o(bArrM74164d);
            throw th4;
        }
    }

    /* renamed from: c2 */
    public final void m81433c2(String str, int i14, int i15) throws IOException {
        if (this.f100679x + ((i15 - i14) * 6) > this.f100680y) {
            m81409E1();
        }
        int iM81410F1 = this.f100679x;
        byte[] bArr = this.f100678w;
        int[] iArr = this.f100618o;
        int i16 = this.f100619p;
        while (i14 < i15) {
            int i17 = i14 + 1;
            char cCharAt = str.charAt(i14);
            if (cCharAt <= 127) {
                int i18 = iArr[cCharAt];
                if (i18 == 0) {
                    bArr[iM81410F1] = (byte) cCharAt;
                    i14 = i17;
                    iM81410F1++;
                } else if (i18 > 0) {
                    int i19 = iM81410F1 + 1;
                    bArr[iM81410F1] = 92;
                    iM81410F1 += 2;
                    bArr[i19] = (byte) i18;
                } else {
                    iM81410F1 = m81419O1(cCharAt, iM81410F1);
                }
            } else if (cCharAt > i16) {
                iM81410F1 = m81419O1(cCharAt, iM81410F1);
            } else if (cCharAt <= 2047) {
                int i24 = iM81410F1 + 1;
                bArr[iM81410F1] = (byte) ((cCharAt >> 6) | 192);
                iM81410F1 += 2;
                bArr[i24] = (byte) ((cCharAt & '?') | 128);
            } else {
                iM81410F1 = m81410F1(cCharAt, iM81410F1);
            }
            i14 = i17;
        }
        this.f100679x = iM81410F1;
    }

    @Override // cj3.AbstractC8291a, bj3.AbstractC6655f, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.f100678w != null && mo4097v(AbstractC6655f.b.AUTO_CLOSE_JSON_CONTENT)) {
            while (true) {
                AbstractC6658i abstractC6658iMo4092r = mo4092r();
                if (!abstractC6658iMo4092r.m28953f()) {
                    if (!abstractC6658iMo4092r.m28954g()) {
                        break;
                    } else {
                        mo4095t0();
                    }
                } else {
                    mo4090q0();
                }
            }
        }
        m81409E1();
        this.f100679x = 0;
        if (this.f100676u != null) {
            if (this.f100617n.m74174n() || mo4097v(AbstractC6655f.b.AUTO_CLOSE_TARGET)) {
                this.f100676u.close();
            } else if (mo4097v(AbstractC6655f.b.FLUSH_PASSED_TO_STREAM)) {
                this.f100676u.flush();
            }
        }
        m81414J1();
    }

    /* renamed from: d2 */
    public final void m81434d2(char[] cArr, int i14, int i15) throws IOException {
        if (this.f100679x + ((i15 - i14) * 6) > this.f100680y) {
            m81409E1();
        }
        int iM81410F1 = this.f100679x;
        byte[] bArr = this.f100678w;
        int[] iArr = this.f100618o;
        int i16 = this.f100619p;
        while (i14 < i15) {
            int i17 = i14 + 1;
            char c14 = cArr[i14];
            if (c14 <= 127) {
                int i18 = iArr[c14];
                if (i18 == 0) {
                    bArr[iM81410F1] = (byte) c14;
                    i14 = i17;
                    iM81410F1++;
                } else if (i18 > 0) {
                    int i19 = iM81410F1 + 1;
                    bArr[iM81410F1] = 92;
                    iM81410F1 += 2;
                    bArr[i19] = (byte) i18;
                } else {
                    iM81410F1 = m81419O1(c14, iM81410F1);
                }
            } else if (c14 > i16) {
                iM81410F1 = m81419O1(c14, iM81410F1);
            } else if (c14 <= 2047) {
                int i24 = iM81410F1 + 1;
                bArr[iM81410F1] = (byte) ((c14 >> 6) | 192);
                iM81410F1 += 2;
                bArr[i24] = (byte) ((c14 & '?') | 128);
            } else {
                iM81410F1 = m81410F1(c14, iM81410F1);
            }
            i14 = i17;
        }
        this.f100679x = iM81410F1;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: e1 */
    public void mo4072e1(char c14) throws IOException {
        if (this.f100679x + 3 >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        if (c14 <= 127) {
            int i14 = this.f100679x;
            this.f100679x = i14 + 1;
            bArr[i14] = (byte) c14;
        } else {
            if (c14 >= 2048) {
                m81411G1(c14, null, 0, 0);
                return;
            }
            int i15 = this.f100679x;
            int i16 = i15 + 1;
            this.f100679x = i16;
            bArr[i15] = (byte) ((c14 >> 6) | 192);
            this.f100679x = i15 + 2;
            bArr[i16] = (byte) ((c14 & '?') | 128);
        }
    }

    /* renamed from: e2 */
    public final void m81435e2(String str, int i14, int i15) throws IOException {
        do {
            int iMin = Math.min(this.f100681z, i15);
            if (this.f100679x + iMin > this.f100680y) {
                m81409E1();
            }
            m81429Y1(str, i14, iMin);
            i14 += iMin;
            i15 -= iMin;
        } while (i15 > 0);
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: f1 */
    public void mo4074f1(InterfaceC6662m interfaceC6662m) throws IOException {
        int iMo28979e = interfaceC6662m.mo28979e(this.f100678w, this.f100679x);
        if (iMo28979e < 0) {
            m81418N1(interfaceC6662m.mo28981g());
        } else {
            this.f100679x += iMo28979e;
        }
    }

    /* renamed from: f2 */
    public final void m81436f2(String str, boolean z14) throws IOException {
        if (z14) {
            if (this.f100679x >= this.f100680y) {
                m81409E1();
            }
            byte[] bArr = this.f100678w;
            int i14 = this.f100679x;
            this.f100679x = i14 + 1;
            bArr[i14] = this.f100677v;
        }
        int length = str.length();
        int i15 = 0;
        while (length > 0) {
            int iMin = Math.min(this.f100681z, length);
            if (this.f100679x + iMin > this.f100680y) {
                m81409E1();
            }
            m81429Y1(str, i15, iMin);
            i15 += iMin;
            length -= iMin;
        }
        if (z14) {
            if (this.f100679x >= this.f100680y) {
                m81409E1();
            }
            byte[] bArr2 = this.f100678w;
            int i16 = this.f100679x;
            this.f100679x = i16 + 1;
            bArr2[i16] = this.f100677v;
        }
    }

    @Override // bj3.AbstractC6655f, java.io.Flushable
    public void flush() throws IOException {
        m81409E1();
        if (this.f100676u == null || !mo4097v(AbstractC6655f.b.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        this.f100676u.flush();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: g1 */
    public void mo4076g1(String str) throws IOException {
        int length = str.length();
        char[] cArr = this.f100673A;
        if (length > cArr.length) {
            m81439i2(str, 0, length);
        } else {
            str.getChars(0, length, cArr, 0);
            mo4078h1(cArr, 0, length);
        }
    }

    /* renamed from: g2 */
    public final void m81437g2(char[] cArr, int i14, int i15) throws IOException {
        do {
            int iMin = Math.min(this.f100681z, i15);
            if (this.f100679x + iMin > this.f100680y) {
                m81409E1();
            }
            m81430Z1(cArr, i14, iMin);
            i14 += iMin;
            i15 -= iMin;
        } while (i15 > 0);
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: h1 */
    public final void mo4078h1(char[] cArr, int i14, int i15) throws IOException {
        int i16 = i15 + i15 + i15;
        int i17 = this.f100679x + i16;
        int i18 = this.f100680y;
        if (i17 > i18) {
            if (i18 < i16) {
                m81428X1(cArr, i14, i15);
                return;
            }
            m81409E1();
        }
        int i19 = i15 + i14;
        while (i14 < i19) {
            do {
                char c14 = cArr[i14];
                if (c14 > 127) {
                    i14++;
                    if (c14 < 2048) {
                        byte[] bArr = this.f100678w;
                        int i24 = this.f100679x;
                        int i25 = i24 + 1;
                        this.f100679x = i25;
                        bArr[i24] = (byte) ((c14 >> 6) | 192);
                        this.f100679x = i24 + 2;
                        bArr[i25] = (byte) ((c14 & '?') | 128);
                    } else {
                        i14 = m81411G1(c14, cArr, i14, i19);
                    }
                } else {
                    byte[] bArr2 = this.f100678w;
                    int i26 = this.f100679x;
                    this.f100679x = i26 + 1;
                    bArr2[i26] = (byte) c14;
                    i14++;
                }
            } while (i14 < i19);
            return;
        }
    }

    /* renamed from: h2 */
    public final void m81438h2(InterfaceC6662m interfaceC6662m) throws IOException {
        int iMo28977c = interfaceC6662m.mo28977c(this.f100678w, this.f100679x);
        if (iMo28977c < 0) {
            m81418N1(interfaceC6662m.mo28976b());
        } else {
            this.f100679x += iMo28977c;
        }
    }

    @Override // cj3.AbstractC8291a, bj3.AbstractC6655f
    /* renamed from: i1 */
    public void mo28896i1(InterfaceC6662m interfaceC6662m) throws IOException {
        mo33992B1("write a raw (unencoded) value");
        int iMo28979e = interfaceC6662m.mo28979e(this.f100678w, this.f100679x);
        if (iMo28979e < 0) {
            m81418N1(interfaceC6662m.mo28981g());
        } else {
            this.f100679x += iMo28979e;
        }
    }

    /* renamed from: i2 */
    public void m81439i2(String str, int i14, int i15) throws IOException {
        char c14;
        char[] cArr = this.f100673A;
        int length = cArr.length;
        if (i15 <= length) {
            str.getChars(i14, i14 + i15, cArr, 0);
            mo4078h1(cArr, 0, i15);
            return;
        }
        int i16 = this.f100680y;
        int iMin = Math.min(length, (i16 >> 2) + (i16 >> 4));
        int i17 = iMin * 3;
        while (i15 > 0) {
            int iMin2 = Math.min(iMin, i15);
            str.getChars(i14, i14 + iMin2, cArr, 0);
            if (this.f100679x + i17 > this.f100680y) {
                m81409E1();
            }
            if (iMin2 > 1 && (c14 = cArr[iMin2 - 1]) >= 55296 && c14 <= 56319) {
                iMin2--;
            }
            m81427W1(cArr, 0, iMin2);
            i14 += iMin2;
            i15 -= iMin2;
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: k0 */
    public void mo4080k0(C6650a c6650a, byte[] bArr, int i14, int i15) throws IOException {
        mo33992B1("write a binary value");
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr2 = this.f100678w;
        int i16 = this.f100679x;
        this.f100679x = i16 + 1;
        bArr2[i16] = this.f100677v;
        m81417M1(c6650a, bArr, i14, i15 + i14);
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr3 = this.f100678w;
        int i17 = this.f100679x;
        this.f100679x = i17 + 1;
        bArr3[i17] = this.f100677v;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: k1 */
    public final void mo4081k1() throws IOException {
        mo33992B1("start an array");
        this.f42527k = this.f42527k.m81348m();
        InterfaceC6661l interfaceC6661l = this.f34926d;
        if (interfaceC6661l != null) {
            interfaceC6661l.mo28967c(this);
            return;
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i14 = this.f100679x;
        this.f100679x = i14 + 1;
        bArr[i14] = 91;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: m1 */
    public final void mo4084m1(Object obj) throws IOException {
        mo33992B1("start an array");
        this.f42527k = this.f42527k.m81349n(obj);
        InterfaceC6661l interfaceC6661l = this.f34926d;
        if (interfaceC6661l != null) {
            interfaceC6661l.mo28967c(this);
            return;
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i14 = this.f100679x;
        this.f100679x = i14 + 1;
        bArr[i14] = 91;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: n0 */
    public void mo4085n0(boolean z14) throws IOException {
        mo33992B1("write a boolean value");
        if (this.f100679x + 5 >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = z14 ? f100671F : f100672G;
        int length = bArr.length;
        System.arraycopy(bArr, 0, this.f100678w, this.f100679x, length);
        this.f100679x += length;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: n1 */
    public void mo4086n1(Object obj, int i14) throws IOException {
        mo33992B1("start an array");
        this.f42527k = this.f42527k.m81349n(obj);
        InterfaceC6661l interfaceC6661l = this.f34926d;
        if (interfaceC6661l != null) {
            interfaceC6661l.mo28967c(this);
            return;
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i15 = this.f100679x;
        this.f100679x = i15 + 1;
        bArr[i15] = 91;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: o1 */
    public final void mo4088o1() throws IOException {
        mo33992B1("start an object");
        this.f42527k = this.f42527k.m81350o();
        InterfaceC6661l interfaceC6661l = this.f34926d;
        if (interfaceC6661l != null) {
            interfaceC6661l.mo28970f(this);
            return;
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i14 = this.f100679x;
        this.f100679x = i14 + 1;
        bArr[i14] = 123;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: p1 */
    public void mo4089p1(Object obj) throws IOException {
        mo33992B1("start an object");
        this.f42527k = this.f42527k.m81351p(obj);
        InterfaceC6661l interfaceC6661l = this.f34926d;
        if (interfaceC6661l != null) {
            interfaceC6661l.mo28970f(this);
            return;
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i14 = this.f100679x;
        this.f100679x = i14 + 1;
        bArr[i14] = 123;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: q0 */
    public final void mo4090q0() throws IOException {
        if (!this.f42527k.m28953f()) {
            m28888a("Current context not Array but " + this.f42527k.m28956j());
        }
        InterfaceC6661l interfaceC6661l = this.f34926d;
        if (interfaceC6661l != null) {
            interfaceC6661l.mo28965a(this, this.f42527k.m28952d());
        } else {
            if (this.f100679x >= this.f100680y) {
                m81409E1();
            }
            byte[] bArr = this.f100678w;
            int i14 = this.f100679x;
            this.f100679x = i14 + 1;
            bArr[i14] = 93;
        }
        this.f42527k = this.f42527k.m81347l();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: r1 */
    public final void mo4093r1(InterfaceC6662m interfaceC6662m) throws IOException {
        mo33992B1("write a string");
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i14 = this.f100679x;
        int i15 = i14 + 1;
        this.f100679x = i15;
        bArr[i14] = this.f100677v;
        int iMo28977c = interfaceC6662m.mo28977c(bArr, i15);
        if (iMo28977c < 0) {
            m81418N1(interfaceC6662m.mo28976b());
        } else {
            this.f100679x += iMo28977c;
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr2 = this.f100678w;
        int i16 = this.f100679x;
        this.f100679x = i16 + 1;
        bArr2[i16] = this.f100677v;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: s1 */
    public void mo4094s1(String str) throws IOException {
        mo33992B1("write a string");
        if (str == null) {
            m81420P1();
            return;
        }
        int length = str.length();
        if (length > this.f100681z) {
            m81436f2(str, true);
            return;
        }
        if (this.f100679x + length >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i14 = this.f100679x;
        this.f100679x = i14 + 1;
        bArr[i14] = this.f100677v;
        m81429Y1(str, 0, length);
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr2 = this.f100678w;
        int i15 = this.f100679x;
        this.f100679x = i15 + 1;
        bArr2[i15] = this.f100677v;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: t0 */
    public final void mo4095t0() throws IOException {
        if (!this.f42527k.m28954g()) {
            m28888a("Current context not Object but " + this.f42527k.m28956j());
        }
        InterfaceC6661l interfaceC6661l = this.f34926d;
        if (interfaceC6661l != null) {
            interfaceC6661l.mo28974l(this, this.f42527k.m28952d());
        } else {
            if (this.f100679x >= this.f100680y) {
                m81409E1();
            }
            byte[] bArr = this.f100678w;
            int i14 = this.f100679x;
            this.f100679x = i14 + 1;
            bArr[i14] = 125;
        }
        this.f42527k = this.f42527k.m81347l();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: t1 */
    public void mo4096t1(char[] cArr, int i14, int i15) throws IOException {
        mo33992B1("write a string");
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr = this.f100678w;
        int i16 = this.f100679x;
        int i17 = i16 + 1;
        this.f100679x = i17;
        bArr[i16] = this.f100677v;
        if (i15 <= this.f100681z) {
            if (i17 + i15 > this.f100680y) {
                m81409E1();
            }
            m81430Z1(cArr, i14, i15);
        } else {
            m81437g2(cArr, i14, i15);
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr2 = this.f100678w;
        int i18 = this.f100679x;
        this.f100679x = i18 + 1;
        bArr2[i18] = this.f100677v;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: y0 */
    public void mo4100y0(InterfaceC6662m interfaceC6662m) throws IOException {
        if (this.f34926d != null) {
            m81421Q1(interfaceC6662m);
            return;
        }
        int iM81357w = this.f42527k.m81357w(interfaceC6662m.getValue());
        if (iM81357w == 4) {
            m28888a("Can not write a field name, expecting a value");
        }
        if (iM81357w == 1) {
            if (this.f100679x >= this.f100680y) {
                m81409E1();
            }
            byte[] bArr = this.f100678w;
            int i14 = this.f100679x;
            this.f100679x = i14 + 1;
            bArr[i14] = 44;
        }
        if (this.f100621r) {
            m81438h2(interfaceC6662m);
            return;
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr2 = this.f100678w;
        int i15 = this.f100679x;
        int i16 = i15 + 1;
        this.f100679x = i16;
        bArr2[i15] = this.f100677v;
        int iMo28977c = interfaceC6662m.mo28977c(bArr2, i16);
        if (iMo28977c < 0) {
            m81418N1(interfaceC6662m.mo28976b());
        } else {
            this.f100679x += iMo28977c;
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr3 = this.f100678w;
        int i17 = this.f100679x;
        this.f100679x = i17 + 1;
        bArr3[i17] = this.f100677v;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: z0 */
    public void mo4102z0(String str) throws IOException {
        if (this.f34926d != null) {
            m81422R1(str);
            return;
        }
        int iM81357w = this.f42527k.m81357w(str);
        if (iM81357w == 4) {
            m28888a("Can not write a field name, expecting a value");
        }
        if (iM81357w == 1) {
            if (this.f100679x >= this.f100680y) {
                m81409E1();
            }
            byte[] bArr = this.f100678w;
            int i14 = this.f100679x;
            this.f100679x = i14 + 1;
            bArr[i14] = 44;
        }
        if (this.f100621r) {
            m81436f2(str, false);
            return;
        }
        int length = str.length();
        if (length > this.f100674B) {
            m81436f2(str, true);
            return;
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr2 = this.f100678w;
        int i15 = this.f100679x;
        int i16 = i15 + 1;
        this.f100679x = i16;
        bArr2[i15] = this.f100677v;
        if (length <= this.f100681z) {
            if (i16 + length > this.f100680y) {
                m81409E1();
            }
            m81429Y1(str, 0, length);
        } else {
            m81435e2(str, 0, length);
        }
        if (this.f100679x >= this.f100680y) {
            m81409E1();
        }
        byte[] bArr3 = this.f100678w;
        int i17 = this.f100679x;
        this.f100679x = i17 + 1;
        bArr3[i17] = this.f100677v;
    }
}
