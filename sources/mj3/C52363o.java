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

/* compiled from: MethodProperty.java */
/* renamed from: mj3.o */
/* loaded from: classes10.dex */
public final class C52363o extends AbstractC44148u {
    private static final long serialVersionUID = 1;

    /* renamed from: r */
    public final C60353k f209704r;

    /* renamed from: s */
    public final transient Method f209705s;

    /* renamed from: t */
    public final boolean f209706t;

    public C52363o(AbstractC60362t abstractC60362t, AbstractC34821j abstractC34821j, AbstractC68909e abstractC68909e, InterfaceC1256b interfaceC1256b, C60353k c60353k) {
        super(abstractC60362t, abstractC34821j, abstractC68909e, interfaceC1256b);
        this.f209704r = c60353k;
        this.f209705s = c60353k.mo188293b();
        this.f209706t = C52365q.m164704b(this.f177026l);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: E */
    public final void mo138862E(Object obj, Object obj2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f209705s.invoke(obj, obj2);
        } catch (Exception e14) {
            m138938g(e14, obj2);
        }
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: F */
    public Object mo138863F(Object obj, Object obj2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objInvoke = this.f209705s.invoke(obj, obj2);
            return objInvoke == null ? obj : objInvoke;
        } catch (Exception e14) {
            this.m138938g(e14, obj2);
            return null;
        }
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: K */
    public AbstractC44148u mo138864K(C34834w c34834w) {
        return new C52363o(this, c34834w);
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: L */
    public AbstractC44148u mo138865L(InterfaceC44145r interfaceC44145r) {
        return new C52363o(this, this.f177024j, interfaceC44145r);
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
        return new C52363o(this, abstractC34822k, interfaceC44145r);
    }

    @Override // lj3.AbstractC44148u, ij3.InterfaceC34815d
    /* renamed from: a */
    public AbstractC60351j mo103893a() {
        return this.f209704r;
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: m */
    public void mo138870m(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Object objDeserializeWithType;
        if (!abstractC6657h.mo28923b1(EnumC6659j.VALUE_NULL)) {
            AbstractC68909e abstractC68909e = this.f177025k;
            if (abstractC68909e == null) {
                Object objDeserialize = this.f177024j.deserialize(abstractC6657h, abstractC34818g);
                if (objDeserialize != null) {
                    objDeserializeWithType = objDeserialize;
                } else if (this.f209706t) {
                    return;
                } else {
                    objDeserializeWithType = this.f177026l.getNullValue(abstractC34818g);
                }
            } else {
                objDeserializeWithType = this.f177024j.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e);
            }
        } else if (this.f209706t) {
            return;
        } else {
            objDeserializeWithType = this.f177026l.getNullValue(abstractC34818g);
        }
        try {
            this.f209705s.invoke(obj, objDeserializeWithType);
        } catch (Exception e14) {
            m138937f(abstractC6657h, e14, objDeserializeWithType);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0041 A[RETURN] */
    @Override // lj3.AbstractC44148u
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo138871n(bj3.AbstractC6657h r3, ij3.AbstractC34818g r4, java.lang.Object r5) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r2 = this;
            bj3.j r0 = bj3.EnumC6659j.VALUE_NULL
            boolean r0 = r3.mo28923b1(r0)
            if (r0 == 0) goto L14
            boolean r0 = r2.f209706t
            if (r0 == 0) goto Ld
            goto L40
        Ld:
            lj3.r r0 = r2.f177026l
            java.lang.Object r4 = r0.getNullValue(r4)
            goto L34
        L14:
            sj3.e r0 = r2.f177025k
            if (r0 != 0) goto L2e
            ij3.k<java.lang.Object> r0 = r2.f177024j
            java.lang.Object r0 = r0.deserialize(r3, r4)
            if (r0 != 0) goto L2c
            boolean r0 = r2.f209706t
            if (r0 == 0) goto L25
            goto L40
        L25:
            lj3.r r0 = r2.f177026l
            java.lang.Object r4 = r0.getNullValue(r4)
            goto L34
        L2c:
            r4 = r0
            goto L34
        L2e:
            ij3.k<java.lang.Object> r1 = r2.f177024j
            java.lang.Object r4 = r1.deserializeWithType(r3, r4, r0)
        L34:
            java.lang.reflect.Method r0 = r2.f209705s     // Catch: java.lang.Exception -> L42
            java.lang.Object[] r1 = new java.lang.Object[]{r4}     // Catch: java.lang.Exception -> L42
            java.lang.Object r2 = r0.invoke(r5, r1)     // Catch: java.lang.Exception -> L42
            if (r2 != 0) goto L41
        L40:
            return r5
        L41:
            return r2
        L42:
            r5 = move-exception
            r2.m138937f(r3, r5, r4)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: mj3.C52363o.mo138871n(bj3.h, ij3.g, java.lang.Object):java.lang.Object");
    }

    @Override // lj3.AbstractC44148u
    /* renamed from: p */
    public void mo138872p(C34817f c34817f) throws SecurityException {
        this.f209704r.m188478i(c34817f.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    public Object readResolve() {
        return new C52363o(this, this.f209704r.mo188293b());
    }

    public C52363o(C52363o c52363o, AbstractC34822k<?> abstractC34822k, InterfaceC44145r interfaceC44145r) {
        super(c52363o, abstractC34822k, interfaceC44145r);
        this.f209704r = c52363o.f209704r;
        this.f209705s = c52363o.f209705s;
        this.f209706t = C52365q.m164704b(interfaceC44145r);
    }

    public C52363o(C52363o c52363o, C34834w c34834w) {
        super(c52363o, c34834w);
        this.f209704r = c52363o.f209704r;
        this.f209705s = c52363o.f209705s;
        this.f209706t = c52363o.f209706t;
    }

    public C52363o(C52363o c52363o, Method method) {
        super(c52363o);
        this.f209704r = c52363o.f209704r;
        this.f209705s = method;
        this.f209706t = c52363o.f209706t;
    }
}
