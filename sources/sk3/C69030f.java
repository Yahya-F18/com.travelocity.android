package sk3;

import co3.InterfaceC8478d;

/* compiled from: TimeWindow.java */
/* renamed from: sk3.f */
/* loaded from: classes10.dex */
public final class C69030f {

    /* renamed from: c */
    public static final C69030f f276890c = new a().m215952a();

    /* renamed from: a */
    public final long f276891a;

    /* renamed from: b */
    public final long f276892b;

    /* compiled from: TimeWindow.java */
    /* renamed from: sk3.f$a */
    public static final class a {

        /* renamed from: a */
        public long f276893a = 0;

        /* renamed from: b */
        public long f276894b = 0;

        /* renamed from: a */
        public C69030f m215952a() {
            return new C69030f(this.f276893a, this.f276894b);
        }

        /* renamed from: b */
        public a m215953b(long j14) {
            this.f276894b = j14;
            return this;
        }

        /* renamed from: c */
        public a m215954c(long j14) {
            this.f276893a = j14;
            return this;
        }
    }

    public C69030f(long j14, long j15) {
        this.f276891a = j14;
        this.f276892b = j15;
    }

    /* renamed from: c */
    public static a m215949c() {
        return new a();
    }

    @InterfaceC8478d(tag = 2)
    /* renamed from: a */
    public long m215950a() {
        return this.f276892b;
    }

    @InterfaceC8478d(tag = 1)
    /* renamed from: b */
    public long m215951b() {
        return this.f276891a;
    }
}
