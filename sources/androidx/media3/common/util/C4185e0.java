package androidx.media3.common.util;

import android.os.SystemClock;
import java.util.concurrent.TimeoutException;

/* compiled from: TimestampAdjuster.java */
/* renamed from: androidx.media3.common.util.e0 */
/* loaded from: classes.dex */
public final class C4185e0 {

    /* renamed from: a */
    public long f22986a;

    /* renamed from: b */
    public long f22987b;

    /* renamed from: c */
    public long f22988c;

    /* renamed from: d */
    public final ThreadLocal<Long> f22989d = new ThreadLocal<>();

    public C4185e0(long j14) {
        m19139i(j14);
    }

    /* renamed from: h */
    public static long m19129h(long j14) {
        return (j14 * 1000000) / 90000;
    }

    /* renamed from: k */
    public static long m19130k(long j14) {
        return (j14 * 90000) / 1000000;
    }

    /* renamed from: l */
    public static long m19131l(long j14) {
        return m19130k(j14) % 8589934592L;
    }

    /* renamed from: a */
    public synchronized long m19132a(long j14) {
        if (j14 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!m19138g()) {
                long jLongValue = this.f22986a;
                if (jLongValue == 9223372036854775806L) {
                    jLongValue = ((Long) C4176a.m19074e(this.f22989d.get())).longValue();
                }
                this.f22987b = jLongValue - j14;
                notifyAll();
            }
            this.f22988c = j14;
            return j14 + this.f22987b;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: b */
    public synchronized long m19133b(long j14) {
        if (j14 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j15 = this.f22988c;
            if (j15 != -9223372036854775807L) {
                long jM19130k = m19130k(j15);
                long j16 = (4294967296L + jM19130k) / 8589934592L;
                long j17 = ((j16 - 1) * 8589934592L) + j14;
                j14 += j16 * 8589934592L;
                if (Math.abs(j17 - jM19130k) < Math.abs(j14 - jM19130k)) {
                    j14 = j17;
                }
            }
            return m19132a(m19129h(j14));
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: c */
    public synchronized long m19134c(long j14) {
        if (j14 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j15 = this.f22988c;
            if (j15 != -9223372036854775807L) {
                long jM19130k = m19130k(j15);
                long j16 = jM19130k / 8589934592L;
                long j17 = (j16 * 8589934592L) + j14;
                j14 += (j16 + 1) * 8589934592L;
                if (j17 >= jM19130k) {
                    j14 = j17;
                }
            }
            return m19132a(m19129h(j14));
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: d */
    public synchronized long m19135d() {
        long j14;
        j14 = this.f22986a;
        if (j14 == Long.MAX_VALUE || j14 == 9223372036854775806L) {
            j14 = -9223372036854775807L;
        }
        return j14;
    }

    /* renamed from: e */
    public synchronized long m19136e() {
        long j14;
        try {
            j14 = this.f22988c;
        } catch (Throwable th4) {
            throw th4;
        }
        return j14 != -9223372036854775807L ? j14 + this.f22987b : m19135d();
    }

    /* renamed from: f */
    public synchronized long m19137f() {
        return this.f22987b;
    }

    /* renamed from: g */
    public synchronized boolean m19138g() {
        return this.f22987b != -9223372036854775807L;
    }

    /* renamed from: i */
    public synchronized void m19139i(long j14) {
        this.f22986a = j14;
        this.f22987b = j14 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f22988c = -9223372036854775807L;
    }

    /* renamed from: j */
    public synchronized void m19140j(boolean z14, long j14, long j15) throws InterruptedException, TimeoutException {
        try {
            C4176a.m19076g(this.f22986a == 9223372036854775806L);
            if (m19138g()) {
                return;
            }
            if (z14) {
                this.f22989d.set(Long.valueOf(j14));
            } else {
                long jElapsedRealtime = 0;
                long j16 = j15;
                while (!m19138g()) {
                    if (j15 == 0) {
                        wait();
                    } else {
                        C4176a.m19076g(j16 > 0);
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        wait(j16);
                        jElapsedRealtime += SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        if (jElapsedRealtime >= j15 && !m19138g()) {
                            throw new TimeoutException("TimestampAdjuster failed to initialize in " + j15 + " milliseconds");
                        }
                        j16 = j15 - jElapsedRealtime;
                    }
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
