package xj3;

import ak3.AbstractC1272q;
import bj3.AbstractC6655f;
import com.fasterxml.jackson.databind.JsonMappingException;
import ej3.C24970k;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import java.io.Serializable;
import sj3.AbstractC68912h;
import wj3.C79575c;

/* compiled from: UnwrappingBeanPropertyWriter.java */
/* renamed from: xj3.r */
/* loaded from: classes10.dex */
public class C83064r extends C79575c implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: x */
    public final AbstractC1272q f342778x;

    public C83064r(C79575c c79575c, AbstractC1272q abstractC1272q) {
        super(c79575c);
        this.f342778x = abstractC1272q;
    }

    /* renamed from: D */
    public C83064r m262271D(AbstractC1272q abstractC1272q, C24970k c24970k) {
        return new C83064r(this, abstractC1272q, c24970k);
    }

    @Override // wj3.C79575c
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public C83064r mo250810u(AbstractC1272q abstractC1272q) {
        return m262271D(AbstractC1272q.m3970a(abstractC1272q, this.f342778x), new C24970k(abstractC1272q.mo3972c(this.f328395f.getValue())));
    }

    @Override // wj3.C79575c
    /* renamed from: e */
    public AbstractC34825n<Object> mo250797e(AbstractC83057k abstractC83057k, Class<?> cls, AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        AbstractC34821j abstractC34821j = this.f328399j;
        AbstractC34825n<Object> abstractC34825nM103744U = abstractC34821j != null ? abstractC34812a0.m103744U(abstractC34812a0.m103726C(abstractC34821j, cls), this) : abstractC34812a0.m103746W(cls, this);
        AbstractC1272q abstractC1272qM3970a = this.f342778x;
        if (abstractC34825nM103744U.mo104080e() && (abstractC34825nM103744U instanceof C83065s)) {
            abstractC1272qM3970a = AbstractC1272q.m3970a(abstractC1272qM3970a, ((C83065s) abstractC34825nM103744U).f342779p);
        }
        AbstractC34825n<Object> abstractC34825nMo104081h = abstractC34825nM103744U.mo104081h(abstractC1272qM3970a);
        this.f328407r = this.f328407r.mo262249i(cls, abstractC34825nMo104081h);
        return abstractC34825nMo104081h;
    }

    @Override // wj3.C79575c
    /* renamed from: j */
    public void mo250801j(AbstractC34825n<Object> abstractC34825n) {
        if (abstractC34825n != null) {
            AbstractC1272q abstractC1272qM3970a = this.f342778x;
            if (abstractC34825n.mo104080e() && (abstractC34825n instanceof C83065s)) {
                abstractC1272qM3970a = AbstractC1272q.m3970a(abstractC1272qM3970a, ((C83065s) abstractC34825n).f342779p);
            }
            abstractC34825n = abstractC34825n.mo104081h(abstractC1272qM3970a);
        }
        super.mo250801j(abstractC34825n);
    }

    @Override // wj3.C79575c
    /* renamed from: w */
    public void mo250812w(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws Exception {
        Object objM250804o = m250804o(obj);
        if (objM250804o == null) {
            return;
        }
        AbstractC34825n<?> abstractC34825nMo250797e = this.f328404o;
        if (abstractC34825nMo250797e == null) {
            Class<?> cls = objM250804o.getClass();
            AbstractC83057k abstractC83057k = this.f328407r;
            AbstractC34825n<?> abstractC34825nMo262250j = abstractC83057k.mo262250j(cls);
            abstractC34825nMo250797e = abstractC34825nMo262250j == null ? mo250797e(abstractC83057k, cls, abstractC34812a0) : abstractC34825nMo262250j;
        }
        Object obj2 = this.f328409t;
        if (obj2 != null) {
            if (C79575c.f328394w == obj2) {
                if (abstractC34825nMo250797e.mo104079d(abstractC34812a0, objM250804o)) {
                    return;
                }
            } else if (obj2.equals(objM250804o)) {
                return;
            }
        }
        if (objM250804o == obj && m250798f(obj, abstractC6655f, abstractC34812a0, abstractC34825nMo250797e)) {
            return;
        }
        if (!abstractC34825nMo250797e.mo104080e()) {
            abstractC6655f.mo4100y0(this.f328395f);
        }
        AbstractC68912h abstractC68912h = this.f328406q;
        if (abstractC68912h == null) {
            abstractC34825nMo250797e.mo74322f(objM250804o, abstractC6655f, abstractC34812a0);
        } else {
            abstractC34825nMo250797e.mo74331g(objM250804o, abstractC6655f, abstractC34812a0, abstractC68912h);
        }
    }

    public C83064r(C83064r c83064r, AbstractC1272q abstractC1272q, C24970k c24970k) {
        super(c83064r, c24970k);
        this.f342778x = abstractC1272q;
    }
}
