package no3;

import co3.InterfaceC8477c;
import co3.InterfaceC8478d;

/* compiled from: MessagingClientEvent.java */
/* renamed from: no3.a */
/* loaded from: classes10.dex */
public final class C55787a {

    /* renamed from: p */
    public static final C55787a f221111p = new a().m174039a();

    /* renamed from: a */
    public final long f221112a;

    /* renamed from: b */
    public final String f221113b;

    /* renamed from: c */
    public final String f221114c;

    /* renamed from: d */
    public final c f221115d;

    /* renamed from: e */
    public final d f221116e;

    /* renamed from: f */
    public final String f221117f;

    /* renamed from: g */
    public final String f221118g;

    /* renamed from: h */
    public final int f221119h;

    /* renamed from: i */
    public final int f221120i;

    /* renamed from: j */
    public final String f221121j;

    /* renamed from: k */
    public final long f221122k;

    /* renamed from: l */
    public final b f221123l;

    /* renamed from: m */
    public final String f221124m;

    /* renamed from: n */
    public final long f221125n;

    /* renamed from: o */
    public final String f221126o;

    /* compiled from: MessagingClientEvent.java */
    /* renamed from: no3.a$a */
    public static final class a {

        /* renamed from: a */
        public long f221127a = 0;

        /* renamed from: b */
        public String f221128b = "";

        /* renamed from: c */
        public String f221129c = "";

        /* renamed from: d */
        public c f221130d = c.UNKNOWN;

        /* renamed from: e */
        public d f221131e = d.UNKNOWN_OS;

        /* renamed from: f */
        public String f221132f = "";

        /* renamed from: g */
        public String f221133g = "";

        /* renamed from: h */
        public int f221134h = 0;

        /* renamed from: i */
        public int f221135i = 0;

        /* renamed from: j */
        public String f221136j = "";

        /* renamed from: k */
        public long f221137k = 0;

        /* renamed from: l */
        public b f221138l = b.UNKNOWN_EVENT;

        /* renamed from: m */
        public String f221139m = "";

        /* renamed from: n */
        public long f221140n = 0;

        /* renamed from: o */
        public String f221141o = "";

        /* renamed from: a */
        public C55787a m174039a() {
            return new C55787a(this.f221127a, this.f221128b, this.f221129c, this.f221130d, this.f221131e, this.f221132f, this.f221133g, this.f221134h, this.f221135i, this.f221136j, this.f221137k, this.f221138l, this.f221139m, this.f221140n, this.f221141o);
        }

        /* renamed from: b */
        public a m174040b(String str) {
            this.f221139m = str;
            return this;
        }

        /* renamed from: c */
        public a m174041c(String str) {
            this.f221133g = str;
            return this;
        }

        /* renamed from: d */
        public a m174042d(String str) {
            this.f221141o = str;
            return this;
        }

        /* renamed from: e */
        public a m174043e(b bVar) {
            this.f221138l = bVar;
            return this;
        }

        /* renamed from: f */
        public a m174044f(String str) {
            this.f221129c = str;
            return this;
        }

        /* renamed from: g */
        public a m174045g(String str) {
            this.f221128b = str;
            return this;
        }

        /* renamed from: h */
        public a m174046h(c cVar) {
            this.f221130d = cVar;
            return this;
        }

        /* renamed from: i */
        public a m174047i(String str) {
            this.f221132f = str;
            return this;
        }

        /* renamed from: j */
        public a m174048j(int i14) {
            this.f221134h = i14;
            return this;
        }

        /* renamed from: k */
        public a m174049k(long j14) {
            this.f221127a = j14;
            return this;
        }

        /* renamed from: l */
        public a m174050l(d dVar) {
            this.f221131e = dVar;
            return this;
        }

        /* renamed from: m */
        public a m174051m(String str) {
            this.f221136j = str;
            return this;
        }

