package cr3;

import dr3.AbstractC23045d;
import dr3.C23050i;
import dr3.C23051j;
import fr3.C27938q;
import gr3.C30615b;
import java.io.IOException;
import java.lang.ref.Reference;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ConnectionPool.java */
/* renamed from: cr3.j */
/* loaded from: classes11.dex */
public final class C20567j {

    /* renamed from: g */
    public static final C20567j f70788g;

    /* renamed from: a */
    public final Executor f70789a;

    /* renamed from: b */
    public final int f70790b;

    /* renamed from: c */
    public final long f70791c;

    /* renamed from: d */
    public Runnable f70792d;

    /* renamed from: e */
    public final Deque<C30615b> f70793e;

    /* renamed from: f */
    public final C23050i f70794f;

    /* compiled from: ConnectionPool.java */
    /* renamed from: cr3.j$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            while (true) {
                long jM60125a = C20567j.this.m60125a(System.nanoTime());
                if (jM60125a == -1) {
                    return;
                }
                if (jM60125a > 0) {
                    long j14 = jM60125a / 1000000;
                    long j15 = jM60125a - (1000000 * j14);
                    synchronized (C20567j.this) {
                        try {
                            C20567j.this.wait(j14, (int) j15);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
        }
    }

    static {
        String property = System.getProperty("http.keepAlive");
        String property2 = System.getProperty("http.keepAliveDuration");
        String property3 = System.getProperty("http.maxConnections");
        long j14 = property2 != null ? Long.parseLong(property2) : 300000L;
        if (property != null && !Boolean.parseBoolean(property)) {
            f70788g = new C20567j(0, j14);
        } else if (property3 != null) {
            f70788g = new C20567j(Integer.parseInt(property3), j14);
        } else {
            f70788g = new C20567j(5, j14);
        }
    }

    public C20567j(int i14, long j14) {
        this(i14, j14, TimeUnit.MILLISECONDS);
    }

    /* renamed from: d */
    public static C20567j m60124d() {
        return f70788g;
    }

    /* renamed from: a */
    public long m60125a(long j14) throws IOException {
        synchronized (this) {
            try {
                int i14 = 0;
                long j15 = Long.MIN_VALUE;
                C30615b c30615b = null;
                int i15 = 0;
                for (C30615b c30615b2 : this.f70793e) {
                    if (m60128e(c30615b2, j14) > 0) {
                        i15++;
                    } else {
                        i14++;
                        long j16 = j14 - c30615b2.f114416l;
                        if (j16 > j15) {
                            c30615b = c30615b2;
                            j15 = j16;
                        }
                    }
                }
                long j17 = this.f70791c;
                if (j15 < j17 && i14 <= this.f70790b) {
                    if (i14 > 0) {
                        return j17 - j15;
                    }
                    if (i15 > 0) {
                        return j17;
                    }
                    return -1L;
                }
                this.f70793e.remove(c30615b);
                C23051j.m67549d(c30615b.m91429i());
                return 0L;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: b */
    public boolean m60126b(C30615b c30615b) {
        if (c30615b.f114415k || this.f70790b == 0) {
            this.f70793e.remove(c30615b);
            return true;
        }
        notifyAll();
        return false;
    }

    /* renamed from: c */
    public C30615b m60127c(C20558a c20558a, C27938q c27938q) {
        for (C30615b c30615b : this.f70793e) {
            if (c30615b.f114414j.size() < c30615b.m91422b() && c20558a.equals(c30615b.mo60123a().f70907a) && !c30615b.f114415k) {
                c27938q.m83236a(c30615b);
                return c30615b;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final int m60128e(C30615b c30615b, long j14) {
        List<Reference<C27938q>> list = c30615b.f114414j;
        int i14 = 0;
        while (i14 < list.size()) {
            if (list.get(i14).get() != null) {
                i14++;
            } else {
                AbstractC23045d.f79885a.warning("A connection to " + c30615b.mo60123a().m60356a().m60056m() + " was leaked. Did you forget to close a response body?");
                list.remove(i14);
                c30615b.f114415k = true;
                if (list.isEmpty()) {
                    c30615b.f114416l = j14 - this.f70791c;
                    return 0;
                }
            }
        }
        return list.size();
    }

    /* renamed from: f */
    public void m60129f(C30615b c30615b) {
        if (this.f70793e.isEmpty()) {
            this.f70789a.execute(this.f70792d);
        }
        this.f70793e.add(c30615b);
    }

    public C20567j(int i14, long j14, TimeUnit timeUnit) {
        this.f70789a = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C23051j.m67564s("OkHttp ConnectionPool", true));
        this.f70792d = new a();
        this.f70793e = new ArrayDeque();
        this.f70794f = new C23050i();
        this.f70790b = i14;
        this.f70791c = timeUnit.toNanos(j14);
        if (j14 > 0) {
            return;
        }
        throw new IllegalArgumentException("keepAliveDuration <= 0: " + j14);
    }
}
