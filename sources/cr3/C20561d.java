package cr3;

import java.util.concurrent.TimeUnit;

/* compiled from: CacheControl.java */
/* renamed from: cr3.d */
/* loaded from: classes11.dex */
public final class C20561d {

    /* renamed from: m */
    public static final C20561d f70655m = new b().m60106c().m60104a();

    /* renamed from: n */
    public static final C20561d f70656n = new b().m60108e().m60105b(Integer.MAX_VALUE, TimeUnit.SECONDS).m60104a();

    /* renamed from: a */
    public final boolean f70657a;

    /* renamed from: b */
    public final boolean f70658b;

    /* renamed from: c */
    public final int f70659c;

    /* renamed from: d */
    public final int f70660d;

    /* renamed from: e */
    public final boolean f70661e;

    /* renamed from: f */
    public final boolean f70662f;

    /* renamed from: g */
    public final boolean f70663g;

    /* renamed from: h */
    public final int f70664h;

    /* renamed from: i */
    public final int f70665i;

    /* renamed from: j */
    public final boolean f70666j;

    /* renamed from: k */
    public final boolean f70667k;

    /* renamed from: l */
    public String f70668l;

    /* compiled from: CacheControl.java */
    /* renamed from: cr3.d$b */
    public static final class b {

        /* renamed from: a */
        public boolean f70669a;

        /* renamed from: b */
        public boolean f70670b;

        /* renamed from: c */
        public int f70671c = -1;

        /* renamed from: d */
        public int f70672d = -1;

        /* renamed from: e */
        public int f70673e = -1;

        /* renamed from: f */
        public boolean f70674f;

        /* renamed from: g */
        public boolean f70675g;

        /* renamed from: a */
        public C20561d m60104a() {
            return new C20561d(this);
        }

        /* renamed from: b */
        public b m60105b(int i14, TimeUnit timeUnit) {
            if (i14 >= 0) {
                long seconds = timeUnit.toSeconds(i14);
                this.f70672d = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i14);
        }

        /* renamed from: c */
        public b m60106c() {
            this.f70669a = true;
            return this;
        }

        /* renamed from: d */
        public b m60107d() {
            this.f70670b = true;
            return this;
        }

        /* renamed from: e */
        public b m60108e() {
            this.f70674f = true;
            return this;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static cr3.C20561d m60093k(cr3.C20573p r22) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cr3.C20561d.m60093k(cr3.p):cr3.d");
    }

    /* renamed from: a */
    public final String m60094a() {
        StringBuilder sb4 = new StringBuilder();
        if (this.f70657a) {
            sb4.append("no-cache, ");
        }
        if (this.f70658b) {
            sb4.append("no-store, ");
        }
        if (this.f70659c != -1) {
            sb4.append("max-age=");
            sb4.append(this.f70659c);
            sb4.append(", ");
        }
        if (this.f70660d != -1) {
            sb4.append("s-maxage=");
            sb4.append(this.f70660d);
            sb4.append(", ");
        }
        if (this.f70661e) {
            sb4.append("private, ");
        }
        if (this.f70662f) {
            sb4.append("public, ");
        }
        if (this.f70663g) {
            sb4.append("must-revalidate, ");
        }
        if (this.f70664h != -1) {
            sb4.append("max-stale=");
            sb4.append(this.f70664h);
            sb4.append(", ");
        }
        if (this.f70665i != -1) {
            sb4.append("min-fresh=");
            sb4.append(this.f70665i);
            sb4.append(", ");
        }
        if (this.f70666j) {
            sb4.append("only-if-cached, ");
        }
        if (this.f70667k) {
            sb4.append("no-transform, ");
        }
        if (sb4.length() == 0) {
            return "";
        }
        sb4.delete(sb4.length() - 2, sb4.length());
        return sb4.toString();
    }

    /* renamed from: b */
    public boolean m60095b() {
        return this.f70661e;
    }

    /* renamed from: c */
    public boolean m60096c() {
        return this.f70662f;
    }

    /* renamed from: d */
    public int m60097d() {
        return this.f70659c;
    }

    /* renamed from: e */
    public int m60098e() {
        return this.f70664h;
    }

    /* renamed from: f */
    public int m60099f() {
        return this.f70665i;
    }

    /* renamed from: g */
    public boolean m60100g() {
        return this.f70663g;
    }

    /* renamed from: h */
    public boolean m60101h() {
        return this.f70657a;
    }

    /* renamed from: i */
    public boolean m60102i() {
        return this.f70658b;
    }

    /* renamed from: j */
    public boolean m60103j() {
        return this.f70666j;
    }

    public String toString() {
        String str = this.f70668l;
        if (str != null) {
            return str;
        }
        String strM60094a = m60094a();
        this.f70668l = strM60094a;
        return strM60094a;
    }

    public C20561d(boolean z14, boolean z15, int i14, int i15, boolean z16, boolean z17, boolean z18, int i16, int i17, boolean z19, boolean z24, String str) {
        this.f70657a = z14;
        this.f70658b = z15;
        this.f70659c = i14;
        this.f70660d = i15;
        this.f70661e = z16;
        this.f70662f = z17;
        this.f70663g = z18;
        this.f70664h = i16;
        this.f70665i = i17;
        this.f70666j = z19;
        this.f70667k = z24;
        this.f70668l = str;
    }

    public C20561d(b bVar) {
        this.f70657a = bVar.f70669a;
        this.f70658b = bVar.f70670b;
        this.f70659c = bVar.f70671c;
        this.f70660d = -1;
        this.f70661e = false;
        this.f70662f = false;
        this.f70663g = false;
        this.f70664h = bVar.f70672d;
        this.f70665i = bVar.f70673e;
        this.f70666j = bVar.f70674f;
        this.f70667k = bVar.f70675g;
    }
}
