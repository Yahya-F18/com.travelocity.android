package p200e5;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;

/* compiled from: DeviceInfo.java */
/* renamed from: e5.n */
/* loaded from: classes.dex */
public final class C24017n {

    /* renamed from: e */
    public static final C24017n f84529e = new b(0).m70670e();

    /* renamed from: f */
    public static final String f84530f = C4197k0.m19193E0(0);

    /* renamed from: g */
    public static final String f84531g = C4197k0.m19193E0(1);

    /* renamed from: h */
    public static final String f84532h = C4197k0.m19193E0(2);

    /* renamed from: i */
    public static final String f84533i = C4197k0.m19193E0(3);

    /* renamed from: j */
    @Deprecated
    public static final InterfaceC24009h<C24017n> f84534j = new C23997b();

    /* renamed from: a */
    public final int f84535a;

    /* renamed from: b */
    public final int f84536b;

    /* renamed from: c */
    public final int f84537c;

    /* renamed from: d */
    public final String f84538d;

    /* compiled from: DeviceInfo.java */
    /* renamed from: e5.n$b */
    public static final class b {

        /* renamed from: a */
        public final int f84539a;

        /* renamed from: b */
        public int f84540b;

        /* renamed from: c */
        public int f84541c;

        /* renamed from: d */
        public String f84542d;

        public b(int i14) {
            this.f84539a = i14;
        }

        /* renamed from: e */
        public C24017n m70670e() {
            C4176a.m19070a(this.f84540b <= this.f84541c);
            return new C24017n(this);
        }

        /* renamed from: f */
        public b m70671f(int i14) {
            this.f84541c = i14;
            return this;
        }

        /* renamed from: g */
        public b m70672g(int i14) {
            this.f84540b = i14;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24017n)) {
            return false;
        }
        C24017n c24017n = (C24017n) obj;
        return this.f84535a == c24017n.f84535a && this.f84536b == c24017n.f84536b && this.f84537c == c24017n.f84537c && C4197k0.m19242c(this.f84538d, c24017n.f84538d);
    }

    public int hashCode() {
        int i14 = (((((527 + this.f84535a) * 31) + this.f84536b) * 31) + this.f84537c) * 31;
        String str = this.f84538d;
        return i14 + (str == null ? 0 : str.hashCode());
    }

    public C24017n(b bVar) {
        this.f84535a = bVar.f84539a;
        this.f84536b = bVar.f84540b;
        this.f84537c = bVar.f84541c;
        this.f84538d = bVar.f84542d;
    }
}
