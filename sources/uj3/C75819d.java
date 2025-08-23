package uj3;

import ij3.AbstractC34814c;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.C34836y;
import java.io.Serializable;
import java.util.HashMap;
import sj3.AbstractC68912h;
import wj3.InterfaceC79590r;
import zj3.C87914a;
import zj3.C87915b;
import zj3.C87917d;
import zj3.C87918e;
import zj3.C87920g;
import zj3.C87921h;

/* compiled from: SimpleSerializers.java */
/* renamed from: uj3.d */
/* loaded from: classes10.dex */
public class C75819d extends InterfaceC79590r.a implements Serializable {
    private static final long serialVersionUID = 3;

    /* renamed from: d */
    public HashMap<C87915b, AbstractC34825n<?>> f307085d = null;

    /* renamed from: e */
    public HashMap<C87915b, AbstractC34825n<?>> f307086e = null;

    /* renamed from: f */
    public boolean f307087f = false;

    @Override // wj3.InterfaceC79590r
    /* renamed from: b */
    public AbstractC34825n<?> mo237494b(C34836y c34836y, C87921h c87921h, AbstractC34814c abstractC34814c, AbstractC34825n<Object> abstractC34825n, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n2) {
        return mo237496d(c34836y, c87921h, abstractC34814c);
    }

    @Override // wj3.InterfaceC79590r
    /* renamed from: c */
    public AbstractC34825n<?> mo237495c(C34836y c34836y, C87920g c87920g, AbstractC34814c abstractC34814c, AbstractC34825n<Object> abstractC34825n, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n2) {
        return mo237496d(c34836y, c87920g, abstractC34814c);
    }

    @Override // wj3.InterfaceC79590r.a, wj3.InterfaceC79590r
    /* renamed from: d */
    public AbstractC34825n<?> mo237496d(C34836y c34836y, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) {
        AbstractC34825n<?> abstractC34825nM237501i;
        AbstractC34825n<?> abstractC34825n;
        Class<?> clsM104054r = abstractC34821j.m104054r();
        C87915b c87915b = new C87915b(clsM104054r);
        if (clsM104054r.isInterface()) {
            HashMap<C87915b, AbstractC34825n<?>> map = this.f307086e;
            if (map != null && (abstractC34825n = map.get(c87915b)) != null) {
                return abstractC34825n;
            }
        } else {
            HashMap<C87915b, AbstractC34825n<?>> map2 = this.f307085d;
            if (map2 != null) {
                AbstractC34825n<?> abstractC34825n2 = map2.get(c87915b);
                if (abstractC34825n2 != null) {
                    return abstractC34825n2;
                }
                if (this.f307087f && abstractC34821j.m104024G()) {
                    c87915b.m276513b(Enum.class);
                    AbstractC34825n<?> abstractC34825n3 = this.f307085d.get(c87915b);
                    if (abstractC34825n3 != null) {
                        return abstractC34825n3;
                    }
                }
                for (Class<?> superclass = clsM104054r; superclass != null; superclass = superclass.getSuperclass()) {
                    c87915b.m276513b(superclass);
                    AbstractC34825n<?> abstractC34825n4 = this.f307085d.get(c87915b);
                    if (abstractC34825n4 != null) {
                        return abstractC34825n4;
                    }
                }
            }
        }
        if (this.f307086e == null) {
            return null;
        }
        AbstractC34825n<?> abstractC34825nM237501i2 = m237501i(clsM104054r, c87915b);
        if (abstractC34825nM237501i2 != null) {
            return abstractC34825nM237501i2;
        }
        if (clsM104054r.isInterface()) {
            return null;
        }
        do {
            clsM104054r = clsM104054r.getSuperclass();
            if (clsM104054r == null) {
                return null;
            }
            abstractC34825nM237501i = m237501i(clsM104054r, c87915b);
        } while (abstractC34825nM237501i == null);
        return abstractC34825nM237501i;
    }

    @Override // wj3.InterfaceC79590r
    /* renamed from: e */
    public AbstractC34825n<?> mo237497e(C34836y c34836y, C87914a c87914a, AbstractC34814c abstractC34814c, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n) {
        return mo237496d(c34836y, c87914a, abstractC34814c);
    }

    @Override // wj3.InterfaceC79590r
    /* renamed from: f */
    public AbstractC34825n<?> mo237498f(C34836y c34836y, C87917d c87917d, AbstractC34814c abstractC34814c, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n) {
        return mo237496d(c34836y, c87917d, abstractC34814c);
    }

    @Override // wj3.InterfaceC79590r
    /* renamed from: g */
    public AbstractC34825n<?> mo237499g(C34836y c34836y, C87918e c87918e, AbstractC34814c abstractC34814c, AbstractC68912h abstractC68912h, AbstractC34825n<Object> abstractC34825n) {
        return mo237496d(c34836y, c87918e, abstractC34814c);
    }

    /* renamed from: h */
    public void m237500h(Class<?> cls, AbstractC34825n<?> abstractC34825n) {
        C87915b c87915b = new C87915b(cls);
        if (cls.isInterface()) {
            if (this.f307086e == null) {
                this.f307086e = new HashMap<>();
            }
            this.f307086e.put(c87915b, abstractC34825n);
        } else {
            if (this.f307085d == null) {
                this.f307085d = new HashMap<>();
            }
            this.f307085d.put(c87915b, abstractC34825n);
            if (cls == Enum.class) {
                this.f307087f = true;
            }
        }
    }

    /* renamed from: i */
    public AbstractC34825n<?> m237501i(Class<?> cls, C87915b c87915b) {
        for (Class<?> cls2 : cls.getInterfaces()) {
            c87915b.m276513b(cls2);
            AbstractC34825n<?> abstractC34825n = this.f307086e.get(c87915b);
            if (abstractC34825n != null) {
                return abstractC34825n;
            }
            AbstractC34825n<?> abstractC34825nM237501i = m237501i(cls2, c87915b);
            if (abstractC34825nM237501i != null) {
                return abstractC34825nM237501i;
            }
        }
        return null;
    }

    /* renamed from: j */
    public <T> void m237502j(Class<? extends T> cls, AbstractC34825n<T> abstractC34825n) {
        m237500h(cls, abstractC34825n);
    }
}
