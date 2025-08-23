package ko3;

import ho3.C32565n;
import java.util.concurrent.TimeUnit;

/* compiled from: RequestLimiter.java */
/* renamed from: ko3.e */
/* loaded from: classes10.dex */
public class C41034e {

    /* renamed from: d */
    public static final long f159861d = TimeUnit.HOURS.toMillis(24);

    /* renamed from: e */
    public static final long f159862e = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a */
    public final C32565n f159863a = C32565n.m96415c();

    /* renamed from: b */
    public long f159864b;

    /* renamed from: c */
    public int f159865c;

    /* renamed from: c */
    public static boolean m122941c(int i14) {
        if (i14 != 429) {
            return i14 >= 500 && i14 < 600;
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m122942d(int i14) {
        return (i14 >= 200 && i14 < 300) || i14 == 401 || i14 == 404;
    }

    /* renamed from: a */
    public final synchronized long m122943a(int i14) {
        if (m122941c(i14)) {
            return (long) Math.min(Math.pow(2.0d, this.f159865c) + this.f159863a.m96421e(), f159862e);
        }
        return f159861d;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean m122944b() {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.f159865c     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto L16
            ho3.n r0 = r4.f159863a     // Catch: java.lang.Throwable -> L14
            long r0 = r0.m96419a()     // Catch: java.lang.Throwable -> L14
            long r2 = r4.f159864b     // Catch: java.lang.Throwable -> L14
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L12
            goto L16
        L12:
            r0 = 0
            goto L17
        L14:
            r0 = move-exception
            goto L19
        L16:
            r0 = 1
        L17:
            monitor-exit(r4)
            return r0
        L19:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ko3.C41034e.m122944b():boolean");
    }

    /* renamed from: e */
    public final synchronized void m122945e() {
        this.f159865c = 0;
    }

    /* renamed from: f */
    public synchronized void m122946f(int i14) {
        if (m122942d(i14)) {
            m122945e();
            return;
        }
        this.f159865c++;
        this.f159864b = this.f159863a.m96419a() + m122943a(i14);
    }
}
