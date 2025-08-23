package p376ka;

import android.annotation.TargetApi;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import com.android.volley.VolleyError;
import java.util.concurrent.BlockingQueue;

/* compiled from: NetworkDispatcher.java */
/* renamed from: ka.g */
/* loaded from: classes12.dex */
public class C38986g extends Thread {

    /* renamed from: d */
    public final BlockingQueue<AbstractC38988i<?>> f151078d;

    /* renamed from: e */
    public final InterfaceC38985f f151079e;

    /* renamed from: f */
    public final InterfaceC38980a f151080f;

    /* renamed from: g */
    public final InterfaceC38991l f151081g;

    /* renamed from: h */
    public volatile boolean f151082h = false;

    public C38986g(BlockingQueue<AbstractC38988i<?>> blockingQueue, InterfaceC38985f interfaceC38985f, InterfaceC38980a interfaceC38980a, InterfaceC38991l interfaceC38991l) {
        this.f151078d = blockingQueue;
        this.f151079e = interfaceC38985f;
        this.f151080f = interfaceC38980a;
        this.f151081g = interfaceC38991l;
    }

    /* renamed from: c */
    private void m116468c() throws InterruptedException {
        m116471d(this.f151078d.take());
    }

    @TargetApi(14)
    /* renamed from: a */
    public final void m116469a(AbstractC38988i<?> abstractC38988i) {
        TrafficStats.setThreadStatsTag(abstractC38988i.getTrafficStatsTag());
    }

    /* renamed from: b */
    public final void m116470b(AbstractC38988i<?> abstractC38988i, VolleyError volleyError) {
        this.f151081g.mo116463a(abstractC38988i, abstractC38988i.parseNetworkError(volleyError));
    }

    /* renamed from: d */
    public void m116471d(AbstractC38988i<?> abstractC38988i) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        abstractC38988i.sendEvent(3);
        try {
            try {
                try {
                    abstractC38988i.addMarker("network-queue-take");
                    if (abstractC38988i.isCanceled()) {
                        abstractC38988i.finish("network-discard-cancelled");
                        abstractC38988i.notifyListenerResponseNotUsable();
                        return;
                    }
                    m116469a(abstractC38988i);
                    C38987h c38987hMo34933a = this.f151079e.mo34933a(abstractC38988i);
                    abstractC38988i.addMarker("network-http-complete");
                    if (c38987hMo34933a.f151087e && abstractC38988i.hasHadResponseDelivered()) {
                        abstractC38988i.finish("not-modified");
                        abstractC38988i.notifyListenerResponseNotUsable();
                        return;
                    }
                    C38990k<?> networkResponse = abstractC38988i.parseNetworkResponse(c38987hMo34933a);
                    abstractC38988i.addMarker("network-parse-complete");
                    if (abstractC38988i.shouldCache() && networkResponse.f151109b != null) {
                        this.f151080f.mo34949b(abstractC38988i.getCacheKey(), networkResponse.f151109b);
                        abstractC38988i.addMarker("network-cache-written");
                    }
                    abstractC38988i.markDelivered();
                    this.f151081g.mo116464b(abstractC38988i, networkResponse);
                    abstractC38988i.notifyListenerResponseReceived(networkResponse);
                } catch (VolleyError e14) {
                    e14.m34931a(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    m116470b(abstractC38988i, e14);
                    abstractC38988i.notifyListenerResponseNotUsable();
                }
            } catch (Exception e15) {
                C38993n.m116493d(e15, "Unhandled exception %s", e15.toString());
                VolleyError volleyError = new VolleyError(e15);
                volleyError.m34931a(SystemClock.elapsedRealtime() - jElapsedRealtime);
                this.f151081g.mo116463a(abstractC38988i, volleyError);
                abstractC38988i.notifyListenerResponseNotUsable();
            }
        } finally {
            abstractC38988i.sendEvent(4);
        }
    }

    /* renamed from: e */
    public void m116472e() {
        this.f151082h = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(10);
        while (true) {
            try {
                m116468c();
            } catch (InterruptedException unused) {
                if (this.f151082h) {
                    Thread.currentThread().interrupt();
                    return;
                }
                C38993n.m116492c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
