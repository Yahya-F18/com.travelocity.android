package ap3;

import android.content.Context;
import androidx.annotation.NonNull;
import bp3.C6838a;
import bp3.C6846i;
import bp3.C6851n;
import bp3.EnumC6840c;
import com.expedia.p125lx.common.MapConstants;
import com.google.firebase.perf.util.Timer;
import cp3.C20436i;
import cp3.C20438k;
import cp3.EnumC20439l;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import ro3.C65782a;
import uo3.C76121a;

/* compiled from: RateLimiter.java */
/* renamed from: ap3.d */
/* loaded from: classes10.dex */
public final class C5060d {

    /* renamed from: a */
    public final C65782a f27474a;

    /* renamed from: b */
    public final double f27475b;

    /* renamed from: c */
    public final double f27476c;

    /* renamed from: d */
    public a f27477d;

    /* renamed from: e */
    public a f27478e;

    /* renamed from: f */
    public boolean f27479f;

    /* compiled from: RateLimiter.java */
    /* renamed from: ap3.d$a */
    public static class a {

        /* renamed from: k */
        public static final C76121a f27480k = C76121a.m238306e();

        /* renamed from: l */
        public static final long f27481l = TimeUnit.SECONDS.toMicros(1);

        /* renamed from: a */
        public final C6838a f27482a;

        /* renamed from: b */
        public final boolean f27483b;

        /* renamed from: c */
        public Timer f27484c;

        /* renamed from: d */
        public C6846i f27485d;

        /* renamed from: e */
        public long f27486e;

        /* renamed from: f */
        public double f27487f;

        /* renamed from: g */
        public C6846i f27488g;

        /* renamed from: h */
        public C6846i f27489h;

        /* renamed from: i */
        public long f27490i;

        /* renamed from: j */
        public long f27491j;

        public a(C6846i c6846i, long j14, C6838a c6838a, C65782a c65782a, String str, boolean z14) {
            this.f27482a = c6838a;
            this.f27486e = j14;
            this.f27485d = c6846i;
            this.f27487f = j14;
            this.f27484c = c6838a.m29472a();
            m23961g(c65782a, str, z14);
            this.f27483b = z14;
        }

        /* renamed from: c */
        public static long m23955c(C65782a c65782a, String str) {
            return str == "Trace" ? c65782a.m206470E() : c65782a.m206497q();
        }

        /* renamed from: d */
        public static long m23956d(C65782a c65782a, String str) {
            return str == "Trace" ? c65782a.m206500t() : c65782a.m206500t();
        }

        /* renamed from: e */
        public static long m23957e(C65782a c65782a, String str) {
            return str == "Trace" ? c65782a.m206471F() : c65782a.m206498r();
        }

        /* renamed from: f */
        public static long m23958f(C65782a c65782a, String str) {
            return str == "Trace" ? c65782a.m206500t() : c65782a.m206500t();
        }

        /* renamed from: a */
        public synchronized void m23959a(boolean z14) {
            try {
                this.f27485d = z14 ? this.f27488g : this.f27489h;
                this.f27486e = z14 ? this.f27490i : this.f27491j;
            } catch (Throwable th4) {
                throw th4;
            }
        }

        /* renamed from: b */
        public synchronized boolean m23960b(@NonNull C20436i c20436i) {
            try {
                Timer timerM29472a = this.f27482a.m29472a();
                double dM53719d = (this.f27484c.m53719d(timerM29472a) * this.f27485d.m29488a()) / f27481l;
                if (dM53719d > MapConstants.DEFAULT_COORDINATE) {
                    this.f27487f = Math.min(this.f27487f + dM53719d, this.f27486e);
                    this.f27484c = timerM29472a;
                }
                double d14 = this.f27487f;
                if (d14 >= 1.0d) {
                    this.f27487f = d14 - 1.0d;
                    return true;
                }
                if (this.f27483b) {
                    f27480k.m238315j("Exceeded log rate limit, dropping the log.");
                }
                return false;
            } catch (Throwable th4) {
                throw th4;
            }
        }

