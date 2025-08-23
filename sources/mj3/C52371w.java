package mj3;

import aj3.AbstractC1147k0;
import aj3.AbstractC1153n0;

/* compiled from: PropertyBasedObjectIdGenerator.java */
/* renamed from: mj3.w */
/* loaded from: classes10.dex */
public class C52371w extends AbstractC1153n0 {
    private static final long serialVersionUID = 1;

    public C52371w(Class<?> cls) {
        super(cls);
    }

    @Override // aj3.AbstractC1147k0
    /* renamed from: b */
    public AbstractC1147k0<Object> mo3671b(Class<?> cls) {
        return cls == this.f5926d ? this : new C52371w(cls);
    }

    @Override // aj3.AbstractC1147k0
    /* renamed from: c */
    public Object mo3672c(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // aj3.AbstractC1147k0
    /* renamed from: f */
    public AbstractC1147k0.a mo3675f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new AbstractC1147k0.a(getClass(), this.f5926d, obj);
    }

    @Override // aj3.AbstractC1147k0
    /* renamed from: h */
    public AbstractC1147k0<Object> mo3677h(Object obj) {
        return this;
    }
}
