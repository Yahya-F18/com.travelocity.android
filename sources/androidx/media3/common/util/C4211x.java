package androidx.media3.common.util;

import com.expedia.bookings.data.SuggestionResultType;
import java.nio.charset.Charset;

/* compiled from: ParsableBitArray.java */
/* renamed from: androidx.media3.common.util.x */
/* loaded from: classes.dex */
public final class C4211x {

    /* renamed from: a */
    public byte[] f23068a;

    /* renamed from: b */
    public int f23069b;

    /* renamed from: c */
    public int f23070c;

    /* renamed from: d */
    public int f23071d;

    public C4211x() {
        this.f23068a = C4197k0.f23025f;
    }

    /* renamed from: a */
    public final void m19362a() {
        int i14;
        int i15 = this.f23069b;
        C4176a.m19076g(i15 >= 0 && (i15 < (i14 = this.f23071d) || (i15 == i14 && this.f23070c == 0)));
    }

    /* renamed from: b */
    public int m19363b() {
        return ((this.f23071d - this.f23069b) * 8) - this.f23070c;
    }

    /* renamed from: c */
    public void m19364c() {
        if (this.f23070c == 0) {
            return;
        }
        this.f23070c = 0;
        this.f23069b++;
        m19362a();
    }

    /* renamed from: d */
    public int m19365d() {
        C4176a.m19076g(this.f23070c == 0);
        return this.f23069b;
    }

    /* renamed from: e */
    public int m19366e() {
        return (this.f23069b * 8) + this.f23070c;
    }

    /* renamed from: f */
    public void m19367f(int i14, int i15) {
        if (i15 < 32) {
            i14 &= (1 << i15) - 1;
        }
        int iMin = Math.min(8 - this.f23070c, i15);
        int i16 = this.f23070c;
        int i17 = (8 - i16) - iMin;
        byte[] bArr = this.f23068a;
        int i18 = this.f23069b;
        byte b14 = (byte) (((65280 >> i16) | ((1 << i17) - 1)) & bArr[i18]);
        bArr[i18] = b14;
        int i19 = i15 - iMin;
        bArr[i18] = (byte) (b14 | ((i14 >>> i19) << i17));
        int i24 = i18 + 1;
        while (i19 > 8) {
            this.f23068a[i24] = (byte) (i14 >>> (i19 - 8));
            i19 -= 8;
            i24++;
        }
        int i25 = 8 - i19;
        byte[] bArr2 = this.f23068a;
        byte b15 = (byte) (bArr2[i24] & ((1 << i25) - 1));
        bArr2[i24] = b15;
        bArr2[i24] = (byte) (((i14 & ((1 << i19) - 1)) << i25) | b15);
        m19379r(i15);
        m19362a();
    }

    /* renamed from: g */
    public boolean m19368g() {
        boolean z14 = (this.f23068a[this.f23069b] & (128 >> this.f23070c)) != 0;
        m19378q();
        return z14;
    }

    /* renamed from: h */
    public int m19369h(int i14) {
        int i15;
        if (i14 == 0) {
            return 0;
        }
        this.f23070c += i14;
        int i16 = 0;
        while (true) {
            i15 = this.f23070c;
            if (i15 <= 8) {
                break;
            }
            int i17 = i15 - 8;
            this.f23070c = i17;
            byte[] bArr = this.f23068a;
            int i18 = this.f23069b;
            this.f23069b = i18 + 1;
            i16 |= (bArr[i18] & 255) << i17;
        }
        byte[] bArr2 = this.f23068a;
        int i19 = this.f23069b;
        int i24 = ((-1) >>> (32 - i14)) & (i16 | ((bArr2[i19] & 255) >> (8 - i15)));
        if (i15 == 8) {
            this.f23070c = 0;
            this.f23069b = i19 + 1;
        }
        m19362a();
        return i24;
    }