        /* renamed from: g */
        public final void m23961g(C65782a c65782a, String str, boolean z14) {
            long jM23958f = m23958f(c65782a, str);
            long jM23957e = m23957e(c65782a, str);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            C6846i c6846i = new C6846i(jM23957e, jM23958f, timeUnit);
            this.f27488g = c6846i;
            this.f27490i = jM23957e;
            if (z14) {
                f27480k.m238308b("Foreground %s logging rate:%f, burst capacity:%d", str, c6846i, Long.valueOf(jM23957e));
            }
            long jM23956d = m23956d(c65782a, str);
            long jM23955c = m23955c(c65782a, str);
            C6846i c6846i2 = new C6846i(jM23955c, jM23956d, timeUnit);
            this.f27489h = c6846i2;
            this.f27491j = jM23955c;
            if (z14) {
                f27480k.m238308b("Background %s logging rate:%f, capacity:%d", str, c6846i2, Long.valueOf(jM23955c));
            }
        }
    }

    public C5060d(@NonNull Context context, C6846i c6846i, long j14) {
        this(c6846i, j14, new C6838a(), m23945b(), m23945b(), C65782a.m206465g());
        this.f27479f = C6851n.m29495b(context);
    }

    /* renamed from: b */
    public static double m23945b() {
        return new Random().nextDouble();
    }

    /* renamed from: a */
    public void m23946a(boolean z14) {
        this.f27477d.m23959a(z14);
        this.f27478e.m23959a(z14);
    }

    /* renamed from: c */
    public final boolean m23947c(List<C20438k> list) {
        return list.size() > 0 && list.get(0).m59601m() > 0 && list.get(0).m59600l(0) == EnumC20439l.GAUGES_AND_SYSTEM_EVENTS;
    }

    /* renamed from: d */
    public final boolean m23948d() {
        return this.f27476c < this.f27474a.m206487f();
    }

    /* renamed from: e */
    public final boolean m23949e() {
        return this.f27475b < this.f27474a.m206499s();
    }

    /* renamed from: f */
    public final boolean m23950f() {
        return this.f27475b < this.f27474a.m206472G();
    }

    /* renamed from: g */
    public boolean m23951g(C20436i c20436i) {
        boolean zM23960b;
        if (!m23954j(c20436i)) {
            return false;
        }
        if (c20436i.mo59580e()) {
            zM23960b = this.f27478e.m23960b(c20436i);
        } else {
            if (!c20436i.mo59581f()) {
                return true;
            }
            zM23960b = this.f27477d.m23960b(c20436i);
        }
        return !zM23960b;
    }

    /* renamed from: h */
    public boolean m23952h(C20436i c20436i) {
        if (c20436i.mo59581f() && !m23950f() && !m23947c(c20436i.mo59582g().m59627E())) {
            return false;
        }
        if (!m23953i(c20436i) || m23948d() || m23947c(c20436i.mo59582g().m59627E())) {
            return !c20436i.mo59580e() || m23949e() || m23947c(c20436i.mo59577a().m59512D());
        }
        return false;
    }

    /* renamed from: i */
    public boolean m23953i(C20436i c20436i) {
        return c20436i.mo59581f() && c20436i.mo59582g().getName().startsWith("_st_") && c20436i.mo59582g().m59637u("Hosting_activity");
    }

    /* renamed from: j */
    public boolean m23954j(@NonNull C20436i c20436i) {
        return (!c20436i.mo59581f() || (!(c20436i.mo59582g().getName().equals(EnumC6840c.FOREGROUND_TRACE_NAME.toString()) || c20436i.mo59582g().getName().equals(EnumC6840c.BACKGROUND_TRACE_NAME.toString())) || c20436i.mo59582g().m59639x() <= 0)) && !c20436i.mo59579d();
    }

    public C5060d(C6846i c6846i, long j14, C6838a c6838a, double d14, double d15, C65782a c65782a) {
        this.f27477d = null;
        this.f27478e = null;
        boolean z14 = false;
        this.f27479f = false;
        C6851n.m29494a(MapConstants.DEFAULT_COORDINATE <= d14 && d14 < 1.0d, "Sampling bucket ID should be in range [0.0, 1.0).");
        if (MapConstants.DEFAULT_COORDINATE <= d15 && d15 < 1.0d) {
            z14 = true;
        }
        C6851n.m29494a(z14, "Fragment sampling bucket ID should be in range [0.0, 1.0).");
        this.f27475b = d14;
        this.f27476c = d15;
        this.f27474a = c65782a;
        this.f27477d = new a(c6846i, j14, c6838a, c65782a, "Trace", this.f27479f);
        this.f27478e = new a(c6846i, j14, c6838a, c65782a, "Network", this.f27479f);
    }
}
