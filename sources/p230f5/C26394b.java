package p230f5;

import androidx.media3.common.util.C4176a;
import com.expedia.bookings.data.SuggestionResultType;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* compiled from: Sonic.java */
/* renamed from: f5.b */
/* loaded from: classes.dex */
public final class C26394b {

    /* renamed from: a */
    public final int f96191a;

    /* renamed from: b */
    public final int f96192b;

    /* renamed from: c */
    public final float f96193c;

    /* renamed from: d */
    public final float f96194d;

    /* renamed from: e */
    public final float f96195e;

    /* renamed from: f */
    public final int f96196f;

    /* renamed from: g */
    public final int f96197g;

    /* renamed from: h */
    public final int f96198h;

    /* renamed from: i */
    public final short[] f96199i;

    /* renamed from: j */
    public short[] f96200j;

    /* renamed from: k */
    public int f96201k;

    /* renamed from: l */
    public short[] f96202l;

    /* renamed from: m */
    public int f96203m;

    /* renamed from: n */
    public short[] f96204n;

    /* renamed from: o */
    public int f96205o;

    /* renamed from: p */
    public int f96206p;

    /* renamed from: q */
    public int f96207q;

    /* renamed from: r */
    public int f96208r;

    /* renamed from: s */
    public int f96209s;

    /* renamed from: t */
    public int f96210t;

    /* renamed from: u */
    public int f96211u;

    /* renamed from: v */
    public int f96212v;

    public C26394b(int i14, int i15, float f14, float f15, int i16) {
        this.f96191a = i14;
        this.f96192b = i15;
        this.f96193c = f14;
        this.f96194d = f15;
        this.f96195e = i14 / i16;
        this.f96196f = i14 / 400;
        int i17 = i14 / 65;
        this.f96197g = i17;
        int i18 = i17 * 2;
        this.f96198h = i18;
        this.f96199i = new short[i18];
        this.f96200j = new short[i18 * i15];
        this.f96202l = new short[i18 * i15];
        this.f96204n = new short[i18 * i15];
    }

    /* renamed from: p */
    public static void m78497p(int i14, int i15, short[] sArr, int i16, short[] sArr2, int i17, short[] sArr3, int i18) {
        for (int i19 = 0; i19 < i15; i19++) {
            int i24 = (i16 * i15) + i19;
            int i25 = (i18 * i15) + i19;
            int i26 = (i17 * i15) + i19;
            for (int i27 = 0; i27 < i14; i27++) {
                sArr[i24] = (short) (((sArr2[i26] * (i14 - i27)) + (sArr3[i25] * i27)) / i14);
                i24 += i15;
                i26 += i15;
                i25 += i15;
            }
        }
    }

    /* renamed from: a */
    public final void m78498a(float f14, int i14) {
        int i15;
        int i16;
        if (this.f96203m == i14) {
            return;
        }
        int i17 = this.f96191a;
        int i18 = (int) (i17 / f14);
        while (true) {
            if (i18 <= 16384 && i17 <= 16384) {
                break;
            }
            i18 /= 2;
            i17 /= 2;
        }
        m78512o(i14);
        int i19 = 0;
        while (true) {
            int i24 = this.f96205o;
            if (i19 >= i24 - 1) {
                m78517u(i24 - 1);
                return;
            }
            while (true) {
                i15 = this.f96206p;
                int i25 = (i15 + 1) * i18;
                i16 = this.f96207q;
                if (i25 <= i16 * i17) {
                    break;
                }
                this.f96202l = m78503f(this.f96202l, this.f96203m, 1);
                int i26 = 0;
                while (true) {
                    int i27 = this.f96192b;
                    if (i26 < i27) {
                        this.f96202l[(this.f96203m * i27) + i26] = m78511n(this.f96204n, (i27 * i19) + i26, i17, i18);
                        i26++;
                    }
                }
                this.f96207q++;
                this.f96203m++;
            }
            int i28 = i15 + 1;
            this.f96206p = i28;
            if (i28 == i17) {
                this.f96206p = 0;
                C4176a.m19076g(i16 == i18);
                this.f96207q = 0;
            }
            i19++;
        }
    }

    /* renamed from: b */
    public final void m78499b(float f14) {
        int iM78519w;
        int i14 = this.f96201k;
        if (i14 < this.f96198h) {
            return;
        }
        int i15 = 0;
        do {
            if (this.f96208r > 0) {
                iM78519w = m78500c(i15);
            } else {
                int iM78504g = m78504g(this.f96200j, i15);
                iM78519w = ((double) f14) > 1.0d ? iM78504g + m78519w(this.f96200j, i15, f14, iM78504g) : m78510m(this.f96200j, i15, f14, iM78504g);
            }
            i15 += iM78519w;
        } while (this.f96198h + i15 <= i14);
        m78518v(i15);
    }

    /* renamed from: c */
    public final int m78500c(int i14) {
        int iMin = Math.min(this.f96198h, this.f96208r);
        m78501d(this.f96200j, i14, iMin);
        this.f96208r -= iMin;
        return iMin;
    }

