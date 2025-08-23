package p279h5;

import androidx.media3.common.util.C4176a;

/* compiled from: ParsableNalUnitBitArray.java */
/* renamed from: h5.b */
/* loaded from: classes.dex */
public final class C31362b {

    /* renamed from: a */
    public byte[] f117496a;

    /* renamed from: b */
    public int f117497b;

    /* renamed from: c */
    public int f117498c;

    /* renamed from: d */
    public int f117499d;

    public C31362b(byte[] bArr, int i14, int i15) {
        m93458i(bArr, i14, i15);
    }

    /* renamed from: a */
    public final void m93450a() {
        int i14;
        int i15 = this.f117498c;
        C4176a.m19076g(i15 >= 0 && (i15 < (i14 = this.f117497b) || (i15 == i14 && this.f117499d == 0)));
    }

    /* renamed from: b */
    public boolean m93451b(int i14) {
        int i15 = this.f117498c;
        int i16 = i14 / 8;
        int i17 = i15 + i16;
        int i18 = (this.f117499d + i14) - (i16 * 8);
        if (i18 > 7) {
            i17++;
            i18 -= 8;
        }
        while (true) {
            i15++;
            if (i15 > i17 || i17 >= this.f117497b) {
                break;
            }
            if (m93459j(i15)) {
                i17++;
                i15 += 2;
            }
        }
        int i19 = this.f117497b;
        return i17 < i19 || (i17 == i19 && i18 == 0);
    }

    /* renamed from: c */
    public boolean m93452c() {
        int i14 = this.f117498c;
        int i15 = this.f117499d;
        int i16 = 0;
        while (this.f117498c < this.f117497b && !m93453d()) {
            i16++;
        }
        boolean z14 = this.f117498c == this.f117497b;
        this.f117498c = i14;
        this.f117499d = i15;
        return !z14 && m93451b((i16 * 2) + 1);
    }

    /* renamed from: d */
    public boolean m93453d() {
        boolean z14 = (this.f117496a[this.f117498c] & (128 >> this.f117499d)) != 0;
        m93460k();
        return z14;
    }

    /* renamed from: e */
    public int m93454e(int i14) {
        int i15;
        this.f117499d += i14;
        int i16 = 0;
        while (true) {
            i15 = this.f117499d;
            if (i15 <= 8) {
                break;
            }
            int i17 = i15 - 8;
            this.f117499d = i17;
            byte[] bArr = this.f117496a;
            int i18 = this.f117498c;
            i16 |= (bArr[i18] & 255) << i17;
            if (!m93459j(i18 + 1)) {
                i = 1;
            }
            this.f117498c = i18 + i;
        }
        byte[] bArr2 = this.f117496a;
        int i19 = this.f117498c;
        int i24 = ((-1) >>> (32 - i14)) & (i16 | ((bArr2[i19] & 255) >> (8 - i15)));
        if (i15 == 8) {
            this.f117499d = 0;
            this.f117498c = i19 + (m93459j(i19 + 1) ? 2 : 1);
        }
        m93450a();
        return i24;
    }

    /* renamed from: f */
    public final int m93455f() {
        int i14 = 0;
        while (!m93453d()) {
            i14++;
        }
        return ((1 << i14) - 1) + (i14 > 0 ? m93454e(i14) : 0);
    }

    /* renamed from: g */
    public int m93456g() {
        int iM93455f = m93455f();
        return (iM93455f % 2 == 0 ? -1 : 1) * ((iM93455f + 1) / 2);
    }

    /* renamed from: h */
    public int m93457h() {
        return m93455f();
    }

    /* renamed from: i */
    public void m93458i(byte[] bArr, int i14, int i15) {
        this.f117496a = bArr;
        this.f117498c = i14;
        this.f117497b = i15;
        this.f117499d = 0;
        m93450a();
    }

    /* renamed from: j */
    public final boolean m93459j(int i14) {
        if (2 > i14 || i14 >= this.f117497b) {
            return false;
        }
        byte[] bArr = this.f117496a;
        return bArr[i14] == 3 && bArr[i14 + (-2)] == 0 && bArr[i14 - 1] == 0;
    }

    /* renamed from: k */
    public void m93460k() {
        int i14 = this.f117499d + 1;
        this.f117499d = i14;
        if (i14 == 8) {
            this.f117499d = 0;
            int i15 = this.f117498c;
            this.f117498c = i15 + (m93459j(i15 + 1) ? 2 : 1);
        }
        m93450a();
    }

    /* renamed from: l */
    public void m93461l(int i14) {
        int i15 = this.f117498c;
        int i16 = i14 / 8;
        int i17 = i15 + i16;
        this.f117498c = i17;
        int i18 = this.f117499d + (i14 - (i16 * 8));
        this.f117499d = i18;
        if (i18 > 7) {
            this.f117498c = i17 + 1;
            this.f117499d = i18 - 8;
        }
        while (true) {
            i15++;
            if (i15 > this.f117498c) {
                m93450a();
                return;
            } else if (m93459j(i15)) {
                this.f117498c++;
                i15 += 2;
            }
        }
    }
}
