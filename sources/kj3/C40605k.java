package kj3;

import ak3.C1258c;
import ak3.C1259d;
import ij3.AbstractC34811a;
import java.io.Serializable;
import lj3.AbstractC44134g;
import lj3.InterfaceC44143p;
import lj3.InterfaceC44144q;
import lj3.InterfaceC44151x;
import nj3.C55321e0;

/* compiled from: DeserializerFactoryConfig.java */
/* renamed from: kj3.k */
/* loaded from: classes10.dex */
public class C40605k implements Serializable {

    /* renamed from: i */
    public static final InterfaceC44143p[] f158075i = new InterfaceC44143p[0];

    /* renamed from: j */
    public static final AbstractC44134g[] f158076j = new AbstractC44134g[0];

    /* renamed from: k */
    public static final AbstractC34811a[] f158077k = new AbstractC34811a[0];

    /* renamed from: l */
    public static final InterfaceC44151x[] f158078l = new InterfaceC44151x[0];

    /* renamed from: m */
    public static final InterfaceC44144q[] f158079m = {new C55321e0()};
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final InterfaceC44143p[] f158080d;

    /* renamed from: e */
    public final InterfaceC44144q[] f158081e;

    /* renamed from: f */
    public final AbstractC44134g[] f158082f;

    /* renamed from: g */
    public final AbstractC34811a[] f158083g;

    /* renamed from: h */
    public final InterfaceC44151x[] f158084h;

    public C40605k() {
        this(null, null, null, null, null);
    }

    /* renamed from: a */
    public Iterable<AbstractC34811a> m121970a() {
        return new C1259d(this.f158083g);
    }

    /* renamed from: b */
    public Iterable<AbstractC44134g> m121971b() {
        return new C1259d(this.f158082f);
    }

    /* renamed from: c */
    public Iterable<InterfaceC44143p> m121972c() {
        return new C1259d(this.f158080d);
    }

    /* renamed from: d */
    public boolean m121973d() {
        return this.f158083g.length > 0;
    }

    /* renamed from: e */
    public boolean m121974e() {
        return this.f158082f.length > 0;
    }

    /* renamed from: f */
    public boolean m121975f() {
        return this.f158081e.length > 0;
    }

    /* renamed from: g */
    public boolean m121976g() {
        return this.f158084h.length > 0;
    }

    /* renamed from: h */
    public Iterable<InterfaceC44144q> m121977h() {
        return new C1259d(this.f158081e);
    }

    /* renamed from: i */
    public Iterable<InterfaceC44151x> m121978i() {
        return new C1259d(this.f158084h);
    }

    /* renamed from: j */
    public C40605k m121979j(InterfaceC44143p interfaceC44143p) {
        if (interfaceC44143p != null) {
            return new C40605k((InterfaceC44143p[]) C1258c.m3834i(this.f158080d, interfaceC44143p), this.f158081e, this.f158082f, this.f158083g, this.f158084h);
        }
        throw new IllegalArgumentException("Cannot pass null Deserializers");
    }

    /* renamed from: l */
    public C40605k m121980l(InterfaceC44144q interfaceC44144q) {
        if (interfaceC44144q == null) {
            throw new IllegalArgumentException("Cannot pass null KeyDeserializers");
        }
        return new C40605k(this.f158080d, (InterfaceC44144q[]) C1258c.m3834i(this.f158081e, interfaceC44144q), this.f158082f, this.f158083g, this.f158084h);
    }

    /* renamed from: m */
    public C40605k m121981m(AbstractC44134g abstractC44134g) {
        if (abstractC44134g == null) {
            throw new IllegalArgumentException("Cannot pass null modifier");
        }
        return new C40605k(this.f158080d, this.f158081e, (AbstractC44134g[]) C1258c.m3834i(this.f158082f, abstractC44134g), this.f158083g, this.f158084h);
    }

    /* renamed from: n */
    public C40605k m121982n(InterfaceC44151x interfaceC44151x) {
        if (interfaceC44151x == null) {
            throw new IllegalArgumentException("Cannot pass null resolver");
        }
        return new C40605k(this.f158080d, this.f158081e, this.f158082f, this.f158083g, (InterfaceC44151x[]) C1258c.m3834i(this.f158084h, interfaceC44151x));
    }

    public C40605k(InterfaceC44143p[] interfaceC44143pArr, InterfaceC44144q[] interfaceC44144qArr, AbstractC44134g[] abstractC44134gArr, AbstractC34811a[] abstractC34811aArr, InterfaceC44151x[] interfaceC44151xArr) {
        this.f158080d = interfaceC44143pArr == null ? f158075i : interfaceC44143pArr;
        this.f158081e = interfaceC44144qArr == null ? f158079m : interfaceC44144qArr;
        this.f158082f = abstractC44134gArr == null ? f158076j : abstractC44134gArr;
        this.f158083g = abstractC34811aArr == null ? f158077k : abstractC34811aArr;
        this.f158084h = interfaceC44151xArr == null ? f158078l : interfaceC44151xArr;
    }
}
