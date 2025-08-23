package mj3;

import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import ij3.C34833v;
import ij3.C34834w;
import java.io.IOException;
import lj3.AbstractC44148u;
import lj3.InterfaceC44145r;
import pj3.AbstractC60351j;

/* compiled from: ObjectIdValueProperty.java */
/* renamed from: mj3.u */
/* loaded from: classes10.dex */
public final class C52369u extends AbstractC44148u {
    private static final long serialVersionUID = 1;

    /* renamed from: r */
    public final C52367s f209723r;

    public C52369u(C52367s c52367s, C34833v c34833v) {
        super(c52367s.f209715e, c52367s.m164712c(), c34833v, c52367s.m164711b());
        this.f209723r = c52367s;
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: E */
    public void mo138862E(Object obj, Object obj2) throws IOException {
        mo138863F(obj, obj2);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: F */
    public Object mo138863F(Object obj, Object obj2) throws IOException {
        AbstractC44148u abstractC44148u = this.f209723r.f209719i;
        if (abstractC44148u != null) {
            return abstractC44148u.mo138863F(obj, obj2);
        }
        throw new UnsupportedOperationException("Should not call set() on ObjectIdProperty that has no SettableBeanProperty");
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: K */
    public AbstractC44148u mo138864K(C34834w c34834w) {
        return new C52369u(this, c34834w);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: L */
    public AbstractC44148u mo138865L(InterfaceC44145r interfaceC44145r) {
        return new C52369u(this, this.f177024j, interfaceC44145r);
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
        return new C52369u(this, abstractC34822k, interfaceC44145r);
    }

    @Override // lj3.AbstractC44148u, ij3.InterfaceC34815d
    /* renamed from: a */
    public AbstractC60351j mo103893a() {
        return null;
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: m */
    public void mo138870m(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        mo138871n(abstractC6657h, abstractC34818g, obj);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: n */
    public Object mo138871n(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_NULL)) {
            return null;
        }
        Object objDeserialize = this.f177024j.deserialize(abstractC6657h, abstractC34818g);
        C52367s c52367s = this.f209723r;
        abstractC34818g.mo103958M(objDeserialize, c52367s.f209716f, c52367s.f209717g).m164735b(obj);
        AbstractC44148u abstractC44148u = this.f209723r.f209719i;
        return abstractC44148u != null ? abstractC44148u.mo138863F(obj, objDeserialize) : obj;
    }

    public C52369u(C52369u c52369u, AbstractC34822k<?> abstractC34822k, InterfaceC44145r interfaceC44145r) {
        super(c52369u, abstractC34822k, interfaceC44145r);
        this.f209723r = c52369u.f209723r;
    }

    public C52369u(C52369u c52369u, C34834w c34834w) {
        super(c52369u, c34834w);
        this.f209723r = c52369u.f209723r;
    }
}
