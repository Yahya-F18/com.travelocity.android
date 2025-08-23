package cr3;

import cr3.C20573p;
import fr3.C27930i;
import java.io.IOException;
import java.net.URI;
import java.util.List;

/* compiled from: Request.java */
/* renamed from: cr3.u */
/* loaded from: classes11.dex */
public final class C20578u {

    /* renamed from: a */
    public final C20574q f70876a;

    /* renamed from: b */
    public final String f70877b;

    /* renamed from: c */
    public final C20573p f70878c;

    /* renamed from: d */
    public final Object f70879d;

    /* renamed from: e */
    public volatile URI f70880e;

    /* renamed from: f */
    public volatile C20561d f70881f;

    /* compiled from: Request.java */
    /* renamed from: cr3.u$b */
    public static class b {

        /* renamed from: a */
        public C20574q f70882a;

        /* renamed from: b */
        public String f70883b;

        /* renamed from: c */
        public C20573p.b f70884c;

        /* renamed from: d */
        public Object f70885d;

        /* renamed from: d */
        public static /* synthetic */ AbstractC20579v m60295d(b bVar) {
            bVar.getClass();
            return null;
        }

        /* renamed from: f */
        public b m60297f(String str, String str2) {
            this.f70884c.m60168b(str, str2);
            return this;
        }

        /* renamed from: g */
        public C20578u m60298g() {
            if (this.f70882a != null) {
                return new C20578u(this);
            }
            throw new IllegalStateException("url == null");
        }

        /* renamed from: h */
        public b m60299h(C20561d c20561d) {
            String string = c20561d.toString();
            return string.isEmpty() ? m60303l("Cache-Control") : m60300i("Cache-Control", string);
        }

        /* renamed from: i */
        public b m60300i(String str, String str2) {
            this.f70884c.m60174h(str, str2);
            return this;
        }

        /* renamed from: j */
        public b m60301j(C20573p c20573p) {
            this.f70884c = c20573p.m60163e();
            return this;
        }

        /* renamed from: k */
        public b m60302k(String str, AbstractC20579v abstractC20579v) {
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("method == null || method.length() == 0");
            }
            if (!C27930i.m83199d(str)) {
                this.f70883b = str;
                return this;
            }
            throw new IllegalArgumentException("method " + str + " must have a request body.");
        }

        /* renamed from: l */
        public b m60303l(String str) {
            this.f70884c.m60173g(str);
            return this;
        }

        /* renamed from: m */
        public b m60304m(C20574q c20574q) {
            if (c20574q == null) {
                throw new IllegalArgumentException("url == null");
            }
            this.f70882a = c20574q;
            return this;
        }

        /* renamed from: n */
        public b m60305n(String str) {
            String str2;
            if (str == null) {
                throw new IllegalArgumentException("url == null");
            }
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                str2 = "http:" + str.substring(3);
            } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                str2 = "https:" + str.substring(4);
            } else {
                str2 = str;
            }
            C20574q c20574qM60187u = C20574q.m60187u(str2);
            if (c20574qM60187u != null) {
                return m60304m(c20574qM60187u);
            }
            throw new IllegalArgumentException("unexpected url: " + str2);
        }

        public b() {
            this.f70883b = "GET";
            this.f70884c = new C20573p.b();
        }

        public b(C20578u c20578u) {
            this.f70882a = c20578u.f70876a;
            this.f70883b = c20578u.f70877b;
            C20578u.m60279d(c20578u);
            this.f70885d = c20578u.f70879d;
            this.f70884c = c20578u.f70878c.m60163e();
        }
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC20579v m60279d(C20578u c20578u) {
        c20578u.getClass();
        return null;
    }

    /* renamed from: f */
    public AbstractC20579v m60281f() {
        return null;
    }

    /* renamed from: g */
    public C20561d m60282g() throws NumberFormatException {
        C20561d c20561d = this.f70881f;
        if (c20561d != null) {
            return c20561d;
        }
        C20561d c20561dM60093k = C20561d.m60093k(this.f70878c);
        this.f70881f = c20561dM60093k;
        return c20561dM60093k;
    }

    /* renamed from: h */
    public String m60283h(String str) {
        return this.f70878c.m60160a(str);
    }

    /* renamed from: i */
    public C20573p m60284i() {
        return this.f70878c;
    }

    /* renamed from: j */
    public List<String> m60285j(String str) {
        return this.f70878c.m60166h(str);
    }

    /* renamed from: k */
    public C20574q m60286k() {
        return this.f70876a;
    }

    /* renamed from: l */
    public boolean m60287l() {
        return this.f70876a.m60207r();
    }

    /* renamed from: m */
    public String m60288m() {
        return this.f70877b;
    }

    /* renamed from: n */
    public b m60289n() {
        return new b();
    }

    /* renamed from: o */
    public URI m60290o() throws IOException {
        try {
            URI uri = this.f70880e;
            if (uri != null) {
                return uri;
            }
            URI uriM60198H = this.f70876a.m60198H();
            this.f70880e = uriM60198H;
            return uriM60198H;
        } catch (IllegalStateException e14) {
            throw new IOException(e14.getMessage());
        }
    }

    /* renamed from: p */
    public String m60291p() {
        return this.f70876a.toString();
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Request{method=");
        sb4.append(this.f70877b);
        sb4.append(", url=");
        sb4.append(this.f70876a);
        sb4.append(", tag=");
        Object obj = this.f70879d;
        if (obj == this) {
            obj = null;
        }
        sb4.append(obj);
        sb4.append('}');
        return sb4.toString();
    }

    public C20578u(b bVar) {
        this.f70876a = bVar.f70882a;
        this.f70877b = bVar.f70883b;
        this.f70878c = bVar.f70884c.m60171e();
        b.m60295d(bVar);
        this.f70879d = bVar.f70885d != null ? bVar.f70885d : this;
    }
}
