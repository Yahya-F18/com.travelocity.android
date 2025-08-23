package wo3;

import android.content.Context;
import androidx.annotation.NonNull;
import bp3.C6849l;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import cp3.C20435h;
import java.net.URI;
import uo3.C76121a;

/* compiled from: FirebasePerfNetworkValidator.java */
/* renamed from: wo3.c */
/* loaded from: classes10.dex */
public final class C80123c extends AbstractC80125e {

    /* renamed from: c */
    public static final C76121a f330982c = C76121a.m238306e();

    /* renamed from: a */
    public final C20435h f330983a;

    /* renamed from: b */
    public final Context f330984b;

    public C80123c(C20435h c20435h, Context context) {
        this.f330984b = context;
        this.f330983a = c20435h;
    }

    @Override // wo3.AbstractC80125e
    /* renamed from: c */
    public boolean mo253110c() {
        if (m253115j(this.f330983a.m59519K())) {
            f330982c.m238315j("URL is missing:" + this.f330983a.m59519K());
            return false;
        }
        URI uriM253112g = m253112g(this.f330983a.m59519K());
        if (uriM253112g == null) {
            f330982c.m238315j("URL cannot be parsed");
            return false;
        }
        if (!m253113h(uriM253112g, this.f330984b)) {
            f330982c.m238315j("URL fails allowlist rule: " + uriM253112g);
            return false;
        }
        if (!m253116k(uriM253112g.getHost())) {
            f330982c.m238315j("URL host is null or invalid");
            return false;
        }
        if (!m253121p(uriM253112g.getScheme())) {
            f330982c.m238315j("URL scheme is null or invalid");
            return false;
        }
        if (!m253123r(uriM253112g.getUserInfo())) {
            f330982c.m238315j("URL user info is null");
            return false;
        }
        if (!m253120o(uriM253112g.getPort())) {
            f330982c.m238315j("URL port is less than or equal to 0");
            return false;
        }
        if (!m253117l(this.f330983a.m59521M() ? this.f330983a.m59510A() : null)) {
            f330982c.m238315j("HTTP Method is null or invalid: " + this.f330983a.m59510A());
            return false;
        }
        if (this.f330983a.m59522N() && !m253118m(this.f330983a.m59511B())) {
            f330982c.m238315j("HTTP ResponseCode is a negative value:" + this.f330983a.m59511B());
            return false;
        }
        if (this.f330983a.m59523O() && !m253119n(this.f330983a.m59513E())) {
            f330982c.m238315j("Request Payload is a negative value:" + this.f330983a.m59513E());
            return false;
        }
        if (this.f330983a.m59524P() && !m253119n(this.f330983a.m59515G())) {
            f330982c.m238315j("Response Payload is a negative value:" + this.f330983a.m59515G());
            return false;
        }
        if (!this.f330983a.m59520L() || this.f330983a.m59542y() <= 0) {
            f330982c.m238315j("Start time of the request is null, or zero, or a negative value:" + this.f330983a.m59542y());
            return false;
        }
        if (this.f330983a.m59525Q() && !m253122q(this.f330983a.m59516H())) {
            f330982c.m238315j("Time to complete the request is a negative value:" + this.f330983a.m59516H());
            return false;
        }
        if (this.f330983a.m59527S() && !m253122q(this.f330983a.m59518J())) {
            f330982c.m238315j("Time from the start of the request to the start of the response is null or a negative value:" + this.f330983a.m59518J());
            return false;
        }
        if (this.f330983a.m59526R() && this.f330983a.m59517I() > 0) {
            if (this.f330983a.m59522N()) {
                return true;
            }
            f330982c.m238315j("Did not receive a HTTP Response Code");
            return false;
        }
        f330982c.m238315j("Time from the start of the request to the end of the response is null, negative or zero:" + this.f330983a.m59517I());
        return false;
    }

    /* renamed from: g */
    public final URI m253112g(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URI.create(str);
        } catch (IllegalArgumentException | IllegalStateException e14) {
            f330982c.m238316k("getResultUrl throws exception %s", e14.getMessage());
            return null;
        }
    }

    /* renamed from: h */
    public final boolean m253113h(URI uri, @NonNull Context context) {
        if (uri == null) {
            return false;
        }
        return C6849l.m29492a(uri, context);
    }

    /* renamed from: i */
    public final boolean m253114i(String str) {
        if (str == null) {
            return true;
        }
        return str.trim().isEmpty();
    }

    /* renamed from: j */
    public final boolean m253115j(String str) {
        return m253114i(str);
    }

    /* renamed from: k */
    public final boolean m253116k(String str) {
        return (str == null || m253114i(str) || str.length() > 255) ? false : true;
    }

    /* renamed from: l */
    public boolean m253117l(C20435h.d dVar) {
        return (dVar == null || dVar == C20435h.d.HTTP_METHOD_UNKNOWN) ? false : true;
    }

    /* renamed from: m */
    public final boolean m253118m(int i14) {
        return i14 > 0;
    }

    /* renamed from: n */
    public final boolean m253119n(long j14) {
        return j14 >= 0;
    }

    /* renamed from: o */
    public final boolean m253120o(int i14) {
        return i14 == -1 || i14 > 0;
    }

    /* renamed from: p */
    public final boolean m253121p(String str) {
        if (str == null) {
            return false;
        }
        return "http".equalsIgnoreCase(str) || CarSearchUrlQueryParams.SCHEME_HTTPS.equalsIgnoreCase(str);
    }

    /* renamed from: q */
    public final boolean m253122q(long j14) {
        return j14 >= 0;
    }

    /* renamed from: r */
    public final boolean m253123r(String str) {
        return str == null;
    }
}
