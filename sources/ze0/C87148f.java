package ze0;

import ze0.C87144b;
import ze0.C87149g;

/* compiled from: RenderOptions.java */
/* renamed from: ze0.f */
/* loaded from: classes17.dex */
public class C87148f {

    /* renamed from: a */
    public C87144b.r f360340a;

    /* renamed from: b */
    public C87147e f360341b;

    /* renamed from: c */
    public String f360342c;

    /* renamed from: d */
    public C87149g.b f360343d;

    /* renamed from: e */
    public String f360344e;

    /* renamed from: f */
    public C87149g.b f360345f;

    public C87148f() {
        this.f360340a = null;
        this.f360341b = null;
        this.f360342c = null;
        this.f360343d = null;
        this.f360344e = null;
        this.f360345f = null;
    }

    /* renamed from: a */
    public C87148f m273516a(String str) {
        this.f360340a = new C87144b(C87144b.u.RenderOptions).m273469d(str);
        return this;
    }

    /* renamed from: b */
    public boolean m273517b() {
        C87144b.r rVar = this.f360340a;
        return rVar != null && rVar.m273498f() > 0;
    }

    /* renamed from: c */
    public boolean m273518c() {
        return this.f360341b != null;
    }

    /* renamed from: d */
    public boolean m273519d() {
        return this.f360342c != null;
    }

    /* renamed from: e */
    public boolean m273520e() {
        return this.f360344e != null;
    }

    /* renamed from: f */
    public boolean m273521f() {
        return this.f360343d != null;
    }

    /* renamed from: g */
    public boolean m273522g() {
        return this.f360345f != null;
    }

    /* renamed from: h */
    public C87148f m273523h(float f14, float f15, float f16, float f17) {
        this.f360345f = new C87149g.b(f14, f15, f16, f17);
        return this;
    }

    public C87148f(C87148f c87148f) {
        this.f360340a = null;
        this.f360341b = null;
        this.f360342c = null;
        this.f360343d = null;
        this.f360344e = null;
        this.f360345f = null;
        if (c87148f == null) {
            return;
        }
        this.f360340a = c87148f.f360340a;
        this.f360341b = c87148f.f360341b;
        this.f360343d = c87148f.f360343d;
        this.f360344e = c87148f.f360344e;
        this.f360345f = c87148f.f360345f;
    }
}
