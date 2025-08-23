package ij3;

import ak3.C1263h;
import bj3.AbstractC6655f;
import bj3.C6654e;
import bj3.InterfaceC6652c;
import bj3.InterfaceC6661l;
import bj3.InterfaceC6662m;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import ej3.AbstractC24962c;
import ej3.C24969j;
import hj3.C32268l;
import hj3.InterfaceC32262f;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.io.Writer;
import sj3.AbstractC68912h;
import wj3.AbstractC79582j;
import wj3.AbstractC79589q;

/* compiled from: ObjectWriter.java */
/* renamed from: ij3.u */
/* loaded from: classes10.dex */
public class C34832u implements Serializable {

    /* renamed from: j */
    public static final InterfaceC6661l f132480j = new C32268l();
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final C34836y f132481d;

    /* renamed from: e */
    public final AbstractC79582j f132482e;

    /* renamed from: f */
    public final AbstractC79589q f132483f;

    /* renamed from: g */
    public final C6654e f132484g;

    /* renamed from: h */
    public final a f132485h;

    /* renamed from: i */
    public final b f132486i;

    /* compiled from: ObjectWriter.java */
    /* renamed from: ij3.u$a */
    public static final class a implements Serializable {

        /* renamed from: f */
        public static final a f132487f = new a(null, null, null, null);
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final InterfaceC6661l f132488d;

        /* renamed from: e */
        public final InterfaceC6662m f132489e;

        public a(InterfaceC6661l interfaceC6661l, InterfaceC6652c interfaceC6652c, AbstractC24962c abstractC24962c, InterfaceC6662m interfaceC6662m) {
            this.f132488d = interfaceC6661l;
            this.f132489e = interfaceC6662m;
        }

        /* renamed from: a */
        public void m104170a(AbstractC6655f abstractC6655f) {
            InterfaceC6661l interfaceC6661l = this.f132488d;
            if (interfaceC6661l != null) {
                if (interfaceC6661l == C34832u.f132480j) {
                    abstractC6655f.m28883J(null);
                } else {
                    if (interfaceC6661l instanceof InterfaceC32262f) {
                        interfaceC6661l = (InterfaceC6661l) ((InterfaceC32262f) interfaceC6661l).mo95552h();
                    }
                    abstractC6655f.m28883J(interfaceC6661l);
                }
            }
            InterfaceC6662m interfaceC6662m = this.f132489e;
            if (interfaceC6662m != null) {
                abstractC6655f.mo28884O(interfaceC6662m);
            }
        }

        /* renamed from: b */
        public a m104171b(InterfaceC6661l interfaceC6661l) {
            if (interfaceC6661l == null) {
                interfaceC6661l = C34832u.f132480j;
            }
            return interfaceC6661l == this.f132488d ? this : new a(interfaceC6661l, null, null, this.f132489e);
        }
    }

    /* compiled from: ObjectWriter.java */
    /* renamed from: ij3.u$b */
    public static final class b implements Serializable {

        /* renamed from: g */
        public static final b f132490g = new b(null, null, null);
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final AbstractC34821j f132491d;

        /* renamed from: e */
        public final AbstractC34825n<Object> f132492e;

        /* renamed from: f */
        public final AbstractC68912h f132493f;

        public b(AbstractC34821j abstractC34821j, AbstractC34825n<Object> abstractC34825n, AbstractC68912h abstractC68912h) {
            this.f132491d = abstractC34821j;
            this.f132492e = abstractC34825n;
            this.f132493f = abstractC68912h;
        }

