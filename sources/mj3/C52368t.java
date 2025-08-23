package mj3;

import bj3.AbstractC6657h;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.C34834w;
import java.io.IOException;
import lj3.AbstractC44148u;
import lj3.InterfaceC44145r;
import mj3.C52374z;
import pj3.AbstractC60351j;
import pj3.C60338c0;

/* compiled from: ObjectIdReferenceProperty.java */
/* renamed from: mj3.t */
/* loaded from: classes10.dex */
public class C52368t extends AbstractC44148u {
    private static final long serialVersionUID = 1;

    /* renamed from: r */
    public final AbstractC44148u f209720r;

    /* compiled from: ObjectIdReferenceProperty.java */
    /* renamed from: mj3.t$a */
    public static final class a extends C52374z.a {

        /* renamed from: c */
        public final C52368t f209721c;

        /* renamed from: d */
        public final Object f209722d;

        public a(C52368t c52368t, UnresolvedForwardReference unresolvedForwardReference, Class<?> cls, Object obj) {
            super(unresolvedForwardReference, cls);
            this.f209721c = c52368t;
            this.f209722d = obj;
        }

        @Override // mj3.C52374z.a
        /* renamed from: c */
        public void mo138762c(Object obj, Object obj2) throws IOException {
            if (m164744d(obj)) {
                this.f209721c.mo138862E(this.f209722d, obj2);
                return;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    public C52368t(AbstractC44148u abstractC44148u, C60338c0 c60338c0) {
        super(abstractC44148u);
        this.f209720r = abstractC44148u;
        this.f177028n = c60338c0;
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: E */
    public void mo138862E(Object obj, Object obj2) throws IOException {
        this.f209720r.mo138862E(obj, obj2);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: F */
    public Object mo138863F(Object obj, Object obj2) throws IOException {
        return this.f209720r.mo138863F(obj, obj2);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: K */
    public AbstractC44148u mo138864K(C34834w c34834w) {
        return new C52368t(this, c34834w);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: L */
    public AbstractC44148u mo138865L(InterfaceC44145r interfaceC44145r) {
        return new C52368t(this, this.f177024j, interfaceC44145r);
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
        return new C52368t(this, abstractC34822k, interfaceC44145r);
    }

    @Override // lj3.AbstractC44148u, ij3.InterfaceC34815d
    /* renamed from: a */
    public AbstractC60351j mo103893a() {
        return this.f209720r.mo103893a();
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: m */
    public void mo138870m(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        mo138871n(abstractC6657h, abstractC34818g, obj);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: n */
    public Object mo138871n(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        try {
            return mo138863F(obj, m138940j(abstractC6657h, abstractC34818g));
        } catch (UnresolvedForwardReference e14) {
            if (this.f177028n == null && this.f177024j.getObjectIdReader() == null) {
                throw JsonMappingException.m49476l(abstractC6657h, "Unresolved forward reference but no identity info", e14);
            }
            e14.m49489v().m164734a(new a(this, e14, this.f177021g.m104054r(), obj));
            return null;
        }
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: p */
    public void mo138872p(C34817f c34817f) {
        AbstractC44148u abstractC44148u = this.f209720r;
        if (abstractC44148u != null) {
            abstractC44148u.mo138872p(c34817f);
        }
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: q */
    public int mo138873q() {
        return this.f209720r.mo138873q();
    }

    public C52368t(C52368t c52368t, AbstractC34822k<?> abstractC34822k, InterfaceC44145r interfaceC44145r) {
        super(c52368t, abstractC34822k, interfaceC44145r);
        this.f209720r = c52368t.f209720r;
        this.f177028n = c52368t.f177028n;
    }

    public C52368t(C52368t c52368t, C34834w c34834w) {
        super(c52368t, c34834w);
        this.f209720r = c52368t.f209720r;
        this.f177028n = c52368t.f177028n;
    }
}
