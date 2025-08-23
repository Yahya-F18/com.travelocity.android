package yj3;

import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.InterfaceC34815d;
import java.io.IOException;
import sj3.AbstractC68912h;
import wj3.AbstractC79580h;
import wj3.InterfaceC79581i;
import xj3.AbstractC83057k;

/* compiled from: AsArraySerializerBase.java */
/* renamed from: yj3.b */
/* loaded from: classes10.dex */
public abstract class AbstractC85608b<T> extends AbstractC79580h<T> implements InterfaceC79581i {

    /* renamed from: f */
    public final AbstractC34821j f353167f;

    /* renamed from: g */
    public final InterfaceC34815d f353168g;

    /* renamed from: h */
    public final boolean f353169h;

    /* renamed from: i */
    public final Boolean f353170i;

    /* renamed from: j */
    public final AbstractC68912h f353171j;

    /* renamed from: k */
    public final AbstractC34825n<Object> f353172k;

    /* renamed from: l */
    public AbstractC83057k f353173l;

    public AbstractC85608b(Class<?> cls, AbstractC34821j abstractC34821j, boolean z14, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n) {
        this(cls, abstractC34821j, z14, abstractC68912h, null, abstractC34825n, null);
    }

    /* renamed from: A */
    public abstract void mo262212A(T t14, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException;

    /* renamed from: B */
    public abstract AbstractC85608b<T> mo262213B(InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, Boolean bool);

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ij3.AbstractC34825n<?> mo74321a(ij3.AbstractC34812a0 r6, ij3.InterfaceC34815d r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            sj3.h r0 = r5.f353171j
            if (r0 == 0) goto L8
            sj3.h r0 = r0.mo215319a(r7)
        L8:
            r1 = 0
            if (r7 == 0) goto L20
            ij3.b r2 = r6.m103748Y()
            pj3.j r3 = r7.mo103893a()
            if (r3 == 0) goto L20
            java.lang.Object r2 = r2.mo103823g(r3)
            if (r2 == 0) goto L20
            ij3.n r2 = r6.mo103778v0(r3, r2)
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
            ij3.n<java.lang.Object> r2 = r5.f353172k
        L35:
            ij3.n r2 = r5.m268987n(r6, r7, r2)
            if (r2 != 0) goto L4f
            ij3.j r3 = r5.f353167f
            if (r3 == 0) goto L4f
            boolean r4 = r5.f353169h
            if (r4 == 0) goto L4f
            boolean r3 = r3.m104027J()
            if (r3 != 0) goto L4f
            ij3.j r2 = r5.f353167f
            ij3.n r2 = r6.m103732I(r2, r7)
        L4f:
            ij3.n<java.lang.Object> r6 = r5.f353172k
            if (r2 != r6) goto L65
            ij3.d r6 = r5.f353168g
            if (r7 != r6) goto L65
            sj3.h r6 = r5.f353171j
            if (r6 != r0) goto L65
            java.lang.Boolean r6 = r5.f353170i
            boolean r6 = java.util.Objects.equals(r6, r1)
            if (r6 != 0) goto L64
            goto L65
        L64:
            return r5
        L65:
            yj3.b r5 = r5.mo262213B(r7, r0, r2, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: yj3.AbstractC85608b.mo74321a(ij3.a0, ij3.d):ij3.n");
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: g */
    public void mo74331g(T t14, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException {
        C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(t14, EnumC6659j.START_ARRAY));
        abstractC6655f.mo28906z(t14);
        mo262212A(t14, abstractC6655f, abstractC34812a0);
        abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
    }

    /* renamed from: y */
    public final AbstractC34825n<Object> m268919y(AbstractC83057k abstractC83057k, AbstractC34821j abstractC34821j, AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        AbstractC83057k.d dVarM262247g = abstractC83057k.m262247g(abstractC34821j, abstractC34812a0, this.f353168g);
        AbstractC83057k abstractC83057k2 = dVarM262247g.f342757b;
        if (abstractC83057k != abstractC83057k2) {
            this.f353173l = abstractC83057k2;
        }
        return dVarM262247g.f342756a;
    }

    /* renamed from: z */
    public final AbstractC34825n<Object> m268920z(AbstractC83057k abstractC83057k, Class<?> cls, AbstractC34812a0 abstractC34812a0) throws JsonMappingException {
        AbstractC83057k.d dVarM262248h = abstractC83057k.m262248h(cls, abstractC34812a0, this.f353168g);
        AbstractC83057k abstractC83057k2 = dVarM262248h.f342757b;
        if (abstractC83057k != abstractC83057k2) {
            this.f353173l = abstractC83057k2;
        }
        return dVarM262248h.f342756a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC85608b(Class<?> cls, AbstractC34821j abstractC34821j, boolean z14, AbstractC68912h abstractC68912h, InterfaceC34815d interfaceC34815d, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        super(cls, false);
        boolean z15 = false;
        this.f353167f = abstractC34821j;
        if (z14 || (abstractC34821j != null && abstractC34821j.m104025H())) {
            z15 = true;
        }
        this.f353169h = z15;
        this.f353171j = abstractC68912h;
        this.f353168g = interfaceC34815d;
        this.f353172k = abstractC34825n;
        this.f353173l = AbstractC83057k.m262241c();
        this.f353170i = bool;
    }

    public AbstractC85608b(AbstractC85608b<?> abstractC85608b, InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        super(abstractC85608b);
        this.f353167f = abstractC85608b.f353167f;
        this.f353169h = abstractC85608b.f353169h;
        this.f353171j = abstractC68912h;
        this.f353168g = interfaceC34815d;
        this.f353172k = abstractC34825n;
        this.f353173l = AbstractC83057k.m262241c();
        this.f353170i = bool;
    }
}