    /* renamed from: i */
    public void m19370i(byte[] bArr, int i14, int i15) {
        int i16 = (i15 >> 3) + i14;
        while (i14 < i16) {
            byte[] bArr2 = this.f23068a;
            int i17 = this.f23069b;
            int i18 = i17 + 1;
            this.f23069b = i18;
            byte b14 = bArr2[i17];
            int i19 = this.f23070c;
            byte b15 = (byte) (b14 << i19);
            bArr[i14] = b15;
            bArr[i14] = (byte) (((255 & bArr2[i18]) >> (8 - i19)) | b15);
            i14++;
        }
        int i24 = i15 & 7;
        if (i24 == 0) {
            return;
        }
        byte b16 = (byte) (bArr[i16] & (SuggestionResultType.REGION >> i24));
        bArr[i16] = b16;
        int i25 = this.f23070c;
        if (i25 + i24 > 8) {
            byte[] bArr3 = this.f23068a;
            int i26 = this.f23069b;
            this.f23069b = i26 + 1;
            bArr[i16] = (byte) (b16 | ((bArr3[i26] & 255) << i25));
            this.f23070c = i25 - 8;
        }
        int i27 = this.f23070c + i24;
        this.f23070c = i27;
        byte[] bArr4 = this.f23068a;
        int i28 = this.f23069b;
        bArr[i16] = (byte) (((byte) (((255 & bArr4[i28]) >> (8 - i27)) << (8 - i24))) | bArr[i16]);
        if (i27 == 8) {
            this.f23070c = 0;
            this.f23069b = i28 + 1;
        }
        m19362a();
    }

    /* renamed from: j */
    public long m19371j(int i14) {
        return i14 <= 32 ? C4197k0.m19301v1(m19369h(i14)) : C4197k0.m19298u1(m19369h(i14 - 32), m19369h(32));
    }

    /* renamed from: k */
    public void m19372k(byte[] bArr, int i14, int i15) {
        C4176a.m19076g(this.f23070c == 0);
        System.arraycopy(this.f23068a, this.f23069b, bArr, i14, i15);
        this.f23069b += i15;
        m19362a();
    }

    /* renamed from: l */
    public String m19373l(int i14, Charset charset) {
        byte[] bArr = new byte[i14];
        m19372k(bArr, 0, i14);
        return new String(bArr, charset);
    }

    /* renamed from: m */
    public void m19374m(C4212y c4212y) {
        m19376o(c4212y.m19408e(), c4212y.m19410g());
        m19377p(c4212y.m19409f() * 8);
    }

    /* renamed from: n */
    public void m19375n(byte[] bArr) {
        m19376o(bArr, bArr.length);
    }

    /* renamed from: o */
    public void m19376o(byte[] bArr, int i14) {
        this.f23068a = bArr;
        this.f23069b = 0;
        this.f23070c = 0;
        this.f23071d = i14;
    }

    /* renamed from: p */
    public void m19377p(int i14) {
        int i15 = i14 / 8;
        this.f23069b = i15;
        this.f23070c = i14 - (i15 * 8);
        m19362a();
    }

    /* renamed from: q */
    public void m19378q() {
        int i14 = this.f23070c + 1;
        this.f23070c = i14;
        if (i14 == 8) {
            this.f23070c = 0;
            this.f23069b++;
        }
        m19362a();
    }

    /* renamed from: r */
    public void m19379r(int i14) {
        int i15 = i14 / 8;
        int i16 = this.f23069b + i15;
        this.f23069b = i16;
        int i17 = this.f23070c + (i14 - (i15 * 8));
        this.f23070c = i17;
        if (i17 > 7) {
            this.f23069b = i16 + 1;
            this.f23070c = i17 - 8;
        }
        m19362a();
    }

    /* renamed from: s */
    public void m19380s(int i14) {
        C4176a.m19076g(this.f23070c == 0);
        this.f23069b += i14;
        m19362a();
    }

    public C4211x(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public C4211x(byte[] bArr, int i14) {
        this.f23068a = bArr;
        this.f23071d = i14;
    }
}
