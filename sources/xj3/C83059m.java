package xj3;

import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import ij3.InterfaceC34815d;
import java.io.IOException;
import jj3.InterfaceC37005a;
import sj3.AbstractC68912h;
import wj3.AbstractC79580h;
import wj3.InterfaceC79581i;
import yj3.AbstractC85606a;
import zj3.C87928o;

/* compiled from: StringArraySerializer.java */
@InterfaceC37005a
/* renamed from: xj3.m */
/* loaded from: classes10.dex */
public class C83059m extends AbstractC85606a<String[]> implements InterfaceC79581i {

    /* renamed from: i */
    public static final AbstractC34821j f342770i = C87928o.m276582K().m276598P(String.class);

    /* renamed from: j */
    public static final C83059m f342771j = new C83059m();

    /* renamed from: h */
    public final AbstractC34825n<Object> f342772h;

    public C83059m() {
        super(String[].class);
        this.f342772h = null;
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, String[] strArr) {
        return strArr.length == 0;
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public final void mo74322f(String[] strArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        int length = strArr.length;
        if (length == 1 && ((this.f353156g == null && abstractC34812a0.m103767o0(EnumC34837z.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) || this.f353156g == Boolean.TRUE)) {
            mo262261A(strArr, abstractC6655f, abstractC34812a0);
            return;
        }
        abstractC6655f.mo4086n1(strArr, length);
        mo262261A(strArr, abstractC6655f, abstractC34812a0);
        abstractC6655f.mo4090q0();
    }

    @Override // yj3.AbstractC85606a
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public void mo262261A(String[] strArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (strArr.length == 0) {
            return;
        }
        AbstractC34825n<Object> abstractC34825n = this.f342772h;
        if (abstractC34825n != null) {
            m262265E(strArr, abstractC6655f, abstractC34812a0, abstractC34825n);
            return;
        }
        for (String str : strArr) {
            if (str == null) {
                abstractC6655f.mo4044C0();
            } else {
                abstractC6655f.mo4094s1(str);
            }
        }
    }

    /* renamed from: E */
    public final void m262265E(String[] strArr, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC34825n<Object> abstractC34825n) throws IOException {
        for (String str : strArr) {
            if (str == null) {
                abstractC34812a0.m103730G(abstractC6655f);
            } else {
                abstractC34825n.mo74322f(str, abstractC6655f, abstractC34812a0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @Override // yj3.AbstractC85606a, wj3.InterfaceC79581i
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ij3.AbstractC34825n<?> mo74321a(ij3.AbstractC34812a0 r5, ij3.InterfaceC34815d r6) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r4 = this;
            r0 = 0
            if (r6 == 0) goto L18
            ij3.b r1 = r5.m103748Y()
            pj3.j r2 = r6.mo103893a()
            if (r2 == 0) goto L18
            java.lang.Object r1 = r1.mo103823g(r2)
            if (r1 == 0) goto L18
            ij3.n r1 = r5.mo103778v0(r2, r1)
            goto L19
        L18:
            r1 = r0
        L19:
            java.lang.Class<java.lang.String[]> r2 = java.lang.String[].class
            aj3.k$a r3 = aj3.InterfaceC1146k.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r2 = r4.m268989p(r5, r6, r2, r3)
            if (r1 != 0) goto L25
            ij3.n<java.lang.Object> r1 = r4.f342772h
        L25:
            ij3.n r1 = r4.m268987n(r5, r6, r1)
            if (r1 != 0) goto L31
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            ij3.n r1 = r5.m103733J(r1, r6)
        L31:
            boolean r5 = r4.m268993t(r1)
            if (r5 == 0) goto L38
            goto L39
        L38:
            r0 = r1
        L39:
            ij3.n<java.lang.Object> r5 = r4.f342772h
            if (r0 != r5) goto L46
            java.lang.Boolean r5 = r4.f353156g
            boolean r5 = java.util.Objects.equals(r2, r5)
            if (r5 == 0) goto L46
            return r4
        L46:
            xj3.m r5 = new xj3.m
            r5.<init>(r4, r6, r0, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: xj3.C83059m.mo74321a(ij3.a0, ij3.d):ij3.n");
    }

    @Override // yj3.AbstractC85606a
    /* renamed from: z */
    public AbstractC34825n<?> mo262266z(InterfaceC34815d interfaceC34815d, Boolean bool) {
        return new C83059m(this, interfaceC34815d, this.f342772h, bool);
    }

    public C83059m(C83059m c83059m, InterfaceC34815d interfaceC34815d, AbstractC34825n<?> abstractC34825n, Boolean bool) {
        super(c83059m, interfaceC34815d, bool);
        this.f342772h = abstractC34825n;
    }

    @Override // wj3.AbstractC79580h
    /* renamed from: w */
    public AbstractC79580h<?> mo250869w(AbstractC68912h abstractC68912h) {
        return this;
    }
}
