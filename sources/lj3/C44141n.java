package lj3;

import aj3.InterfaceC1146k;
import ak3.C1263h;
import ak3.C1269n;
import ak3.InterfaceC1265j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34813b;
import ij3.AbstractC34814c;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import ij3.AbstractC34822k;
import ij3.AbstractC34823l;
import ij3.AbstractC34826o;
import ij3.C34817f;
import java.io.Serializable;
import java.util.HashMap;
import nj3.C55313a0;
import pj3.AbstractC60335b;
import zj3.C87914a;
import zj3.C87917d;
import zj3.C87918e;
import zj3.C87920g;
import zj3.C87921h;
import zj3.C87923j;

/* compiled from: DeserializerCache.java */
/* renamed from: lj3.n */
/* loaded from: classes10.dex */
public final class C44141n implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final C1269n<AbstractC34821j, AbstractC34822k<Object>> f177006d;

    /* renamed from: e */
    public final HashMap<AbstractC34821j, AbstractC34822k<Object>> f177007e;

    public C44141n() {
        this(2000);
    }

    /* renamed from: a */
    public AbstractC34822k<Object> m138895a(AbstractC34818g abstractC34818g, AbstractC44142o abstractC44142o, AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC34822k<Object> abstractC34822kM138897c;
        try {
            abstractC34822kM138897c = m138897c(abstractC34818g, abstractC44142o, abstractC34821j);
        } catch (IllegalArgumentException e14) {
            abstractC34818g.mo103769q(abstractC34821j, C1263h.m3908o(e14));
            abstractC34822kM138897c = null;
        }
        if (abstractC34822kM138897c == null) {
            return null;
        }
        boolean z14 = !m138902h(abstractC34821j) && abstractC34822kM138897c.isCachable();
        if (abstractC34822kM138897c instanceof InterfaceC44146s) {
            this.f177007e.put(abstractC34821j, abstractC34822kM138897c);
            ((InterfaceC44146s) abstractC34822kM138897c).mo138787b(abstractC34818g);
            this.f177007e.remove(abstractC34821j);
        }
        if (z14) {
            this.f177006d.m3966b(abstractC34821j, abstractC34822kM138897c);
        }
        return abstractC34822kM138897c;
    }

    /* renamed from: b */
    public AbstractC34822k<Object> m138896b(AbstractC34818g abstractC34818g, AbstractC44142o abstractC44142o, AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC34822k<Object> abstractC34822k;
        synchronized (this.f177007e) {
            try {
                AbstractC34822k<Object> abstractC34822kM138899e = m138899e(abstractC34821j);
                if (abstractC34822kM138899e != null) {
                    return abstractC34822kM138899e;
                }
                int size = this.f177007e.size();
                if (size > 0 && (abstractC34822k = this.f177007e.get(abstractC34821j)) != null) {
                    return abstractC34822k;
                }
                try {
                    return m138895a(abstractC34818g, abstractC44142o, abstractC34821j);
                } finally {
                    if (size == 0 && this.f177007e.size() > 0) {
                        this.f177007e.clear();
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: c */
    public AbstractC34822k<Object> m138897c(AbstractC34818g abstractC34818g, AbstractC44142o abstractC44142o, AbstractC34821j abstractC34821j) throws JsonMappingException {
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        if (abstractC34821j.mo104018A() || abstractC34821j.mo104028K() || abstractC34821j.mo104020C()) {
            abstractC34821j = abstractC44142o.mo138712n(c34817fMo103761l, abstractC34821j);
        }
        AbstractC34814c abstractC34814cM103926o0 = c34817fMo103761l.m103926o0(abstractC34821j);
        AbstractC34822k<Object> abstractC34822kM138906m = m138906m(abstractC34818g, abstractC34814cM103926o0.mo103885s());
        if (abstractC34822kM138906m != null) {
            return abstractC34822kM138906m;
        }
        AbstractC34821j abstractC34821jM138909p = m138909p(abstractC34818g, abstractC34814cM103926o0.mo103885s(), abstractC34821j);
        if (abstractC34821jM138909p != abstractC34821j) {
            abstractC34814cM103926o0 = c34817fMo103761l.m103926o0(abstractC34821jM138909p);
            abstractC34821j = abstractC34821jM138909p;
        }
        Class<?> clsMo103878l = abstractC34814cM103926o0.mo103878l();
        if (clsMo103878l != null) {
            return abstractC44142o.mo138831c(abstractC34818g, abstractC34821j, abstractC34814cM103926o0, clsMo103878l);
        }
        InterfaceC1265j<Object, Object> interfaceC1265jMo103872f = abstractC34814cM103926o0.mo103872f();
        if (interfaceC1265jMo103872f == null) {
            return m138898d(abstractC34818g, abstractC44142o, abstractC34821j, abstractC34814cM103926o0);
        }
        AbstractC34821j abstractC34821jMo3937b = interfaceC1265jMo103872f.mo3937b(abstractC34818g.mo103763m());
        if (!abstractC34821jMo3937b.m104062z(abstractC34821j.m104054r())) {
            abstractC34814cM103926o0 = c34817fMo103761l.m103926o0(abstractC34821jMo3937b);
        }
        return new C55313a0(interfaceC1265jMo103872f, abstractC34821jMo3937b, m138898d(abstractC34818g, abstractC44142o, abstractC34821jMo3937b, abstractC34814cM103926o0));
    }

    /* renamed from: d */
    public AbstractC34822k<?> m138898d(AbstractC34818g abstractC34818g, AbstractC44142o abstractC44142o, AbstractC34821j abstractC34821j, AbstractC34814c abstractC34814c) throws JsonMappingException {
        C34817f c34817fMo103761l = abstractC34818g.mo103761l();
        if (abstractC34821j.m104024G()) {
            return abstractC44142o.mo138699f(abstractC34818g, abstractC34821j, abstractC34814c);
        }
        if (abstractC34821j.mo104022E()) {
            if (abstractC34821j.mo104019B()) {
                return abstractC44142o.mo138691a(abstractC34818g, (C87914a) abstractC34821j, abstractC34814c);
            }
            if (abstractC34821j.mo104028K() && abstractC34814c.mo103873g(null).m3661i() != InterfaceC1146k.c.OBJECT) {
                C87920g c87920g = (C87920g) abstractC34821j;
                return c87920g instanceof C87921h ? abstractC44142o.mo138703h(abstractC34818g, (C87921h) c87920g, abstractC34814c) : abstractC44142o.mo138705i(abstractC34818g, c87920g, abstractC34814c);
            }
            if (abstractC34821j.mo104020C() && abstractC34814c.mo103873g(null).m3661i() != InterfaceC1146k.c.OBJECT) {
                C87917d c87917d = (C87917d) abstractC34821j;
                return c87917d instanceof C87918e ? abstractC44142o.mo138695d(abstractC34818g, (C87918e) c87917d, abstractC34814c) : abstractC44142o.mo138697e(abstractC34818g, c87917d, abstractC34814c);
            }
        }
        return abstractC34821j.mo49469b() ? abstractC44142o.mo138707j(abstractC34818g, (C87923j) abstractC34821j, abstractC34814c) : AbstractC34823l.class.isAssignableFrom(abstractC34821j.m104054r()) ? abstractC44142o.mo138710l(c34817fMo103761l, abstractC34821j, abstractC34814c) : abstractC44142o.mo138830b(abstractC34818g, abstractC34821j, abstractC34814c);
    }

    /* renamed from: e */
    public AbstractC34822k<Object> m138899e(AbstractC34821j abstractC34821j) {
        if (abstractC34821j == null) {
            throw new IllegalArgumentException("Null JavaType passed");
        }
        if (m138902h(abstractC34821j)) {
            return null;
        }
        return this.f177006d.get(abstractC34821j);
    }

    /* renamed from: f */
    public AbstractC34826o m138900f(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j) throws JsonMappingException {
        return (AbstractC34826o) abstractC34818g.mo103769q(abstractC34821j, "Cannot find a (Map) Key deserializer for type " + abstractC34821j);
    }

    /* renamed from: g */
    public AbstractC34822k<Object> m138901g(AbstractC34818g abstractC34818g, AbstractC34821j abstractC34821j) throws JsonMappingException {
        if (C1263h.m3864K(abstractC34821j.m104054r())) {
            return (AbstractC34822k) abstractC34818g.mo103769q(abstractC34821j, "Cannot find a Value deserializer for type " + abstractC34821j);
        }
        return (AbstractC34822k) abstractC34818g.mo103769q(abstractC34821j, "Cannot find a Value deserializer for abstract type " + abstractC34821j);
    }

    /* renamed from: h */
    public final boolean m138902h(AbstractC34821j abstractC34821j) {
        if (!abstractC34821j.mo104022E()) {
            return false;
        }
        AbstractC34821j abstractC34821jMo104048i = abstractC34821j.mo104048i();
        if (abstractC34821jMo104048i == null || (abstractC34821jMo104048i.m104058v() == null && abstractC34821jMo104048i.m104057u() == null)) {
            return abstractC34821j.mo104028K() && abstractC34821j.mo104053q().m104058v() != null;
        }
        return true;
    }

    /* renamed from: i */
    public final Class<?> m138903i(Object obj, String str, Class<?> cls) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Class) {
            Class<?> cls2 = (Class) obj;
            if (cls2 == cls || C1263h.m3863J(cls2)) {
                return null;
            }
            return cls2;
        }
        throw new IllegalStateException("AnnotationIntrospector." + str + "() returned value of type " + obj.getClass().getName() + ": expected type JsonSerializer or Class<JsonSerializer> instead");
    }

    /* renamed from: j */
    public InterfaceC1265j<Object, Object> m138904j(AbstractC34818g abstractC34818g, AbstractC60335b abstractC60335b) throws JsonMappingException {
        Object objMo103834m = abstractC34818g.m103964P().mo103834m(abstractC60335b);
        if (objMo103834m == null) {
            return null;
        }
        return abstractC34818g.m103907j(abstractC60335b, objMo103834m);
    }

    /* renamed from: l */
    public AbstractC34822k<Object> m138905l(AbstractC34818g abstractC34818g, AbstractC60335b abstractC60335b, AbstractC34822k<Object> abstractC34822k) throws JsonMappingException {
        InterfaceC1265j<Object, Object> interfaceC1265jM138904j = m138904j(abstractC34818g, abstractC60335b);
        return interfaceC1265jM138904j == null ? abstractC34822k : new C55313a0(interfaceC1265jM138904j, interfaceC1265jM138904j.mo3937b(abstractC34818g.mo103763m()), abstractC34822k);
    }

    /* renamed from: m */
    public AbstractC34822k<Object> m138906m(AbstractC34818g abstractC34818g, AbstractC60335b abstractC60335b) throws JsonMappingException {
        Object objMo103836n = abstractC34818g.m103964P().mo103836n(abstractC60335b);
        if (objMo103836n == null) {
            return null;
        }
        return m138905l(abstractC34818g, abstractC60335b, abstractC34818g.mo103940D(abstractC60335b, objMo103836n));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public AbstractC34826o m138907n(AbstractC34818g abstractC34818g, AbstractC44142o abstractC44142o, AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC34826o abstractC34826oMo138701g = abstractC44142o.mo138701g(abstractC34818g, abstractC34821j);
        if (abstractC34826oMo138701g == 0) {
            return m138900f(abstractC34818g, abstractC34821j);
        }
        if (abstractC34826oMo138701g instanceof InterfaceC44146s) {
            ((InterfaceC44146s) abstractC34826oMo138701g).mo138787b(abstractC34818g);
        }
        return abstractC34826oMo138701g;
    }

    /* renamed from: o */
    public AbstractC34822k<Object> m138908o(AbstractC34818g abstractC34818g, AbstractC44142o abstractC44142o, AbstractC34821j abstractC34821j) throws JsonMappingException {
        AbstractC34822k<Object> abstractC34822kM138899e = m138899e(abstractC34821j);
        if (abstractC34822kM138899e != null) {
            return abstractC34822kM138899e;
        }
        AbstractC34822k<Object> abstractC34822kM138896b = m138896b(abstractC34818g, abstractC44142o, abstractC34821j);
        return abstractC34822kM138896b == null ? m138901g(abstractC34818g, abstractC34821j) : abstractC34822kM138896b;
    }

    /* renamed from: p */
    public final AbstractC34821j m138909p(AbstractC34818g abstractC34818g, AbstractC60335b abstractC60335b, AbstractC34821j abstractC34821j) throws JsonMappingException {
        Object objMo103821f;
        AbstractC34822k<Object> abstractC34822kMo103940D;
        AbstractC34821j abstractC34821jMo104053q;
        Object objMo103851v;
        AbstractC34826o abstractC34826oMo104006v0;
        AbstractC34813b abstractC34813bM103964P = abstractC34818g.m103964P();
        if (abstractC34813bM103964P == null) {
            return abstractC34821j;
        }
        if (abstractC34821j.mo104028K() && (abstractC34821jMo104053q = abstractC34821j.mo104053q()) != null && abstractC34821jMo104053q.m104058v() == null && (objMo103851v = abstractC34813bM103964P.mo103851v(abstractC60335b)) != null && (abstractC34826oMo104006v0 = abstractC34818g.mo104006v0(abstractC60335b, objMo103851v)) != null) {
            abstractC34821j = ((C87920g) abstractC34821j).mo276533f0(abstractC34826oMo104006v0);
        }
        AbstractC34821j abstractC34821jMo104048i = abstractC34821j.mo104048i();
        if (abstractC34821jMo104048i != null && abstractC34821jMo104048i.m104058v() == null && (objMo103821f = abstractC34813bM103964P.mo103821f(abstractC60335b)) != null) {
            if (objMo103821f instanceof AbstractC34822k) {
                abstractC34822kMo103940D = (AbstractC34822k) objMo103821f;
            } else {
                Class<?> clsM138903i = m138903i(objMo103821f, "findContentDeserializer", AbstractC34822k.a.class);
                abstractC34822kMo103940D = clsM138903i != null ? abstractC34818g.mo103940D(abstractC60335b, clsM138903i) : null;
            }
            if (abstractC34822kMo103940D != null) {
                abstractC34821j = abstractC34821j.mo104038U(abstractC34822kMo103940D);
            }
        }
        return abstractC34813bM103964P.mo103852v0(abstractC34818g.mo103761l(), abstractC60335b, abstractC34821j);
    }

    public Object writeReplace() {
        this.f177007e.clear();
        return this;
    }

    public C44141n(int i14) {
        this.f177007e = new HashMap<>(8);
        this.f177006d = new C1269n<>(Math.min(64, i14 >> 2), i14);
    }
}
