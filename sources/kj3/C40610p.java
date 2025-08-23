package kj3;

import ak3.C1258c;
import ak3.C1259d;
import java.io.Serializable;
import wj3.AbstractC79579g;
import wj3.InterfaceC79590r;

/* compiled from: SerializerFactoryConfig.java */
/* renamed from: kj3.p */
/* loaded from: classes10.dex */
public final class C40610p implements Serializable {

    /* renamed from: g */
    public static final InterfaceC79590r[] f158099g = new InterfaceC79590r[0];

    /* renamed from: h */
    public static final AbstractC79579g[] f158100h = new AbstractC79579g[0];
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final InterfaceC79590r[] f158101d;

    /* renamed from: e */
    public final InterfaceC79590r[] f158102e;

    /* renamed from: f */
    public final AbstractC79579g[] f158103f;

    public C40610p() {
        this(null, null, null);
    }

    /* renamed from: a */
    public boolean m122034a() {
        return this.f158102e.length > 0;
    }

    /* renamed from: b */
    public boolean m122035b() {
        return this.f158103f.length > 0;
    }

    /* renamed from: c */
    public Iterable<InterfaceC79590r> m122036c() {
        return new C1259d(this.f158102e);
    }

    /* renamed from: d */
    public Iterable<AbstractC79579g> m122037d() {
        return new C1259d(this.f158103f);
    }

    /* renamed from: e */
    public Iterable<InterfaceC79590r> m122038e() {
        return new C1259d(this.f158101d);
    }

    /* renamed from: f */
    public C40610p m122039f(InterfaceC79590r interfaceC79590r) {
        if (interfaceC79590r == null) {
            throw new IllegalArgumentException("Cannot pass null Serializers");
        }
        return new C40610p(this.f158101d, (InterfaceC79590r[]) C1258c.m3834i(this.f158102e, interfaceC79590r), this.f158103f);
    }

    /* renamed from: g */
    public C40610p m122040g(InterfaceC79590r interfaceC79590r) {
        if (interfaceC79590r != null) {
            return new C40610p((InterfaceC79590r[]) C1258c.m3834i(this.f158101d, interfaceC79590r), this.f158102e, this.f158103f);
        }
        throw new IllegalArgumentException("Cannot pass null Serializers");
    }

    /* renamed from: h */
    public C40610p m122041h(AbstractC79579g abstractC79579g) {
        if (abstractC79579g == null) {
            throw new IllegalArgumentException("Cannot pass null modifier");
        }
        return new C40610p(this.f158101d, this.f158102e, (AbstractC79579g[]) C1258c.m3834i(this.f158103f, abstractC79579g));
    }

    public C40610p(InterfaceC79590r[] interfaceC79590rArr, InterfaceC79590r[] interfaceC79590rArr2, AbstractC79579g[] abstractC79579gArr) {
        this.f158101d = interfaceC79590rArr == null ? f158099g : interfaceC79590rArr;
        this.f158102e = interfaceC79590rArr2 == null ? f158099g : interfaceC79590rArr2;
        this.f158103f = abstractC79579gArr == null ? f158100h : abstractC79579gArr;
    }
}
