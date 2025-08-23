package wj3;

import aj3.InterfaceC1160r;
import ak3.InterfaceC1256b;
import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import java.io.Serializable;
import kj3.AbstractC40607m;
import pj3.AbstractC60362t;
import pj3.C60339d;
import sj3.AbstractC68912h;
import xj3.AbstractC83057k;

/* compiled from: VirtualBeanPropertyWriter.java */
/* renamed from: wj3.s */
/* loaded from: classes10.dex */
public abstract class AbstractC79591s extends C79575c implements Serializable {
    private static final long serialVersionUID = 1;

    public AbstractC79591s() {
    }

    /* renamed from: D */
    public static boolean m250900D(InterfaceC1160r.b bVar) {
        InterfaceC1160r.a aVarM3705h;
        return (bVar == null || (aVarM3705h = bVar.m3705h()) == InterfaceC1160r.a.ALWAYS || aVarM3705h == InterfaceC1160r.a.USE_DEFAULTS) ? false : true;
    }

    /* renamed from: E */
    public static Object m250901E(InterfaceC1160r.b bVar) {
        if (bVar == null) {
            return Boolean.FALSE;
        }
        InterfaceC1160r.a aVarM3705h = bVar.m3705h();
        if (aVarM3705h == InterfaceC1160r.a.ALWAYS || aVarM3705h == InterfaceC1160r.a.NON_NULL || aVarM3705h == InterfaceC1160r.a.USE_DEFAULTS) {
            return null;
        }
        return C79575c.f328394w;
    }

    /* renamed from: F */
    public abstract Object mo250902F(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws Exception;

    /* renamed from: G */
    public abstract AbstractC79591s mo250903G(AbstractC40607m<?> abstractC40607m, C60339d c60339d, AbstractC60362t abstractC60362t, AbstractC34821j abstractC34821j);

    @Override // wj3.C79575c
    /* renamed from: v */
    public void mo250811v(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws Exception {
        Object objMo250902F = mo250902F(obj, abstractC6655f, abstractC34812a0);
        if (objMo250902F == null) {
            AbstractC34825n<Object> abstractC34825n = this.f328405p;
            if (abstractC34825n != null) {
                abstractC34825n.mo74322f(null, abstractC6655f, abstractC34812a0);
                return;
            } else {
                abstractC6655f.mo4044C0();
                return;
            }
        }
        AbstractC34825n<?> abstractC34825nMo250797e = this.f328404o;
        if (abstractC34825nMo250797e == null) {
            Class<?> cls = objMo250902F.getClass();
            AbstractC83057k abstractC83057k = this.f328407r;
            AbstractC34825n<?> abstractC34825nMo262250j = abstractC83057k.mo262250j(cls);
            abstractC34825nMo250797e = abstractC34825nMo262250j == null ? mo250797e(abstractC83057k, cls, abstractC34812a0) : abstractC34825nMo262250j;
        }
        Object obj2 = this.f328409t;
        if (obj2 != null) {
            if (C79575c.f328394w == obj2) {
                if (abstractC34825nMo250797e.mo104079d(abstractC34812a0, objMo250902F)) {
                    m250814y(obj, abstractC6655f, abstractC34812a0);
                    return;
                }
            } else if (obj2.equals(objMo250902F)) {
                m250814y(obj, abstractC6655f, abstractC34812a0);
                return;
            }
        }
        if (objMo250902F == obj && m250798f(obj, abstractC6655f, abstractC34812a0, abstractC34825nMo250797e)) {
            return;
        }
        AbstractC68912h abstractC68912h = this.f328406q;
        if (abstractC68912h == null) {
            abstractC34825nMo250797e.mo74322f(objMo250902F, abstractC6655f, abstractC34812a0);
        } else {
            abstractC34825nMo250797e.mo74331g(objMo250902F, abstractC6655f, abstractC34812a0, abstractC68912h);
        }
    }

    @Override // wj3.C79575c
    /* renamed from: w */
    public void mo250812w(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws Exception {
        Object objMo250902F = mo250902F(obj, abstractC6655f, abstractC34812a0);
        if (objMo250902F == null) {
            if (this.f328405p != null) {
                abstractC6655f.mo4100y0(this.f328395f);
                this.f328405p.mo74322f(null, abstractC6655f, abstractC34812a0);
                return;
            }
            return;
        }
        AbstractC34825n<?> abstractC34825nMo250797e = this.f328404o;
        if (abstractC34825nMo250797e == null) {
            Class<?> cls = objMo250902F.getClass();
            AbstractC83057k abstractC83057k = this.f328407r;
            AbstractC34825n<?> abstractC34825nMo262250j = abstractC83057k.mo262250j(cls);
            abstractC34825nMo250797e = abstractC34825nMo262250j == null ? mo250797e(abstractC83057k, cls, abstractC34812a0) : abstractC34825nMo262250j;
        }
        Object obj2 = this.f328409t;
        if (obj2 != null) {
            if (C79575c.f328394w == obj2) {
                if (abstractC34825nMo250797e.mo104079d(abstractC34812a0, objMo250902F)) {
                    return;
                }
            } else if (obj2.equals(objMo250902F)) {
                return;
            }
        }
        if (objMo250902F == obj && m250798f(obj, abstractC6655f, abstractC34812a0, abstractC34825nMo250797e)) {
            return;
        }
        abstractC6655f.mo4100y0(this.f328395f);
        AbstractC68912h abstractC68912h = this.f328406q;
        if (abstractC68912h == null) {
            abstractC34825nMo250797e.mo74322f(objMo250902F, abstractC6655f, abstractC34812a0);
        } else {
            abstractC34825nMo250797e.mo74331g(objMo250902F, abstractC6655f, abstractC34812a0, abstractC68912h);
        }
    }

    public AbstractC79591s(AbstractC60362t abstractC60362t, InterfaceC1256b interfaceC1256b, AbstractC34821j abstractC34821j, AbstractC34825n<?> abstractC34825n, AbstractC68912h abstractC68912h, AbstractC34821j abstractC34821j2, InterfaceC1160r.b bVar, Class<?>[] clsArr) {
        super(abstractC60362t, abstractC60362t.mo4001B(), interfaceC1256b, abstractC34821j, abstractC34825n, abstractC68912h, abstractC34821j2, m250900D(bVar), m250901E(bVar), clsArr);
    }
}
