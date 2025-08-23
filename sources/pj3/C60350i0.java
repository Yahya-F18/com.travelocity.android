package pj3;

import ak3.C1263h;
import ij3.AbstractC34821j;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;

/* compiled from: VirtualAnnotatedMember.java */
/* renamed from: pj3.i0 */
/* loaded from: classes10.dex */
public class C60350i0 extends AbstractC60351j implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: f */
    public final Class<?> f240010f;

    /* renamed from: g */
    public final AbstractC34821j f240011g;

    /* renamed from: h */
    public final String f240012h;

    public C60350i0(InterfaceC60348h0 interfaceC60348h0, Class<?> cls, String str, AbstractC34821j abstractC34821j) {
        super(interfaceC60348h0, null);
        this.f240010f = cls;
        this.f240011g = abstractC34821j;
        this.f240012h = str;
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: d */
    public String mo188295d() {
        return this.f240012h;
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: e */
    public Class<?> mo188296e() {
        return this.f240011g.m104054r();
    }

    @Override // pj3.AbstractC60335b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!C1263h.m3861H(obj, getClass())) {
            return false;
        }
        C60350i0 c60350i0 = (C60350i0) obj;
        return c60350i0.f240010f == this.f240010f && c60350i0.f240012h.equals(this.f240012h);
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: f */
    public AbstractC34821j mo188297f() {
        return this.f240011g;
    }

    @Override // pj3.AbstractC60335b
    public int hashCode() {
        return this.f240012h.hashCode();
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: l */
    public Class<?> mo188377l() {
        return this.f240010f;
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: n */
    public Member mo188378n() {
        return null;
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: o */
    public Object mo188379o(Object obj) throws IllegalArgumentException {
        throw new IllegalArgumentException("Cannot get virtual property '" + this.f240012h + "'");
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: p */
    public void mo188380p(Object obj, Object obj2) throws IllegalArgumentException {
        throw new IllegalArgumentException("Cannot set virtual property '" + this.f240012h + "'");
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Field mo188293b() {
        return null;
    }

    @Override // pj3.AbstractC60335b
    public String toString() {
        return "[virtual " + mo188480m() + "]";
    }

    @Override // pj3.AbstractC60351j
    /* renamed from: q */
    public AbstractC60335b mo188381q(C60359q c60359q) {
        return this;
    }
}
