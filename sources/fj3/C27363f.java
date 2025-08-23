package fj3;

import bj3.AbstractC6655f;
import bj3.AbstractC6658i;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonProcessingException;

/* compiled from: JsonWriteContext.java */
/* renamed from: fj3.f */
/* loaded from: classes9.dex */
public class C27363f extends AbstractC6658i {

    /* renamed from: c */
    public final C27363f f100644c;

    /* renamed from: d */
    public C27359b f100645d;

    /* renamed from: e */
    public C27363f f100646e;

    /* renamed from: f */
    public String f100647f;

    /* renamed from: g */
    public Object f100648g;

    /* renamed from: h */
    public boolean f100649h;

    public C27363f(int i14, C27363f c27363f, C27359b c27359b) {
        this.f34975a = i14;
        this.f100644c = c27363f;
        this.f100645d = c27359b;
        this.f34976b = -1;
    }

    /* renamed from: k */
    private final void m81345k(C27359b c27359b, String str) throws JsonProcessingException {
        if (c27359b.m81328c(str)) {
            Object objM81327b = c27359b.m81327b();
            throw new JsonGenerationException("Duplicate field '" + str + "'", objM81327b instanceof AbstractC6655f ? (AbstractC6655f) objM81327b : null);
        }
    }

    /* renamed from: q */
    public static C27363f m81346q(C27359b c27359b) {
        return new C27363f(0, null, c27359b);
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: b */
    public final String mo4160b() {
        return this.f100647f;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: c */
    public Object mo4161c() {
        return this.f100648g;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: i */
    public void mo4163i(Object obj) {
        this.f100648g = obj;
    }

    /* renamed from: l */
    public C27363f m81347l() {
        this.f100648g = null;
        return this.f100644c;
    }

    /* renamed from: m */
    public C27363f m81348m() {
        C27363f c27363f = this.f100646e;
        if (c27363f != null) {
            return c27363f.m81354t(1);
        }
        C27359b c27359b = this.f100645d;
        C27363f c27363f2 = new C27363f(1, this, c27359b == null ? null : c27359b.m81326a());
        this.f100646e = c27363f2;
        return c27363f2;
    }

    /* renamed from: n */
    public C27363f m81349n(Object obj) {
        C27363f c27363f = this.f100646e;
        if (c27363f != null) {
            return c27363f.m81355u(1, obj);
        }
        C27359b c27359b = this.f100645d;
        C27363f c27363f2 = new C27363f(1, this, c27359b == null ? null : c27359b.m81326a(), obj);
        this.f100646e = c27363f2;
        return c27363f2;
    }

    /* renamed from: o */
    public C27363f m81350o() {
        C27363f c27363f = this.f100646e;
        if (c27363f != null) {
            return c27363f.m81354t(2);
        }
        C27359b c27359b = this.f100645d;
        C27363f c27363f2 = new C27363f(2, this, c27359b == null ? null : c27359b.m81326a());
        this.f100646e = c27363f2;
        return c27363f2;
    }

    /* renamed from: p */
    public C27363f m81351p(Object obj) {
        C27363f c27363f = this.f100646e;
        if (c27363f != null) {
            return c27363f.m81355u(2, obj);
        }
        C27359b c27359b = this.f100645d;
        C27363f c27363f2 = new C27363f(2, this, c27359b == null ? null : c27359b.m81326a(), obj);
        this.f100646e = c27363f2;
        return c27363f2;
    }

    /* renamed from: r */
    public C27359b m81352r() {
        return this.f100645d;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final C27363f mo4162e() {
        return this.f100644c;
    }

    /* renamed from: t */
    public C27363f m81354t(int i14) {
        this.f34975a = i14;
        this.f34976b = -1;
        this.f100647f = null;
        this.f100649h = false;
        this.f100648g = null;
        C27359b c27359b = this.f100645d;
        if (c27359b != null) {
            c27359b.m81329d();
        }
        return this;
    }

    /* renamed from: u */
    public C27363f m81355u(int i14, Object obj) {
        this.f34975a = i14;
        this.f34976b = -1;
        this.f100647f = null;
        this.f100649h = false;
        this.f100648g = obj;
        C27359b c27359b = this.f100645d;
        if (c27359b != null) {
            c27359b.m81329d();
        }
        return this;
    }

    /* renamed from: v */
    public C27363f m81356v(C27359b c27359b) {
        this.f100645d = c27359b;
        return this;
    }

    /* renamed from: w */
    public int m81357w(String str) throws JsonProcessingException {
        if (this.f34975a != 2 || this.f100649h) {
            return 4;
        }
        this.f100649h = true;
        this.f100647f = str;
        C27359b c27359b = this.f100645d;
        if (c27359b != null) {
            m81345k(c27359b, str);
        }
        return this.f34976b < 0 ? 0 : 1;
    }

    /* renamed from: x */
    public int m81358x() {
        int i14 = this.f34975a;
        if (i14 == 2) {
            if (!this.f100649h) {
                return 5;
            }
            this.f100649h = false;
            this.f34976b++;
            return 2;
        }
        if (i14 == 1) {
            int i15 = this.f34976b;
            this.f34976b = i15 + 1;
            return i15 < 0 ? 0 : 1;
        }
        int i16 = this.f34976b + 1;
        this.f34976b = i16;
        return i16 == 0 ? 0 : 3;
    }

    public C27363f(int i14, C27363f c27363f, C27359b c27359b, Object obj) {
        this.f34975a = i14;
        this.f100644c = c27363f;
        this.f100645d = c27359b;
        this.f34976b = -1;
        this.f100648g = obj;
    }
}
