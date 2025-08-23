package mj3;

import ak3.C1263h;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import lj3.AbstractC44148u;
import pj3.C60343f;
import sj3.AbstractC68909e;

/* compiled from: InnerClassProperty.java */
/* renamed from: mj3.j */
/* loaded from: classes10.dex */
public final class C52358j extends AbstractC44148u.a {
    private static final long serialVersionUID = 1;

    /* renamed from: s */
    public final transient Constructor<?> f209692s;

    /* renamed from: t */
    public C60343f f209693t;

    public C52358j(AbstractC44148u abstractC44148u, Constructor<?> constructor) {
        super(abstractC44148u);
        this.f209692s = constructor;
    }

    @Override // lj3.AbstractC44148u.a
    /* renamed from: P */
    public AbstractC44148u mo138951P(AbstractC44148u abstractC44148u) {
        return abstractC44148u == this.f177031r ? this : new C52358j(abstractC44148u, this.f209692s);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: m */
    public void mo138870m(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IllegalAccessException, InstantiationException, IOException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        Object objDeserializeWithType;
        if (abstractC6657h.mo28929g() == EnumC6659j.VALUE_NULL) {
            objDeserializeWithType = this.f177024j.getNullValue(abstractC34818g);
        } else {
            AbstractC68909e abstractC68909e = this.f177025k;
            if (abstractC68909e != null) {
                objDeserializeWithType = this.f177024j.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
            } else {
                try {
                    objNewInstance = this.f209692s.newInstance(obj);
                } catch (Exception e14) {
                    C1263h.m3905m0(e14, String.format("Failed to instantiate class %s, problem: %s", this.f209692s.getDeclaringClass().getName(), e14.getMessage()));
                    objNewInstance = null;
                }
                this.f177024j.deserialize(abstractC6657h, abstractC34818g, objNewInstance);
                objDeserializeWithType = objNewInstance;
            }
        }
        mo138862E(obj, objDeserializeWithType);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: n */
    public Object mo138871n(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IOException {
        return mo138863F(obj, m138940j(abstractC6657h, abstractC34818g));
    }

    public Object readResolve() {
        return new C52358j(this, this.f209693t);
    }

    public Object writeReplace() {
        return this.f209693t == null ? new C52358j(this, new C60343f(null, this.f209692s, null, null)) : this;
    }

    public C52358j(AbstractC44148u abstractC44148u, C60343f c60343f) {
        super(abstractC44148u);
        this.f209693t = c60343f;
        Constructor<?> constructorMo188293b = c60343f == null ? null : c60343f.mo188293b();
        this.f209692s = constructorMo188293b;
        if (constructorMo188293b == null) {
            throw new IllegalArgumentException("Missing constructor (broken JDK (de)serialization?)");
        }
    }
}
