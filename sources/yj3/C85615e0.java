package yj3;

import ak3.C1263h;
import ak3.InterfaceC1265j;
import bj3.AbstractC6655f;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.InterfaceC34815d;
import java.io.IOException;
import sj3.AbstractC68912h;
import wj3.InterfaceC79581i;
import wj3.InterfaceC79587o;

/* compiled from: StdDelegatingSerializer.java */
/* renamed from: yj3.e0 */
/* loaded from: classes10.dex */
public class C85615e0 extends AbstractC85625j0<Object> implements InterfaceC79581i, InterfaceC79587o {

    /* renamed from: f */
    public final InterfaceC1265j<Object, ?> f353196f;

    /* renamed from: g */
    public final AbstractC34821j f353197g;

    /* renamed from: h */
    public final AbstractC34825n<Object> f353198h;

    public C85615e0(InterfaceC1265j<Object, ?> interfaceC1265j, AbstractC34821j abstractC34821j, AbstractC34825n<?> abstractC34825n) {
        super(abstractC34821j);
        this.f353196f = interfaceC1265j;
        this.f353197g = abstractC34821j;
        this.f353198h = abstractC34825n;
    }

    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC34825n<?> abstractC34825nM103760k0 = this.f353198h;
        AbstractC34821j abstractC34821jMo3936a = this.f353197g;
        if (abstractC34825nM103760k0 == null) {
            if (abstractC34821jMo3936a == null) {
                abstractC34821jMo3936a = this.f353196f.mo3936a(abstractC34812a0.mo103763m());
            }
            if (!abstractC34821jMo3936a.m104027J()) {
                abstractC34825nM103760k0 = abstractC34812a0.m103743T(abstractC34821jMo3936a);
            }
        }
        if (abstractC34825nM103760k0 instanceof InterfaceC79581i) {
            abstractC34825nM103760k0 = abstractC34812a0.m103760k0(abstractC34825nM103760k0, interfaceC34815d);
        }
        return (abstractC34825nM103760k0 == this.f353198h && abstractC34821jMo3936a == this.f353197g) ? this : m268961y(this.f353196f, abstractC34821jMo3936a, abstractC34825nM103760k0);
    }

    @Override // wj3.InterfaceC79587o
    /* renamed from: b */
    public void mo250888b(AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        Object obj = this.f353198h;
        if (obj == null || !(obj instanceof InterfaceC79587o)) {
            return;
        }
        ((InterfaceC79587o) obj).mo250888b(abstractC34812a0);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: d */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, Object obj) {
        Object objM268960x = m268960x(obj);
        if (objM268960x == null) {
            return true;
        }
        AbstractC34825n<Object> abstractC34825n = this.f353198h;
        return abstractC34825n == null ? obj == null : abstractC34825n.mo104079d(abstractC34812a0, objM268960x);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: f */
    public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        Object objM268960x = m268960x(obj);
        if (objM268960x == null) {
            abstractC34812a0.m103730G(abstractC6655f);
            return;
        }
        AbstractC34825n<Object> abstractC34825nM268959w = this.f353198h;
        if (abstractC34825nM268959w == null) {
            abstractC34825nM268959w = m268959w(objM268960x, abstractC34812a0);
        }
        abstractC34825nM268959w.mo74322f(objM268960x, abstractC6655f, abstractC34812a0);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: g */
    public void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        Object objM268960x = m268960x(obj);
        AbstractC34825n<Object> abstractC34825nM268959w = this.f353198h;
        if (abstractC34825nM268959w == null) {
            abstractC34825nM268959w = m268959w(obj, abstractC34812a0);
        }
        abstractC34825nM268959w.mo74331g(objM268960x, abstractC6655f, abstractC34812a0, abstractC68912h);
    }

    /* renamed from: w */
    public AbstractC34825n<Object> m268959w(Object obj, AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        return abstractC34812a0.m103745V(obj.getClass());
    }

    /* renamed from: x */
    public Object m268960x(Object obj) {
        return this.f353196f.convert(obj);
    }

    /* renamed from: y */
    public C85615e0 m268961y(InterfaceC1265j<Object, ?> interfaceC1265j, AbstractC34821j abstractC34821j, AbstractC34825n<?> abstractC34825n) {
        C1263h.m3907n0(C85615e0.class, this, "withDelegate");
        return new C85615e0(interfaceC1265j, abstractC34821j, abstractC34825n);
    }
}
