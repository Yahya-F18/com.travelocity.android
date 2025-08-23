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
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: WriterBasedJsonGenerator.java */
/* renamed from: fj3.j */
/* loaded from: classes9.dex */
public class C27367j extends AbstractC27360c {

    /* renamed from: D */
    public static final char[] f100703D = C24961b.m74134d();

    /* renamed from: A */
    public char[] f100704A;

    /* renamed from: B */
    public InterfaceC6662m f100705B;

    /* renamed from: C */
    public char[] f100706C;

    /* renamed from: u */
    public final Writer f100707u;

    /* renamed from: v */
    public char f100708v;

    /* renamed from: w */
    public char[] f100709w;

    /* renamed from: x */
    public int f100710x;

    /* renamed from: y */
    public int f100711y;

    /* renamed from: z */
    public int f100712z;

    public C27367j(C24964e c24964e, int i14, AbstractC6660k abstractC6660k, Writer writer, char c14) {
        super(c24964e, i14, abstractC6660k);
        this.f100707u = writer;
        char[] cArrM74165e = c24964e.m74165e();
        this.f100709w = cArrM74165e;
        this.f100712z = cArrM74165e.length;
        this.f100708v = c14;
        if (c14 != '\"') {
            this.f100618o = C24961b.m74136f(c14);
        }
    }

