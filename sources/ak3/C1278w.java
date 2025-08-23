package ak3;

import aj3.InterfaceC1160r;
import ij3.AbstractC34813b;
import ij3.AbstractC34821j;
import ij3.C34833v;
import ij3.C34834w;
import java.util.Collections;
import java.util.Iterator;
import kj3.AbstractC40607m;
import pj3.AbstractC60351j;
import pj3.AbstractC60362t;
import pj3.C60347h;
import pj3.C60353k;
import pj3.C60356n;
import zj3.C87928o;

/* compiled from: SimpleBeanPropertyDefinition.java */
/* renamed from: ak3.w */
/* loaded from: classes10.dex */
public class C1278w extends AbstractC60362t {

    /* renamed from: e */
    public final AbstractC34813b f6463e;

    /* renamed from: f */
    public final AbstractC60351j f6464f;

    /* renamed from: g */
    public final C34833v f6465g;

    /* renamed from: h */
    public final C34834w f6466h;

    /* renamed from: i */
    public final InterfaceC1160r.b f6467i;

    public C1278w(AbstractC34813b abstractC34813b, AbstractC60351j abstractC60351j, C34834w c34834w, C34833v c34833v, InterfaceC1160r.b bVar) {
        this.f6463e = abstractC34813b;
        this.f6464f = abstractC60351j;
        this.f6466h = c34834w;
        this.f6465g = c34833v == null ? C34833v.f132495l : c34833v;
        this.f6467i = bVar;
    }

    /* renamed from: N */
    public static C1278w m3998N(AbstractC40607m<?> abstractC40607m, AbstractC60351j abstractC60351j, C34834w c34834w) {
        return m4000P(abstractC40607m, abstractC60351j, c34834w, null, AbstractC60362t.f240068d);
    }

    /* renamed from: O */
    public static C1278w m3999O(AbstractC40607m<?> abstractC40607m, AbstractC60351j abstractC60351j, C34834w c34834w, C34833v c34833v, InterfaceC1160r.a aVar) {
        return new C1278w(abstractC40607m.m121997g(), abstractC60351j, c34834w, c34833v, (aVar == null || aVar == InterfaceC1160r.a.USE_DEFAULTS) ? AbstractC60362t.f240068d : InterfaceC1160r.b.m3696a(aVar, null));
    }

    /* renamed from: P */
    public static C1278w m4000P(AbstractC40607m<?> abstractC40607m, AbstractC60351j abstractC60351j, C34834w c34834w, C34833v c34833v, InterfaceC1160r.b bVar) {
        return new C1278w(abstractC40607m.m121997g(), abstractC60351j, c34834w, c34833v, bVar);
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: B */
    public AbstractC60351j mo4001B() {
        return this.f6464f;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: C */
    public AbstractC34821j mo4002C() {
        AbstractC60351j abstractC60351j = this.f6464f;
        return abstractC60351j == null ? C87928o.m276583Q() : abstractC60351j.mo188297f();
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: D */
    public Class<?> mo4003D() {
        AbstractC60351j abstractC60351j = this.f6464f;
        return abstractC60351j == null ? Object.class : abstractC60351j.mo188296e();
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: E */
    public C60353k mo4004E() {
        AbstractC60351j abstractC60351j = this.f6464f;
        if ((abstractC60351j instanceof C60353k) && ((C60353k) abstractC60351j).mo188385w() == 1) {
            return (C60353k) this.f6464f;
        }
        return null;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: F */
    public C34834w mo4005F() {
        AbstractC60351j abstractC60351j;
        AbstractC34813b abstractC34813b = this.f6463e;
        if (abstractC34813b == null || (abstractC60351j = this.f6464f) == null) {
            return null;
        }
        return abstractC34813b.m103826h0(abstractC60351j);
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: G */
    public boolean mo4006G() {
        return this.f6464f instanceof C60356n;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: H */
    public boolean mo4007H() {
        return this.f6464f instanceof C60347h;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: I */
    public boolean mo4008I(C34834w c34834w) {
        return this.f6466h.equals(c34834w);
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: J */
    public boolean mo4009J() {
        return mo4004E() != null;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: K */
    public boolean mo4010K() {
        return false;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: L */
    public boolean mo4011L() {
        return false;
    }

    @Override // pj3.AbstractC60362t
    public C34833v getMetadata() {
        return this.f6465g;
    }

    @Override // pj3.AbstractC60362t, ak3.InterfaceC1273r
    public String getName() {
        return this.f6466h.m104188c();
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: l */
    public C34834w mo4012l() {
        return this.f6466h;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: p */
    public InterfaceC1160r.b mo4013p() {
        return this.f6467i;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: v */
    public C60356n mo4014v() {
        AbstractC60351j abstractC60351j = this.f6464f;
        if (abstractC60351j instanceof C60356n) {
            return (C60356n) abstractC60351j;
        }
        return null;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: w */
    public Iterator<C60356n> mo4015w() {
        C60356n c60356nMo4014v = mo4014v();
        return c60356nMo4014v == null ? C1263h.m3906n() : Collections.singleton(c60356nMo4014v).iterator();
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: x */
    public C60347h mo4016x() {
        AbstractC60351j abstractC60351j = this.f6464f;
        if (abstractC60351j instanceof C60347h) {
            return (C60347h) abstractC60351j;
        }
        return null;
    }

    @Override // pj3.AbstractC60362t
    /* renamed from: y */
    public C60353k mo4017y() {
        AbstractC60351j abstractC60351j = this.f6464f;
        if ((abstractC60351j instanceof C60353k) && ((C60353k) abstractC60351j).mo188385w() == 0) {
            return (C60353k) this.f6464f;
        }
        return null;
    }
}
