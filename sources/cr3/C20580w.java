package cr3;

import cr3.C20573p;
import fr3.C27932k;
import io.ably.lib.http.HttpConstants;
import java.util.Collections;
import java.util.List;

/* compiled from: Response.java */
/* renamed from: cr3.w */
/* loaded from: classes11.dex */
public final class C20580w {

    /* renamed from: a */
    public final C20578u f70886a;

    /* renamed from: b */
    public final EnumC20577t f70887b;

    /* renamed from: c */
    public final int f70888c;

    /* renamed from: d */
    public final String f70889d;

    /* renamed from: e */
    public final C20572o f70890e;

    /* renamed from: f */
    public final C20573p f70891f;

    /* renamed from: g */
    public final AbstractC20581x f70892g;

    /* renamed from: h */
    public C20580w f70893h;

    /* renamed from: i */
    public C20580w f70894i;

    /* renamed from: j */
    public final C20580w f70895j;

    /* renamed from: k */
    public volatile C20561d f70896k;

    /* compiled from: Response.java */
    /* renamed from: cr3.w$b */
    public static class b {

        /* renamed from: a */
        public C20578u f70897a;

        /* renamed from: b */
        public EnumC20577t f70898b;

        /* renamed from: c */
        public int f70899c;

        /* renamed from: d */
        public String f70900d;

        /* renamed from: e */
        public C20572o f70901e;

        /* renamed from: f */
        public C20573p.b f70902f;

        /* renamed from: g */
        public AbstractC20581x f70903g;

        /* renamed from: h */
        public C20580w f70904h;

        /* renamed from: i */
        public C20580w f70905i;

        /* renamed from: j */
        public C20580w f70906j;

        /* renamed from: k */
        public b m60340k(String str, String str2) {
            this.f70902f.m60168b(str, str2);
            return this;
        }

        /* renamed from: l */
        public b m60341l(AbstractC20581x abstractC20581x) {
            this.f70903g = abstractC20581x;
            return this;
        }

        /* renamed from: m */
        public C20580w m60342m() {
            if (this.f70897a == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.f70898b == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.f70899c >= 0) {
                return new C20580w(this);
            }
            throw new IllegalStateException("code < 0: " + this.f70899c);
        }

        /* renamed from: n */
        public b m60343n(C20580w c20580w) {
            if (c20580w != null) {
                m60345p("cacheResponse", c20580w);
            }
            this.f70905i = c20580w;
            return this;
        }

        /* renamed from: o */
        public final void m60344o(C20580w c20580w) {
            if (c20580w.f70892g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        /* renamed from: p */
        public final void m60345p(String str, C20580w c20580w) {
            if (c20580w.f70892g != null) {
                throw new IllegalArgumentException(str + ".body != null");
            }
            if (c20580w.f70893h != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            }
            if (c20580w.f70894i != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            }
            if (c20580w.f70895j == null) {
                return;
            }
            throw new IllegalArgumentException(str + ".priorResponse != null");
        }

        /* renamed from: q */
        public b m60346q(int i14) {
            this.f70899c = i14;
            return this;
        }

        /* renamed from: r */
        public b m60347r(C20572o c20572o) {
            this.f70901e = c20572o;
            return this;
        }

        /* renamed from: s */
        public b m60348s(String str, String str2) {
            this.f70902f.m60174h(str, str2);
            return this;
        }

        /* renamed from: t */
        public b m60349t(C20573p c20573p) {
            this.f70902f = c20573p.m60163e();
            return this;
        }

        /* renamed from: u */
        public b m60350u(String str) {
            this.f70900d = str;
            return this;
        }

        /* renamed from: v */
        public b m60351v(C20580w c20580w) {
            if (c20580w != null) {
                m60345p("networkResponse", c20580w);
            }
            this.f70904h = c20580w;
            return this;
        }

        /* renamed from: w */
        public b m60352w(C20580w c20580w) {
            if (c20580w != null) {
                m60344o(c20580w);
            }
            this.f70906j = c20580w;
            return this;
        }

        /* renamed from: x */
        public b m60353x(EnumC20577t enumC20577t) {
            this.f70898b = enumC20577t;
            return this;
        }

        /* renamed from: y */
        public b m60354y(C20578u c20578u) {
            this.f70897a = c20578u;
            return this;
        }

        public b() {
            this.f70899c = -1;
            this.f70902f = new C20573p.b();
        }

        public b(C20580w c20580w) {
            this.f70899c = -1;
            this.f70897a = c20580w.f70886a;
            this.f70898b = c20580w.f70887b;
            this.f70899c = c20580w.f70888c;
            this.f70900d = c20580w.f70889d;
            this.f70901e = c20580w.f70890e;
            this.f70902f = c20580w.f70891f.m60163e();
            this.f70903g = c20580w.f70892g;
            this.f70904h = c20580w.f70893h;
            this.f70905i = c20580w.f70894i;
            this.f70906j = c20580w.f70895j;
        }
    }

    /* renamed from: k */
    public AbstractC20581x m60316k() {
        return this.f70892g;
    }

    /* renamed from: l */
    public C20561d m60317l() throws NumberFormatException {
        C20561d c20561d = this.f70896k;
        if (c20561d != null) {
            return c20561d;
        }
        C20561d c20561dM60093k = C20561d.m60093k(this.f70891f);
        this.f70896k = c20561dM60093k;
        return c20561dM60093k;
    }

    /* renamed from: m */
    public C20580w m60318m() {
        return this.f70894i;
    }

    /* renamed from: n */
    public List<C20564g> m60319n() {
        String str;
        int i14 = this.f70888c;
        if (i14 == 401) {
            str = HttpConstants.Headers.WWW_AUTHENTICATE;
        } else {
            if (i14 != 407) {
                return Collections.EMPTY_LIST;
            }
            str = HttpConstants.Headers.PROXY_AUTHENTICATE;
        }
        return C27932k.m83208i(m60324s(), str);
    }

    /* renamed from: o */
    public int m60320o() {
        return this.f70888c;
    }

    /* renamed from: p */
    public C20572o m60321p() {
        return this.f70890e;
    }

    /* renamed from: q */
    public String m60322q(String str) {
        return m60323r(str, null);
    }

    /* renamed from: r */
    public String m60323r(String str, String str2) {
        String strM60160a = this.f70891f.m60160a(str);
        return strM60160a != null ? strM60160a : str2;
    }

    /* renamed from: s */
    public C20573p m60324s() {
        return this.f70891f;
    }

    /* renamed from: t */
    public String m60325t() {
        return this.f70889d;
    }

    public String toString() {
        return "Response{protocol=" + this.f70887b + ", code=" + this.f70888c + ", message=" + this.f70889d + ", url=" + this.f70886a.m60291p() + '}';
    }

    /* renamed from: u */
    public C20580w m60326u() {
        return this.f70893h;
    }

    /* renamed from: v */
    public b m60327v() {
        return new b();
    }

    /* renamed from: w */
    public EnumC20577t m60328w() {
        return this.f70887b;
    }

    /* renamed from: x */
    public C20578u m60329x() {
        return this.f70886a;
    }

    public C20580w(b bVar) {
        this.f70886a = bVar.f70897a;
        this.f70887b = bVar.f70898b;
        this.f70888c = bVar.f70899c;
        this.f70889d = bVar.f70900d;
        this.f70890e = bVar.f70901e;
        this.f70891f = bVar.f70902f.m60171e();
        this.f70892g = bVar.f70903g;
        this.f70893h = bVar.f70904h;
        this.f70894i = bVar.f70905i;
        this.f70895j = bVar.f70906j;
    }
}
