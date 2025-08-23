package p629u2;

import p608t2.C71366e;
import p608t2.InterfaceC71365d;
import p660v2.C77131e;
import p660v2.C77134h;

/* compiled from: GuidelineReference.java */
/* renamed from: u2.f */
/* loaded from: classes.dex */
public class C74669f implements InterfaceC74668e, InterfaceC71365d {

    /* renamed from: a */
    public final C71366e f301894a;

    /* renamed from: b */
    public int f301895b;

    /* renamed from: c */
    public C77134h f301896c;

    /* renamed from: d */
    public int f301897d = -1;

    /* renamed from: e */
    public int f301898e = -1;

    /* renamed from: f */
    public float f301899f = 0.0f;

    /* renamed from: g */
    public Object f301900g;

    public C74669f(C71366e c71366e) {
        this.f301894a = c71366e;
    }

    @Override // p629u2.InterfaceC74668e, p608t2.InterfaceC71365d
    /* renamed from: a */
    public C77131e mo223168a() {
        if (this.f301896c == null) {
            this.f301896c = new C77134h();
        }
        return this.f301896c;
    }

    @Override // p629u2.InterfaceC74668e, p608t2.InterfaceC71365d
    public void apply() {
        this.f301896c.m242152C1(this.f301895b);
        int i14 = this.f301897d;
        if (i14 != -1) {
            this.f301896c.m242159z1(i14);
            return;
        }
        int i15 = this.f301898e;
        if (i15 != -1) {
            this.f301896c.m242150A1(i15);
        } else {
            this.f301896c.m242151B1(this.f301899f);
        }
    }

    @Override // p608t2.InterfaceC71365d
    /* renamed from: b */
    public void mo223170b(C77131e c77131e) {
        if (c77131e instanceof C77134h) {
            this.f301896c = (C77134h) c77131e;
        } else {
            this.f301896c = null;
        }
    }

    @Override // p608t2.InterfaceC71365d
    /* renamed from: c */
    public void mo223172c(Object obj) {
        this.f301900g = obj;
    }

    @Override // p608t2.InterfaceC71365d
    /* renamed from: d */
    public InterfaceC74668e mo223174d() {
        return null;
    }

    /* renamed from: e */
    public C74669f m234850e(Object obj) {
        this.f301897d = -1;
        this.f301898e = this.f301894a.mo15737d(obj);
        this.f301899f = 0.0f;
        return this;
    }

    /* renamed from: f */
    public C74669f m234851f(float f14) {
        this.f301897d = -1;
        this.f301898e = -1;
        this.f301899f = f14;
        return this;
    }

    /* renamed from: g */
    public void m234852g(int i14) {
        this.f301895b = i14;
    }

    @Override // p608t2.InterfaceC71365d
    public Object getKey() {
        return this.f301900g;
    }

    /* renamed from: h */
    public C74669f m234853h(Object obj) {
        this.f301897d = this.f301894a.mo15737d(obj);
        this.f301898e = -1;
        this.f301899f = 0.0f;
        return this;
    }
}