    /* renamed from: d */
    public final void m78501d(short[] sArr, int i14, int i15) {
        short[] sArrM78503f = m78503f(this.f96202l, this.f96203m, i15);
        this.f96202l = sArrM78503f;
        int i16 = this.f96192b;
        System.arraycopy(sArr, i14 * i16, sArrM78503f, this.f96203m * i16, i16 * i15);
        this.f96203m += i15;
    }

    /* renamed from: e */
    public final void m78502e(short[] sArr, int i14, int i15) {
        int i16 = this.f96198h / i15;
        int i17 = this.f96192b;
        int i18 = i15 * i17;
        int i19 = i14 * i17;
        for (int i24 = 0; i24 < i16; i24++) {
            int i25 = 0;
            for (int i26 = 0; i26 < i18; i26++) {
                i25 += sArr[(i24 * i18) + i19 + i26];
            }
            this.f96199i[i24] = (short) (i25 / i18);
        }
    }

    /* renamed from: f */
    public final short[] m78503f(short[] sArr, int i14, int i15) {
        int length = sArr.length;
        int i16 = this.f96192b;
        int i17 = length / i16;
        return i14 + i15 <= i17 ? sArr : Arrays.copyOf(sArr, (((i17 * 3) / 2) + i15) * i16);
    }

    /* renamed from: g */
    public final int m78504g(short[] sArr, int i14) {
        int iM78505h;
        int i15 = this.f96191a;
        int i16 = i15 > 4000 ? i15 / 4000 : 1;
        if (this.f96192b == 1 && i16 == 1) {
            iM78505h = m78505h(sArr, i14, this.f96196f, this.f96197g);
        } else {
            m78502e(sArr, i14, i16);
            int iM78505h2 = m78505h(this.f96199i, 0, this.f96196f / i16, this.f96197g / i16);
            if (i16 != 1) {
                int i17 = iM78505h2 * i16;
                int i18 = i16 * 4;
                int i19 = i17 - i18;
                int i24 = i17 + i18;
                int i25 = this.f96196f;
                if (i19 < i25) {
                    i19 = i25;
                }
                int i26 = this.f96197g;
                if (i24 > i26) {
                    i24 = i26;
                }
                if (this.f96192b == 1) {
                    iM78505h = m78505h(sArr, i14, i19, i24);
                } else {
                    m78502e(sArr, i14, 1);
                    iM78505h = m78505h(this.f96199i, 0, i19, i24);
                }
            } else {
                iM78505h = iM78505h2;
            }
        }
        int i27 = m78513q(this.f96211u, this.f96212v) ? this.f96209s : iM78505h;
        this.f96210t = this.f96211u;
        this.f96209s = iM78505h;
        return i27;
    }

    /* renamed from: h */
    public final int m78505h(short[] sArr, int i14, int i15, int i16) {
        int i17 = i14 * this.f96192b;
        int i18 = SuggestionResultType.REGION;
        int i19 = 1;
        int i24 = 0;
        int i25 = 0;
        while (i15 <= i16) {
            int iAbs = 0;
            for (int i26 = 0; i26 < i15; i26++) {
                iAbs += Math.abs(sArr[i17 + i26] - sArr[(i17 + i15) + i26]);
            }
            if (iAbs * i24 < i19 * i15) {
                i24 = i15;
                i19 = iAbs;
            }
            if (iAbs * i18 > i25 * i15) {
                i18 = i15;
                i25 = iAbs;
            }
            i15++;
        }
        this.f96211u = i19 / i24;
        this.f96212v = i25 / i18;
        return i24;
    }

    /* renamed from: i */
    public void m78506i() {
        this.f96201k = 0;
        this.f96203m = 0;
        this.f96205o = 0;
        this.f96206p = 0;
        this.f96207q = 0;
        this.f96208r = 0;
        this.f96209s = 0;
        this.f96210t = 0;
        this.f96211u = 0;
        this.f96212v = 0;
    }

