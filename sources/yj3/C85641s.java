package yj3;

import aj3.InterfaceC1135e0;
import bj3.AbstractC6655f;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.type.C18756c;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.RuntimeJsonMappingException;
import ij3.AbstractC34812a0;
import ij3.AbstractC34821j;
import ij3.AbstractC34825n;
import ij3.EnumC34827p;
import ij3.InterfaceC34815d;
import java.io.IOException;
import jj3.InterfaceC37005a;
import pj3.AbstractC60351j;
import sj3.AbstractC68912h;
import wj3.InterfaceC79581i;
import xj3.AbstractC83057k;

/* compiled from: JsonValueSerializer.java */
@InterfaceC37005a
/* renamed from: yj3.s */
/* loaded from: classes10.dex */
public class C85641s extends AbstractC85625j0<Object> implements InterfaceC79581i {

    /* renamed from: f */
    public final AbstractC60351j f353217f;

    /* renamed from: g */
    public final AbstractC68912h f353218g;

    /* renamed from: h */
    public final AbstractC34825n<Object> f353219h;

    /* renamed from: i */
    public final InterfaceC34815d f353220i;

    /* renamed from: j */
    public final AbstractC34821j f353221j;

    /* renamed from: k */
    public final boolean f353222k;

    /* renamed from: l */
    public transient AbstractC83057k f353223l;

    /* compiled from: JsonValueSerializer.java */
    /* renamed from: yj3.s$a */
    public static class a extends AbstractC68912h {

        /* renamed from: a */
        public final AbstractC68912h f353224a;

        /* renamed from: b */
        public final Object f353225b;

        public a(AbstractC68912h abstractC68912h, Object obj) {
            this.f353224a = abstractC68912h;
            this.f353225b = obj;
        }

        @Override // sj3.AbstractC68912h
        /* renamed from: a */
        public AbstractC68912h mo215319a(InterfaceC34815d interfaceC34815d) {
            throw new UnsupportedOperationException();
        }

        @Override // sj3.AbstractC68912h
        /* renamed from: b */
        public String mo215320b() {
            return this.f353224a.mo215320b();
        }

        @Override // sj3.AbstractC68912h
        /* renamed from: c */
        public InterfaceC1135e0.a mo215321c() {
            return this.f353224a.mo215321c();
        }

        @Override // sj3.AbstractC68912h
        /* renamed from: g */
        public C18756c mo215325g(AbstractC6655f abstractC6655f, C18756c c18756c) throws IOException {
            c18756c.f61043a = this.f353225b;
            return this.f353224a.mo215325g(abstractC6655f, c18756c);
        }

        @Override // sj3.AbstractC68912h
        /* renamed from: h */
        public C18756c mo215326h(AbstractC6655f abstractC6655f, C18756c c18756c) throws IOException {
            return this.f353224a.mo215326h(abstractC6655f, c18756c);
        }
    }

    public C85641s(AbstractC60351j abstractC60351j, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n) {
        super(abstractC60351j.mo188297f());
        this.f353217f = abstractC60351j;
        this.f353221j = abstractC60351j.mo188297f();
        this.f353218g = abstractC68912h;
        this.f353219h = abstractC34825n;
        this.f353220i = null;
        this.f353222k = true;
        this.f353223l = AbstractC83057k.m262241c();
    }

    /* renamed from: x */
    public static final Class<Object> m269031x(Class<?> cls) {
        return cls == null ? Object.class : cls;
    }

