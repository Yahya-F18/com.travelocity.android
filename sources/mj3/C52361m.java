package mj3;

import bj3.AbstractC6657h;
import ij3.AbstractC34818g;
import ij3.C34817f;
import java.io.IOException;
import java.util.Collection;
import java.util.Map;
import lj3.AbstractC44148u;

/* compiled from: ManagedReferenceProperty.java */
/* renamed from: mj3.m */
/* loaded from: classes10.dex */
public final class C52361m extends AbstractC44148u.a {
    private static final long serialVersionUID = 1;

    /* renamed from: s */
    public final String f209700s;

    /* renamed from: t */
    public final boolean f209701t;

    /* renamed from: u */
    public final AbstractC44148u f209702u;

    public C52361m(AbstractC44148u abstractC44148u, String str, AbstractC44148u abstractC44148u2, boolean z14) {
        super(abstractC44148u);
        this.f209700s = str;
        this.f209702u = abstractC44148u2;
        this.f209701t = z14;
    }

    @Override // lj3.AbstractC44148u.a, lj3.AbstractC44148u
    /* renamed from: E */
    public final void mo138862E(Object obj, Object obj2) throws IOException {
        mo138863F(obj, obj2);
    }

    @Override // lj3.AbstractC44148u.a, lj3.AbstractC44148u
    /* renamed from: F */
    public Object mo138863F(Object obj, Object obj2) throws IOException {
        if (obj2 != null) {
            if (!this.f209701t) {
                this.f209702u.mo138862E(obj2, obj);
            } else if (obj2 instanceof Object[]) {
                for (Object obj3 : (Object[]) obj2) {
                    if (obj3 != null) {
                        this.f209702u.mo138862E(obj3, obj);
                    }
                }
            } else if (obj2 instanceof Collection) {
                for (Object obj4 : (Collection) obj2) {
                    if (obj4 != null) {
                        this.f209702u.mo138862E(obj4, obj);
                    }
                }
            } else {
                if (!(obj2 instanceof Map)) {
                    throw new IllegalStateException("Unsupported container type (" + obj2.getClass().getName() + ") when resolving reference '" + this.f209700s + "'");
                }
                for (Object obj5 : ((Map) obj2).values()) {
                    if (obj5 != null) {
                        this.f209702u.mo138862E(obj5, obj);
                    }
                }
            }
        }
        return this.f177031r.mo138863F(obj, obj2);
    }

    @Override // lj3.AbstractC44148u.a
    /* renamed from: P */
    public AbstractC44148u mo138951P(AbstractC44148u abstractC44148u) {
        throw new IllegalStateException("Should never try to reset delegate");
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: m */
    public void mo138870m(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        mo138862E(obj, this.f177031r.m138940j(abstractC6657h, abstractC34818g));
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: n */
    public Object mo138871n(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        return mo138863F(obj, m138940j(abstractC6657h, abstractC34818g));
    }

    @Override // lj3.AbstractC44148u.a, lj3.AbstractC44148u
    /* renamed from: p */
    public void mo138872p(C34817f c34817f) {
        this.f177031r.mo138872p(c34817f);
        this.f209702u.mo138872p(c34817f);
    }
}
