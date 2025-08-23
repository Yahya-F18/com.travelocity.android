package p502p2;

import java.util.Arrays;
import p502p2.C59325b;

/* compiled from: ArrayLinkedVariables.java */
/* renamed from: p2.a */
/* loaded from: classes.dex */
public class C59324a implements C59325b.a {

    /* renamed from: l */
    public static float f235714l = 0.001f;

    /* renamed from: b */
    public final C59325b f235716b;

    /* renamed from: c */
    public final C59326c f235717c;

    /* renamed from: a */
    public int f235715a = 0;

    /* renamed from: d */
    public int f235718d = 8;

    /* renamed from: e */
    public C59332i f235719e = null;

    /* renamed from: f */
    public int[] f235720f = new int[8];

    /* renamed from: g */
    public int[] f235721g = new int[8];

    /* renamed from: h */
    public float[] f235722h = new float[8];

    /* renamed from: i */
    public int f235723i = -1;

    /* renamed from: j */
    public int f235724j = -1;

    /* renamed from: k */
    public boolean f235725k = false;

    public C59324a(C59325b c59325b, C59326c c59326c) {
        this.f235716b = c59325b;
        this.f235717c = c59326c;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: a */
    public float mo185557a(C59325b c59325b, boolean z14) {
        float fMo185560d = mo185560d(c59325b.f235726a);
        mo185561e(c59325b.f235726a, z14);
        C59325b.a aVar = c59325b.f235730e;
        int iMo185565i = aVar.mo185565i();
        for (int i14 = 0; i14 < iMo185565i; i14++) {
            C59332i c59332iMo185558b = aVar.mo185558b(i14);
            mo185559c(c59332iMo185558b, aVar.mo185560d(c59332iMo185558b) * fMo185560d, z14);
        }
        return fMo185560d;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: b */
    public C59332i mo185558b(int i14) {
        int i15 = this.f235723i;
        for (int i16 = 0; i15 != -1 && i16 < this.f235715a; i16++) {
            if (i16 == i14) {
                return this.f235717c.f235735d[this.f235720f[i15]];
            }
            i15 = this.f235721g[i15];
        }
        return null;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: c */
    public void mo185559c(C59332i c59332i, float f14, boolean z14) {
        float f15 = f235714l;
        if (f14 <= (-f15) || f14 >= f15) {
            int i14 = this.f235723i;
            if (i14 == -1) {
                this.f235723i = 0;
                this.f235722h[0] = f14;
                this.f235720f[0] = c59332i.f235777f;
                this.f235721g[0] = -1;
                c59332i.f235787p++;
                c59332i.m185642a(this.f235716b);
                this.f235715a++;
                if (this.f235725k) {
                    return;
                }
                int i15 = this.f235724j + 1;
                this.f235724j = i15;
                int[] iArr = this.f235720f;
                if (i15 >= iArr.length) {
                    this.f235725k = true;
                    this.f235724j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i16 = -1;
            for (int i17 = 0; i14 != -1 && i17 < this.f235715a; i17++) {
                int i18 = this.f235720f[i14];
                int i19 = c59332i.f235777f;
                if (i18 == i19) {
                    float[] fArr = this.f235722h;
                    float f16 = fArr[i14] + f14;
                    float f17 = f235714l;
                    if (f16 > (-f17) && f16 < f17) {
                        f16 = 0.0f;
                    }
                    fArr[i14] = f16;
                    if (f16 == 0.0f) {
                        if (i14 == this.f235723i) {
                            this.f235723i = this.f235721g[i14];
                        } else {
                            int[] iArr2 = this.f235721g;
                            iArr2[i16] = iArr2[i14];
                        }
                        if (z14) {
                            c59332i.m185644k(this.f235716b);
                        }
                        if (this.f235725k) {
                            this.f235724j = i14;
                        }
                        c59332i.f235787p--;
                        this.f235715a--;
                        return;
                    }
                    return;
                }
                if (i18 < i19) {
                    i16 = i14;
                }
                i14 = this.f235721g[i14];
            }
            int length = this.f235724j;
            int i24 = length + 1;
            if (this.f235725k) {
                int[] iArr3 = this.f235720f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i24;
            }
            int[] iArr4 = this.f235720f;
            if (length >= iArr4.length && this.f235715a < iArr4.length) {
                int i25 = 0;
                while (true) {
                    int[] iArr5 = this.f235720f;
                    if (i25 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i25] == -1) {
                        length = i25;
                        break;
                    }
                    i25++;
                }
            }
            int[] iArr6 = this.f235720f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i26 = this.f235718d * 2;
                this.f235718d = i26;
                this.f235725k = false;
                this.f235724j = length - 1;
                this.f235722h = Arrays.copyOf(this.f235722h, i26);
                this.f235720f = Arrays.copyOf(this.f235720f, this.f235718d);
                this.f235721g = Arrays.copyOf(this.f235721g, this.f235718d);
            }
            this.f235720f[length] = c59332i.f235777f;
            this.f235722h[length] = f14;
            if (i16 != -1) {
                int[] iArr7 = this.f235721g;
                iArr7[length] = iArr7[i16];
                iArr7[i16] = length;
            } else {
                this.f235721g[length] = this.f235723i;
                this.f235723i = length;
            }
            c59332i.f235787p++;
            c59332i.m185642a(this.f235716b);
            this.f235715a++;
            if (!this.f235725k) {
                this.f235724j++;
            }
            int i27 = this.f235724j;
            int[] iArr8 = this.f235720f;
            if (i27 >= iArr8.length) {
                this.f235725k = true;
                this.f235724j = iArr8.length - 1;
            }
        }
    }

    @Override // p502p2.C59325b.a
    public final void clear() {
        int i14 = this.f235723i;
        for (int i15 = 0; i14 != -1 && i15 < this.f235715a; i15++) {
            C59332i c59332i = this.f235717c.f235735d[this.f235720f[i14]];
            if (c59332i != null) {
                c59332i.m185644k(this.f235716b);
            }
            i14 = this.f235721g[i14];
        }
        this.f235723i = -1;
        this.f235724j = -1;
        this.f235725k = false;
        this.f235715a = 0;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: d */
    public final float mo185560d(C59332i c59332i) {
        int i14 = this.f235723i;
        for (int i15 = 0; i14 != -1 && i15 < this.f235715a; i15++) {
            if (this.f235720f[i14] == c59332i.f235777f) {
                return this.f235722h[i14];
            }
            i14 = this.f235721g[i14];
        }
        return 0.0f;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: e */
    public final float mo185561e(C59332i c59332i, boolean z14) {
        if (this.f235719e == c59332i) {
            this.f235719e = null;
        }
        int i14 = this.f235723i;
        if (i14 == -1) {
            return 0.0f;
        }
        int i15 = 0;
        int i16 = -1;
        while (i14 != -1 && i15 < this.f235715a) {
            if (this.f235720f[i14] == c59332i.f235777f) {
                if (i14 == this.f235723i) {
                    this.f235723i = this.f235721g[i14];
                } else {
                    int[] iArr = this.f235721g;
                    iArr[i16] = iArr[i14];
                }
                if (z14) {
                    c59332i.m185644k(this.f235716b);
                }
                c59332i.f235787p--;
                this.f235715a--;
                this.f235720f[i14] = -1;
                if (this.f235725k) {
                    this.f235724j = i14;
                }
                return this.f235722h[i14];
            }
            i15++;
            i16 = i14;
            i14 = this.f235721g[i14];
        }
        return 0.0f;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: f */
    public void mo185562f(float f14) {
        int i14 = this.f235723i;
        for (int i15 = 0; i14 != -1 && i15 < this.f235715a; i15++) {
            float[] fArr = this.f235722h;
            fArr[i14] = fArr[i14] / f14;
            i14 = this.f235721g[i14];
        }
    }

    @Override // p502p2.C59325b.a
    /* renamed from: g */
    public final void mo185563g(C59332i c59332i, float f14) {
        if (f14 == 0.0f) {
            mo185561e(c59332i, true);
            return;
        }
        int i14 = this.f235723i;
        if (i14 == -1) {
            this.f235723i = 0;
            this.f235722h[0] = f14;
            this.f235720f[0] = c59332i.f235777f;
            this.f235721g[0] = -1;
            c59332i.f235787p++;
            c59332i.m185642a(this.f235716b);
            this.f235715a++;
            if (this.f235725k) {
                return;
            }
            int i15 = this.f235724j + 1;
            this.f235724j = i15;
            int[] iArr = this.f235720f;
            if (i15 >= iArr.length) {
                this.f235725k = true;
                this.f235724j = iArr.length - 1;
                return;
            }
            return;
        }
        int i16 = -1;
        for (int i17 = 0; i14 != -1 && i17 < this.f235715a; i17++) {
            int i18 = this.f235720f[i14];
            int i19 = c59332i.f235777f;
            if (i18 == i19) {
                this.f235722h[i14] = f14;
                return;
            }
            if (i18 < i19) {
                i16 = i14;
            }
            i14 = this.f235721g[i14];
        }
        int length = this.f235724j;
        int i24 = length + 1;
        if (this.f235725k) {
            int[] iArr2 = this.f235720f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i24;
        }
        int[] iArr3 = this.f235720f;
        if (length >= iArr3.length && this.f235715a < iArr3.length) {
            int i25 = 0;
            while (true) {
                int[] iArr4 = this.f235720f;
                if (i25 >= iArr4.length) {
                    break;
                }
                if (iArr4[i25] == -1) {
                    length = i25;
                    break;
                }
                i25++;
            }
        }
        int[] iArr5 = this.f235720f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i26 = this.f235718d * 2;
            this.f235718d = i26;
            this.f235725k = false;
            this.f235724j = length - 1;
            this.f235722h = Arrays.copyOf(this.f235722h, i26);
            this.f235720f = Arrays.copyOf(this.f235720f, this.f235718d);
            this.f235721g = Arrays.copyOf(this.f235721g, this.f235718d);
        }
        this.f235720f[length] = c59332i.f235777f;
        this.f235722h[length] = f14;
        if (i16 != -1) {
            int[] iArr6 = this.f235721g;
            iArr6[length] = iArr6[i16];
            iArr6[i16] = length;
        } else {
            this.f235721g[length] = this.f235723i;
            this.f235723i = length;
        }
        c59332i.f235787p++;
        c59332i.m185642a(this.f235716b);
        int i27 = this.f235715a + 1;
        this.f235715a = i27;
        if (!this.f235725k) {
            this.f235724j++;
        }
        int[] iArr7 = this.f235720f;
        if (i27 >= iArr7.length) {
            this.f235725k = true;
        }
        if (this.f235724j >= iArr7.length) {
            this.f235725k = true;
            this.f235724j = iArr7.length - 1;
        }
    }

    @Override // p502p2.C59325b.a
    /* renamed from: h */
    public void mo185564h() {
        int i14 = this.f235723i;
        for (int i15 = 0; i14 != -1 && i15 < this.f235715a; i15++) {
            float[] fArr = this.f235722h;
            fArr[i14] = fArr[i14] * (-1.0f);
            i14 = this.f235721g[i14];
        }
    }

    @Override // p502p2.C59325b.a
    /* renamed from: i */
    public int mo185565i() {
        return this.f235715a;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: j */
    public float mo185566j(int i14) {
        int i15 = this.f235723i;
        for (int i16 = 0; i15 != -1 && i16 < this.f235715a; i16++) {
            if (i16 == i14) {
                return this.f235722h[i15];
            }
            i15 = this.f235721g[i15];
        }
        return 0.0f;
    }

    @Override // p502p2.C59325b.a
    /* renamed from: k */
    public boolean mo185567k(C59332i c59332i) {
        int i14 = this.f235723i;
        if (i14 == -1) {
            return false;
        }
        for (int i15 = 0; i14 != -1 && i15 < this.f235715a; i15++) {
            if (this.f235720f[i14] == c59332i.f235777f) {
                return true;
            }
            i14 = this.f235721g[i14];
        }
        return false;
    }

    public String toString() {
        int i14 = this.f235723i;
        String str = "";
        for (int i15 = 0; i14 != -1 && i15 < this.f235715a; i15++) {
            str = ((str + " -> ") + this.f235722h[i14] + " : ") + this.f235717c.f235735d[this.f235720f[i14]];
            i14 = this.f235721g[i14];
        }
        return str;
    }
}
