package vo3;

import ap3.C5067k;
import bp3.C6851n;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import cp3.C20435h;
import cp3.C20438k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import qo3.AbstractC62836b;
import qo3.C62835a;
import uo3.C76121a;
import xo3.C83568h;
import yo3.InterfaceC85863a;

/* compiled from: NetworkRequestMetricBuilder.java */
/* renamed from: vo3.h */
/* loaded from: classes10.dex */
public final class C78152h extends AbstractC62836b implements InterfaceC85863a {

    /* renamed from: l */
    public static final C76121a f320143l = C76121a.m238306e();

    /* renamed from: d */
    public final List<PerfSession> f320144d;

    /* renamed from: e */
    public final GaugeManager f320145e;

    /* renamed from: f */
    public final C5067k f320146f;

    /* renamed from: g */
    public final C20435h.b f320147g;

    /* renamed from: h */
    public final WeakReference<InterfaceC85863a> f320148h;

    /* renamed from: i */
    public String f320149i;

    /* renamed from: j */
    public boolean f320150j;

    /* renamed from: k */
    public boolean f320151k;

    public C78152h(C5067k c5067k) {
        this(c5067k, C62835a.m195689b(), GaugeManager.getInstance());
    }

    /* renamed from: c */
    public static C78152h m245503c(C5067k c5067k) {
        return new C78152h(c5067k);
    }

    /* renamed from: h */
    private boolean m245504h() {
        return this.f320147g.m59550m();
    }

    /* renamed from: i */
    private boolean m245505i() {
        return this.f320147g.m59552o();
    }