        /* renamed from: a */
        public void m104172a(AbstractC6655f abstractC6655f, Object obj, AbstractC79582j abstractC79582j) throws IOException {
            AbstractC68912h abstractC68912h = this.f132493f;
            if (abstractC68912h != null) {
                abstractC79582j.m250874D0(abstractC6655f, obj, this.f132491d, this.f132492e, abstractC68912h);
                return;
            }
            AbstractC34825n<Object> abstractC34825n = this.f132492e;
            if (abstractC34825n != null) {
                abstractC79582j.m250877G0(abstractC6655f, obj, this.f132491d, abstractC34825n);
                return;
            }
            AbstractC34821j abstractC34821j = this.f132491d;
            if (abstractC34821j != null) {
                abstractC79582j.m250876F0(abstractC6655f, obj, abstractC34821j);
            } else {
                abstractC79582j.m250875E0(abstractC6655f, obj);
            }
        }
    }

    public C34832u(C34830s c34830s, C34836y c34836y) {
        this.f132481d = c34836y;
        this.f132482e = c34830s.f132464k;
        this.f132483f = c34830s.f132465l;
        this.f132484g = c34830s.f132457d;
        this.f132485h = a.f132487f;
        this.f132486i = b.f132490g;
    }

    /* renamed from: a */
    public final void m104160a(String str, Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format("argument \"%s\" is null", str));
        }
    }

    /* renamed from: b */
    public final AbstractC6655f m104161b(AbstractC6655f abstractC6655f) {
        this.f132481d.m104207i0(abstractC6655f);
        this.f132485h.m104170a(abstractC6655f);
        return abstractC6655f;
    }

    /* renamed from: c */
    public C34832u m104162c(a aVar, b bVar) {
        return (this.f132485h == aVar && this.f132486i == bVar) ? this : new C34832u(this, this.f132481d, aVar, bVar);
    }

    /* renamed from: d */
    public AbstractC79582j m104163d() {
        return this.f132482e.mo250873C0(this.f132481d, this.f132483f);
    }

    /* renamed from: e */
    public final void m104164e(AbstractC6655f abstractC6655f, Object obj) throws IOException {
        Closeable closeable = (Closeable) obj;
        try {
            this.f132486i.m104172a(abstractC6655f, obj, m104163d());
        } catch (Exception e14) {
            e = e14;
        }
        try {
            closeable.close();
            abstractC6655f.close();
        } catch (Exception e15) {
            e = e15;
            closeable = null;
            C1263h.m3898j(abstractC6655f, closeable, e);
        }
    }

    /* renamed from: f */
    public final void m104165f(AbstractC6655f abstractC6655f, Object obj) throws IOException {
        if (this.f132481d.m104209k0(EnumC34837z.CLOSE_CLOSEABLE) && (obj instanceof Closeable)) {
            m104164e(abstractC6655f, obj);
            return;
        }
        try {
            this.f132486i.m104172a(abstractC6655f, obj, m104163d());
            abstractC6655f.close();
        } catch (Exception e14) {
            C1263h.m3900k(abstractC6655f, e14);
        }
    }

    /* renamed from: g */
    public AbstractC6655f m104166g(Writer writer) throws IOException {
        m104160a("w", writer);
        return m104161b(this.f132484g.m28870s(writer));
    }

    /* renamed from: h */
    public C34832u m104167h(InterfaceC6661l interfaceC6661l) {
        return m104162c(this.f132485h.m104171b(interfaceC6661l), this.f132486i);
    }

    /* renamed from: i */
    public C34832u m104168i() {
        return m104167h(this.f132481d.m104205g0());
    }

    /* renamed from: j */
    public String m104169j(Object obj) throws JsonProcessingException {
        C24969j c24969j = new C24969j(this.f132484g.m28866o());
        try {
            m104165f(m104166g(c24969j), obj);
            return c24969j.m74232a();
        } catch (JsonProcessingException e14) {
            throw e14;
        } catch (IOException e15) {
            throw JsonMappingException.m49478n(e15);
        }
    }

    public C34832u(C34832u c34832u, C34836y c34836y, a aVar, b bVar) {
        this.f132481d = c34836y;
        this.f132482e = c34832u.f132482e;
        this.f132483f = c34832u.f132483f;
        this.f132484g = c34832u.f132484g;
        this.f132485h = aVar;
        this.f132486i = bVar;
    }
}
