package p376ka;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import p376ka.AbstractC38988i;
import p376ka.InterfaceC38980a;

/* compiled from: WaitingRequestManager.java */
/* renamed from: ka.o */
/* loaded from: classes12.dex */
public class C38994o implements AbstractC38988i.b {

    /* renamed from: b */
    public final InterfaceC38991l f151122b;

    /* renamed from: d */
    public final C38981b f151124d;

    /* renamed from: e */
    public final BlockingQueue<AbstractC38988i<?>> f151125e;

    /* renamed from: a */
    public final Map<String, List<AbstractC38988i<?>>> f151121a = new HashMap();

    /* renamed from: c */
    public final C38989j f151123c = null;

    public C38994o(@NonNull C38981b c38981b, @NonNull BlockingQueue<AbstractC38988i<?>> blockingQueue, InterfaceC38991l interfaceC38991l) {
        this.f151122b = interfaceC38991l;
        this.f151124d = c38981b;
        this.f151125e = blockingQueue;
    }

    @Override // p376ka.AbstractC38988i.b
    /* renamed from: a */
    public synchronized void mo116475a(AbstractC38988i<?> abstractC38988i) {
        BlockingQueue<AbstractC38988i<?>> blockingQueue;
        try {
            String cacheKey = abstractC38988i.getCacheKey();
            List<AbstractC38988i<?>> listRemove = this.f151121a.remove(cacheKey);
            if (listRemove != null && !listRemove.isEmpty()) {
                if (C38993n.f151113b) {
                    C38993n.m116494e("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(listRemove.size()), cacheKey);
                }
                AbstractC38988i<?> abstractC38988iRemove = listRemove.remove(0);
                this.f151121a.put(cacheKey, listRemove);
                abstractC38988iRemove.setNetworkRequestCompleteListener(this);
                C38989j c38989j = this.f151123c;
                if (c38989j != null) {
                    c38989j.m116482f(abstractC38988iRemove);
                } else if (this.f151124d != null && (blockingQueue = this.f151125e) != null) {
                    try {
                        blockingQueue.put(abstractC38988iRemove);
                    } catch (InterruptedException e14) {
                        C38993n.m116492c("Couldn't add request to queue. %s", e14.toString());
                        Thread.currentThread().interrupt();
                        this.f151124d.m116458d();
                    }
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // p376ka.AbstractC38988i.b
    /* renamed from: b */
    public void mo116476b(AbstractC38988i<?> abstractC38988i, C38990k<?> c38990k) {
        List<AbstractC38988i<?>> listRemove;
        InterfaceC38980a.a aVar = c38990k.f151109b;
        if (aVar == null || aVar.m116452a()) {
            mo116475a(abstractC38988i);
            return;
        }
        String cacheKey = abstractC38988i.getCacheKey();
        synchronized (this) {
            listRemove = this.f151121a.remove(cacheKey);
        }
        if (listRemove != null) {
            if (C38993n.f151113b) {
                C38993n.m116494e("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(listRemove.size()), cacheKey);
            }
            Iterator<AbstractC38988i<?>> it = listRemove.iterator();
            while (it.hasNext()) {
                this.f151122b.mo116464b(it.next(), c38990k);
            }
        }
    }

    /* renamed from: c */
    public synchronized boolean m116499c(AbstractC38988i<?> abstractC38988i) {
        try {
            String cacheKey = abstractC38988i.getCacheKey();
            if (!this.f151121a.containsKey(cacheKey)) {
                this.f151121a.put(cacheKey, null);
                abstractC38988i.setNetworkRequestCompleteListener(this);
                if (C38993n.f151113b) {
                    C38993n.m116491b("new request, sending to network %s", cacheKey);
                }
                return false;
            }
            List<AbstractC38988i<?>> arrayList = this.f151121a.get(cacheKey);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            abstractC38988i.addMarker("waiting-for-response");
            arrayList.add(abstractC38988i);
            this.f151121a.put(cacheKey, arrayList);
            if (C38993n.f151113b) {
                C38993n.m116491b("Request for cacheKey=%s is in flight, putting on hold.", cacheKey);
            }
            return true;
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