    /* renamed from: j */
    public static boolean m245506j(String str) {
        if (str.length() > 128) {
            return false;
        }
        for (int i14 = 0; i14 < str.length(); i14++) {
            char cCharAt = str.charAt(i14);
            if (cCharAt <= 31 || cCharAt > 127) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: B */
    public C78152h m245507B(String str) {
        if (str != null) {
            this.f320147g.m59544B(C6851n.m29498e(C6851n.m29497d(str), 2000));
        }
        return this;
    }

    /* renamed from: C */
    public C78152h m245508C(String str) {
        this.f320149i = str;
        return this;
    }

    @Override // yo3.InterfaceC85863a
    /* renamed from: a */
    public void mo53668a(PerfSession perfSession) {
        if (perfSession == null) {
            f320143l.m238315j("Unable to add new SessionId to the Network Trace. Continuing without it.");
        } else {
            if (!m245504h() || m245505i()) {
                return;
            }
            this.f320144d.add(perfSession);
        }
    }

    /* renamed from: b */
    public C20435h m245509b() {
        SessionManager.getInstance().unregisterForSessionUpdates(this.f320148h);
        unregisterForAppState();
        C20438k[] c20438kArrM53697b = PerfSession.m53697b(m245510d());
        if (c20438kArrM53697b != null) {
            this.f320147g.m59545h(Arrays.asList(c20438kArrM53697b));
        }
        C20435h c20435hBuild = this.f320147g.build();
        if (!C83568h.m263422c(this.f320149i)) {
            f320143l.m238307a("Dropping network request from a 'User-Agent' that is not allowed");
            return c20435hBuild;
        }
        if (this.f320150j) {
            if (this.f320151k) {
                f320143l.m238307a("This metric has already been queued for transmission.  Please create a new HttpMetric for each request/response");
            }
            return c20435hBuild;
        }
        this.f320146f.m23987w(c20435hBuild, getAppState());
        this.f320150j = true;
        return c20435hBuild;
    }

    /* renamed from: d */
    public List<PerfSession> m245510d() {
        List<PerfSession> listUnmodifiableList;
        synchronized (this.f320144d) {
            try {
                ArrayList arrayList = new ArrayList();
                for (PerfSession perfSession : this.f320144d) {
                    if (perfSession != null) {
                        arrayList.add(perfSession);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return listUnmodifiableList;
    }

    /* renamed from: e */
    public long m245511e() {
        return this.f320147g.m59548k();
    }

    /* renamed from: f */
    public String m245512f() {
        return this.f320147g.m59549l();
    }

    /* renamed from: g */
    public boolean m245513g() {
        return this.f320147g.m59551n();
    }

    /* renamed from: k */
    public C78152h m245514k(Map<String, String> map) {
        this.f320147g.m59546i().m59553p(map);
        return this;
    }

    /* renamed from: n */
    public C78152h m245515n(String str) {
        C20435h.d dVar;
        if (str != null) {
            C20435h.d dVar2 = C20435h.d.HTTP_METHOD_UNKNOWN;
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            switch (upperCase) {
                case "OPTIONS":
                    dVar = C20435h.d.OPTIONS;
                    break;
                case "GET":
                    dVar = C20435h.d.GET;
                    break;
                case "PUT":
                    dVar = C20435h.d.PUT;
                    break;
                case "HEAD":
                    dVar = C20435h.d.HEAD;
                    break;
                case "POST":
                    dVar = C20435h.d.POST;
                    break;
                case "PATCH":
                    dVar = C20435h.d.PATCH;
                    break;
                case "TRACE":
                    dVar = C20435h.d.TRACE;
                    break;
                case "CONNECT":
                    dVar = C20435h.d.CONNECT;
                    break;
                case "DELETE":
                    dVar = C20435h.d.DELETE;
                    break;
                default:
                    dVar = C20435h.d.HTTP_METHOD_UNKNOWN;
                    break;
            }
            this.f320147g.m59555r(dVar);
        }
        return this;
    }

    /* renamed from: o */
    public C78152h m245516o(int i14) {
        this.f320147g.m59556t(i14);
        return this;
    }

    /* renamed from: p */
    public void m245517p() {
        this.f320151k = true;
    }

    /* renamed from: q */
    public C78152h m245518q() {
        this.f320147g.m59557u(C20435h.e.GENERIC_CLIENT_ERROR);
        return this;
    }

    /* renamed from: r */
    public C78152h m245519r(long j14) {
        this.f320147g.m59558v(j14);
        return this;
    }

    /* renamed from: s */
    public C78152h m245520s(long j14) {
        PerfSession perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f320148h);
        this.f320147g.m59554q(j14);
        mo53668a(perfSession);
        if (perfSession.m53702e()) {
            this.f320145e.collectGaugeMetricOnce(perfSession.m53701d());
        }
        return this;
    }

    /* renamed from: t */
    public C78152h m245521t(String str) {
        if (str == null) {
            this.f320147g.m59547j();
            return this;
        }
        if (m245506j(str)) {
            this.f320147g.m59559w(str);
            return this;
        }
        f320143l.m238315j("The content type of the response is not a valid content-type:" + str);
        return this;
    }

    /* renamed from: u */
    public C78152h m245522u(long j14) {
        this.f320147g.m59560x(j14);
        return this;
    }

    /* renamed from: w */
    public C78152h m245523w(long j14) {
        this.f320147g.m59561y(j14);
        return this;
    }

    /* renamed from: x */
    public C78152h m245524x(long j14) {
        this.f320147g.m59562z(j14);
        if (SessionManager.getInstance().perfSession().m53702e()) {
            this.f320145e.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().m53701d());
        }
        return this;
    }

    /* renamed from: z */
    public C78152h m245525z(long j14) {
        this.f320147g.m59543A(j14);
        return this;
    }

    public C78152h(C5067k c5067k, C62835a c62835a, GaugeManager gaugeManager) {
        super(c62835a);
        this.f320147g = C20435h.m59493U();
        this.f320148h = new WeakReference<>(this);
        this.f320146f = c5067k;
        this.f320145e = gaugeManager;
        this.f320144d = Collections.synchronizedList(new ArrayList());
        registerForAppState();
    }
}
