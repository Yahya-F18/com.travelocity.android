package pk3;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import pk3.C60498b;

/* compiled from: EventInternal.java */
/* renamed from: pk3.i */
/* loaded from: classes10.dex */
public abstract class AbstractC60505i {

    /* compiled from: EventInternal.java */
    /* renamed from: pk3.i$a */
    public static abstract class a {
        /* renamed from: a */
        public final a m189041a(String str, int i14) {
            mo188998e().put(str, String.valueOf(i14));
            return this;
        }

        /* renamed from: b */
        public final a m189042b(String str, long j14) {
            mo188998e().put(str, String.valueOf(j14));
            return this;
        }

        /* renamed from: c */
        public final a m189043c(String str, String str2) {
            mo188998e().put(str, str2);
            return this;
        }

        /* renamed from: d */
        public abstract AbstractC60505i mo188997d();

        /* renamed from: e */
        public abstract Map<String, String> mo188998e();

        /* renamed from: f */
        public abstract a mo188999f(Map<String, String> map);

        /* renamed from: g */
        public abstract a mo189000g(Integer num);

        /* renamed from: h */
        public abstract a mo189001h(C60504h c60504h);

        /* renamed from: i */
        public abstract a mo189002i(long j14);

        /* renamed from: j */
        public abstract a mo189003j(byte[] bArr);

        /* renamed from: k */
        public abstract a mo189004k(byte[] bArr);

        /* renamed from: l */
        public abstract a mo189005l(Integer num);

        /* renamed from: m */
        public abstract a mo189006m(String str);

        /* renamed from: n */
        public abstract a mo189007n(String str);

        /* renamed from: o */
        public abstract a mo189008o(long j14);
    }

    /* renamed from: a */
    public static a m189035a() {
        return new C60498b.b().mo188999f(new HashMap());
    }

    /* renamed from: b */
    public final String m189036b(String str) {
        String str2 = mo188987c().get(str);
        return str2 == null ? "" : str2;
    }

    /* renamed from: c */
    public abstract Map<String, String> mo188987c();

    /* renamed from: d */
    public abstract Integer mo188988d();

    /* renamed from: e */
    public abstract C60504h mo188989e();

    /* renamed from: f */
    public abstract long mo188990f();

    /* renamed from: g */
    public abstract byte[] mo188991g();

    /* renamed from: h */
    public abstract byte[] mo188992h();

    /* renamed from: i */
    public final int m189037i(String str) {
        String str2 = mo188987c().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* renamed from: j */
    public final long m189038j(String str) {
        String str2 = mo188987c().get(str);
        if (str2 == null) {
            return 0L;
        }
        return Long.valueOf(str2).longValue();
    }

    /* renamed from: k */
    public final Map<String, String> m189039k() {
        return Collections.unmodifiableMap(mo188987c());
    }

    /* renamed from: l */
    public abstract Integer mo188993l();

    /* renamed from: m */
    public abstract String mo188994m();

    /* renamed from: n */
    public abstract String mo188995n();

    /* renamed from: o */
    public abstract long mo188996o();

    /* renamed from: p */
    public a m189040p() {
        return new C60498b.b().mo189007n(mo188995n()).mo189000g(mo188988d()).mo189005l(mo188993l()).mo189006m(mo188994m()).mo189003j(mo188991g()).mo189004k(mo188992h()).mo189001h(mo188989e()).mo189002i(mo188990f()).mo189008o(mo188996o()).mo188999f(new HashMap(mo188987c()));
    }
}