    @Override // wj3.InterfaceC79581i
    /* renamed from: a */
    public AbstractC34825n<?> mo74321a(AbstractC34812a0 abstractC34812a0, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        AbstractC68912h abstractC68912hMo215319a = this.f353218g;
        if (abstractC68912hMo215319a != null) {
            abstractC68912hMo215319a = abstractC68912hMo215319a.mo215319a(interfaceC34815d);
        }
        AbstractC34825n<?> abstractC34825n = this.f353219h;
        if (abstractC34825n != null) {
            return m269034z(interfaceC34815d, abstractC68912hMo215319a, abstractC34812a0.m103759j0(abstractC34825n, interfaceC34815d), this.f353222k);
        }
        if (!abstractC34812a0.m103766n0(EnumC34827p.USE_STATIC_TYPING) && !this.f353221j.m104025H()) {
            return interfaceC34815d != this.f353220i ? m269034z(interfaceC34815d, abstractC68912hMo215319a, abstractC34825n, this.f353222k) : this;
        }
        AbstractC34825n<Object> abstractC34825nM103739P = abstractC34812a0.m103739P(this.f353221j, interfaceC34815d);
        return m269034z(interfaceC34815d, abstractC68912hMo215319a, abstractC34825nM103739P, m269033y(this.f353221j.m104054r(), abstractC34825nM103739P));
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: d */
    public boolean mo104079d(AbstractC34812a0 abstractC34812a0, Object obj) throws UnsupportedOperationException, IllegalArgumentException {
        Object objMo188379o = this.f353217f.mo188379o(obj);
        if (objMo188379o == null) {
            return true;
        }
        AbstractC34825n<Object> abstractC34825nM269032w = this.f353219h;
        if (abstractC34825nM269032w == null) {
            try {
                abstractC34825nM269032w = m269032w(abstractC34812a0, objMo188379o.getClass());
            } catch (JsonMappingException e14) {
                throw new RuntimeJsonMappingException(e14);
            }
        }
        return abstractC34825nM269032w.mo104079d(abstractC34812a0, objMo188379o);
    }

    @Override // yj3.AbstractC85625j0, ij3.AbstractC34825n
    /* renamed from: f */
    public void mo74322f(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException, IllegalArgumentException {
        Object objMo188379o;
        try {
            objMo188379o = this.f353217f.mo188379o(obj);
        } catch (Exception e14) {
            m268995v(abstractC34812a0, e14, obj, this.f353217f.mo188295d() + "()");
            objMo188379o = null;
        }
        if (objMo188379o == null) {
            abstractC34812a0.m103730G(abstractC6655f);
            return;
        }
        AbstractC34825n<Object> abstractC34825nM269032w = this.f353219h;
        if (abstractC34825nM269032w == null) {
            abstractC34825nM269032w = m269032w(abstractC34812a0, objMo188379o.getClass());
        }
        AbstractC68912h abstractC68912h = this.f353218g;
        if (abstractC68912h != null) {
            abstractC34825nM269032w.mo74331g(objMo188379o, abstractC6655f, abstractC34812a0, abstractC68912h);
        } else {
            abstractC34825nM269032w.mo74322f(objMo188379o, abstractC6655f, abstractC34812a0);
        }
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: g */
    public void mo74331g(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0, AbstractC68912h abstractC68912h) throws IOException, IllegalArgumentException {
        Object objMo188379o;
        try {
            objMo188379o = this.f353217f.mo188379o(obj);
        } catch (Exception e14) {
            m268995v(abstractC34812a0, e14, obj, this.f353217f.mo188295d() + "()");
            objMo188379o = null;
        }
        if (objMo188379o == null) {
            abstractC34812a0.m103730G(abstractC6655f);
            return;
        }
        AbstractC34825n<Object> abstractC34825nM269032w = this.f353219h;
        if (abstractC34825nM269032w == null) {
            abstractC34825nM269032w = m269032w(abstractC34812a0, objMo188379o.getClass());
        } else if (this.f353222k) {
            C18756c c18756cMo215325g = abstractC68912h.mo215325g(abstractC6655f, abstractC68912h.m215322d(obj, EnumC6659j.VALUE_STRING));
            abstractC34825nM269032w.mo74322f(objMo188379o, abstractC6655f, abstractC34812a0);
            abstractC68912h.mo215326h(abstractC6655f, c18756cMo215325g);
            return;
        }
        abstractC34825nM269032w.mo74331g(objMo188379o, abstractC6655f, abstractC34812a0, new a(abstractC68912h, obj));
    }

    public String toString() {
        return "(@JsonValue serializer for method " + this.f353217f.mo188377l() + "#" + this.f353217f.mo188295d() + ")";
    }

    /* renamed from: w */
    public AbstractC34825n<Object> m269032w(AbstractC34812a0 abstractC34812a0, Class<?> cls) throws JsonMappingException, IllegalArgumentException {
        AbstractC34825n<Object> abstractC34825nMo262250j = this.f353223l.mo262250j(cls);
        if (abstractC34825nMo262250j != null) {
            return abstractC34825nMo262250j;
        }
        if (!this.f353221j.mo104060x()) {
            AbstractC34825n<Object> abstractC34825nM103740Q = abstractC34812a0.m103740Q(cls, this.f353220i);
            this.f353223l = this.f353223l.m262243b(cls, abstractC34825nM103740Q).f342757b;
            return abstractC34825nM103740Q;
        }
        AbstractC34821j abstractC34821jM103726C = abstractC34812a0.m103726C(this.f353221j, cls);
        AbstractC34825n<Object> abstractC34825nM103739P = abstractC34812a0.m103739P(abstractC34821jM103726C, this.f353220i);
        this.f353223l = this.f353223l.m262242a(abstractC34821jM103726C, abstractC34825nM103739P).f342757b;
        return abstractC34825nM103739P;
    }

    /* renamed from: y */
    public boolean m269033y(Class<?> cls, AbstractC34825n<?> abstractC34825n) {
        if (cls.isPrimitive()) {
            if (cls != Integer.TYPE && cls != Boolean.TYPE && cls != Double.TYPE) {
                return false;
            }
        } else if (cls != String.class && cls != Integer.class && cls != Boolean.class && cls != Double.class) {
            return false;
        }
        return m268993t(abstractC34825n);
    }

    /* renamed from: z */
    public C85641s m269034z(InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, boolean z14) {
        return (this.f353220i == interfaceC34815d && this.f353218g == abstractC68912h && this.f353219h == abstractC34825n && z14 == this.f353222k) ? this : new C85641s(this, interfaceC34815d, abstractC68912h, abstractC34825n, z14);
    }

    public C85641s(C85641s c85641s, InterfaceC34815d interfaceC34815d, AbstractC68912h abstractC68912h, AbstractC34825n<?> abstractC34825n, boolean z14) {
        super(m269031x(c85641s.mo104078c()));
        this.f353217f = c85641s.f353217f;
        this.f353221j = c85641s.f353221j;
        this.f353218g = abstractC68912h;
        this.f353219h = abstractC34825n;
        this.f353220i = interfaceC34815d;
        this.f353222k = z14;
        this.f353223l = AbstractC83057k.m262241c();
    }
}
