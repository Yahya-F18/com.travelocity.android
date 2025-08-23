package mj3;

import ak3.C1263h;
import ak3.InterfaceC1256b;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.C34834w;
import ij3.EnumC34827p;
import java.io.IOException;
import java.lang.reflect.Field;
import lj3.AbstractC44148u;
import lj3.InterfaceC44145r;
import pj3.AbstractC60351j;
import pj3.AbstractC60362t;
import pj3.C60347h;
import sj3.AbstractC68909e;

/* compiled from: FieldProperty.java */
/* renamed from: mj3.i */
/* loaded from: classes10.dex */
public final class C52357i extends AbstractC44148u {
    private static final long serialVersionUID = 1;

    /* renamed from: r */
    public final C60347h f209689r;

    /* renamed from: s */
    public final transient Field f209690s;

    /* renamed from: t */
    public final boolean f209691t;

    public C52357i(AbstractC60362t abstractC60362t, AbstractC34821j abstractC34821j, AbstractC68909e abstractC68909e, InterfaceC1256b interfaceC1256b, C60347h c60347h) {
        super(abstractC60362t, abstractC34821j, abstractC68909e, interfaceC1256b);
        this.f209689r = c60347h;
        this.f209690s = c60347h.mo188293b();
        this.f209691t = C52365q.m164704b(this.f177026l);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: E */
    public void mo138862E(Object obj, Object obj2) throws IllegalAccessException, IOException, IllegalArgumentException {
        try {
            this.f209690s.set(obj, obj2);
        } catch (Exception e14) {
            m138938g(e14, obj2);
        }
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: F */
    public Object mo138863F(Object obj, Object obj2) throws IllegalAccessException, IOException, IllegalArgumentException {
        try {
            this.f209690s.set(obj, obj2);
            return obj;
        } catch (Exception e14) {
            m138938g(e14, obj2);
            return obj;
        }
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: K */
    public AbstractC44148u mo138864K(C34834w c34834w) {
        return new C52357i(this, c34834w);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: L */
    public AbstractC44148u mo138865L(InterfaceC44145r interfaceC44145r) {
        return new C52357i(this, this.f177024j, interfaceC44145r);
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
        return new C52357i(this, abstractC34822k, interfaceC44145r);
    }

    @Override // lj3.AbstractC44148u, ij3.InterfaceC34815d
    /* renamed from: a */
    public AbstractC60351j mo103893a() {
        return this.f209689r;
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: m */
    public void mo138870m(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
        Object objDeserializeWithType;
        if (!abstractC6657h.mo28923b1(EnumC6659j.VALUE_NULL)) {
            AbstractC68909e abstractC68909e = this.f177025k;
            if (abstractC68909e == null) {
                Object objDeserialize = this.f177024j.deserialize(abstractC6657h, abstractC34818g);
                if (objDeserialize != null) {
                    objDeserializeWithType = objDeserialize;
                } else if (this.f209691t) {
                    return;
                } else {
                    objDeserializeWithType = this.f177026l.getNullValue(abstractC34818g);
                }
            } else {
                objDeserializeWithType = this.f177024j.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
            }
        } else if (this.f209691t) {
            return;
        } else {
            objDeserializeWithType = this.f177026l.getNullValue(abstractC34818g);
        }
        try {
            this.f209690s.set(obj, objDeserializeWithType);
        } catch (Exception e14) {
            m138937f(abstractC6657h, e14, objDeserializeWithType);
        }
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: n */
    public Object mo138871n(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
        Object objDeserializeWithType;
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_NULL)) {
            if (!this.f209691t) {
                objDeserializeWithType = this.f177026l.getNullValue(abstractC34818g);
                try {
                    this.f209690s.set(obj, objDeserializeWithType);
                    return obj;
                } catch (Exception e14) {
                    m138937f(abstractC6657h, e14, objDeserializeWithType);
                    return obj;
                }
            }
            return obj;
        }
        AbstractC68909e abstractC68909e = this.f177025k;
        if (abstractC68909e == null) {
            Object objDeserialize = this.f177024j.deserialize(abstractC6657h, abstractC34818g);
            if (objDeserialize == null) {
                if (!this.f209691t) {
                    objDeserializeWithType = this.f177026l.getNullValue(abstractC34818g);
                }
                return obj;
            }
            objDeserializeWithType = objDeserialize;
        } else {
            objDeserializeWithType = this.f177024j.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
        }
        this.f209690s.set(obj, objDeserializeWithType);
        return obj;
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: p */
    public void mo138872p(C34817f c34817f) throws SecurityException {
        C1263h.m3892g(this.f209690s, c34817f.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    public Object readResolve() {
        return new C52357i(this);
    }

    public C52357i(C52357i c52357i, AbstractC34822k<?> abstractC34822k, InterfaceC44145r interfaceC44145r) {
        super(c52357i, abstractC34822k, interfaceC44145r);
        this.f209689r = c52357i.f209689r;
        this.f209690s = c52357i.f209690s;
        this.f209691t = C52365q.m164704b(interfaceC44145r);
    }

    public C52357i(C52357i c52357i, C34834w c34834w) {
        super(c52357i, c34834w);
        this.f209689r = c52357i.f209689r;
        this.f209690s = c52357i.f209690s;
        this.f209691t = c52357i.f209691t;
    }

    public C52357i(C52357i c52357i) {
        super(c52357i);
        C60347h c60347h = c52357i.f209689r;
        this.f209689r = c60347h;
        Field fieldMo188293b = c60347h.mo188293b();
        if (fieldMo188293b != null) {
            this.f209690s = fieldMo188293b;
            this.f209691t = c52357i.f209691t;
            return;
        }
        throw new IllegalArgumentException("Missing field (broken JDK (de)serialization?)");
    }
}
