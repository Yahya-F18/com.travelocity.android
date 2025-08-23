package cr3;

import com.expedia.bookings.utils.Constants;
import cr3.C20573p;
import dr3.AbstractC23045d;
import dr3.C23050i;
import dr3.C23051j;
import dr3.InterfaceC23046e;
import fr3.C27922a;
import fr3.C27938q;
import gr3.C30615b;
import hr3.C32893b;
import java.net.CookieHandler;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: OkHttpClient.java */
/* renamed from: cr3.s */
/* loaded from: classes11.dex */
public class C20576s implements Cloneable {

    /* renamed from: B */
    public static final List<EnumC20577t> f70843B = C23051j.m67556k(EnumC20577t.HTTP_2, EnumC20577t.SPDY_3, EnumC20577t.HTTP_1_1);

    /* renamed from: C */
    public static final List<C20568k> f70844C = C23051j.m67556k(C20568k.f70797f, C20568k.f70798g, C20568k.f70799h);

    /* renamed from: D */
    public static SSLSocketFactory f70845D;

    /* renamed from: A */
    public int f70846A;

    /* renamed from: d */
    public final C23050i f70847d;

    /* renamed from: e */
    public C20570m f70848e;

    /* renamed from: f */
    public Proxy f70849f;

    /* renamed from: g */
    public List<EnumC20577t> f70850g;

    /* renamed from: h */
    public List<C20568k> f70851h;

    /* renamed from: i */
    public final List<InterfaceC20575r> f70852i;

    /* renamed from: j */
    public final List<InterfaceC20575r> f70853j;

    /* renamed from: k */
    public ProxySelector f70854k;

    /* renamed from: l */
    public CookieHandler f70855l;

    /* renamed from: m */
    public InterfaceC23046e f70856m;

    /* renamed from: n */
    public C20560c f70857n;

    /* renamed from: o */
    public SocketFactory f70858o;

    /* renamed from: p */
    public SSLSocketFactory f70859p;

    /* renamed from: q */
    public HostnameVerifier f70860q;

    /* renamed from: r */
    public C20563f f70861r;

    /* renamed from: s */
    public InterfaceC20559b f70862s;

    /* renamed from: t */
    public C20567j f70863t;

    /* renamed from: u */
    public InterfaceC20571n f70864u;

    /* renamed from: v */
    public boolean f70865v;

    /* renamed from: w */
    public boolean f70866w;

    /* renamed from: x */
    public boolean f70867x;

    /* renamed from: y */
    public int f70868y;

    /* renamed from: z */
    public int f70869z;

    /* compiled from: OkHttpClient.java */
    /* renamed from: cr3.s$a */
    public static class a extends AbstractC23045d {
        @Override // dr3.AbstractC23045d
        /* renamed from: a */
        public void mo60268a(C20573p.b bVar, String str) {
            bVar.m60169c(str);
        }

        @Override // dr3.AbstractC23045d
        /* renamed from: b */
        public void mo60269b(C20568k c20568k, SSLSocket sSLSocket, boolean z14) {
            c20568k.m60135e(sSLSocket, z14);
        }

        @Override // dr3.AbstractC23045d
        /* renamed from: c */
        public boolean mo60270c(C20567j c20567j, C30615b c30615b) {
            return c20567j.m60126b(c30615b);
        }

        @Override // dr3.AbstractC23045d
        /* renamed from: d */
        public C30615b mo60271d(C20567j c20567j, C20558a c20558a, C27938q c27938q) {
            return c20567j.m60127c(c20558a, c27938q);
        }

        @Override // dr3.AbstractC23045d
        /* renamed from: e */
        public InterfaceC23046e mo60272e(C20576s c20576s) {
            return c20576s.m60267z();
        }

        @Override // dr3.AbstractC23045d
        /* renamed from: f */
        public void mo60273f(C20567j c20567j, C30615b c30615b) {
            c20567j.m60129f(c30615b);
        }

