package vo3;

import androidx.annotation.NonNull;
import ap3.C5067k;
import com.google.firebase.perf.util.Timer;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ro3.C65782a;
import uo3.C76121a;
import wo3.AbstractC80125e;

/* compiled from: HttpMetric.java */
/* renamed from: vo3.g */
/* loaded from: classes10.dex */
public class C78151g {

    /* renamed from: f */
    public static final C76121a f320137f = C76121a.m238306e();

    /* renamed from: a */
    public final C78152h f320138a;

    /* renamed from: b */
    public final Timer f320139b;

    /* renamed from: e */
    public boolean f320142e;

    /* renamed from: d */
    public boolean f320141d = false;

    /* renamed from: c */
    public final Map<String, String> f320140c = new ConcurrentHashMap();

    public C78151g(String str, String str2, C5067k c5067k, Timer timer) {
        this.f320142e = false;
        this.f320139b = timer;
        C78152h c78152hM245515n = C78152h.m245503c(c5067k).m245507B(str).m245515n(str2);
        this.f320138a = c78152hM245515n;
        c78152hM245515n.m245517p();
        if (C65782a.m206465g().m206476K()) {
            return;
        }
        f320137f.m238312g("HttpMetric feature is disabled. URL %s", str);
        this.f320142e = true;
    }

    /* renamed from: a */
    public final void m245496a(@NonNull String str, @NonNull String str2) {
        if (this.f320141d) {
            throw new IllegalArgumentException("HttpMetric has been logged already so unable to modify attributes");
        }
        if (!this.f320140c.containsKey(str) && this.f320140c.size() >= 5) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Exceeds max limit of number of attributes - %d", 5));
        }
        AbstractC80125e.m253137d(str, str2);
    }

    /* renamed from: b */
    public void m245497b(@NonNull String str, @NonNull String str2) {
        boolean z14;
        try {
            str = str.trim();
            str2 = str2.trim();
            m245496a(str, str2);
            f320137f.m238308b("Setting attribute '%s' to %s on network request '%s'", str, str2, this.f320138a.m245512f());
            z14 = true;
        } catch (Exception e14) {
            f320137f.m238310d("Cannot set attribute '%s' with value '%s' (%s)", str, str2, e14.getMessage());
            z14 = false;
        }
        if (z14) {
            this.f320140c.put(str, str2);
        }
    }

    /* renamed from: c */
    public void m245498c(int i14) {
        this.f320138a.m245516o(i14);
    }

    /* renamed from: d */
    public void m245499d(long j14) {
        this.f320138a.m245519r(j14);
    }

    /* renamed from: e */
    public void m245500e(String str) {
        this.f320138a.m245521t(str);
    }

    /* renamed from: f */
    public void m245501f() {
        this.f320139b.m53721g();
        this.f320138a.m245520s(this.f320139b.m53720e());
    }

    /* renamed from: g */
    public void m245502g() {
        if (this.f320142e) {
            return;
        }
        this.f320138a.m245524x(this.f320139b.m53718c()).m245514k(this.f320140c).m245509b();
        this.f320141d = true;
    }
}
