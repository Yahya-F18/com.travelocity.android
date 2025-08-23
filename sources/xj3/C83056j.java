package xj3;

import aj3.AbstractC1147k0;
import aj3.AbstractC1153n0;
import pj3.C60338c0;
import wj3.C79575c;

/* compiled from: PropertyBasedObjectIdGenerator.java */
/* renamed from: xj3.j */
/* loaded from: classes10.dex */
public class C83056j extends AbstractC1153n0 {
    private static final long serialVersionUID = 1;

    /* renamed from: e */
    public final C79575c f342747e;

    public C83056j(C60338c0 c60338c0, C79575c c79575c) {
        this(c60338c0.m188306f(), c79575c);
    }

    @Override // aj3.AbstractC1153n0, aj3.AbstractC1149l0, aj3.AbstractC1147k0
    /* renamed from: a */
    public boolean mo3670a(AbstractC1147k0<?> abstractC1147k0) {
        if (abstractC1147k0.getClass() == getClass()) {
            C83056j c83056j = (C83056j) abstractC1147k0;
            if (c83056j.mo3673d() == this.f5926d && c83056j.f342747e == this.f342747e) {
                return true;
            }
        }
        return false;
    }

    @Override // aj3.AbstractC1147k0
    /* renamed from: b */
    public AbstractC1147k0<Object> mo3671b(Class<?> cls) {
        return cls == this.f5926d ? this : new C83056j(cls, this.f342747e);
    }

    @Override // aj3.AbstractC1147k0
    /* renamed from: c */
    public Object mo3672c(Object obj) {
        try {
            return this.f342747e.m250804o(obj);
        } catch (RuntimeException e14) {
            throw e14;
        } catch (Exception e15) {
            throw new IllegalStateException("Problem accessing property '" + this.f342747e.getName() + "': " + e15.getMessage(), e15);
        }
    }

    @Override // aj3.AbstractC1147k0
    /* renamed from: f */
    public AbstractC1147k0.a mo3675f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new AbstractC1147k0.a(getClass(), this.f5926d, obj);
    }

    public C83056j(Class<?> cls, C79575c c79575c) {
        super(cls);
        this.f342747e = c79575c;
    }

    @Override // aj3.AbstractC1147k0
    /* renamed from: h */
    public AbstractC1147k0<Object> mo3677h(Object obj) {
        return this;
    }
}
