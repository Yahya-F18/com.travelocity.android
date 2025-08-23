package pj3;

import aj3.AbstractC1147k0;
import aj3.InterfaceC1155o0;
import ak3.C1263h;
import ij3.C34834w;

/* compiled from: ObjectIdInfo.java */
/* renamed from: pj3.c0 */
/* loaded from: classes10.dex */
public class C60338c0 {

    /* renamed from: f */
    public static final C60338c0 f239905f = new C60338c0(C34834w.f132507h, Object.class, null, false, null);

    /* renamed from: a */
    public final C34834w f239906a;

    /* renamed from: b */
    public final Class<? extends AbstractC1147k0<?>> f239907b;

    /* renamed from: c */
    public final Class<? extends InterfaceC1155o0> f239908c;

    /* renamed from: d */
    public final Class<?> f239909d;

    /* renamed from: e */
    public final boolean f239910e;

    public C60338c0(C34834w c34834w, Class<?> cls, Class<? extends AbstractC1147k0<?>> cls2, Class<? extends InterfaceC1155o0> cls3) {
        this(c34834w, cls, cls2, false, cls3);
    }

    /* renamed from: a */
    public static C60338c0 m188301a() {
        return f239905f;
    }

    /* renamed from: b */
    public boolean m188302b() {
        return this.f239910e;
    }

    /* renamed from: c */
    public Class<? extends AbstractC1147k0<?>> m188303c() {
        return this.f239907b;
    }

    /* renamed from: d */
    public C34834w m188304d() {
        return this.f239906a;
    }

    /* renamed from: e */
    public Class<? extends InterfaceC1155o0> m188305e() {
        return this.f239908c;
    }

    /* renamed from: f */
    public Class<?> m188306f() {
        return this.f239909d;
    }

    /* renamed from: g */
    public C60338c0 m188307g(boolean z14) {
        return this.f239910e == z14 ? this : new C60338c0(this.f239906a, this.f239909d, this.f239907b, z14, this.f239908c);
    }

    public String toString() {
        return "ObjectIdInfo: propName=" + this.f239906a + ", scope=" + C1263h.m3877X(this.f239909d) + ", generatorType=" + C1263h.m3877X(this.f239907b) + ", alwaysAsId=" + this.f239910e;
    }

    /* JADX WARN: Incorrect type for immutable var: ssa=java.lang.Class<? extends aj3.o0>, code=java.lang.Class, for r5v0, types: [java.lang.Class<? extends aj3.o0>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C60338c0(ij3.C34834w r1, java.lang.Class<?> r2, java.lang.Class<? extends aj3.AbstractC1147k0<?>> r3, boolean r4, java.lang.Class r5) {
        /*
            r0 = this;
            r0.<init>()
            r0.f239906a = r1
            r0.f239909d = r2
            r0.f239907b = r3
            r0.f239910e = r4
            if (r5 != 0) goto Lf
            java.lang.Class<aj3.r0> r5 = aj3.C1161r0.class
        Lf:
            r0.f239908c = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pj3.C60338c0.<init>(ij3.w, java.lang.Class, java.lang.Class, boolean, java.lang.Class):void");
    }
}