        @Override // dr3.AbstractC23045d
        /* renamed from: g */
        public C23050i mo60274g(C20567j c20567j) {
            return c20567j.f70794f;
        }
    }

    static {
        AbstractC23045d.f79886b = new a();
    }

    public C20576s() {
        this.f70852i = new ArrayList();
        this.f70853j = new ArrayList();
        this.f70865v = true;
        this.f70866w = true;
        this.f70867x = true;
        this.f70868y = Constants.LX_LAST_PAGE_INDEX;
        this.f70869z = Constants.LX_LAST_PAGE_INDEX;
        this.f70846A = Constants.LX_LAST_PAGE_INDEX;
        this.f70847d = new C23050i();
        this.f70848e = new C20570m();
    }

    /* renamed from: A */
    public List<InterfaceC20575r> m60238A() {
        return this.f70853j;
    }

    /* renamed from: B */
    public C20562e m60239B(C20578u c20578u) {
        return new C20562e(this, c20578u);
    }

    /* renamed from: C */
    public C20576s m60240C(C20560c c20560c) {
        this.f70857n = c20560c;
        this.f70856m = null;
        return this;
    }

    /* renamed from: D */
    public void m60241D(long j14, TimeUnit timeUnit) {
        if (j14 < 0) {
            throw new IllegalArgumentException("timeout < 0");
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        long millis = timeUnit.toMillis(j14);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("Timeout too large.");
        }
        if (millis == 0 && j14 > 0) {
            throw new IllegalArgumentException("Timeout too small.");
        }
        this.f70868y = (int) millis;
    }

    /* renamed from: E */
    public void m60242E(long j14, TimeUnit timeUnit) {
        if (j14 < 0) {
            throw new IllegalArgumentException("timeout < 0");
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        long millis = timeUnit.toMillis(j14);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("Timeout too large.");
        }
        if (millis == 0 && j14 > 0) {
            throw new IllegalArgumentException("Timeout too small.");
        }
        this.f70869z = (int) millis;
    }

