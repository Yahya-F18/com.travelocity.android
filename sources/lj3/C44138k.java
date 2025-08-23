package lj3;

import aj3.InterfaceC1128b;
import ak3.C1263h;
import ak3.InterfaceC1256b;
import bj3.AbstractC6657h;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.C34833v;
import ij3.C34834w;
import java.io.IOException;
import pj3.AbstractC60351j;
import pj3.C60356n;
import sj3.AbstractC68909e;

/* compiled from: CreatorProperty.java */
/* renamed from: lj3.k */
/* loaded from: classes10.dex */
public class C44138k extends AbstractC44148u {
    private static final long serialVersionUID = 1;

    /* renamed from: r */
    public final C60356n f176998r;

    /* renamed from: s */
    public final InterfaceC1128b.a f176999s;

    /* renamed from: t */
    public AbstractC44148u f177000t;

    /* renamed from: u */
    public final int f177001u;

    /* renamed from: v */
    public boolean f177002v;

    public C44138k(C34834w c34834w, AbstractC34821j abstractC34821j, C34834w c34834w2, AbstractC68909e abstractC68909e, InterfaceC1256b interfaceC1256b, C60356n c60356n, int i14, InterfaceC1128b.a aVar, C34833v c34833v) {
        super(c34834w, abstractC34821j, c34834w2, abstractC68909e, interfaceC1256b, c34833v);
        this.f176998r = c60356n;
        this.f177001u = i14;
        this.f176999s = aVar;
        this.f177000t = null;
    }

    /* renamed from: Q */
    public static C44138k m138858Q(C34834w c34834w, AbstractC34821j abstractC34821j, C34834w c34834w2, AbstractC68909e abstractC68909e, InterfaceC1256b interfaceC1256b, C60356n c60356n, int i14, InterfaceC1128b.a aVar, C34833v c34833v) {
        return new C44138k(c34834w, abstractC34821j, c34834w2, abstractC68909e, interfaceC1256b, c60356n, i14, aVar, c34833v);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: B */
    public boolean mo138859B() {
        return this.f177002v;
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: C */
    public boolean mo138860C() {
        InterfaceC1128b.a aVar = this.f176999s;
        return (aVar == null || aVar.m3628g(true)) ? false : true;
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: D */
    public void mo138861D() {
        this.f177002v = true;
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: E */
    public void mo138862E(Object obj, Object obj2) throws IOException {
        m138868P();
        this.f177000t.mo138862E(obj, obj2);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: F */
    public Object mo138863F(Object obj, Object obj2) throws IOException {
        m138868P();
        return this.f177000t.mo138863F(obj, obj2);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: K */
    public AbstractC44148u mo138864K(C34834w c34834w) {
        return new C44138k(this, c34834w);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: L */
    public AbstractC44148u mo138865L(InterfaceC44145r interfaceC44145r) {
        return new C44138k(this, this.f177024j, interfaceC44145r);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: N */
    public AbstractC44148u mo138866N(AbstractC34822k<?> abstractC34822k) {
        AbstractC34822k<?> abstractC34822k2 = this.f177024j;
        if (abstractC34822k2 == abstractC34822k) {
            return this;
        }
        InterfaceC44145r interfaceC44145r = this.f177026l;
        if (abstractC34822k2 == interfaceC44145r) {
            interfaceC44145r = abstractC34822k;
        }
        return new C44138k(this, abstractC34822k, interfaceC44145r);
    }

    /* renamed from: O */
    public final void m138867O(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        String str = "No fallback setter/field defined for creator property " + C1263h.m3875V(getName());
        if (abstractC34818g == null) {
            throw InvalidDefinitionException.m49495x(abstractC6657h, str, getType());
        }
        abstractC34818g.mo103769q(getType(), str);
    }

    /* renamed from: P */
    public final void m138868P() throws IOException {
        if (this.f177000t == null) {
            m138867O(null, null);
        }
    }

    /* renamed from: R */
    public void m138869R(AbstractC44148u abstractC44148u) {
        this.f177000t = abstractC44148u;
    }

    @Override // lj3.AbstractC44148u, ij3.InterfaceC34815d
    /* renamed from: a */
    public AbstractC60351j mo103893a() {
        return this.f176998r;
    }

    @Override // pj3.AbstractC60365w, ij3.InterfaceC34815d
    public C34833v getMetadata() {
        C34833v metadata = super.getMetadata();
        AbstractC44148u abstractC44148u = this.f177000t;
        return abstractC44148u != null ? metadata.m104181i(abstractC44148u.getMetadata().m104176d()) : metadata;
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: m */
    public void mo138870m(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        m138868P();
        this.f177000t.mo138862E(obj, m138940j(abstractC6657h, abstractC34818g));
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: n */
    public Object mo138871n(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        m138868P();
        return this.f177000t.mo138863F(obj, m138940j(abstractC6657h, abstractC34818g));
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: p */
    public void mo138872p(C34817f c34817f) {
        AbstractC44148u abstractC44148u = this.f177000t;
        if (abstractC44148u != null) {
            abstractC44148u.mo138872p(c34817f);
        }
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: q */
    public int mo138873q() {
        return this.f177001u;
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: s */
    public Object mo138874s() {
        InterfaceC1128b.a aVar = this.f176999s;
        if (aVar == null) {
            return null;
        }
        return aVar.m3626e();
    }

    @Override // lj3.AbstractC44148u
    public String toString() {
        return "[creator property, name " + C1263h.m3875V(getName()) + "; inject id '" + mo138874s() + "']";
    }

    public C44138k(C44138k c44138k, C34834w c34834w) {
        super(c44138k, c34834w);
        this.f176998r = c44138k.f176998r;
        this.f176999s = c44138k.f176999s;
        this.f177000t = c44138k.f177000t;
        this.f177001u = c44138k.f177001u;
        this.f177002v = c44138k.f177002v;
    }

    public C44138k(C44138k c44138k, AbstractC34822k<?> abstractC34822k, InterfaceC44145r interfaceC44145r) {
        super(c44138k, abstractC34822k, interfaceC44145r);
        this.f176998r = c44138k.f176998r;
        this.f176999s = c44138k.f176999s;
        this.f177000t = c44138k.f177000t;
        this.f177001u = c44138k.f177001u;
        this.f177002v = c44138k.f177002v;
    }
}
