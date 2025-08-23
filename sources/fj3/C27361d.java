package fj3;

import bj3.AbstractC6657h;
import bj3.AbstractC6658i;
import bj3.C6656g;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import ej3.C24963d;

/* compiled from: JsonReadContext.java */
/* renamed from: fj3.d */
/* loaded from: classes9.dex */
public final class C27361d extends AbstractC6658i {

    /* renamed from: c */
    public final C27361d f100622c;

    /* renamed from: d */
    public C27359b f100623d;

    /* renamed from: e */
    public C27361d f100624e;

    /* renamed from: f */
    public String f100625f;

    /* renamed from: g */
    public Object f100626g;

    /* renamed from: h */
    public int f100627h;

    /* renamed from: i */
    public int f100628i;

    public C27361d(C27361d c27361d, C27359b c27359b, int i14, int i15, int i16) {
        this.f100622c = c27361d;
        this.f100623d = c27359b;
        this.f34975a = i14;
        this.f100627h = i15;
        this.f100628i = i16;
        this.f34976b = -1;
    }

    /* renamed from: o */
    public static C27361d m81332o(C27359b c27359b) {
        return new C27361d(null, c27359b, 0, 1, 0);
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: b */
    public String mo4160b() {
        return this.f100625f;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: c */
    public Object mo4161c() {
        return this.f100626g;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: i */
    public void mo4163i(Object obj) {
        this.f100626g = obj;
    }

    /* renamed from: k */
    public final void m81333k(C27359b c27359b, String str) throws JsonProcessingException {
        if (c27359b.m81328c(str)) {
            Object objM81327b = c27359b.m81327b();
            throw new JsonParseException(objM81327b instanceof AbstractC6657h ? (AbstractC6657h) objM81327b : null, "Duplicate field '" + str + "'");
        }
    }

    /* renamed from: l */
    public C27361d m81334l() {
        this.f100626g = null;
        return this.f100622c;
    }

    /* renamed from: m */
    public C27361d m81335m(int i14, int i15) {
        C27361d c27361d = this.f100624e;
        if (c27361d != null) {
            c27361d.m81340s(1, i14, i15);
            return c27361d;
        }
        C27359b c27359b = this.f100623d;
        C27361d c27361d2 = new C27361d(this, c27359b == null ? null : c27359b.m81326a(), 1, i14, i15);
        this.f100624e = c27361d2;
        return c27361d2;
    }

    /* renamed from: n */
    public C27361d m81336n(int i14, int i15) {
        C27361d c27361d = this.f100624e;
        if (c27361d != null) {
            c27361d.m81340s(2, i14, i15);
            return c27361d;
        }
        C27359b c27359b = this.f100623d;
        C27361d c27361d2 = new C27361d(this, c27359b == null ? null : c27359b.m81326a(), 2, i14, i15);
        this.f100624e = c27361d2;
        return c27361d2;
    }

    /* renamed from: p */
    public boolean m81337p() {
        int i14 = this.f34976b + 1;
        this.f34976b = i14;
        return this.f34975a != 0 && i14 > 0;
    }

    /* renamed from: q */
    public C27359b m81338q() {
        return this.f100623d;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C27361d mo4162e() {
        return this.f100622c;
    }

    /* renamed from: s */
    public void m81340s(int i14, int i15, int i16) {
        this.f34975a = i14;
        this.f34976b = -1;
        this.f100627h = i15;
        this.f100628i = i16;
        this.f100625f = null;
        this.f100626g = null;
        C27359b c27359b = this.f100623d;
        if (c27359b != null) {
            c27359b.m81329d();
        }
    }

    /* renamed from: t */
    public void m81341t(String str) throws JsonProcessingException {
        this.f100625f = str;
        C27359b c27359b = this.f100623d;
        if (c27359b != null) {
            m81333k(c27359b, str);
        }
    }

    /* renamed from: u */
    public C6656g m81342u(C24963d c24963d) {
        return new C6656g(c24963d, -1L, this.f100627h, this.f100628i);
    }

    /* renamed from: v */
    public C27361d m81343v(C27359b c27359b) {
        this.f100623d = c27359b;
        return this;
    }
}