    /* renamed from: F */
    public void m60243F(long j14, TimeUnit timeUnit) {
        if (j14 < 0) {
            throw new IllegalArgumentException("timeout < 0");
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        long millis = timeUnit.toMillis(j14);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("Timeout too large.");
        }
        if (millis == 0 && j14 > 0) {
            throw new IllegalArgumentException("Timeout too small.");
        }
        this.f70846A = (int) millis;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20576s clone() {
        return new C20576s(this);
    }

    /* renamed from: c */
    public C20576s m60245c() {
        C20576s c20576s = new C20576s(this);
        if (c20576s.f70854k == null) {
            c20576s.f70854k = ProxySelector.getDefault();
        }
        if (c20576s.f70855l == null) {
            c20576s.f70855l = CookieHandler.getDefault();
        }
        if (c20576s.f70858o == null) {
            c20576s.f70858o = SocketFactory.getDefault();
        }
        if (c20576s.f70859p == null) {
            c20576s.f70859p = m60252j();
        }
        if (c20576s.f70860q == null) {
            c20576s.f70860q = C32893b.f123976a;
        }
        if (c20576s.f70861r == null) {
            c20576s.f70861r = C20563f.f70685b;
        }
        if (c20576s.f70862s == null) {
            c20576s.f70862s = C27922a.f103362a;
        }
        if (c20576s.f70863t == null) {
            c20576s.f70863t = C20567j.m60124d();
        }
        if (c20576s.f70850g == null) {
            c20576s.f70850g = f70843B;
        }
        if (c20576s.f70851h == null) {
            c20576s.f70851h = f70844C;
        }
        if (c20576s.f70864u == null) {
            c20576s.f70864u = InterfaceC20571n.f70813a;
        }
        return c20576s;
    }

    /* renamed from: d */
    public InterfaceC20559b m60246d() {
        return this.f70862s;
    }

    /* renamed from: e */
    public C20563f m60247e() {
        return this.f70861r;
    }

    /* renamed from: f */
    public int m60248f() {
        return this.f70868y;
    }

    /* renamed from: g */
    public C20567j m60249g() {
        return this.f70863t;
    }

    /* renamed from: h */
    public List<C20568k> m60250h() {
        return this.f70851h;
    }

    /* renamed from: i */
    public CookieHandler m60251i() {
        return this.f70855l;
    }

    /* renamed from: j */
    public final synchronized SSLSocketFactory m60252j() {
        if (f70845D == null) {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, null);
                f70845D = sSLContext.getSocketFactory();
            } catch (GeneralSecurityException unused) {
                throw new AssertionError();
            }
        }
        return f70845D;
    }

    /* renamed from: k */
    public C20570m m60253k() {
        return this.f70848e;
    }

    /* renamed from: l */
    public InterfaceC20571n m60254l() {
        return this.f70864u;
    }

    /* renamed from: m */
    public boolean m60255m() {
        return this.f70866w;
    }

    /* renamed from: n */
    public boolean m60256n() {
        return this.f70865v;
    }

    /* renamed from: o */
    public HostnameVerifier m60257o() {
        return this.f70860q;
    }

    /* renamed from: p */
    public List<EnumC20577t> m60258p() {
        return this.f70850g;
    }

    /* renamed from: q */
    public Proxy m60259q() {
        return this.f70849f;
    }

    /* renamed from: r */
    public ProxySelector m60260r() {
        return this.f70854k;
    }

    /* renamed from: t */
    public int m60261t() {
        return this.f70869z;
    }

    /* renamed from: u */
    public boolean m60262u() {
        return this.f70867x;
    }

    /* renamed from: v */
    public SocketFactory m60263v() {
        return this.f70858o;
    }

    /* renamed from: w */
    public SSLSocketFactory m60264w() {
        return this.f70859p;
    }

    /* renamed from: x */
    public int m60265x() {
        return this.f70846A;
    }

    /* renamed from: y */
    public List<InterfaceC20575r> m60266y() {
        return this.f70852i;
    }

    /* renamed from: z */
    public InterfaceC23046e m60267z() {
        return this.f70856m;
    }

    public C20576s(C20576s c20576s) {
        ArrayList arrayList = new ArrayList();
        this.f70852i = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f70853j = arrayList2;
        this.f70865v = true;
        this.f70866w = true;
        this.f70867x = true;
        this.f70868y = Constants.LX_LAST_PAGE_INDEX;
        this.f70869z = Constants.LX_LAST_PAGE_INDEX;
        this.f70846A = Constants.LX_LAST_PAGE_INDEX;
        this.f70847d = c20576s.f70847d;
        this.f70848e = c20576s.f70848e;
        this.f70849f = c20576s.f70849f;
        this.f70850g = c20576s.f70850g;
        this.f70851h = c20576s.f70851h;
        arrayList.addAll(c20576s.f70852i);
        arrayList2.addAll(c20576s.f70853j);
        this.f70854k = c20576s.f70854k;
        this.f70855l = c20576s.f70855l;
        C20560c c20560c = c20576s.f70857n;
        this.f70857n = c20560c;
        this.f70856m = c20560c != null ? c20560c.f70625a : c20576s.f70856m;
        this.f70858o = c20576s.f70858o;
        this.f70859p = c20576s.f70859p;
        this.f70860q = c20576s.f70860q;
        this.f70861r = c20576s.f70861r;
        this.f70862s = c20576s.f70862s;
        this.f70863t = c20576s.f70863t;
        this.f70864u = c20576s.f70864u;
        this.f70865v = c20576s.f70865v;
        this.f70866w = c20576s.f70866w;
        this.f70867x = c20576s.f70867x;
        this.f70868y = c20576s.f70868y;
        this.f70869z = c20576s.f70869z;
        this.f70846A = c20576s.f70846A;
    }
}
