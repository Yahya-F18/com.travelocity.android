package kj3;

import ak3.C1263h;
import java.io.Serializable;

/* compiled from: ConstructorDetector.java */
/* renamed from: kj3.i */
/* loaded from: classes10.dex */
public final class C40603i implements Serializable {

    /* renamed from: g */
    public static final C40603i f158059g = new C40603i(a.HEURISTIC);

    /* renamed from: h */
    public static final C40603i f158060h = new C40603i(a.PROPERTIES);

    /* renamed from: i */
    public static final C40603i f158061i = new C40603i(a.DELEGATING);

    /* renamed from: j */
    public static final C40603i f158062j = new C40603i(a.REQUIRE_MODE);
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final a f158063d;

    /* renamed from: e */
    public final boolean f158064e;

    /* renamed from: f */
    public final boolean f158065f;

    /* compiled from: ConstructorDetector.java */
    /* renamed from: kj3.i$a */
    public enum a {
        DELEGATING,
        PROPERTIES,
        HEURISTIC,
        REQUIRE_MODE
    }

    public C40603i(a aVar, boolean z14, boolean z15) {
        this.f158063d = aVar;
        this.f158064e = z14;
        this.f158065f = z15;
    }

    /* renamed from: a */
    public boolean m121958a() {
        return this.f158064e;
    }

    /* renamed from: b */
    public boolean m121959b(Class<?> cls) {
        if (this.f158064e) {
            return false;
        }
        return this.f158065f || !C1263h.m3866M(cls) || Throwable.class.isAssignableFrom(cls);
    }

    /* renamed from: c */
    public boolean m121960c() {
        return this.f158063d == a.DELEGATING;
    }

    /* renamed from: d */
    public boolean m121961d() {
        return this.f158063d == a.PROPERTIES;
    }

    /* renamed from: e */
    public a m121962e() {
        return this.f158063d;
    }

    public C40603i(a aVar) {
        this(aVar, false, false);
    }
}
