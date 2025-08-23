package mj3;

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
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import lj3.AbstractC44148u;
import lj3.InterfaceC44145r;
import pj3.AbstractC60351j;
import pj3.AbstractC60362t;
import pj3.C60353k;
import sj3.AbstractC68909e;

/* compiled from: SetterlessProperty.java */
/* renamed from: mj3.a0 */
/* loaded from: classes10.dex */
public final class C52345a0 extends AbstractC44148u {
    private static final long serialVersionUID = 1;

    /* renamed from: r */
    public final C60353k f209639r;

    /* renamed from: s */
    public final Method f209640s;

    public C52345a0(AbstractC60362t abstractC60362t, AbstractC34821j abstractC34821j, AbstractC68909e abstractC68909e, InterfaceC1256b interfaceC1256b, C60353k c60353k) {
        super(abstractC60362t, abstractC34821j, abstractC68909e, interfaceC1256b);
        this.f209639r = c60353k;
        this.f209640s = c60353k.mo188293b();
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: E */
    public final void mo138862E(Object obj, Object obj2) throws IOException {
        throw new UnsupportedOperationException("Should never call `set()` on setterless property ('" + getName() + "')");
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: F */
    public Object mo138863F(Object obj, Object obj2) throws IOException {
        mo138862E(obj, obj2);
        return obj;
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: K */
    public AbstractC44148u mo138864K(C34834w c34834w) {
        return new C52345a0(this, c34834w);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: L */
    public AbstractC44148u mo138865L(InterfaceC44145r interfaceC44145r) {
        return new C52345a0(this, this.f177024j, interfaceC44145r);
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
        return new C52345a0(this, abstractC34822k, interfaceC44145r);
    }

    @Override // lj3.AbstractC44148u, ij3.InterfaceC34815d
    /* renamed from: a */
    public AbstractC60351j mo103893a() {
        return this.f209639r;
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: m */
    public final void mo138870m(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_NULL)) {
            return;
        }
        if (this.f177025k != null) {
            abstractC34818g.mo103769q(getType(), String.format("Problem deserializing 'setterless' property (\"%s\"): no way to handle typed deser with setterless yet", getName()));
        }
        try {
            Object objInvoke = this.f209640s.invoke(obj, null);
            if (objInvoke == null) {
                abstractC34818g.mo103769q(getType(), String.format("Problem deserializing 'setterless' property '%s': get method returned null", getName()));
            }
            this.f177024j.deserialize(abstractC6657h, abstractC34818g, objInvoke);
        } catch (Exception e14) {
            m138936e(abstractC6657h, e14);
        }
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: n */
    public Object mo138871n(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        mo138870m(abstractC6657h, abstractC34818g, obj);
        return obj;
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: p */
    public void mo138872p(C34817f c34817f) throws SecurityException {
        this.f209639r.m188478i(c34817f.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    public C52345a0(C52345a0 c52345a0, AbstractC34822k<?> abstractC34822k, InterfaceC44145r interfaceC44145r) {
        super(c52345a0, abstractC34822k, interfaceC44145r);
        this.f209639r = c52345a0.f209639r;
        this.f209640s = c52345a0.f209640s;
    }

    public C52345a0(C52345a0 c52345a0, C34834w c34834w) {
        super(c52345a0, c34834w);
        this.f209639r = c52345a0.f209639r;
        this.f209640s = c52345a0.f209640s;
    }
}