        /* renamed from: n */
        public a m174052n(int i14) {
            this.f221135i = i14;
            return this;
        }
    }

    /* compiled from: MessagingClientEvent.java */
    /* renamed from: no3.a$b */
    public enum b implements InterfaceC8477c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);


        /* renamed from: d */
        public final int f221146d;

        b(int i14) {
            this.f221146d = i14;
        }

        @Override // co3.InterfaceC8477c
        public int getNumber() {
            return this.f221146d;
        }
    }

    /* compiled from: MessagingClientEvent.java */
    /* renamed from: no3.a$c */
    public enum c implements InterfaceC8477c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);


        /* renamed from: d */
        public final int f221152d;

        c(int i14) {
            this.f221152d = i14;
        }

        @Override // co3.InterfaceC8477c
        public int getNumber() {
            return this.f221152d;
        }
    }

    /* compiled from: MessagingClientEvent.java */
    /* renamed from: no3.a$d */
    public enum d implements InterfaceC8477c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);


        /* renamed from: d */
        public final int f221158d;

        d(int i14) {
            this.f221158d = i14;
        }

        @Override // co3.InterfaceC8477c
        public int getNumber() {
            return this.f221158d;
        }
    }

    public C55787a(long j14, String str, String str2, c cVar, d dVar, String str3, String str4, int i14, int i15, String str5, long j15, b bVar, String str6, long j16, String str7) {
        this.f221112a = j14;
        this.f221113b = str;
        this.f221114c = str2;
        this.f221115d = cVar;
        this.f221116e = dVar;
        this.f221117f = str3;
        this.f221118g = str4;
        this.f221119h = i14;
        this.f221120i = i15;
        this.f221121j = str5;
        this.f221122k = j15;
        this.f221123l = bVar;
        this.f221124m = str6;
        this.f221125n = j16;
        this.f221126o = str7;
    }

    /* renamed from: p */
    public static a m174023p() {
        return new a();
    }

    @InterfaceC8478d(tag = 13)
    /* renamed from: a */
    public String m174024a() {
        return this.f221124m;
    }

    @InterfaceC8478d(tag = 11)
    /* renamed from: b */
    public long m174025b() {
        return this.f221122k;
    }

    @InterfaceC8478d(tag = 14)
    /* renamed from: c */
    public long m174026c() {
        return this.f221125n;
    }

    @InterfaceC8478d(tag = 7)
    /* renamed from: d */
    public String m174027d() {
        return this.f221118g;
    }

    @InterfaceC8478d(tag = 15)
    /* renamed from: e */
    public String m174028e() {
        return this.f221126o;
    }

    @InterfaceC8478d(tag = 12)
    /* renamed from: f */
    public b m174029f() {
        return this.f221123l;
    }

    @InterfaceC8478d(tag = 3)
    /* renamed from: g */
    public String m174030g() {
        return this.f221114c;
    }

    @InterfaceC8478d(tag = 2)
    /* renamed from: h */
    public String m174031h() {
        return this.f221113b;
    }

    @InterfaceC8478d(tag = 4)
    /* renamed from: i */
    public c m174032i() {
        return this.f221115d;
    }

    @InterfaceC8478d(tag = 6)
    /* renamed from: j */
    public String m174033j() {
        return this.f221117f;
    }

    @InterfaceC8478d(tag = 8)
    /* renamed from: k */
    public int m174034k() {
        return this.f221119h;
    }

    @InterfaceC8478d(tag = 1)
    /* renamed from: l */
    public long m174035l() {
        return this.f221112a;
    }

    @InterfaceC8478d(tag = 5)
    /* renamed from: m */
    public d m174036m() {
        return this.f221116e;
    }

    @InterfaceC8478d(tag = 10)
    /* renamed from: n */
    public String m174037n() {
        return this.f221121j;
    }

    @InterfaceC8478d(tag = 9)
    /* renamed from: o */
    public int m174038o() {
        return this.f221120i;
    }
}
