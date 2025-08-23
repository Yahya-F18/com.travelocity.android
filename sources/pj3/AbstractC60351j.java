package pj3;

import ak3.C1263h;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Member;

/* compiled from: AnnotatedMember.java */
/* renamed from: pj3.j */
/* loaded from: classes10.dex */
public abstract class AbstractC60351j extends AbstractC60335b implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final transient InterfaceC60348h0 f240013d;

    /* renamed from: e */
    public final transient C60359q f240014e;

    public AbstractC60351j(InterfaceC60348h0 interfaceC60348h0, C60359q c60359q) {
        this.f240013d = interfaceC60348h0;
        this.f240014e = c60359q;
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: c */
    public final <A extends Annotation> A mo188294c(Class<A> cls) {
        C60359q c60359q = this.f240014e;
        if (c60359q == null) {
            return null;
        }
        return (A) c60359q.mo3828a(cls);
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: g */
    public final boolean mo188298g(Class<?> cls) {
        C60359q c60359q = this.f240014e;
        if (c60359q == null) {
            return false;
        }
        return c60359q.mo3830c(cls);
    }

    @Override // pj3.AbstractC60335b
    /* renamed from: h */
    public boolean mo188299h(Class<? extends Annotation>[] clsArr) {
        C60359q c60359q = this.f240014e;
        if (c60359q == null) {
            return false;
        }
        return c60359q.mo3829b(clsArr);
    }

    /* renamed from: i */
    public final void m188478i(boolean z14) throws SecurityException {
        Member memberMo188378n = mo188378n();
        if (memberMo188378n != null) {
            C1263h.m3892g(memberMo188378n, z14);
        }
    }

    /* renamed from: j */
    public C60359q m188479j() {
        return this.f240014e;
    }

    /* renamed from: l */
    public abstract Class<?> mo188377l();

    /* renamed from: m */
    public String mo188480m() {
        return mo188377l().getName() + "#" + mo188295d();
    }

    /* renamed from: n */
    public abstract Member mo188378n();

    /* renamed from: o */
    public abstract Object mo188379o(Object obj) throws UnsupportedOperationException, IllegalArgumentException;

    /* renamed from: p */
    public abstract void mo188380p(Object obj, Object obj2) throws UnsupportedOperationException, IllegalArgumentException;

    /* renamed from: q */
    public abstract AbstractC60335b mo188381q(C60359q c60359q);
}
