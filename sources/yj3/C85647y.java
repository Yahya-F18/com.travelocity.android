package yj3;

import bj3.AbstractC6655f;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.util.Objects;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;
import wj3.AbstractC79580h;
import wj3.InterfaceC79581i;
import xj3.AbstractC83057k;

/* compiled from: ObjectArraySerializer.java */
@InterfaceC37005a
/* renamed from: yj3.y */
/* loaded from: classes10.dex */
public class C85647y extends AbstractC85606a<Object[]> implements InterfaceC79581i {

    /* renamed from: h */
    public final boolean f353263h;

    /* renamed from: i */
    public final AbstractC34821j f353264i;

    /* renamed from: j */
    public final AbstractC68912h f353265j;

    /* renamed from: k */
    public AbstractC34825n<Object> f353266k;

    /* renamed from: l */
    public AbstractC83057k f353267l;

    public C85647y(AbstractC34821j abstractC34821j, boolean z14, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n) {
        super(Object[].class);
        this.f353264i = abstractC34821j;
        this.f353263h = z14;
        this.f353265j = abstractC68912h;
        this.f353267l = AbstractC83057k.m262241c();
        this.f353266k = abstractC34825n;
    }

    /* renamed from: B */
    public final AbstractC34825n<Object> m269064B(AbstractC83057k abstractC83057k, AbstractC34821j abstractC34821j, AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        AbstractC83057k.d dVarM262247g = abstractC83057k.m262247g(abstractC34821j, abstractC34812a0, this.f353155f);
        AbstractC83057k abstractC83057k2 = dVarM262247g.f342757b;
        if (abstractC83057k != abstractC83057k2) {
            this.f353267l = abstractC83057k2;
        }
        return dVarM262247g.f342756a;
    }

