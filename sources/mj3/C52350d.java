package mj3;

import aj3.InterfaceC1128b;
import ij3.AbstractC34813b;
import ij3.C34834w;
import pj3.AbstractC60357o;
import pj3.AbstractC60362t;
import pj3.C60356n;

/* compiled from: CreatorCandidate.java */
/* renamed from: mj3.d */
/* loaded from: classes10.dex */
public final class C52350d {

    /* renamed from: a */
    public final AbstractC34813b f209656a;

    /* renamed from: b */
    public final AbstractC60357o f209657b;

    /* renamed from: c */
    public final int f209658c;

    /* renamed from: d */
    public final a[] f209659d;

    /* compiled from: CreatorCandidate.java */
    /* renamed from: mj3.d$a */
    public static final class a {

        /* renamed from: a */
        public final C60356n f209660a;

        /* renamed from: b */
        public final AbstractC60362t f209661b;

        /* renamed from: c */
        public final InterfaceC1128b.a f209662c;

        public a(C60356n c60356n, AbstractC60362t abstractC60362t, InterfaceC1128b.a aVar) {
            this.f209660a = c60356n;
            this.f209661b = abstractC60362t;
            this.f209662c = aVar;
        }
    }

    public C52350d(AbstractC34813b abstractC34813b, AbstractC60357o abstractC60357o, a[] aVarArr, int i14) {
        this.f209656a = abstractC34813b;
        this.f209657b = abstractC60357o;
        this.f209659d = aVarArr;
        this.f209658c = i14;
    }

    /* renamed from: a */
    public static C52350d m164638a(AbstractC34813b abstractC34813b, AbstractC60357o abstractC60357o, AbstractC60362t[] abstractC60362tArr) {
        int iMo188385w = abstractC60357o.mo188385w();
        a[] aVarArr = new a[iMo188385w];
        for (int i14 = 0; i14 < iMo188385w; i14++) {
            C60356n c60356nM188525u = abstractC60357o.m188525u(i14);
            aVarArr[i14] = new a(c60356nM188525u, abstractC60362tArr == null ? null : abstractC60362tArr[i14], abstractC34813b.mo103848t(c60356nM188525u));
        }
        return new C52350d(abstractC34813b, abstractC60357o, aVarArr, iMo188385w);
    }

    /* renamed from: b */
    public AbstractC60357o m164639b() {
        return this.f209657b;
    }

    /* renamed from: c */
    public C34834w m164640c(int i14) {
        AbstractC60362t abstractC60362t = this.f209659d[i14].f209661b;
        if (abstractC60362t == null || !abstractC60362t.mo4011L()) {
            return null;
        }
        return abstractC60362t.mo4012l();
    }

    /* renamed from: d */
    public C34834w m164641d(int i14) {
        String strMo103846s = this.f209656a.mo103846s(this.f209659d[i14].f209660a);
        if (strMo103846s == null || strMo103846s.isEmpty()) {
            return null;
        }
        return C34834w.m104186a(strMo103846s);
    }

    /* renamed from: e */
    public int m164642e() {
        int i14 = -1;
        for (int i15 = 0; i15 < this.f209658c; i15++) {
            if (this.f209659d[i15].f209662c == null) {
                if (i14 >= 0) {
                    return -1;
                }
                i14 = i15;
            }
        }
        return i14;
    }

    /* renamed from: f */
    public InterfaceC1128b.a m164643f(int i14) {
        return this.f209659d[i14].f209662c;
    }

    /* renamed from: g */
    public int m164644g() {
        return this.f209658c;
    }

    /* renamed from: h */
    public C34834w m164645h(int i14) {
        AbstractC60362t abstractC60362t = this.f209659d[i14].f209661b;
        if (abstractC60362t != null) {
            return abstractC60362t.mo4012l();
        }
        return null;
    }

    /* renamed from: i */
    public C60356n m164646i(int i14) {
        return this.f209659d[i14].f209660a;
    }

    /* renamed from: j */
    public AbstractC60362t m164647j(int i14) {
        return this.f209659d[i14].f209661b;
    }

    public String toString() {
        return this.f209657b.toString();
    }
}
