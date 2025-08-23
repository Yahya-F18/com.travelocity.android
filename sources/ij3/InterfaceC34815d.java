package ij3;

import aj3.InterfaceC1146k;
import aj3.InterfaceC1160r;
import ak3.InterfaceC1273r;
import java.io.Serializable;
import kj3.AbstractC40607m;
import pj3.AbstractC60351j;
import zj3.C87928o;

/* compiled from: BeanProperty.java */
/* renamed from: ij3.d */
/* loaded from: classes10.dex */
public interface InterfaceC34815d extends InterfaceC1273r {

    /* renamed from: l0 */
    public static final InterfaceC1146k.d f132354l0 = new InterfaceC1146k.d();

    /* renamed from: m0 */
    public static final InterfaceC1160r.b f132355m0 = InterfaceC1160r.b.m3698c();

    /* compiled from: BeanProperty.java */
    /* renamed from: ij3.d$a */
    public static class a implements InterfaceC34815d {
        @Override // ij3.InterfaceC34815d
        /* renamed from: a */
        public AbstractC60351j mo103893a() {
            return null;
        }

        @Override // ij3.InterfaceC34815d
        /* renamed from: b */
        public InterfaceC1160r.b mo103894b(AbstractC40607m<?> abstractC40607m, Class<?> cls) {
            return null;
        }

        @Override // ij3.InterfaceC34815d
        public C34833v getMetadata() {
            return C34833v.f132496m;
        }

        @Override // ij3.InterfaceC34815d, ak3.InterfaceC1273r
        public String getName() {
            return "";
        }

        @Override // ij3.InterfaceC34815d
        public AbstractC34821j getType() {
            return C87928o.m276583Q();
        }

        @Override // ij3.InterfaceC34815d
        /* renamed from: i */
        public InterfaceC1146k.d mo103895i(AbstractC40607m<?> abstractC40607m, Class<?> cls) {
            return InterfaceC1146k.d.m3653b();
        }

        @Override // ij3.InterfaceC34815d
        /* renamed from: l */
        public C34834w mo103896l() {
            return C34834w.f132507h;
        }
    }

    /* compiled from: BeanProperty.java */
    /* renamed from: ij3.d$b */
    public static class b implements InterfaceC34815d, Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final C34834w f132356d;

        /* renamed from: e */
        public final AbstractC34821j f132357e;

        /* renamed from: f */
        public final C34834w f132358f;

        /* renamed from: g */
        public final C34833v f132359g;

        /* renamed from: h */
        public final AbstractC60351j f132360h;

        public b(C34834w c34834w, AbstractC34821j abstractC34821j, C34834w c34834w2, AbstractC60351j abstractC60351j, C34833v c34833v) {
            this.f132356d = c34834w;
            this.f132357e = abstractC34821j;
            this.f132358f = c34834w2;
            this.f132359g = c34833v;
            this.f132360h = abstractC60351j;
        }

        @Override // ij3.InterfaceC34815d
        /* renamed from: a */
        public AbstractC60351j mo103893a() {
            return this.f132360h;
        }

        @Override // ij3.InterfaceC34815d
        /* renamed from: b */
        public InterfaceC1160r.b mo103894b(AbstractC40607m<?> abstractC40607m, Class<?> cls) {
            AbstractC60351j abstractC60351j;
            InterfaceC1160r.b bVarMo103798N;
            InterfaceC1160r.b bVarMo122002m = abstractC40607m.mo122002m(cls, this.f132357e.m104054r());
            AbstractC34813b abstractC34813bM121997g = abstractC40607m.m121997g();
            return (abstractC34813bM121997g == null || (abstractC60351j = this.f132360h) == null || (bVarMo103798N = abstractC34813bM121997g.mo103798N(abstractC60351j)) == null) ? bVarMo122002m : bVarMo122002m.m3708n(bVarMo103798N);
        }

        /* renamed from: c */
        public C34834w m103897c() {
            return this.f132358f;
        }

        @Override // ij3.InterfaceC34815d
        public C34833v getMetadata() {
            return this.f132359g;
        }

        @Override // ij3.InterfaceC34815d, ak3.InterfaceC1273r
        public String getName() {
            return this.f132356d.m104188c();
        }

        @Override // ij3.InterfaceC34815d
        public AbstractC34821j getType() {
            return this.f132357e;
        }

        @Override // ij3.InterfaceC34815d
        /* renamed from: i */
        public InterfaceC1146k.d mo103895i(AbstractC40607m<?> abstractC40607m, Class<?> cls) {
            AbstractC60351j abstractC60351j;
            InterfaceC1146k.d dVarMo103844r;
            InterfaceC1146k.d dVarMo122005p = abstractC40607m.mo122005p(cls);
            AbstractC34813b abstractC34813bM121997g = abstractC40607m.m121997g();
            return (abstractC34813bM121997g == null || (abstractC60351j = this.f132360h) == null || (dVarMo103844r = abstractC34813bM121997g.mo103844r(abstractC60351j)) == null) ? dVarMo122005p : dVarMo122005p.m3669s(dVarMo103844r);
        }

        @Override // ij3.InterfaceC34815d
        /* renamed from: l */
        public C34834w mo103896l() {
            return this.f132356d;
        }
    }

    /* renamed from: a */
    AbstractC60351j mo103893a();

    /* renamed from: b */
    InterfaceC1160r.b mo103894b(AbstractC40607m<?> abstractC40607m, Class<?> cls);

    C34833v getMetadata();

    @Override // ak3.InterfaceC1273r
    String getName();

    AbstractC34821j getType();

    /* renamed from: i */
    InterfaceC1146k.d mo103895i(AbstractC40607m<?> abstractC40607m, Class<?> cls);

    /* renamed from: l */
    C34834w mo103896l();
}
