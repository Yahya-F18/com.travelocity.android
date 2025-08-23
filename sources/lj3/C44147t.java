package lj3;

import ak3.C1263h;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.AbstractC34826o;
import ij3.C34817f;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import mj3.C52374z;
import pj3.AbstractC60351j;
import pj3.C60347h;
import pj3.C60353k;
import sj3.AbstractC68909e;

/* compiled from: SettableAnyProperty.java */
/* renamed from: lj3.t */
/* loaded from: classes10.dex */
public class C44147t implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final InterfaceC34815d f177009d;

    /* renamed from: e */
    public final AbstractC60351j f177010e;

    /* renamed from: f */
    public final boolean f177011f;

    /* renamed from: g */
    public final AbstractC34821j f177012g;

    /* renamed from: h */
    public AbstractC34822k<Object> f177013h;

    /* renamed from: i */
    public final AbstractC68909e f177014i;

    /* renamed from: j */
    public final AbstractC34826o f177015j;

    /* compiled from: SettableAnyProperty.java */
    /* renamed from: lj3.t$a */
    public static class a extends C52374z.a {

        /* renamed from: c */
        public final C44147t f177016c;

        /* renamed from: d */
        public final Object f177017d;

        /* renamed from: e */
        public final String f177018e;

        public a(C44147t c44147t, UnresolvedForwardReference unresolvedForwardReference, Class<?> cls, Object obj, String str) {
            super(unresolvedForwardReference, cls);
            this.f177016c = c44147t;
            this.f177017d = obj;
            this.f177018e = str;
        }

        @Override // mj3.C52374z.a
        /* renamed from: c */
        public void mo138762c(Object obj, Object obj2) throws IOException {
            if (m164744d(obj)) {
                this.f177016c.m138928i(this.f177017d, this.f177018e, obj2);
                return;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj.toString() + "] that wasn't previously registered.");
        }
    }

    public C44147t(InterfaceC34815d interfaceC34815d, AbstractC60351j abstractC60351j, AbstractC34821j abstractC34821j, AbstractC34826o abstractC34826o, AbstractC34822k<Object> abstractC34822k, AbstractC68909e abstractC68909e) {
        this.f177009d = interfaceC34815d;
        this.f177010e = abstractC60351j;
        this.f177012g = abstractC34821j;
        this.f177013h = abstractC34822k;
        this.f177014i = abstractC68909e;
        this.f177015j = abstractC34826o;
        this.f177011f = abstractC60351j instanceof C60347h;
    }

    /* renamed from: a */
    public void m138920a(Exception exc, Object obj, Object obj2) throws IOException {
        if (!(exc instanceof IllegalArgumentException)) {
            C1263h.m3897i0(exc);
            C1263h.m3899j0(exc);
            Throwable thM3859F = C1263h.m3859F(exc);
            throw new JsonMappingException((Closeable) null, C1263h.m3908o(thM3859F), thM3859F);
        }
        String strM3894h = C1263h.m3894h(obj2);
        StringBuilder sb4 = new StringBuilder("Problem deserializing \"any\" property '");
        sb4.append(obj);
        sb4.append("' of class " + m138924e() + " (expected type: ");
        sb4.append(this.f177012g);
        sb4.append("; actual type: ");
        sb4.append(strM3894h);
        sb4.append(")");
        String strM3908o = C1263h.m3908o(exc);
        if (strM3908o != null) {
            sb4.append(", problem: ");
            sb4.append(strM3908o);
        } else {
            sb4.append(" (no error message provided)");
        }
        throw new JsonMappingException((Closeable) null, sb4.toString(), exc);
    }

    /* renamed from: b */
    public Object m138921b(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_NULL)) {
            return this.f177013h.getNullValue(abstractC34818g);
        }
        AbstractC68909e abstractC68909e = this.f177014i;
        return abstractC68909e != null ? this.f177013h.deserializeWithType(abstractC6657h, abstractC34818g, abstractC68909e) : this.f177013h.deserialize(abstractC6657h, abstractC34818g);
    }

    /* renamed from: c */
    public final void m138922c(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj, String str) throws IOException {
        try {
            AbstractC34826o abstractC34826o = this.f177015j;
            m138928i(obj, abstractC34826o == null ? str : abstractC34826o.mo65110a(str, abstractC34818g), m138921b(abstractC6657h, abstractC34818g));
        } catch (UnresolvedForwardReference e14) {
            if (this.f177013h.getObjectIdReader() == null) {
                throw JsonMappingException.m49476l(abstractC6657h, "Unresolved forward reference but no identity info.", e14);
            }
            e14.m49489v().m164734a(new a(this, e14, this.f177012g.m104054r(), obj, str));
        }
    }

    /* renamed from: d */
    public void m138923d(C34817f c34817f) throws SecurityException {
        this.f177010e.m188478i(c34817f.m121989F(EnumC34827p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    /* renamed from: e */
    public final String m138924e() {
        return this.f177010e.mo188377l().getName();
    }

    /* renamed from: f */
    public InterfaceC34815d m138925f() {
        return this.f177009d;
    }

    /* renamed from: g */
    public AbstractC34821j m138926g() {
        return this.f177012g;
    }

    /* renamed from: h */
    public boolean m138927h() {
        return this.f177013h != null;
    }

    /* renamed from: i */
    public void m138928i(Object obj, Object obj2, Object obj3) throws IOException {
        try {
            if (!this.f177011f) {
                ((C60353k) this.f177010e).m188509A(obj, obj2, obj3);
                return;
            }
            Map map = (Map) ((C60347h) this.f177010e).mo188379o(obj);
            if (map != null) {
                map.put(obj2, obj3);
            }
        } catch (Exception e14) {
            m138920a(e14, obj2, obj3);
        }
    }

    /* renamed from: j */
    public C44147t m138929j(AbstractC34822k<Object> abstractC34822k) {
        return new C44147t(this.f177009d, this.f177010e, this.f177012g, this.f177015j, abstractC34822k, this.f177014i);
    }

    public Object readResolve() {
        AbstractC60351j abstractC60351j = this.f177010e;
        if (abstractC60351j == null || abstractC60351j.mo188293b() == null) {
            throw new IllegalArgumentException("Missing method (broken JDK (de)serialization?)");
        }
        return this;
    }

    public String toString() {
        return "[any property on class " + m138924e() + "]";
    }
}
