package com.salesforce.marketingcloud.internal;

import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.salesforce.marketingcloud.internal.l */
/* loaded from: classes11.dex */
public class C20163l {

    /* renamed from: c */
    private static final String f68786c = "~!SdkExecutors";

    /* renamed from: a */
    private final ExecutorService f68787a;

    /* renamed from: b */
    private final ExecutorService f68788b;

    /* renamed from: com.salesforce.marketingcloud.internal.l$a */
    public class a implements RejectedExecutionHandler {
        public a() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            C20144g.m57937e(C20163l.f68786c, "Fixed Thread Pool Task %s rejected.", runnable.toString());
        }
    }

    /* renamed from: com.salesforce.marketingcloud.internal.l$b */
    public class b implements RejectedExecutionHandler {
        public b() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            C20144g.m57937e(C20163l.f68786c, "Cached Thread Pool Task %s rejected.", runnable.toString());
        }
    }

    public C20163l() {
        this(Executors.newFixedThreadPool(1), Executors.newCachedThreadPool());
    }

    @NonNull
    /* renamed from: a */
    public ExecutorService m58121a() {
        return this.f68788b;
    }

    @NonNull
    /* renamed from: b */
    public ExecutorService m58122b() {
        return this.f68787a;
    }

    /* renamed from: c */
    public void m58123c() {
        List<Runnable> listShutdownNow;
        List<Runnable> listShutdownNow2;
        if (!this.f68787a.isShutdown()) {
            this.f68787a.shutdown();
        }
        if (!this.f68788b.isShutdown()) {
            this.f68788b.shutdown();
        }
        try {
            ExecutorService executorService = this.f68787a;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (!executorService.awaitTermination(5L, timeUnit) && (listShutdownNow2 = this.f68787a.shutdownNow()) != null && !listShutdownNow2.isEmpty()) {
                C20144g.m57927b(f68786c, "Shutdown DiskIO executor with %d tasks pending", Integer.valueOf(listShutdownNow2.size()));
            }
            if (this.f68788b.awaitTermination(5L, timeUnit) || (listShutdownNow = this.f68788b.shutdownNow()) == null || listShutdownNow.isEmpty()) {
                return;
            }
            C20144g.m57927b(f68786c, "Shutdown CachedExecutor executor with %d tasks pending", Integer.valueOf(listShutdownNow.size()));
        } catch (InterruptedException e14) {
            C20144g.m57928b(f68786c, e14, "Unable to complete executors", new Object[0]);
        }
    }

    public C20163l(@NonNull ExecutorService executorService, @NonNull ExecutorService executorService2) {
        if (executorService instanceof ThreadPoolExecutor) {
            ((ThreadPoolExecutor) executorService).setRejectedExecutionHandler(new a());
        }
        this.f68787a = executorService;
        if (executorService2 instanceof ThreadPoolExecutor) {
            ((ThreadPoolExecutor) executorService2).setRejectedExecutionHandler(new b());
        }
        this.f68788b = executorService2;
    }
}
