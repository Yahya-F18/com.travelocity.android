package pj3;

import aj3.InterfaceC1146k;
import aj3.InterfaceC1160r;
import ij3.AbstractC34813b;
import ij3.C34833v;
import ij3.C34834w;
import ij3.InterfaceC34815d;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import kj3.AbstractC40607m;

/* compiled from: ConcreteBeanPropertyBase.java */
/* renamed from: pj3.w */
/* loaded from: classes10.dex */
public abstract class AbstractC60365w implements InterfaceC34815d, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final C34833v f240072d;

    /* renamed from: e */
    public transient List<C34834w> f240073e;

    public AbstractC60365w(C34833v c34833v) {
        this.f240072d = c34833v == null ? C34833v.f132496m : c34833v;
    }

    @Override // ij3.InterfaceC34815d
    /* renamed from: b */
    public InterfaceC1160r.b mo103894b(AbstractC40607m<?> abstractC40607m, Class<?> cls) {
        AbstractC34813b abstractC34813bM121997g = abstractC40607m.m121997g();
        AbstractC60351j abstractC60351jMo103893a = mo103893a();
        if (abstractC60351jMo103893a == null) {
            return abstractC40607m.mo122006q(cls);
        }
        InterfaceC1160r.b bVarMo122002m = abstractC40607m.mo122002m(cls, abstractC60351jMo103893a.mo188296e());
        if (abstractC34813bM121997g == null) {
            return bVarMo122002m;
        }
        InterfaceC1160r.b bVarMo103798N = abstractC34813bM121997g.mo103798N(abstractC60351jMo103893a);
        return bVarMo122002m == null ? bVarMo103798N : bVarMo122002m.m3708n(bVarMo103798N);
    }

    /* renamed from: c */
    public List<C34834w> m188578c(AbstractC40607m<?> abstractC40607m) {
        AbstractC60351j abstractC60351jMo103893a;
        List<C34834w> listMo103792H = this.f240073e;
        if (listMo103792H == null) {
            AbstractC34813b abstractC34813bM121997g = abstractC40607m.m121997g();
            if (abstractC34813bM121997g != null && (abstractC60351jMo103893a = mo103893a()) != null) {
                listMo103792H = abstractC34813bM121997g.mo103792H(abstractC60351jMo103893a);
            }
            if (listMo103792H == null) {
                listMo103792H = Collections.EMPTY_LIST;
            }
            this.f240073e = listMo103792H;
        }
        return listMo103792H;
    }

    /* renamed from: d */
    public boolean m188579d() {
        return this.f240072d.m104179g();
    }

    @Override // ij3.InterfaceC34815d
    public C34833v getMetadata() {
        return this.f240072d;
    }

    @Override // ij3.InterfaceC34815d
    /* renamed from: i */
    public InterfaceC1146k.d mo103895i(AbstractC40607m<?> abstractC40607m, Class<?> cls) {
        AbstractC60351j abstractC60351jMo103893a;
        InterfaceC1146k.d dVarMo122005p = abstractC40607m.mo122005p(cls);
        AbstractC34813b abstractC34813bM121997g = abstractC40607m.m121997g();
        InterfaceC1146k.d dVarMo103844r = (abstractC34813bM121997g == null || (abstractC60351jMo103893a = mo103893a()) == null) ? null : abstractC34813bM121997g.mo103844r(abstractC60351jMo103893a);
        return dVarMo122005p == null ? dVarMo103844r == null ? InterfaceC34815d.f132354l0 : dVarMo103844r : dVarMo103844r == null ? dVarMo122005p : dVarMo122005p.m3669s(dVarMo103844r);
    }

    public AbstractC60365w(AbstractC60365w abstractC60365w) {
        this.f240072d = abstractC60365w.f240072d;
    }
}
