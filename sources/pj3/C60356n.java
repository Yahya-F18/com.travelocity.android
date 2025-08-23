package pj3;

import ak3.C1263h;
import ij3.AbstractC34821j;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;

/* compiled from: AnnotatedParameter.java */
/* renamed from: pj3.n */
/* loaded from: classes10.dex */
public final class C60356n extends AbstractC60351j {
    private static final long serialVersionUID = 1;

    /* renamed from: f */
    public final AbstractC60357o f240034f;

    /* renamed from: g */
    public final AbstractC34821j f240035g;

    /* renamed from: h */
    public final int f240036h;

    public C60356n(AbstractC60357o abstractC60357o, AbstractC34821j abstractC34821j, InterfaceC60348h0 interfaceC60348h0, C60359q c60359q, int i14) {
        super(interfaceC60348h0, c60359q);
        this.f240034f = abstractC60357o;
        this.f240035g = abstractC34821j;
        this.f240036h = i14;
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: b */
    public AnnotatedElement mo188293b() {
        return null;
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: d */
    public String mo188295d() {
        return "";
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: e */
    public Class<?> mo188296e() {
        return this.f240035g.m104054r();
    }

    @Override // pj3.AbstractC60335b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!C1263h.m3861H(obj, C60356n.class)) {
            return false;
        }
        C60356n c60356n = (C60356n) obj;
        return c60356n.f240034f.equals(this.f240034f) && c60356n.f240036h == this.f240036h;
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: f */
    public AbstractC34821j mo188297f() {
        return this.f240035g;
    }

    @Override // pj3.AbstractC60335b
    public int hashCode() {
        return this.f240034f.hashCode() + this.f240036h;
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: l */
    public Class<?> mo188377l() {
        return this.f240034f.mo188377l();
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: n */
    public Member mo188378n() {
        return this.f240034f.mo188378n();
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: o */
    public Object mo188379o(Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor parameter of " + mo188377l().getName());
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: p */
    public void mo188380p(Object obj, Object obj2) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call setValue() on constructor parameter of " + mo188377l().getName());
    }

    /* renamed from: r */
    public int m188522r() {
        return this.f240036h;
    }

    /* renamed from: s */
    public AbstractC60357o m188523s() {
        return this.f240034f;
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public C60356n mo188381q(C60359q c60359q) {
        return c60359q == this.f240014e ? this : this.f240034f.m188527z(this.f240036h, c60359q);
    }

    @Override // pj3.AbstractC60335b
    public String toString() {
        return "[parameter #" + m188522r() + ", annotations: " + this.f240014e + "]";
    }
}
