package sk3;

import co3.InterfaceC8478d;

/* compiled from: StorageMetrics.java */
/* renamed from: sk3.e */
/* loaded from: classes10.dex */
public final class C69029e {

    /* renamed from: c */
    public static final C69029e f276885c = new a().m215946a();

    /* renamed from: a */
    public final long f276886a;

    /* renamed from: b */
    public final long f276887b;

    /* compiled from: StorageMetrics.java */
    /* renamed from: sk3.e$a */
    public static final class a {

        /* renamed from: a */
        public long f276888a = 0;

        /* renamed from: b */
        public long f276889b = 0;

        /* renamed from: a */
        public C69029e m215946a() {
            return new C69029e(this.f276888a, this.f276889b);
        }

        /* renamed from: b */
        public a m215947b(long j14) {
            this.f276888a = j14;
            return this;
        }

        /* renamed from: c */
        public a m215948c(long j14) {
            this.f276889b = j14;
            return this;
        }
    }

    public C69029e(long j14, long j15) {
        this.f276886a = j14;
        this.f276887b = j15;
    }

    /* renamed from: c */
    public static a m215943c() {
        return new a();
    }

    @InterfaceC8478d(tag = 1)
    /* renamed from: a */
    public long m215944a() {
        return this.f276886a;
    }

    @InterfaceC8478d(tag = 2)
    /* renamed from: b */
    public long m215945b() {
        return this.f276887b;
    }
}