    /* renamed from: J1 */
    private int m81515J1(InputStream inputStream, byte[] bArr, int i14, int i15, int i16) throws IOException {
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

    /* renamed from: S1 */
    private final void m81516S1() throws IOException {
        if (this.f100711y + 4 >= this.f100712z) {
            m81523G1();
        }
        int i14 = this.f100711y;
        char[] cArr = this.f100709w;
        cArr[i14] = 'n';
        cArr[i14 + 1] = 'u';
        cArr[i14 + 2] = 'l';
        cArr[i14 + 3] = 'l';
        this.f100711y = i14 + 4;
    }

    /* renamed from: V1 */
    private void m81517V1(int i14) throws IOException {
        if (this.f100711y + 13 >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i15 = this.f100711y;
        int i16 = i15 + 1;
        this.f100711y = i16;
        cArr[i15] = this.f100708v;
        int iM74225r = C24968i.m74225r(i14, cArr, i16);
        char[] cArr2 = this.f100709w;
        this.f100711y = iM74225r + 1;
        cArr2[iM74225r] = this.f100708v;
    }

    /* renamed from: W1 */
    private void m81518W1(long j14) throws IOException {
        if (this.f100711y + 23 >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        int i15 = i14 + 1;
        this.f100711y = i15;
        cArr[i14] = this.f100708v;
        int iM74227t = C24968i.m74227t(j14, cArr, i15);
        char[] cArr2 = this.f100709w;
        this.f100711y = iM74227t + 1;
        cArr2[iM74227t] = this.f100708v;
    }

    /* renamed from: X1 */
    private void m81519X1(String str) throws IOException {
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        this.f100711y = i14 + 1;
        cArr[i14] = this.f100708v;
        mo4076g1(str);
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr2 = this.f100709w;
        int i15 = this.f100711y;
        this.f100711y = i15 + 1;
        cArr2[i15] = this.f100708v;
    }

    /* renamed from: Y1 */
    private void m81520Y1(short s14) throws IOException {
        if (this.f100711y + 8 >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        int i15 = i14 + 1;
        this.f100711y = i15;
        cArr[i14] = this.f100708v;
        int iM74225r = C24968i.m74225r(s14, cArr, i15);
        char[] cArr2 = this.f100709w;
        this.f100711y = iM74225r + 1;
        cArr2[iM74225r] = this.f100708v;
    }

    @Override // cj3.AbstractC8291a
    /* renamed from: B1 */
    public final void mo33992B1(String str) throws IOException {
        char c14;
        int iM81358x = this.f42527k.m81358x();
        if (this.f34926d != null) {
            m81331D1(str, iM81358x);
            return;
        }
        if (iM81358x == 1) {
            c14 = ',';
        } else {
            if (iM81358x != 2) {
                if (iM81358x != 3) {
                    if (iM81358x != 5) {
                        return;
                    }
                    m81330C1(str);
                    return;
                } else {
                    InterfaceC6662m interfaceC6662m = this.f100620q;
                    if (interfaceC6662m != null) {
                        mo4076g1(interfaceC6662m.getValue());
                        return;
                    }
                    return;
                }
            }
            c14 = ':';
        }
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        this.f100711y = i14 + 1;
        cArr[i14] = c14;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: C0 */
    public void mo4044C0() throws IOException {
        mo33992B1("write a null");
        m81516S1();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: E0 */
    public void mo4047E0(double d14) throws IOException {
        if (this.f42526j || (C24968i.m74222o(d14) && mo4097v(AbstractC6655f.b.QUOTE_NON_NUMERIC_NUMBERS))) {
            mo4094s1(String.valueOf(d14));
        } else {
            mo33992B1("write a number");
            mo4076g1(String.valueOf(d14));
        }
    }

    /* renamed from: E1 */
    public final char[] m81521E1() {
        char[] cArr = {'\\', 0, '\\', 'u', '0', '0', 0, 0, '\\', 'u', 0, 0, 0, 0};
        this.f100704A = cArr;
        return cArr;
    }

    /* renamed from: F1 */
    public final void m81522F1(char c14, int i14) throws IOException {
        int i15;
        if (i14 >= 0) {
            if (this.f100711y + 2 > this.f100712z) {
                m81523G1();
            }
            char[] cArr = this.f100709w;
            int i16 = this.f100711y;
            int i17 = i16 + 1;
            this.f100711y = i17;
            cArr[i16] = '\\';
            this.f100711y = i16 + 2;
            cArr[i17] = (char) i14;
            return;
        }
        if (i14 == -2) {
            this.f100705B.getClass();
            String value = this.f100705B.getValue();
            this.f100705B = null;
            int length = value.length();
            if (this.f100711y + length > this.f100712z) {
                m81523G1();
                if (length > this.f100712z) {
                    this.f100707u.write(value);
                    return;
                }
            }
            value.getChars(0, length, this.f100709w, this.f100711y);
            this.f100711y += length;
            return;
        }
        if (this.f100711y + 5 >= this.f100712z) {
            m81523G1();
        }
        int i18 = this.f100711y;
        char[] cArr2 = this.f100709w;
        cArr2[i18] = '\\';
        int i19 = i18 + 2;
        cArr2[i18 + 1] = 'u';
        if (c14 > 255) {
            int i24 = c14 >> '\b';
            int i25 = i24 & SuggestionResultType.REGION;
            int i26 = i18 + 3;
            char[] cArr3 = f100703D;
            cArr2[i19] = cArr3[i25 >> 4];
            i15 = i18 + 4;
            cArr2[i26] = cArr3[i24 & 15];
            c14 = (char) (c14 & 255);
        } else {
            int i27 = i18 + 3;
            cArr2[i19] = '0';
            i15 = i18 + 4;
            cArr2[i27] = '0';
        }
        char[] cArr4 = f100703D;
        cArr2[i15] = cArr4[c14 >> 4];
        cArr2[i15 + 1] = cArr4[c14 & 15];
        this.f100711y = i15 + 2;
    }

    /* renamed from: G1 */
    public void m81523G1() throws IOException {
        int i14 = this.f100711y;
        int i15 = this.f100710x;
        int i16 = i14 - i15;
        if (i16 > 0) {
            this.f100710x = 0;
            this.f100711y = 0;
            this.f100707u.write(this.f100709w, i15, i16);
        }
    }

    /* renamed from: H1 */
    public final int m81524H1(char[] cArr, int i14, int i15, char c14, int i16) throws IOException {
        int i17;
        if (i16 >= 0) {
            if (i14 > 1 && i14 < i15) {
                int i18 = i14 - 2;
                cArr[i18] = '\\';
                cArr[i14 - 1] = (char) i16;
                return i18;
            }
            char[] cArrM81521E1 = this.f100704A;
            if (cArrM81521E1 == null) {
                cArrM81521E1 = m81521E1();
            }
            cArrM81521E1[1] = (char) i16;
            this.f100707u.write(cArrM81521E1, 0, 2);
            return i14;
        }
        if (i16 == -2) {
            this.f100705B.getClass();
            String value = this.f100705B.getValue();
            this.f100705B = null;
            int length = value.length();
            if (i14 < length || i14 >= i15) {
                this.f100707u.write(value);
                return i14;
            }
            int i19 = i14 - length;
            value.getChars(0, length, cArr, i19);
            return i19;
        }
        if (i14 <= 5 || i14 >= i15) {
            char[] cArrM81521E12 = this.f100704A;
            if (cArrM81521E12 == null) {
                cArrM81521E12 = m81521E1();
            }
            this.f100710x = this.f100711y;
            if (c14 <= 255) {
                char[] cArr2 = f100703D;
                cArrM81521E12[6] = cArr2[c14 >> 4];
                cArrM81521E12[7] = cArr2[c14 & 15];
                this.f100707u.write(cArrM81521E12, 2, 6);
                return i14;
            }
            int i24 = c14 >> '\b';
            int i25 = i24 & SuggestionResultType.REGION;
            char[] cArr3 = f100703D;
            cArrM81521E12[10] = cArr3[i25 >> 4];
            cArrM81521E12[11] = cArr3[i24 & 15];
            cArrM81521E12[12] = cArr3[(c14 & 255) >> 4];
            cArrM81521E12[13] = cArr3[c14 & 15];
            this.f100707u.write(cArrM81521E12, 8, 6);
            return i14;
        }
        cArr[i14 - 6] = '\\';
        int i26 = i14 - 4;
        cArr[i14 - 5] = 'u';
        if (c14 > 255) {
            int i27 = c14 >> '\b';
            int i28 = i27 & SuggestionResultType.REGION;
            int i29 = i14 - 3;
            char[] cArr4 = f100703D;
            cArr[i26] = cArr4[i28 >> 4];
            i17 = i14 - 2;
            cArr[i29] = cArr4[i27 & 15];
            c14 = (char) (c14 & 255);
        } else {
            int i34 = i14 - 3;
            cArr[i26] = '0';
            i17 = i14 - 2;
            cArr[i34] = '0';
        }
        char[] cArr5 = f100703D;
        cArr[i17] = cArr5[c14 >> 4];
        cArr[i17 + 1] = cArr5[c14 & 15];
        return i17 - 4;
    }

    /* renamed from: I1 */
    public final void m81525I1(char c14, int i14) throws IOException {
        int i15;
        if (i14 >= 0) {
            int i16 = this.f100711y;
            if (i16 >= 2) {
                int i17 = i16 - 2;
                this.f100710x = i17;
                char[] cArr = this.f100709w;
                cArr[i17] = '\\';
                cArr[i16 - 1] = (char) i14;
                return;
            }
            char[] cArrM81521E1 = this.f100704A;
            if (cArrM81521E1 == null) {
                cArrM81521E1 = m81521E1();
            }
            this.f100710x = this.f100711y;
            cArrM81521E1[1] = (char) i14;
            this.f100707u.write(cArrM81521E1, 0, 2);
            return;
        }
        if (i14 == -2) {
            this.f100705B.getClass();
            String value = this.f100705B.getValue();
            this.f100705B = null;
            int length = value.length();
            int i18 = this.f100711y;
            if (i18 < length) {
                this.f100710x = i18;
                this.f100707u.write(value);
                return;
            } else {
                int i19 = i18 - length;
                this.f100710x = i19;
                value.getChars(0, length, this.f100709w, i19);
                return;
            }
        }
        int i24 = this.f100711y;
        if (i24 < 6) {
            char[] cArrM81521E12 = this.f100704A;
            if (cArrM81521E12 == null) {
                cArrM81521E12 = m81521E1();
            }
            this.f100710x = this.f100711y;
            if (c14 <= 255) {
                char[] cArr2 = f100703D;
                cArrM81521E12[6] = cArr2[c14 >> 4];
                cArrM81521E12[7] = cArr2[c14 & 15];
                this.f100707u.write(cArrM81521E12, 2, 6);
                return;
            }
            int i25 = c14 >> '\b';
            int i26 = i25 & SuggestionResultType.REGION;
            char[] cArr3 = f100703D;
            cArrM81521E12[10] = cArr3[i26 >> 4];
            cArrM81521E12[11] = cArr3[i25 & 15];
            cArrM81521E12[12] = cArr3[(c14 & 255) >> 4];
            cArrM81521E12[13] = cArr3[c14 & 15];
            this.f100707u.write(cArrM81521E12, 8, 6);
            return;
        }
        char[] cArr4 = this.f100709w;
        int i27 = i24 - 6;
        this.f100710x = i27;
        cArr4[i27] = '\\';
        cArr4[i24 - 5] = 'u';
        if (c14 > 255) {
            int i28 = c14 >> '\b';
            int i29 = i28 & SuggestionResultType.REGION;
            char[] cArr5 = f100703D;
            cArr4[i24 - 4] = cArr5[i29 >> 4];
            i15 = i24 - 3;
            cArr4[i15] = cArr5[i28 & 15];
            c14 = (char) (c14 & 255);
        } else {
            cArr4[i24 - 4] = '0';
            i15 = i24 - 3;
            cArr4[i15] = '0';
        }
        char[] cArr6 = f100703D;
        cArr4[i15 + 1] = cArr6[c14 >> 4];
        cArr4[i15 + 2] = cArr6[c14 & 15];
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: J0 */
    public void mo4053J0(float f14) throws IOException {
        if (this.f42526j || (C24968i.m74223p(f14) && mo4097v(AbstractC6655f.b.QUOTE_NON_NUMERIC_NUMBERS))) {
            mo4094s1(String.valueOf(f14));
        } else {
            mo33992B1("write a number");
            mo4076g1(String.valueOf(f14));
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: K0 */
    public void mo4055K0(int i14) throws IOException {
        mo33992B1("write a number");
        if (this.f42526j) {
            m81517V1(i14);
            return;
        }
        if (this.f100711y + 11 >= this.f100712z) {
            m81523G1();
        }
        this.f100711y = C24968i.m74225r(i14, this.f100709w, this.f100711y);
    }

    /* renamed from: K1 */
    public void m81526K1() {
        char[] cArr = this.f100709w;
        if (cArr != null) {
            this.f100709w = null;
            this.f100617n.m74176p(cArr);
        }
        char[] cArr2 = this.f100706C;
        if (cArr2 != null) {
            this.f100706C = null;
            this.f100617n.m74177q(cArr2);
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: L0 */
    public void mo4057L0(long j14) throws IOException {
        mo33992B1("write a number");
        if (this.f42526j) {
            m81518W1(j14);
            return;
        }
        if (this.f100711y + 21 >= this.f100712z) {
            m81523G1();
        }
        this.f100711y = C24968i.m74227t(j14, this.f100709w, this.f100711y);
    }

    /* renamed from: L1 */
    public final int m81527L1(C6650a c6650a, InputStream inputStream, byte[] bArr) throws IOException {
        byte[] bArr2 = bArr;
        int i14 = this.f100712z - 6;
        int i15 = 2;
        int i16 = -3;
        int iM28838r = c6650a.m28838r() >> 2;
        int i17 = 0;
        int iM81515J1 = 0;
        int i18 = 0;
        while (true) {
            if (i17 > i16) {
                iM81515J1 = m81515J1(inputStream, bArr2, i17, iM81515J1, bArr2.length);
                if (iM81515J1 < 3) {
                    break;
                }
                i16 = iM81515J1 - 3;
                i17 = 0;
            }
            if (this.f100711y > i14) {
                m81523G1();
            }
            int i19 = i17 + 2;
            int i24 = ((bArr[i17 + 1] & 255) | (bArr[i17] << 8)) << 8;
            i17 += 3;
            i18 += 3;
            int iM28833m = c6650a.m28833m(i24 | (bArr[i19] & 255), this.f100709w, this.f100711y);
            this.f100711y = iM28833m;
            iM28838r--;
            if (iM28838r <= 0) {
                char[] cArr = this.f100709w;
                int i25 = iM28833m + 1;
                this.f100711y = i25;
                cArr[iM28833m] = '\\';
                this.f100711y = iM28833m + 2;
                cArr[i25] = 'n';
                iM28838r = c6650a.m28838r() >> 2;
            }
            bArr2 = bArr;
        }
        if (iM81515J1 <= 0) {
            return i18;
        }
        if (this.f100711y > i14) {
            m81523G1();
        }
        int i26 = bArr[0] << 16;
        if (1 < iM81515J1) {
            i26 |= (bArr[1] & 255) << 8;
        } else {
            i15 = 1;
        }
        int i27 = i18 + i15;
        this.f100711y = c6650a.m28836p(i26, i15, this.f100709w, this.f100711y);
        return i27;
    }

    /* renamed from: M1 */
    public final int m81528M1(C6650a c6650a, InputStream inputStream, byte[] bArr, int i14) throws IOException {
        C27367j c27367j;
        InputStream inputStream2;
        byte[] bArr2;
        int iM81515J1;
        int i15 = this.f100712z - 6;
        int i16 = 2;
        int iM28838r = c6650a.m28838r() >> 2;
        int i17 = -3;
        int i18 = i14;
        int i19 = 0;
        int iM81515J12 = 0;
        while (true) {
            if (i18 <= 2) {
                c27367j = this;
                inputStream2 = inputStream;
                bArr2 = bArr;
                break;
            }
            c27367j = this;
            inputStream2 = inputStream;
            bArr2 = bArr;
            if (i19 > i17) {
                iM81515J12 = c27367j.m81515J1(inputStream2, bArr2, i19, iM81515J12, i18);
                if (iM81515J12 < 3) {
                    i19 = 0;
                    break;
                }
                i17 = iM81515J12 - 3;
                i19 = 0;
            }
            if (c27367j.f100711y > i15) {
                c27367j.m81523G1();
            }
            int i24 = i19 + 2;
            int i25 = ((bArr2[i19 + 1] & 255) | (bArr2[i19] << 8)) << 8;
            i19 += 3;
            i18 -= 3;
            int iM28833m = c6650a.m28833m(i25 | (bArr2[i24] & 255), c27367j.f100709w, c27367j.f100711y);
            c27367j.f100711y = iM28833m;
            iM28838r--;
            if (iM28838r <= 0) {
                char[] cArr = c27367j.f100709w;
                int i26 = iM28833m + 1;
                c27367j.f100711y = i26;
                cArr[iM28833m] = '\\';
                c27367j.f100711y = iM28833m + 2;
                cArr[i26] = 'n';
                iM28838r = c6650a.m28838r() >> 2;
            }
            this = c27367j;
            inputStream = inputStream2;
            bArr = bArr2;
        }
        if (i18 <= 0 || (iM81515J1 = c27367j.m81515J1(inputStream2, bArr2, i19, iM81515J12, i18)) <= 0) {
            return i18;
        }
        if (c27367j.f100711y > i15) {
            c27367j.m81523G1();
        }
        int i27 = bArr2[0] << 16;
        if (1 < iM81515J1) {
            i27 |= (bArr2[1] & 255) << 8;
        } else {
            i16 = 1;
        }
        c27367j.f100711y = c6650a.m28836p(i27, i16, c27367j.f100709w, c27367j.f100711y);
        return i18 - i16;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: N0 */
    public void mo4060N0(String str) throws IOException {
        mo33992B1("write a number");
        if (str == null) {
            m81516S1();
        } else if (this.f42526j) {
            m81519X1(str);
        } else {
            mo4076g1(str);
        }
    }

    /* renamed from: N1 */
    public final void m81529N1(C6650a c6650a, byte[] bArr, int i14, int i15) throws IOException {
        int iM28833m;
        int i16 = i15 - 3;
        int i17 = this.f100712z - 6;
        int iM28838r = c6650a.m28838r();
        loop0: while (true) {
            int i18 = iM28838r >> 2;
            while (i14 <= i16) {
                if (this.f100711y > i17) {
                    m81523G1();
                }
                int i19 = i14 + 2;
                int i24 = ((bArr[i14 + 1] & 255) | (bArr[i14] << 8)) << 8;
                i14 += 3;
                iM28833m = c6650a.m28833m(i24 | (bArr[i19] & 255), this.f100709w, this.f100711y);
                this.f100711y = iM28833m;
                i18--;
                if (i18 <= 0) {
                    break;
                }
            }
            char[] cArr = this.f100709w;
            int i25 = iM28833m + 1;
            this.f100711y = i25;
            cArr[iM28833m] = '\\';
            this.f100711y = iM28833m + 2;
            cArr[i25] = 'n';
            iM28838r = c6650a.m28838r();
        }
        int i26 = i15 - i14;
        if (i26 > 0) {
            if (this.f100711y > i17) {
                m81523G1();
            }
            int i27 = i14 + 1;
            int i28 = bArr[i14] << 16;
            if (i26 == 2) {
                i28 |= (bArr[i27] & 255) << 8;
            }
            this.f100711y = c6650a.m28836p(i28, i26, this.f100709w, this.f100711y);
        }
    }

    /* renamed from: O1 */
    public final void m81530O1(InterfaceC6662m interfaceC6662m, boolean z14) throws IOException {
        if (this.f34926d != null) {
            m81534T1(interfaceC6662m, z14);
            return;
        }
        if (this.f100711y + 1 >= this.f100712z) {
            m81523G1();
        }
        if (z14) {
            char[] cArr = this.f100709w;
            int i14 = this.f100711y;
            this.f100711y = i14 + 1;
            cArr[i14] = ',';
        }
        if (this.f100621r) {
            char[] cArrMo28975a = interfaceC6662m.mo28975a();
            mo4078h1(cArrMo28975a, 0, cArrMo28975a.length);
            return;
        }
        char[] cArr2 = this.f100709w;
        int i15 = this.f100711y;
        int i16 = i15 + 1;
        this.f100711y = i16;
        cArr2[i15] = this.f100708v;
        int iMo28980f = interfaceC6662m.mo28980f(cArr2, i16);
        if (iMo28980f < 0) {
            m81532Q1(interfaceC6662m);
            return;
        }
        int i17 = this.f100711y + iMo28980f;
        this.f100711y = i17;
        if (i17 >= this.f100712z) {
            m81523G1();
        }
        char[] cArr3 = this.f100709w;
        int i18 = this.f100711y;
        this.f100711y = i18 + 1;
        cArr3[i18] = this.f100708v;
    }

    /* renamed from: P1 */
    public final void m81531P1(String str, boolean z14) throws IOException {
        if (this.f34926d != null) {
            m81535U1(str, z14);
            return;
        }
        if (this.f100711y + 1 >= this.f100712z) {
            m81523G1();
        }
        if (z14) {
            char[] cArr = this.f100709w;
            int i14 = this.f100711y;
            this.f100711y = i14 + 1;
            cArr[i14] = ',';
        }
        if (this.f100621r) {
            m81538b2(str);
            return;
        }
        char[] cArr2 = this.f100709w;
        int i15 = this.f100711y;
        this.f100711y = i15 + 1;
        cArr2[i15] = this.f100708v;
        m81538b2(str);
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr3 = this.f100709w;
        int i16 = this.f100711y;
        this.f100711y = i16 + 1;
        cArr3[i16] = this.f100708v;
    }

    /* renamed from: Q1 */
    public final void m81532Q1(InterfaceC6662m interfaceC6662m) throws IOException {
        char[] cArrMo28975a = interfaceC6662m.mo28975a();
        mo4078h1(cArrMo28975a, 0, cArrMo28975a.length);
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        this.f100711y = i14 + 1;
        cArr[i14] = this.f100708v;
    }

    /* renamed from: R1 */
    public final void m81533R1(String str) throws IOException {
        m81523G1();
        int length = str.length();
        int i14 = 0;
        while (true) {
            int i15 = this.f100712z;
            if (i14 + i15 > length) {
                i15 = length - i14;
            }
            int i16 = i14 + i15;
            str.getChars(i14, i16, this.f100709w, 0);
            int i17 = this.f100619p;
            if (i17 != 0) {
                m81537a2(i15, i17);
            } else {
                m81536Z1(i15);
            }
            if (i16 >= length) {
                return;
            } else {
                i14 = i16;
            }
        }
    }

    /* renamed from: T1 */
    public final void m81534T1(InterfaceC6662m interfaceC6662m, boolean z14) throws IOException {
        if (z14) {
            this.f34926d.mo28973j(this);
        } else {
            this.f34926d.mo28972i(this);
        }
        char[] cArrMo28975a = interfaceC6662m.mo28975a();
        if (this.f100621r) {
            mo4078h1(cArrMo28975a, 0, cArrMo28975a.length);
            return;
        }
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        this.f100711y = i14 + 1;
        cArr[i14] = this.f100708v;
        mo4078h1(cArrMo28975a, 0, cArrMo28975a.length);
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr2 = this.f100709w;
        int i15 = this.f100711y;
        this.f100711y = i15 + 1;
        cArr2[i15] = this.f100708v;
    }

    /* renamed from: U1 */
    public final void m81535U1(String str, boolean z14) throws IOException {
        if (z14) {
            this.f34926d.mo28973j(this);
        } else {
            this.f34926d.mo28972i(this);
        }
        if (this.f100621r) {
            m81538b2(str);
            return;
        }
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        this.f100711y = i14 + 1;
        cArr[i14] = this.f100708v;
        m81538b2(str);
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr2 = this.f100709w;
        int i15 = this.f100711y;
        this.f100711y = i15 + 1;
        cArr2[i15] = this.f100708v;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: V0 */
    public void mo4067V0(BigDecimal bigDecimal) throws IOException {
        mo33992B1("write a number");
        if (bigDecimal == null) {
            m81516S1();
        } else if (this.f42526j) {
            m81519X1(m33993y1(bigDecimal));
        } else {
            mo4076g1(m33993y1(bigDecimal));
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: W0 */
    public void mo4068W0(BigInteger bigInteger) throws IOException {
        mo33992B1("write a number");
        if (bigInteger == null) {
            m81516S1();
        } else if (this.f42526j) {
            m81519X1(bigInteger.toString());
        } else {
            mo4076g1(bigInteger.toString());
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: Z0 */
    public void mo4069Z0(short s14) throws IOException {
        mo33992B1("write a number");
        if (this.f42526j) {
            m81520Y1(s14);
            return;
        }
        if (this.f100711y + 6 >= this.f100712z) {
            m81523G1();
        }
        this.f100711y = C24968i.m74225r(s14, this.f100709w, this.f100711y);
    }

    /* renamed from: Z1 */
    public final void m81536Z1(int i14) throws IOException {
        char[] cArr;
        char c14;
        int[] iArr = this.f100618o;
        int length = iArr.length;
        int i15 = 0;
        int iM81524H1 = 0;
        while (i15 < i14) {
            do {
                cArr = this.f100709w;
                c14 = cArr[i15];
                if (c14 < length && iArr[c14] != 0) {
                    break;
                } else {
                    i15++;
                }
            } while (i15 < i14);
            int i16 = i15 - iM81524H1;
            if (i16 > 0) {
                this.f100707u.write(cArr, iM81524H1, i16);
                if (i15 >= i14) {
                    return;
                }
            }
            int i17 = i15 + 1;
            iM81524H1 = m81524H1(this.f100709w, i17, i14, c14, iArr[c14]);
            i15 = i17;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e A[PHI: r4
  0x001e: PHI (r4v7 int) = (r4v2 int), (r4v8 int) binds: [B:9:0x001a, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m81537a2(int r13, int r14) throws java.io.IOException {
        /*
            r12 = this;
            int[] r0 = r12.f100618o
            int r1 = r0.length
            int r2 = r14 + 1
            int r1 = java.lang.Math.min(r1, r2)
            r2 = 0
            r3 = r2
            r4 = r3
        Lc:
            if (r2 >= r13) goto L3c
        Le:
            char[] r5 = r12.f100709w
            char r10 = r5[r2]
            if (r10 >= r1) goto L1a
            r4 = r0[r10]
            if (r4 == 0) goto L1e
        L18:
            r11 = r4
            goto L23
        L1a:
            if (r10 <= r14) goto L1e
            r4 = -1
            goto L18
        L1e:
            int r2 = r2 + 1
            if (r2 < r13) goto Le
            goto L18
        L23:
            int r4 = r2 - r3
            if (r4 <= 0) goto L2f
            java.io.Writer r6 = r12.f100707u
            r6.write(r5, r3, r4)
            if (r2 < r13) goto L2f
            goto L3c
        L2f:
            int r8 = r2 + 1
            char[] r7 = r12.f100709w
            r6 = r12
            r9 = r13
            int r3 = r6.m81524H1(r7, r8, r9, r10, r11)
            r2 = r8
            r4 = r11
            goto Lc
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fj3.C27367j.m81537a2(int, int):void");
    }

    /* renamed from: b2 */
    public final void m81538b2(String str) throws IOException {
        int length = str.length();
        int i14 = this.f100712z;
        if (length > i14) {
            m81533R1(str);
            return;
        }
        if (this.f100711y + length > i14) {
            m81523G1();
        }
        str.getChars(0, length, this.f100709w, this.f100711y);
        int i15 = this.f100619p;
        if (i15 != 0) {
            m81542f2(length, i15);
        } else {
            m81540d2(length);
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: c0 */
    public int mo4071c0(C6650a c6650a, InputStream inputStream, int i14) throws IOException {
        mo33992B1("write a binary value");
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i15 = this.f100711y;
        this.f100711y = i15 + 1;
        cArr[i15] = this.f100708v;
        byte[] bArrM74164d = this.f100617n.m74164d();
        try {
            if (i14 < 0) {
                i14 = m81527L1(c6650a, inputStream, bArrM74164d);
            } else {
                int iM81528M1 = m81528M1(c6650a, inputStream, bArrM74164d, i14);
                if (iM81528M1 > 0) {
                    m28888a("Too few bytes available: missing " + iM81528M1 + " bytes (out of " + i14 + ")");
                }
            }
            this.f100617n.m74175o(bArrM74164d);
            if (this.f100711y >= this.f100712z) {
                m81523G1();
            }
            char[] cArr2 = this.f100709w;
            int i16 = this.f100711y;
            this.f100711y = i16 + 1;
            cArr2[i16] = this.f100708v;
            return i14;
        } catch (Throwable th4) {
            this.f100617n.m74175o(bArrM74164d);
            throw th4;
        }
    }

    /* renamed from: c2 */
    public final void m81539c2(char[] cArr, int i14, int i15) throws IOException {
        int i16 = this.f100619p;
        if (i16 != 0) {
            m81543g2(cArr, i14, i15, i16);
            return;
        }
        int i17 = i15 + i14;
        int[] iArr = this.f100618o;
        int length = iArr.length;
        while (i14 < i17) {
            int i18 = i14;
            do {
                char c14 = cArr[i18];
                if (c14 < length && iArr[c14] != 0) {
                    break;
                } else {
                    i18++;
                }
            } while (i18 < i17);
            int i19 = i18 - i14;
            if (i19 < 32) {
                if (this.f100711y + i19 > this.f100712z) {
                    m81523G1();
                }
                if (i19 > 0) {
                    System.arraycopy(cArr, i14, this.f100709w, this.f100711y, i19);
                    this.f100711y += i19;
                }
            } else {
                m81523G1();
                this.f100707u.write(cArr, i14, i19);
            }
            if (i18 >= i17) {
                return;
            }
            i14 = i18 + 1;
            char c15 = cArr[i18];
            m81522F1(c15, iArr[c15]);
        }
    }

    @Override // cj3.AbstractC8291a, bj3.AbstractC6655f, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.f100709w != null && mo4097v(AbstractC6655f.b.AUTO_CLOSE_JSON_CONTENT)) {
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
        m81523G1();
        this.f100710x = 0;
        this.f100711y = 0;
        if (this.f100707u != null) {
            if (this.f100617n.m74174n() || mo4097v(AbstractC6655f.b.AUTO_CLOSE_TARGET)) {
                this.f100707u.close();
            } else if (mo4097v(AbstractC6655f.b.FLUSH_PASSED_TO_STREAM)) {
                this.f100707u.flush();
            }
        }
        m81526K1();
    }

    /* renamed from: d2 */
    public final void m81540d2(int i14) throws IOException {
        int i15;
        int i16 = this.f100711y + i14;
        int[] iArr = this.f100618o;
        int length = iArr.length;
        while (this.f100711y < i16) {
            do {
                char[] cArr = this.f100709w;
                int i17 = this.f100711y;
                char c14 = cArr[i17];
                if (c14 >= length || iArr[c14] == 0) {
                    i15 = i17 + 1;
                    this.f100711y = i15;
                } else {
                    int i18 = this.f100710x;
                    int i19 = i17 - i18;
                    if (i19 > 0) {
                        this.f100707u.write(cArr, i18, i19);
                    }
                    char[] cArr2 = this.f100709w;
                    int i24 = this.f100711y;
                    this.f100711y = i24 + 1;
                    char c15 = cArr2[i24];
                    m81525I1(c15, iArr[c15]);
                }
            } while (i15 < i16);
            return;
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: e1 */
    public void mo4072e1(char c14) throws IOException {
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        this.f100711y = i14 + 1;
        cArr[i14] = c14;
    }

    /* renamed from: e2 */
    public final void m81541e2(InterfaceC6662m interfaceC6662m) throws IOException {
        char[] cArrMo28975a = interfaceC6662m.mo28975a();
        int length = cArrMo28975a.length;
        if (length < 32) {
            if (length > this.f100712z - this.f100711y) {
                m81523G1();
            }
            System.arraycopy(cArrMo28975a, 0, this.f100709w, this.f100711y, length);
            this.f100711y += length;
        } else {
            m81523G1();
            this.f100707u.write(cArrMo28975a, 0, length);
        }
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        this.f100711y = i14 + 1;
        cArr[i14] = this.f100708v;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: f1 */
    public void mo4074f1(InterfaceC6662m interfaceC6662m) throws IOException {
        int iMo28978d = interfaceC6662m.mo28978d(this.f100709w, this.f100711y);
        if (iMo28978d < 0) {
            mo4076g1(interfaceC6662m.getValue());
        } else {
            this.f100711y += iMo28978d;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002a A[SYNTHETIC] */
    /* renamed from: f2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m81542f2(int r9, int r10) throws java.io.IOException {
        /*
            r8 = this;
            int r0 = r8.f100711y
            int r0 = r0 + r9
            int[] r9 = r8.f100618o
            int r1 = r9.length
            int r2 = r10 + 1
            int r1 = java.lang.Math.min(r1, r2)
        Lc:
            int r2 = r8.f100711y
            if (r2 >= r0) goto L3a
        L10:
            char[] r2 = r8.f100709w
            int r3 = r8.f100711y
            char r4 = r2[r3]
            if (r4 >= r1) goto L1d
            r5 = r9[r4]
            if (r5 == 0) goto L34
            goto L20
        L1d:
            if (r4 <= r10) goto L34
            r5 = -1
        L20:
            int r6 = r8.f100710x
            int r3 = r3 - r6
            if (r3 <= 0) goto L2a
            java.io.Writer r7 = r8.f100707u
            r7.write(r2, r6, r3)
        L2a:
            int r2 = r8.f100711y
            int r2 = r2 + 1
            r8.f100711y = r2
            r8.m81525I1(r4, r5)
            goto Lc
        L34:
            int r3 = r3 + 1
            r8.f100711y = r3
            if (r3 < r0) goto L10
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fj3.C27367j.m81542f2(int, int):void");
    }

    @Override // bj3.AbstractC6655f, java.io.Flushable
    public void flush() throws IOException {
        m81523G1();
        if (this.f100707u == null || !mo4097v(AbstractC6655f.b.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        this.f100707u.flush();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: g1 */
    public void mo4076g1(String str) throws IOException {
        int length = str.length();
        int i14 = this.f100712z - this.f100711y;
        if (i14 == 0) {
            m81523G1();
            i14 = this.f100712z - this.f100711y;
        }
        if (i14 < length) {
            m81544h2(str);
        } else {
            str.getChars(0, length, this.f100709w, this.f100711y);
            this.f100711y += length;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b A[PHI: r2
  0x001b: PHI (r2v6 int) = (r2v3 int), (r2v7 int) binds: [B:10:0x0017, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: g2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m81543g2(char[] r9, int r10, int r11, int r12) throws java.io.IOException {
        /*
            r8 = this;
            int r11 = r11 + r10
            int[] r0 = r8.f100618o
            int r1 = r0.length
            int r2 = r12 + 1
            int r1 = java.lang.Math.min(r1, r2)
            r2 = 0
        Lb:
            if (r10 >= r11) goto L4f
            r3 = r10
        Le:
            char r4 = r9[r3]
            if (r4 >= r1) goto L17
            r2 = r0[r4]
            if (r2 == 0) goto L1b
            goto L1f
        L17:
            if (r4 <= r12) goto L1b
            r2 = -1
            goto L1f
        L1b:
            int r3 = r3 + 1
            if (r3 < r11) goto Le
        L1f:
            int r5 = r3 - r10
            r6 = 32
            if (r5 >= r6) goto L3e
            int r6 = r8.f100711y
            int r6 = r6 + r5
            int r7 = r8.f100712z
            if (r6 <= r7) goto L2f
            r8.m81523G1()
        L2f:
            if (r5 <= 0) goto L46
            char[] r6 = r8.f100709w
            int r7 = r8.f100711y
            java.lang.System.arraycopy(r9, r10, r6, r7, r5)
            int r10 = r8.f100711y
            int r10 = r10 + r5
            r8.f100711y = r10
            goto L46
        L3e:
            r8.m81523G1()
            java.io.Writer r6 = r8.f100707u
            r6.write(r9, r10, r5)
        L46:
            if (r3 < r11) goto L49
            goto L4f
        L49:
            int r10 = r3 + 1
            r8.m81522F1(r4, r2)
            goto Lb
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fj3.C27367j.m81543g2(char[], int, int, int):void");
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: h1 */
    public void mo4078h1(char[] cArr, int i14, int i15) throws IOException {
        if (i15 >= 32) {
            m81523G1();
            this.f100707u.write(cArr, i14, i15);
        } else {
            if (i15 > this.f100712z - this.f100711y) {
                m81523G1();
            }
            System.arraycopy(cArr, i14, this.f100709w, this.f100711y, i15);
            this.f100711y += i15;
        }
    }

    /* renamed from: h2 */
    public final void m81544h2(String str) throws IOException {
        int i14 = this.f100712z;
        int i15 = this.f100711y;
        int i16 = i14 - i15;
        str.getChars(0, i16, this.f100709w, i15);
        this.f100711y += i16;
        m81523G1();
        int length = str.length() - i16;
        while (true) {
            int i17 = this.f100712z;
            if (length <= i17) {
                str.getChars(i16, i16 + length, this.f100709w, 0);
                this.f100710x = 0;
                this.f100711y = length;
                return;
            } else {
                int i18 = i16 + i17;
                str.getChars(i16, i18, this.f100709w, 0);
                this.f100710x = 0;
                this.f100711y = i17;
                m81523G1();
                length -= i17;
                i16 = i18;
            }
        }
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: k0 */
    public void mo4080k0(C6650a c6650a, byte[] bArr, int i14, int i15) throws IOException {
        mo33992B1("write a binary value");
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i16 = this.f100711y;
        this.f100711y = i16 + 1;
        cArr[i16] = this.f100708v;
        m81529N1(c6650a, bArr, i14, i15 + i14);
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr2 = this.f100709w;
        int i17 = this.f100711y;
        this.f100711y = i17 + 1;
        cArr2[i17] = this.f100708v;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: k1 */
    public void mo4081k1() throws IOException {
        mo33992B1("start an array");
        this.f42527k = this.f42527k.m81348m();
        InterfaceC6661l interfaceC6661l = this.f34926d;
        if (interfaceC6661l != null) {
            interfaceC6661l.mo28967c(this);
            return;
        }
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        this.f100711y = i14 + 1;
        cArr[i14] = '[';
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: m1 */
    public void mo4084m1(Object obj) throws IOException {
        mo33992B1("start an array");
        this.f42527k = this.f42527k.m81349n(obj);
        InterfaceC6661l interfaceC6661l = this.f34926d;
        if (interfaceC6661l != null) {
            interfaceC6661l.mo28967c(this);
            return;
        }
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        this.f100711y = i14 + 1;
        cArr[i14] = '[';
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: n0 */
    public void mo4085n0(boolean z14) throws IOException {
        int i14;
        mo33992B1("write a boolean value");
        if (this.f100711y + 5 >= this.f100712z) {
            m81523G1();
        }
        int i15 = this.f100711y;
        char[] cArr = this.f100709w;
        if (z14) {
            cArr[i15] = 't';
            cArr[i15 + 1] = 'r';
            cArr[i15 + 2] = 'u';
            i14 = i15 + 3;
            cArr[i14] = 'e';
        } else {
            cArr[i15] = 'f';
            cArr[i15 + 1] = 'a';
            cArr[i15 + 2] = 'l';
            cArr[i15 + 3] = 's';
            i14 = i15 + 4;
            cArr[i14] = 'e';
        }
        this.f100711y = i14 + 1;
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
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i15 = this.f100711y;
        this.f100711y = i15 + 1;
        cArr[i15] = '[';
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: o1 */
    public void mo4088o1() throws IOException {
        mo33992B1("start an object");
        this.f42527k = this.f42527k.m81350o();
        InterfaceC6661l interfaceC6661l = this.f34926d;
        if (interfaceC6661l != null) {
            interfaceC6661l.mo28970f(this);
            return;
        }
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        this.f100711y = i14 + 1;
        cArr[i14] = '{';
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
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        this.f100711y = i14 + 1;
        cArr[i14] = '{';
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: q0 */
    public void mo4090q0() throws IOException {
        if (!this.f42527k.m28953f()) {
            m28888a("Current context not Array but " + this.f42527k.m28956j());
        }
        InterfaceC6661l interfaceC6661l = this.f34926d;
        if (interfaceC6661l != null) {
            interfaceC6661l.mo28965a(this, this.f42527k.m28952d());
        } else {
            if (this.f100711y >= this.f100712z) {
                m81523G1();
            }
            char[] cArr = this.f100709w;
            int i14 = this.f100711y;
            this.f100711y = i14 + 1;
            cArr[i14] = ']';
        }
        this.f42527k = this.f42527k.m81347l();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: r1 */
    public void mo4093r1(InterfaceC6662m interfaceC6662m) throws IOException {
        mo33992B1("write a string");
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        int i15 = i14 + 1;
        this.f100711y = i15;
        cArr[i14] = this.f100708v;
        int iMo28980f = interfaceC6662m.mo28980f(cArr, i15);
        if (iMo28980f < 0) {
            m81541e2(interfaceC6662m);
            return;
        }
        int i16 = this.f100711y + iMo28980f;
        this.f100711y = i16;
        if (i16 >= this.f100712z) {
            m81523G1();
        }
        char[] cArr2 = this.f100709w;
        int i17 = this.f100711y;
        this.f100711y = i17 + 1;
        cArr2[i17] = this.f100708v;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: s1 */
    public void mo4094s1(String str) throws IOException {
        mo33992B1("write a string");
        if (str == null) {
            m81516S1();
            return;
        }
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr = this.f100709w;
        int i14 = this.f100711y;
        this.f100711y = i14 + 1;
        cArr[i14] = this.f100708v;
        m81538b2(str);
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr2 = this.f100709w;
        int i15 = this.f100711y;
        this.f100711y = i15 + 1;
        cArr2[i15] = this.f100708v;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: t0 */
    public void mo4095t0() throws IOException {
        if (!this.f42527k.m28954g()) {
            m28888a("Current context not Object but " + this.f42527k.m28956j());
        }
        InterfaceC6661l interfaceC6661l = this.f34926d;
        if (interfaceC6661l != null) {
            interfaceC6661l.mo28974l(this, this.f42527k.m28952d());
        } else {
            if (this.f100711y >= this.f100712z) {
                m81523G1();
            }
            char[] cArr = this.f100709w;
            int i14 = this.f100711y;
            this.f100711y = i14 + 1;
            cArr[i14] = '}';
        }
        this.f42527k = this.f42527k.m81347l();
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: t1 */
    public void mo4096t1(char[] cArr, int i14, int i15) throws IOException {
        mo33992B1("write a string");
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr2 = this.f100709w;
        int i16 = this.f100711y;
        this.f100711y = i16 + 1;
        cArr2[i16] = this.f100708v;
        m81539c2(cArr, i14, i15);
        if (this.f100711y >= this.f100712z) {
            m81523G1();
        }
        char[] cArr3 = this.f100709w;
        int i17 = this.f100711y;
        this.f100711y = i17 + 1;
        cArr3[i17] = this.f100708v;
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: y0 */
    public void mo4100y0(InterfaceC6662m interfaceC6662m) throws IOException {
        int iM81357w = this.f42527k.m81357w(interfaceC6662m.getValue());
        if (iM81357w == 4) {
            m28888a("Can not write a field name, expecting a value");
        }
        m81530O1(interfaceC6662m, iM81357w == 1);
    }

    @Override // bj3.AbstractC6655f
    /* renamed from: z0 */
    public void mo4102z0(String str) throws IOException {
        int iM81357w = this.f42527k.m81357w(str);
        if (iM81357w == 4) {
            m28888a("Can not write a field name, expecting a value");
        }
        m81531P1(str, iM81357w == 1);
    }
}
