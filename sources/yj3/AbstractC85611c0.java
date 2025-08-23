package yj3;

import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.InterfaceC34815d;
import java.util.Collection;
import wj3.InterfaceC79581i;

/* compiled from: StaticListSerializerBase.java */
/* renamed from: yj3.c0 */
/* loaded from: classes10.dex */
public abstract class AbstractC85611c0<T extends Collection<?>> extends AbstractC85625j0<T> implements InterfaceC79581i {

    /* renamed from: f */
    public final Boolean f353175f;

    public AbstractC85611c0(Class<?> cls) {
        super(cls, false);
        this.f353175f = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ij3.AbstractC34825n<?> mo74321a(ij3.AbstractC34812a0 r6, ij3.InterfaceC34815d r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            r0 = 0
            if (r7 == 0) goto L18
            ij3.b r1 = r6.m103748Y()
            pj3.j r2 = r7.mo103893a()
            if (r2 == 0) goto L18
            java.lang.Object r1 = r1.mo103823g(r2)
            if (r1 == 0) goto L18
            ij3.n r1 = r6.mo103778v0(r2, r1)
            goto L19
        L18:
            r1 = r0
        L19:
            java.lang.Class r2 = r5.mo104078c()
            aj3.k$d r2 = r5.m268990q(r6, r7, r2)
            if (r2 == 0) goto L2a
            aj3.k$a r3 = aj3.InterfaceC1146k.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r2 = r2.m3657e(r3)
            goto L2b
        L2a:
            r2 = r0
        L2b:
            ij3.n r1 = r5.m268987n(r6, r7, r1)
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            if (r1 != 0) goto L37
            ij3.n r1 = r6.m103733J(r3, r7)
        L37:
            boolean r4 = r5.m268993t(r1)
            if (r4 == 0) goto L4b
            java.lang.Boolean r6 = r5.f353175f
            boolean r6 = java.util.Objects.equals(r2, r6)
            if (r6 == 0) goto L46
            return r5
        L46:
            ij3.n r5 = r5.mo262221w(r7, r2)
            return r5
        L4b:
            yj3.j r5 = new yj3.j
            ij3.j r6 = r6.m103906i(r3)
            r7 = 1
            r5.<init>(r6, r7, r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: yj3.AbstractC85611c0.mo74321a(ij3.a0, ij3.d):ij3.n");
    }

    /* renamed from: w */
    public abstract AbstractC34825n<?> mo262221w(InterfaceC34815d interfaceC34815d, Boolean bool);

    @Override // ij3.AbstractC34825n
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, T t14) {
        return t14 == null || t14.size() == 0;
    }

    public AbstractC85611c0(AbstractC85611c0<?> abstractC85611c0, Boolean bool) {
        super(abstractC85611c0);
        this.f353175f = bool;
    }
}
