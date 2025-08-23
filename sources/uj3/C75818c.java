package uj3;

import bj3.C6668s;
import ij3.AbstractC34822k;
import ij3.AbstractC34825n;
import ij3.AbstractC34826o;
import ij3.AbstractC34829r;
import ij3.C34835x;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import lj3.AbstractC44134g;
import sj3.C68906b;
import wj3.AbstractC79579g;

/* compiled from: SimpleModule.java */
/* renamed from: uj3.c */
/* loaded from: classes10.dex */
public class C75818c extends AbstractC34829r implements Serializable {

    /* renamed from: p */
    public static final AtomicInteger f307072p = new AtomicInteger(1);
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final String f307073d;

    /* renamed from: e */
    public final C6668s f307074e;

    /* renamed from: f */
    public final boolean f307075f;

    /* renamed from: g */
    public C75819d f307076g;

    /* renamed from: h */
    public C75816a f307077h;

    /* renamed from: i */
    public C75819d f307078i;

    /* renamed from: j */
    public C75817b f307079j;

    /* renamed from: k */
    public AbstractC44134g f307080k;

    /* renamed from: l */
    public AbstractC79579g f307081l;

    /* renamed from: m */
    public HashMap<Class<?>, Class<?>> f307082m;

    /* renamed from: n */
    public LinkedHashSet<C68906b> f307083n;

    /* renamed from: o */
    public C34835x f307084o;

    public C75818c() {
        String name;
        this.f307076g = null;
        this.f307077h = null;
        this.f307078i = null;
        this.f307079j = null;
        this.f307080k = null;
        this.f307081l = null;
        this.f307082m = null;
        this.f307083n = null;
        this.f307084o = null;
        if (getClass() == C75818c.class) {
            name = "SimpleModule-" + f307072p.getAndIncrement();
        } else {
            name = getClass().getName();
        }
        this.f307073d = name;
        this.f307074e = C6668s.m28984l();
        this.f307075f = false;
    }

    @Override // ij3.AbstractC34829r
    /* renamed from: b */
    public String mo104088b() {
        return this.f307073d;
    }

    @Override // ij3.AbstractC34829r
    /* renamed from: c */
    public Object mo104089c() {
        return this.f307075f ? this.f307073d : getClass() == C75818c.class ? this.f307073d : super.mo104089c();
    }

    @Override // ij3.AbstractC34829r
    /* renamed from: d */
    public void mo29008d(AbstractC34829r.a aVar) {
        C75819d c75819d = this.f307076g;
        if (c75819d != null) {
            aVar.mo104092b(c75819d);
        }
        C75816a c75816a = this.f307077h;
        if (c75816a != null) {
            aVar.mo104095e(c75816a);
        }
        C75819d c75819d2 = this.f307078i;
        if (c75819d2 != null) {
            aVar.mo104099i(c75819d2);
        }
        C75817b c75817b = this.f307079j;
        if (c75817b != null) {
            aVar.mo104096f(c75817b);
        }
        AbstractC44134g abstractC44134g = this.f307080k;
        if (abstractC44134g != null) {
            aVar.mo104094d(abstractC44134g);
        }
        AbstractC79579g abstractC79579g = this.f307081l;
        if (abstractC79579g != null) {
            aVar.mo104097g(abstractC79579g);
        }
        LinkedHashSet<C68906b> linkedHashSet = this.f307083n;
        if (linkedHashSet != null && linkedHashSet.size() > 0) {
            LinkedHashSet<C68906b> linkedHashSet2 = this.f307083n;
            aVar.mo104091a((C68906b[]) linkedHashSet2.toArray(new C68906b[linkedHashSet2.size()]));
        }
        C34835x c34835x = this.f307084o;
        if (c34835x != null) {
            aVar.mo104093c(c34835x);
        }
        HashMap<Class<?>, Class<?>> map = this.f307082m;
        if (map != null) {
            for (Map.Entry<Class<?>, Class<?>> entry : map.entrySet()) {
                aVar.mo104098h(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // ij3.AbstractC34829r
    /* renamed from: e */
    public C6668s mo104090e() {
        return this.f307074e;
    }

    /* renamed from: f */
    public void m237488f(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format("Cannot pass `null` as %s", str));
        }
    }

    /* renamed from: g */
    public <T> C75818c m237489g(Class<T> cls, AbstractC34822k<? extends T> abstractC34822k) {
        m237488f(cls, "type to register deserializer for");
        m237488f(abstractC34822k, "deserializer");
        if (this.f307077h == null) {
            this.f307077h = new C75816a();
        }
        this.f307077h.m237486l(cls, abstractC34822k);
        return this;
    }

    /* renamed from: h */
    public C75818c m237490h(Class<?> cls, AbstractC34826o abstractC34826o) {
        m237488f(cls, "type to register key deserializer for");
        m237488f(abstractC34826o, "key deserializer");
        if (this.f307079j == null) {
            this.f307079j = new C75817b();
        }
        this.f307079j.m237487b(cls, abstractC34826o);
        return this;
    }

    /* renamed from: i */
    public <T> C75818c m237491i(Class<? extends T> cls, AbstractC34825n<T> abstractC34825n) {
        m237488f(cls, "type to register key serializer for");
        m237488f(abstractC34825n, "key serializer");
        if (this.f307078i == null) {
            this.f307078i = new C75819d();
        }
        this.f307078i.m237502j(cls, abstractC34825n);
        return this;
    }

    /* renamed from: j */
    public <T> C75818c m237492j(Class<? extends T> cls, AbstractC34825n<T> abstractC34825n) {
        m237488f(cls, "type to register serializer for");
        m237488f(abstractC34825n, "serializer");
        if (this.f307076g == null) {
            this.f307076g = new C75819d();
        }
        this.f307076g.m237502j(cls, abstractC34825n);
        return this;
    }

    /* renamed from: l */
    public C75818c m237493l(AbstractC44134g abstractC44134g) {
        this.f307080k = abstractC44134g;
        return this;
    }

    public C75818c(C6668s c6668s) {
        this(c6668s.m28986b(), c6668s);
    }

    public C75818c(String str, C6668s c6668s) {
        this.f307076g = null;
        this.f307077h = null;
        this.f307078i = null;
        this.f307079j = null;
        this.f307080k = null;
        this.f307081l = null;
        this.f307082m = null;
        this.f307083n = null;
        this.f307084o = null;
        this.f307073d = str;
        this.f307074e = c6668s;
        this.f307075f = true;
    }
}
