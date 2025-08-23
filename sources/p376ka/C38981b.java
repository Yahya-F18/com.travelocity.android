package p376ka;

import android.os.Process;
import java.util.concurrent.BlockingQueue;
import p376ka.InterfaceC38980a;

/* compiled from: CacheDispatcher.java */
/* renamed from: ka.b */
/* loaded from: classes12.dex */
public class C38981b extends Thread {

    /* renamed from: j */
    public static final boolean f151057j = C38993n.f151113b;

    /* renamed from: d */
    public final BlockingQueue<AbstractC38988i<?>> f151058d;

    /* renamed from: e */
    public final BlockingQueue<AbstractC38988i<?>> f151059e;

    /* renamed from: f */
    public final InterfaceC38980a f151060f;

    /* renamed from: g */
    public final InterfaceC38991l f151061g;

    /* renamed from: h */
    public volatile boolean f151062h = false;

    /* renamed from: i */
    public final C38994o f151063i;

    /* compiled from: CacheDispatcher.java */
    /* renamed from: ka.b$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ AbstractC38988i f151064d;

        public a(AbstractC38988i abstractC38988i) {
            this.f151064d = abstractC38988i;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            try {
                C38981b.this.f151059e.put(this.f151064d);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public C38981b(BlockingQueue<AbstractC38988i<?>> blockingQueue, BlockingQueue<AbstractC38988i<?>> blockingQueue2, InterfaceC38980a interfaceC38980a, InterfaceC38991l interfaceC38991l) {
        this.f151058d = blockingQueue;
        this.f151059e = blockingQueue2;
        this.f151060f = interfaceC38980a;
        this.f151061g = interfaceC38991l;
        this.f151063i = new C38994o(this, blockingQueue2, interfaceC38991l);
    }

    /* renamed from: b */
    private void m116456b() throws InterruptedException {
        m116457c(this.f151058d.take());
    }

    /* renamed from: c */
    public void m116457c(AbstractC38988i<?> abstractC38988i) throws InterruptedException {
        abstractC38988i.addMarker("cache-queue-take");
        abstractC38988i.sendEvent(1);
        try {
            if (abstractC38988i.isCanceled()) {
                abstractC38988i.finish("cache-discard-canceled");
                return;
            }
            InterfaceC38980a.a aVar = this.f151060f.get(abstractC38988i.getCacheKey());
            if (aVar == null) {
                abstractC38988i.addMarker("cache-miss");
                if (!this.f151063i.m116499c(abstractC38988i)) {
                    this.f151059e.put(abstractC38988i);
                }
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (aVar.m116453b(jCurrentTimeMillis)) {
                abstractC38988i.addMarker("cache-hit-expired");
                abstractC38988i.setCacheEntry(aVar);
                if (!this.f151063i.m116499c(abstractC38988i)) {
                    this.f151059e.put(abstractC38988i);
                }
                return;
            }
            abstractC38988i.addMarker("cache-hit");
            C38990k<?> networkResponse = abstractC38988i.parseNetworkResponse(new C38987h(aVar.f151049a, aVar.f151055g));
            abstractC38988i.addMarker("cache-hit-parsed");
            if (!networkResponse.m116489b()) {
                abstractC38988i.addMarker("cache-parsing-failed");
                this.f151060f.mo34948a(abstractC38988i.getCacheKey(), true);
                abstractC38988i.setCacheEntry(null);
                if (!this.f151063i.m116499c(abstractC38988i)) {
                    this.f151059e.put(abstractC38988i);
                }
                return;
            }
            if (aVar.m116454c(jCurrentTimeMillis)) {
                abstractC38988i.addMarker("cache-hit-refresh-needed");
                abstractC38988i.setCacheEntry(aVar);
                networkResponse.f151111d = true;
                if (this.f151063i.m116499c(abstractC38988i)) {
                    this.f151061g.mo116464b(abstractC38988i, networkResponse);
                } else {
                    this.f151061g.mo116465c(abstractC38988i, networkResponse, new a(abstractC38988i));
                }
            } else {
                this.f151061g.mo116464b(abstractC38988i, networkResponse);
            }
        } finally {
            abstractC38988i.sendEvent(2);
        }
    }

    /* renamed from: d */
    public void m116458d() {
        this.f151062h = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        if (f151057j) {
            C38993n.m116494e("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f151060f.initialize();
        while (true) {
            try {
                m116456b();
            } catch (InterruptedException unused) {
                if (this.f151062h) {
                    Thread.currentThread().interrupt();
                    return;
                }
                C38993n.m116492c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
