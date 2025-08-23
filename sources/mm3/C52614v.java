package mm3;

import java.util.concurrent.TimeUnit;

/* compiled from: Stopwatch.java */
/* renamed from: mm3.v */
/* loaded from: classes10.dex */
public final class C52614v {

    /* renamed from: a */
    public final AbstractC52593b0 f210624a = AbstractC52593b0.m165215b();

    /* renamed from: b */
    public boolean f210625b;

    /* renamed from: c */
    public long f210626c;

    /* renamed from: d */
    public long f210627d;

    /* compiled from: Stopwatch.java */
    /* renamed from: mm3.v$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f210628a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f210628a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f210628a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f210628a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f210628a[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f210628a[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f210628a[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f210628a[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: a */
    public static String m165326a(TimeUnit timeUnit) {
        switch (a.f210628a[timeUnit.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "μs";
            case 3:
                return "ms";
            case 4:
                return "s";
            case 5:
                return "min";
            case 6:
                return "h";
            case 7:
                return "d";
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: b */
    public static TimeUnit m165327b(long j14) {
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(j14, timeUnit2) > 0) {
            return timeUnit;
        }
        TimeUnit timeUnit3 = TimeUnit.HOURS;
        if (timeUnit3.convert(j14, timeUnit2) > 0) {
            return timeUnit3;
        }
        TimeUnit timeUnit4 = TimeUnit.MINUTES;
        if (timeUnit4.convert(j14, timeUnit2) > 0) {
            return timeUnit4;
        }
        TimeUnit timeUnit5 = TimeUnit.SECONDS;
        if (timeUnit5.convert(j14, timeUnit2) > 0) {
            return timeUnit5;
        }
        TimeUnit timeUnit6 = TimeUnit.MILLISECONDS;
        if (timeUnit6.convert(j14, timeUnit2) > 0) {
            return timeUnit6;
        }
        TimeUnit timeUnit7 = TimeUnit.MICROSECONDS;
        return timeUnit7.convert(j14, timeUnit2) > 0 ? timeUnit7 : timeUnit2;
    }

    /* renamed from: c */
    public static C52614v m165328c() {
        return new C52614v();
    }

    /* renamed from: d */
    public long m165329d(TimeUnit timeUnit) {
        return timeUnit.convert(m165330e(), TimeUnit.NANOSECONDS);
    }

    /* renamed from: e */
    public final long m165330e() {
        return this.f210625b ? (this.f210624a.mo165216a() - this.f210627d) + this.f210626c : this.f210626c;
    }

    /* renamed from: f */
    public C52614v m165331f() {
        this.f210626c = 0L;
        this.f210625b = false;
        return this;
    }

    /* renamed from: g */
    public C52614v m165332g() {
        C52609q.m165303x(!this.f210625b, "This stopwatch is already running.");
        this.f210625b = true;
        this.f210627d = this.f210624a.mo165216a();
        return this;
    }

    public String toString() {
        long jM165330e = m165330e();
        TimeUnit timeUnitM165327b = m165327b(jM165330e);
        return C52608p.m165276b(jM165330e / TimeUnit.NANOSECONDS.convert(1L, timeUnitM165327b)) + " " + m165326a(timeUnitM165327b);
    }
}
