package p502p2;

import java.util.Arrays;
import java.util.Comparator;
import p502p2.C59325b;

/* compiled from: PriorityGoalRow.java */
/* renamed from: p2.h */
/* loaded from: classes.dex */
public class C59331h extends C59325b {

    /* renamed from: g */
    public int f235764g;

    /* renamed from: h */
    public C59332i[] f235765h;

    /* renamed from: i */
    public C59332i[] f235766i;

    /* renamed from: j */
    public int f235767j;

    /* renamed from: k */
    public b f235768k;

    /* renamed from: l */
    public C59326c f235769l;

    /* compiled from: PriorityGoalRow.java */
    /* renamed from: p2.h$a */
    public class a implements Comparator<C59332i> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C59332i c59332i, C59332i c59332i2) {
            return c59332i.f235777f - c59332i2.f235777f;
        }
    }

    /* compiled from: PriorityGoalRow.java */
    /* renamed from: p2.h$b */
    public class b {

        /* renamed from: a */
        public C59332i f235771a;

        /* renamed from: b */
        public C59331h f235772b;

        public b(C59331h c59331h) {
            this.f235772b = c59331h;
        }

        /* renamed from: a */
        public boolean m185636a(C59332i c59332i, float f14) {
            boolean z14 = true;
            if (!this.f235771a.f235775d) {
                for (int i14 = 0; i14 < 9; i14++) {
                    float f15 = c59332i.f235783l[i14];
                    if (f15 != 0.0f) {
                        float f16 = f15 * f14;
                        if (Math.abs(f16) < 1.0E-4f) {
                            f16 = 0.0f;
                        }
                        this.f235771a.f235783l[i14] = f16;
                    } else {
                        this.f235771a.f235783l[i14] = 0.0f;
                    }
                }
                return true;
            }
            for (int i15 = 0; i15 < 9; i15++) {
                float[] fArr = this.f235771a.f235783l;
                float f17 = fArr[i15] + (c59332i.f235783l[i15] * f14);
                fArr[i15] = f17;
                if (Math.abs(f17) < 1.0E-4f) {
                    this.f235771a.f235783l[i15] = 0.0f;
                } else {
                    z14 = false;
                }
            }
            if (z14) {
                C59331h.this.m185634G(this.f235771a);
            }
            return false;
        }

        /* renamed from: b */
        public void m185637b(C59332i c59332i) {
            this.f235771a = c59332i;
        }

        /* renamed from: c */
        public final boolean m185638c() {
            for (int i14 = 8; i14 >= 0; i14--) {
                float f14 = this.f235771a.f235783l[i14];
                if (f14 > 0.0f) {
                    return false;
                }
                if (f14 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: d */
        public final boolean m185639d(C59332i c59332i) {
            int i14 = 8;
            while (true) {
                if (i14 < 0) {
                    break;
                }
                float f14 = c59332i.f235783l[i14];
                float f15 = this.f235771a.f235783l[i14];
                if (f15 == f14) {
                    i14--;
                } else if (f15 < f14) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: e */
        public void m185640e() {
            Arrays.fill(this.f235771a.f235783l, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f235771a != null) {
                for (int i14 = 0; i14 < 9; i14++) {
                    str = str + this.f235771a.f235783l[i14] + " ";
                }
            }
            return str + "] " + this.f235771a;
        }
    }

    public C59331h(C59326c c59326c) {
        super(c59326c);
        this.f235764g = 128;
        this.f235765h = new C59332i[128];
        this.f235766i = new C59332i[128];
        this.f235767j = 0;
        this.f235768k = new b(this);
        this.f235769l = c59326c;
    }

    @Override // p502p2.C59325b
    /* renamed from: B */
    public void mo185569B(C59327d c59327d, C59325b c59325b, boolean z14) {
        C59332i c59332i = c59325b.f235726a;
        if (c59332i == null) {
            return;
        }
        C59325b.a aVar = c59325b.f235730e;
        int iMo185565i = aVar.mo185565i();
        for (int i14 = 0; i14 < iMo185565i; i14++) {
            C59332i c59332iMo185558b = aVar.mo185558b(i14);
            float fMo185566j = aVar.mo185566j(i14);
            this.f235768k.m185637b(c59332iMo185558b);
            if (this.f235768k.m185636a(c59332i, fMo185566j)) {
                m185633F(c59332iMo185558b);
            }
            this.f235727b += c59325b.f235727b * fMo185566j;
        }
        m185634G(c59332i);
    }

    /* renamed from: F */
    public final void m185633F(C59332i c59332i) {
        int i14;
        int i15 = this.f235767j + 1;
        C59332i[] c59332iArr = this.f235765h;
        if (i15 > c59332iArr.length) {
            C59332i[] c59332iArr2 = (C59332i[]) Arrays.copyOf(c59332iArr, c59332iArr.length * 2);
            this.f235765h = c59332iArr2;
            this.f235766i = (C59332i[]) Arrays.copyOf(c59332iArr2, c59332iArr2.length * 2);
        }
        C59332i[] c59332iArr3 = this.f235765h;
        int i16 = this.f235767j;
        c59332iArr3[i16] = c59332i;
        int i17 = i16 + 1;
        this.f235767j = i17;
        if (i17 > 1 && c59332iArr3[i16].f235777f > c59332i.f235777f) {
            int i18 = 0;
            while (true) {
                i14 = this.f235767j;
                if (i18 >= i14) {
                    break;
                }
                this.f235766i[i18] = this.f235765h[i18];
                i18++;
            }
            Arrays.sort(this.f235766i, 0, i14, new a());
            for (int i19 = 0; i19 < this.f235767j; i19++) {
                this.f235765h[i19] = this.f235766i[i19];
            }
        }
        c59332i.f235775d = true;
        c59332i.m185642a(this);
    }

    /* renamed from: G */
    public final void m185634G(C59332i c59332i) {
        int i14 = 0;
        while (i14 < this.f235767j) {
            if (this.f235765h[i14] == c59332i) {
                while (true) {
                    int i15 = this.f235767j;
                    if (i14 >= i15 - 1) {
                        this.f235767j = i15 - 1;
                        c59332i.f235775d = false;
                        return;
                    } else {
                        C59332i[] c59332iArr = this.f235765h;
                        int i16 = i14 + 1;
                        c59332iArr[i14] = c59332iArr[i16];
                        i14 = i16;
                    }
                }
            } else {
                i14++;
            }
        }
    }

    @Override // p502p2.C59325b, p502p2.C59327d.a
    /* renamed from: a */
    public void mo185572a(C59332i c59332i) {
        this.f235768k.m185637b(c59332i);
        this.f235768k.m185640e();
        c59332i.f235783l[c59332i.f235779h] = 1.0f;
        m185633F(c59332i);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    @Override // p502p2.C59325b, p502p2.C59327d.a
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p502p2.C59332i mo185574c(p502p2.C59327d r5, boolean[] r6) {
        /*
            r4 = this;
            r5 = -1
            r0 = 0
            r1 = r5
        L3:
            int r2 = r4.f235767j
            if (r0 >= r2) goto L32
            p2.i[] r2 = r4.f235765h
            r2 = r2[r0]
            int r3 = r2.f235777f
            boolean r3 = r6[r3]
            if (r3 == 0) goto L12
            goto L2f
        L12:
            p2.h$b r3 = r4.f235768k
            r3.m185637b(r2)
            if (r1 != r5) goto L22
            p2.h$b r2 = r4.f235768k
            boolean r2 = r2.m185638c()
            if (r2 == 0) goto L2f
            goto L2e
        L22:
            p2.h$b r2 = r4.f235768k
            p2.i[] r3 = r4.f235765h
            r3 = r3[r1]
            boolean r2 = r2.m185639d(r3)
            if (r2 == 0) goto L2f
        L2e:
            r1 = r0
        L2f:
            int r0 = r0 + 1
            goto L3
        L32:
            if (r1 != r5) goto L36
            r4 = 0
            return r4
        L36:
            p2.i[] r4 = r4.f235765h
            r4 = r4[r1]
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p502p2.C59331h.mo185574c(p2.d, boolean[]):p2.i");
    }

    @Override // p502p2.C59325b, p502p2.C59327d.a
    public void clear() {
        this.f235767j = 0;
        this.f235727b = 0.0f;
    }

    @Override // p502p2.C59325b, p502p2.C59327d.a
    public boolean isEmpty() {
        return this.f235767j == 0;
    }

    @Override // p502p2.C59325b
    public String toString() {
        String str = " goal -> (" + this.f235727b + ") : ";
        for (int i14 = 0; i14 < this.f235767j; i14++) {
            this.f235768k.m185637b(this.f235765h[i14]);
            str = str + this.f235768k + " ";
        }
        return str;
    }
}