    /* renamed from: C */
    public final AbstractC34825n<Object> m269065C(AbstractC83057k abstractC83057k, Class<?> cls, AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        AbstractC83057k.d dVarM262248h = abstractC83057k.m262248h(cls, abstractC34812a0, this.f353155f);
        AbstractC83057k abstractC83057k2 = dVarM262248h.f342757b;
        if (abstractC83057k != abstractC83057k2) {
            this.f353267l = abstractC83057k2;
        }
        return dVarM262248h.f342756a;
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, Object[] objArr) {
        return objArr.length == 0;
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public final void mo74322f(Object[] objArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        int length = objArr.length;
        if (length == 1 && ((this.f353156g == null && abstractC34812a0.m103767o0(EnumC34837z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f353156g == Boolean.TRUE)) {
            mo262261A(objArr, abstractC6655f, abstractC34812a0);
            return;
        }
        abstractC6655f.mo4086n1(objArr, length);
        mo262261A(objArr, abstractC6655f, abstractC34812a0);
        abstractC6655f.mo4090q0();
    }

    @Override // yj3.AbstractC85606a
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo262261A(Object[] objArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        int length = objArr.length;
        if (length == 0) {
            return;
        }
        AbstractC34825n<Object> abstractC34825n = this.f353266k;
        if (abstractC34825n != null) {
            m269069G(objArr, abstractC6655f, abstractC34812a0, abstractC34825n);
            return;
        }
        if (this.f353265j != null) {
            m269070H(objArr, abstractC6655f, abstractC34812a0);
            return;
        }
        int i14 = 0;
        Object obj = null;
        try {
            AbstractC83057k abstractC83057k = this.f353267l;
            while (i14 < length) {
                obj = objArr[i14];
                if (obj == null) {
                    abstractC34812a0.m103730G(abstractC6655f);
                } else {
                    Class<?> cls = obj.getClass();
                    AbstractC34825n<Object> abstractC34825nMo262250j = abstractC83057k.mo262250j(cls);
                    if (abstractC34825nMo262250j == null) {
                        abstractC34825nMo262250j = this.f353264i.mo104060x() ? m269064B(abstractC83057k, abstractC34812a0.m103726C(this.f353264i, cls), abstractC34812a0) : m269065C(abstractC83057k, cls, abstractC34812a0);
                    }
                    abstractC34825nMo262250j.mo74322f(obj, abstractC6655f, abstractC34812a0);
                }
                i14++;
            }
        } catch (Exception e14) {
            m268994u(abstractC34812a0, e14, obj, i14);
        }
    }

    /* renamed from: G */
    public void m269069G(Object[] objArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC34825n<Object> abstractC34825n) throws IOException {
        int length = objArr.length;
        AbstractC68912h abstractC68912h = this.f353265j;
        Object obj = null;
        for (int i14 = 0; i14 < length; i14++) {
            try {
                obj = objArr[i14];
                if (obj == null) {
                    abstractC34812a0.m103730G(abstractC6655f);
                } else if (abstractC68912h == null) {
                    abstractC34825n.mo74322f(obj, abstractC6655f, abstractC34812a0);
                } else {
                    abstractC34825n.mo74331g(obj, abstractC6655f, abstractC34812a0, abstractC68912h);
                }
            } catch (Exception e14) {
                m268994u(abstractC34812a0, e14, obj, i14);
                return;
            }
        }
    }

    /* renamed from: H */
    public void m269070H(Object[] objArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        int length = objArr.length;
        AbstractC68912h abstractC68912h = this.f353265j;
        int i14 = 0;
        Object obj = null;
        try {
            AbstractC83057k abstractC83057k = this.f353267l;
            while (i14 < length) {
                obj = objArr[i14];
                if (obj == null) {
                    abstractC34812a0.m103730G(abstractC6655f);
                } else {
                    Class<?> cls = obj.getClass();
                    AbstractC34825n<Object> abstractC34825nMo262250j = abstractC83057k.mo262250j(cls);
                    if (abstractC34825nMo262250j == null) {
                        abstractC34825nMo262250j = m269065C(abstractC83057k, cls, abstractC34812a0);
                    }
                    abstractC34825nMo262250j.mo74331g(obj, abstractC6655f, abstractC34812a0, abstractC68912h);
                }
                i14++;
            }
        } catch (Exception e14) {
            m268994u(abstractC34812a0, e14, obj, i14);
        }
    }

    /* renamed from: I */
    public C85647y m269071I(InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        return (this.f353155f == interfaceC34815d && abstractC34825n == this.f353266k && this.f353265j == abstractC68912h && Objects.equals(this.f353156g, bool)) ? this : new C85647y(this, interfaceC34815d, abstractC68912h, abstractC34825n, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    @Override // yj3.AbstractC85606a, wj3.InterfaceC79581i
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ij3.AbstractC34825n<?> mo74321a(ij3.AbstractC34812a0 r6, ij3.InterfaceC34815d r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            sj3.h r0 = r5.f353265j
            if (r0 == 0) goto L8
            sj3.h r0 = r0.mo215319a(r7)
        L8:
            r1 = 0
            if (r7 == 0) goto L20
            pj3.j r2 = r7.mo103893a()
            ij3.b r3 = r6.m103748Y()
            if (r2 == 0) goto L20
            java.lang.Object r3 = r3.mo103823g(r2)
            if (r3 == 0) goto L20
            ij3.n r2 = r6.mo103778v0(r2, r3)
            goto L21
        L20:
            r2 = r1
        L21:
            java.lang.Class r3 = r5.mo104078c()
            aj3.k$d r3 = r5.m268990q(r6, r7, r3)
            if (r3 == 0) goto L31
            aj3.k$a r1 = aj3.InterfaceC1146k.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r1 = r3.m3657e(r1)
        L31:
            if (r2 != 0) goto L35
            ij3.n<java.lang.Object> r2 = r5.f353266k
        L35:
            ij3.n r2 = r5.m268987n(r6, r7, r2)
            if (r2 != 0) goto L4f
            ij3.j r3 = r5.f353264i
            if (r3 == 0) goto L4f
            boolean r4 = r5.f353263h
            if (r4 == 0) goto L4f
            boolean r3 = r3.m104027J()
            if (r3 != 0) goto L4f
            ij3.j r2 = r5.f353264i
            ij3.n r2 = r6.m103732I(r2, r7)
        L4f:
            yj3.y r5 = r5.m269071I(r7, r0, r2, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: yj3.C85647y.mo74321a(ij3.a0, ij3.d):ij3.n");
    }

    @Override // wj3.AbstractC79580h
    /* renamed from: w */
    public AbstractC79580h<?> mo250869w(AbstractC68912h abstractC68912h) {
        return new C85647y(this.f353264i, this.f353263h, abstractC68912h, this.f353266k);
    }

    @Override // yj3.AbstractC85606a
    /* renamed from: z */
    public AbstractC34825n<?> mo262266z(InterfaceC34815d interfaceC34815d, Boolean bool) {
        return new C85647y(this, interfaceC34815d, this.f353265j, this.f353266k, bool);
    }

    public C85647y(C85647y c85647y, InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        super(c85647y, interfaceC34815d, bool);
        this.f353264i = c85647y.f353264i;
        this.f353265j = abstractC68912h;
        this.f353263h = c85647y.f353263h;
        this.f353267l = AbstractC83057k.m262241c();
        this.f353266k = abstractC34825n;
    }
}
