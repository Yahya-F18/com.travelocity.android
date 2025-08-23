package aj0;

import zi0.C87435e;

/* compiled from: AbstractDecorator.java */
/* renamed from: aj0.a */
/* loaded from: classes17.dex */
public abstract class AbstractC1047a {

    /* renamed from: a */
    public String f5613a;

    /* renamed from: b */
    public Object f5614b;

    /* renamed from: c */
    public String f5615c;

    /* renamed from: d */
    public String f5616d;

    /* renamed from: a */
    public String m3409a() {
        return this.f5613a;
    }

    /* renamed from: b */
    public Object m3410b() {
        return this.f5614b;
    }

    /* renamed from: c */
    public String m3411c() {
        return this.f5615c;
    }

    /* renamed from: d */
    public String m3412d() {
        return this.f5616d;
    }

    /* renamed from: e */
    public void m3413e(String str) {
        this.f5613a = str;
    }

    /* renamed from: f */
    public boolean mo3414f(C87435e c87435e, String str, Object obj) {
        if (m3410b() != null && !m3410b().equals(obj)) {
            return true;
        }
        if (m3411c() != null) {
            str = m3411c();
        }
        c87435e.m274692z(str, m3412d() == null ? String.valueOf(obj) : m3412d());
        return false;
    }
}
