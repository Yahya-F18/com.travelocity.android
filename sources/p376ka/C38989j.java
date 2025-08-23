package p376ka;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RequestQueue.java */
/* renamed from: ka.j */
/* loaded from: classes12.dex */
public class C38989j {

    /* renamed from: a */
    public final AtomicInteger f151097a;

    /* renamed from: b */
    public final Set<AbstractC38988i<?>> f151098b;

    /* renamed from: c */
    public final PriorityBlockingQueue<AbstractC38988i<?>> f151099c;

    /* renamed from: d */
    public final PriorityBlockingQueue<AbstractC38988i<?>> f151100d;

    /* renamed from: e */
    public final InterfaceC38980a f151101e;

    /* renamed from: f */
    public final InterfaceC38985f f151102f;

    /* renamed from: g */
    public final InterfaceC38991l f151103g;

    /* renamed from: h */
    public final C38986g[] f151104h;

    /* renamed from: i */
    public C38981b f151105i;

    /* renamed from: j */
    public final List<b> f151106j;

    /* renamed from: k */
    public final List<a> f151107k;

    /* compiled from: RequestQueue.java */
    /* renamed from: ka.j$a */
    public interface a {
        /* renamed from: a */
        void m116485a(AbstractC38988i<?> abstractC38988i, int i14);
    }

    /* compiled from: RequestQueue.java */
    @Deprecated
    /* renamed from: ka.j$b */
    public interface b<T> {
        /* renamed from: a */
        void m116486a(AbstractC38988i<T> abstractC38988i);
    }

    public C38989j(InterfaceC38980a interfaceC38980a, InterfaceC38985f interfaceC38985f, int i14, InterfaceC38991l interfaceC38991l) {
        this.f151097a = new AtomicInteger();
        this.f151098b = new HashSet();
        this.f151099c = new PriorityBlockingQueue<>();
        this.f151100d = new PriorityBlockingQueue<>();
        this.f151106j = new ArrayList();
        this.f151107k = new ArrayList();
        this.f151101e = interfaceC38980a;
        this.f151102f = interfaceC38985f;
        this.f151104h = new C38986g[i14];
        this.f151103g = interfaceC38991l;
    }

    /* renamed from: a */
    public <T> AbstractC38988i<T> m116477a(AbstractC38988i<T> abstractC38988i) {
        abstractC38988i.setRequestQueue(this);
        synchronized (this.f151098b) {
            this.f151098b.add(abstractC38988i);
        }
        abstractC38988i.setSequence(m116480d());
        abstractC38988i.addMarker("add-to-queue");
        m116481e(abstractC38988i, 0);
        m116478b(abstractC38988i);
        return abstractC38988i;
    }

    /* renamed from: b */
    public <T> void m116478b(AbstractC38988i<T> abstractC38988i) {
        if (abstractC38988i.shouldCache()) {
            this.f151099c.add(abstractC38988i);
        } else {
            m116482f(abstractC38988i);
        }
    }

    /* renamed from: c */
    public <T> void m116479c(AbstractC38988i<T> abstractC38988i) {
        synchronized (this.f151098b) {
            this.f151098b.remove(abstractC38988i);
        }
        synchronized (this.f151106j) {
            try {
                Iterator<b> it = this.f151106j.iterator();
                while (it.hasNext()) {
                    it.next().m116486a(abstractC38988i);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        m116481e(abstractC38988i, 5);
    }

    /* renamed from: d */
    public int m116480d() {
        return this.f151097a.incrementAndGet();
    }

    /* renamed from: e */
    public void m116481e(AbstractC38988i<?> abstractC38988i, int i14) {
        synchronized (this.f151107k) {
            try {
                Iterator<a> it = this.f151107k.iterator();
                while (it.hasNext()) {
                    it.next().m116485a(abstractC38988i, i14);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: f */
    public <T> void m116482f(AbstractC38988i<T> abstractC38988i) {
        this.f151100d.add(abstractC38988i);
    }

    /* renamed from: g */
    public void m116483g() {
        m116484h();
        C38981b c38981b = new C38981b(this.f151099c, this.f151100d, this.f151101e, this.f151103g);
        this.f151105i = c38981b;
        c38981b.start();
        for (int i14 = 0; i14 < this.f151104h.length; i14++) {
            C38986g c38986g = new C38986g(this.f151100d, this.f151102f, this.f151101e, this.f151103g);
            this.f151104h[i14] = c38986g;
            c38986g.start();
        }
    }

    /* renamed from: h */
    public void m116484h() {
        C38981b c38981b = this.f151105i;
        if (c38981b != null) {
            c38981b.m116458d();
        }
        for (C38986g c38986g : this.f151104h) {
            if (c38986g != null) {
                c38986g.m116472e();
            }
        }
    }

    public C38989j(InterfaceC38980a interfaceC38980a, InterfaceC38985f interfaceC38985f, int i14) {
        this(interfaceC38980a, interfaceC38985f, i14, new C38983d(new Handler(Looper.getMainLooper())));
    }

    public C38989j(InterfaceC38980a interfaceC38980a, InterfaceC38985f interfaceC38985f) {
        this(interfaceC38980a, interfaceC38985f, 4);
    }
}