    /* renamed from: j */
    public void m78507j(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f96192b, this.f96203m);
        shortBuffer.put(this.f96202l, 0, this.f96192b * iMin);
        int i14 = this.f96203m - iMin;
        this.f96203m = i14;
        short[] sArr = this.f96202l;
        int i15 = this.f96192b;
        System.arraycopy(sArr, iMin * i15, sArr, 0, i14 * i15);
    }

    /* renamed from: k */
    public int m78508k() {
        return this.f96203m * this.f96192b * 2;
    }

    /* renamed from: l */
    public int m78509l() {
        return this.f96201k * this.f96192b * 2;
    }

    /* renamed from: m */
    public final int m78510m(short[] sArr, int i14, float f14, int i15) {
        int i16;
        if (f14 < 0.5f) {
            i16 = (int) ((i15 * f14) / (1.0f - f14));
        } else {
            this.f96208r = (int) ((i15 * ((2.0f * f14) - 1.0f)) / (1.0f - f14));
            i16 = i15;
        }
        int i17 = i15 + i16;
        short[] sArrM78503f = m78503f(this.f96202l, this.f96203m, i17);
        this.f96202l = sArrM78503f;
        int i18 = this.f96192b;
        System.arraycopy(sArr, i14 * i18, sArrM78503f, this.f96203m * i18, i18 * i15);
        m78497p(i16, this.f96192b, this.f96202l, this.f96203m + i15, sArr, i14 + i15, sArr, i14);
        this.f96203m += i17;
        return i16;
    }

    /* renamed from: n */
    public final short m78511n(short[] sArr, int i14, int i15, int i16) {
        short s14 = sArr[i14];
        short s15 = sArr[i14 + this.f96192b];
        int i17 = this.f96207q * i15;
        int i18 = this.f96206p;
        int i19 = i18 * i16;
        int i24 = (i18 + 1) * i16;
        int i25 = i24 - i17;
        int i26 = i24 - i19;
        return (short) (((s14 * i25) + ((i26 - i25) * s15)) / i26);
    }

    /* renamed from: o */
    public final void m78512o(int i14) {
        int i15 = this.f96203m - i14;
        short[] sArrM78503f = m78503f(this.f96204n, this.f96205o, i15);
        this.f96204n = sArrM78503f;
        short[] sArr = this.f96202l;
        int i16 = this.f96192b;
        System.arraycopy(sArr, i14 * i16, sArrM78503f, this.f96205o * i16, i16 * i15);
        this.f96203m = i14;
        this.f96205o += i15;
    }

    /* renamed from: q */
    public final boolean m78513q(int i14, int i15) {
        return i14 != 0 && this.f96209s != 0 && i15 <= i14 * 3 && i14 * 2 > this.f96210t * 3;
    }

    /* renamed from: r */
    public final void m78514r() {
        int i14 = this.f96203m;
        float f14 = this.f96193c;
        float f15 = this.f96194d;
        float f16 = f14 / f15;
        float f17 = this.f96195e * f15;
        double d14 = f16;
        if (d14 > 1.00001d || d14 < 0.99999d) {
            m78499b(f16);
        } else {
            m78501d(this.f96200j, 0, this.f96201k);
            this.f96201k = 0;
        }
        if (f17 != 1.0f) {
            m78498a(f17, i14);
        }
    }

    /* renamed from: s */
    public void m78515s() {
        int i14;
        int i15 = this.f96201k;
        float f14 = this.f96193c;
        float f15 = this.f96194d;
        int i16 = this.f96203m + ((int) ((((i15 / (f14 / f15)) + this.f96205o) / (this.f96195e * f15)) + 0.5f));
        this.f96200j = m78503f(this.f96200j, i15, (this.f96198h * 2) + i15);
        int i17 = 0;
        while (true) {
            i14 = this.f96198h;
            int i18 = this.f96192b;
            if (i17 >= i14 * 2 * i18) {
                break;
            }
            this.f96200j[(i18 * i15) + i17] = 0;
            i17++;
        }
        this.f96201k += i14 * 2;
        m78514r();
        if (this.f96203m > i16) {
            this.f96203m = i16;
        }
        this.f96201k = 0;
        this.f96208r = 0;
        this.f96205o = 0;
    }

    /* renamed from: t */
    public void m78516t(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i14 = this.f96192b;
        int i15 = iRemaining / i14;
        short[] sArrM78503f = m78503f(this.f96200j, this.f96201k, i15);
        this.f96200j = sArrM78503f;
        shortBuffer.get(sArrM78503f, this.f96201k * this.f96192b, ((i14 * i15) * 2) / 2);
        this.f96201k += i15;
        m78514r();
    }

    /* renamed from: u */
    public final void m78517u(int i14) {
        if (i14 == 0) {
            return;
        }
        short[] sArr = this.f96204n;
        int i15 = this.f96192b;
        System.arraycopy(sArr, i14 * i15, sArr, 0, (this.f96205o - i14) * i15);
        this.f96205o -= i14;
    }

    /* renamed from: v */
    public final void m78518v(int i14) {
        int i15 = this.f96201k - i14;
        short[] sArr = this.f96200j;
        int i16 = this.f96192b;
        System.arraycopy(sArr, i14 * i16, sArr, 0, i16 * i15);
        this.f96201k = i15;
    }

    /* renamed from: w */
    public final int m78519w(short[] sArr, int i14, float f14, int i15) {
        int i16;
        if (f14 >= 2.0f) {
            i16 = (int) (i15 / (f14 - 1.0f));
        } else {
            this.f96208r = (int) ((i15 * (2.0f - f14)) / (f14 - 1.0f));
            i16 = i15;
        }
        short[] sArrM78503f = m78503f(this.f96202l, this.f96203m, i16);
        this.f96202l = sArrM78503f;
        m78497p(i16, this.f96192b, sArrM78503f, this.f96203m, sArr, i14, sArr, i14 + i15);
        this.f96203m += i16;
        return i16;
    }
}
