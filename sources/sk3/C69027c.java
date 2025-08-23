package sk3;

import co3.InterfaceC8477c;
import co3.InterfaceC8478d;

/* compiled from: LogEventDropped.java */
/* renamed from: sk3.c */
/* loaded from: classes10.dex */
public final class C69027c {

    /* renamed from: c */
    public static final C69027c f276866c = new a().m215934a();

    /* renamed from: a */
    public final long f276867a;

    /* renamed from: b */
    public final b f276868b;

    /* compiled from: LogEventDropped.java */
    /* renamed from: sk3.c$a */
    public static final class a {

        /* renamed from: a */
        public long f276869a = 0;

        /* renamed from: b */
        public b f276870b = b.REASON_UNKNOWN;

        /* renamed from: a */
        public C69027c m215934a() {
            return new C69027c(this.f276869a, this.f276870b);
        }

        /* renamed from: b */
        public a m215935b(long j14) {
            this.f276869a = j14;
            return this;
        }

        /* renamed from: c */
        public a m215936c(b bVar) {
            this.f276870b = bVar;
            return this;
        }
    }

    /* compiled from: LogEventDropped.java */
    /* renamed from: sk3.c$b */
    public enum b implements InterfaceC8477c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);


        /* renamed from: d */
        public final int f276879d;

        b(int i14) {
            this.f276879d = i14;
        }

        @Override // co3.InterfaceC8477c
        public int getNumber() {
            return this.f276879d;
        }
    }

    public C69027c(long j14, b bVar) {
        this.f276867a = j14;
        this.f276868b = bVar;
    }

    /* renamed from: c */
    public static a m215931c() {
        return new a();
    }

    @InterfaceC8478d(tag = 1)
    /* renamed from: a */
    public long m215932a() {
        return this.f276867a;
    }

    @InterfaceC8478d(tag = 3)
    /* renamed from: b */
    public b m215933b() {
        return this.f276868b;
    }
}
