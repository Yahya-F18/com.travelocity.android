package p336j5;

import android.net.Uri;
import androidx.media3.common.util.C4176a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p200e5.C24024u;

/* compiled from: DataSpec.java */
/* renamed from: j5.f */
/* loaded from: classes.dex */
public final class C36137f {

    /* renamed from: a */
    public final Uri f138663a;

    /* renamed from: b */
    public final long f138664b;

    /* renamed from: c */
    public final int f138665c;

    /* renamed from: d */
    public final byte[] f138666d;

    /* renamed from: e */
    public final Map<String, String> f138667e;

    /* renamed from: f */
    @Deprecated
    public final long f138668f;

    /* renamed from: g */
    public final long f138669g;

    /* renamed from: h */
    public final long f138670h;

    /* renamed from: i */
    public final String f138671i;

    /* renamed from: j */
    public final int f138672j;

    /* renamed from: k */
    public final Object f138673k;

    /* compiled from: DataSpec.java */
    /* renamed from: j5.f$b */
    public static final class b {

        /* renamed from: a */
        public Uri f138674a;

        /* renamed from: b */
        public long f138675b;

        /* renamed from: c */
        public int f138676c;

        /* renamed from: d */
        public byte[] f138677d;

        /* renamed from: e */
        public Map<String, String> f138678e;

        /* renamed from: f */
        public long f138679f;

        /* renamed from: g */
        public long f138680g;

        /* renamed from: h */
        public String f138681h;

        /* renamed from: i */
        public int f138682i;

        /* renamed from: j */
        public Object f138683j;

        /* renamed from: a */
        public C36137f m108191a() {
            C4176a.m19079j(this.f138674a, "The uri must be set.");
            return new C36137f(this.f138674a, this.f138675b, this.f138676c, this.f138677d, this.f138678e, this.f138679f, this.f138680g, this.f138681h, this.f138682i, this.f138683j);
        }

        /* renamed from: b */
        public b m108192b(int i14) {
            this.f138682i = i14;
            return this;
        }

        /* renamed from: c */
        public b m108193c(byte[] bArr) {
            this.f138677d = bArr;
            return this;
        }

        /* renamed from: d */
        public b m108194d(int i14) {
            this.f138676c = i14;
            return this;
        }

        /* renamed from: e */
        public b m108195e(Map<String, String> map) {
            this.f138678e = map;
            return this;
        }

        /* renamed from: f */
        public b m108196f(String str) {
            this.f138681h = str;
            return this;
        }

        /* renamed from: g */
        public b m108197g(long j14) {
            this.f138680g = j14;
            return this;
        }

        /* renamed from: h */
        public b m108198h(long j14) {
            this.f138679f = j14;
            return this;
        }

        /* renamed from: i */
        public b m108199i(Uri uri) {
            this.f138674a = uri;
            return this;
        }

        /* renamed from: j */
        public b m108200j(String str) {
            this.f138674a = Uri.parse(str);
            return this;
        }

        /* renamed from: k */
        public b m108201k(long j14) {
            this.f138675b = j14;
            return this;
        }

        public b() {
            this.f138676c = 1;
            this.f138678e = Collections.EMPTY_MAP;
            this.f138680g = -1L;
        }

        public b(C36137f c36137f) {
            this.f138674a = c36137f.f138663a;
            this.f138675b = c36137f.f138664b;
            this.f138676c = c36137f.f138665c;
            this.f138677d = c36137f.f138666d;
            this.f138678e = c36137f.f138667e;
            this.f138679f = c36137f.f138669g;
            this.f138680g = c36137f.f138670h;
            this.f138681h = c36137f.f138671i;
            this.f138682i = c36137f.f138672j;
            this.f138683j = c36137f.f138673k;
        }
    }

    static {
        C24024u.m70747a("media3.datasource");
    }

    /* renamed from: c */
    public static String m108185c(int i14) {
        if (i14 == 1) {
            return "GET";
        }
        if (i14 == 2) {
            return "POST";
        }
        if (i14 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public b m108186a() {
        return new b();
    }

    /* renamed from: b */
    public final String m108187b() {
        return m108185c(this.f138665c);
    }

    /* renamed from: d */
    public boolean m108188d(int i14) {
        return (this.f138672j & i14) == i14;
    }

    /* renamed from: e */
    public C36137f m108189e(long j14) {
        long j15 = this.f138670h;
        return m108190f(j14, j15 != -1 ? j15 - j14 : -1L);
    }

    /* renamed from: f */
    public C36137f m108190f(long j14, long j15) {
        return (j14 == 0 && this.f138670h == j15) ? this : new C36137f(this.f138663a, this.f138664b, this.f138665c, this.f138666d, this.f138667e, this.f138669g + j14, j15, this.f138671i, this.f138672j, this.f138673k);
    }

    public String toString() {
        return "DataSpec[" + m108187b() + " " + this.f138663a + ", " + this.f138669g + ", " + this.f138670h + ", " + this.f138671i + ", " + this.f138672j + "]";
    }

    public C36137f(Uri uri, long j14, int i14, byte[] bArr, Map<String, String> map, long j15, long j16, String str, int i15, Object obj) {
        byte[] bArr2 = bArr;
        long j17 = j14 + j15;
        C4176a.m19070a(j17 >= 0);
        C4176a.m19070a(j15 >= 0);
        C4176a.m19070a(j16 > 0 || j16 == -1);
        this.f138663a = uri;
        this.f138664b = j14;
        this.f138665c = i14;
        this.f138666d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f138667e = Collections.unmodifiableMap(new HashMap(map));
        this.f138669g = j15;
        this.f138668f = j17;
        this.f138670h = j16;
        this.f138671i = str;
        this.f138672j = i15;
        this.f138673k = obj;
    }
}
