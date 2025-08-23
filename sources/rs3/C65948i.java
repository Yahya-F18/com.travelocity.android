package rs3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;

/* compiled from: SchedulerPoolFactory.java */
/* renamed from: rs3.i */
/* loaded from: classes11.dex */
public final class C65948i {

    /* renamed from: a */
    public static final boolean f264921a;

    /* renamed from: b */
    public static final int f264922b;

    /* renamed from: c */
    public static final AtomicReference<ScheduledExecutorService> f264923c = new AtomicReference<>();

    /* renamed from: d */
    public static final Map<ScheduledThreadPoolExecutor, Object> f264924d = new ConcurrentHashMap();

    /* compiled from: SchedulerPoolFactory.java */
    /* renamed from: rs3.i$a */
    public static final class a {

        /* renamed from: a */
        public boolean f264925a;

        /* renamed from: b */
        public int f264926b;

        /* renamed from: a */
        public void m206991a(Properties properties) {
            if (properties.containsKey("rx2.purge-enabled")) {
                this.f264925a = Boolean.parseBoolean(properties.getProperty("rx2.purge-enabled"));
            } else {
                this.f264925a = true;
            }
            if (!this.f264925a || !properties.containsKey("rx2.purge-period-seconds")) {
                this.f264926b = 1;
                return;
            }
            try {
                this.f264926b = Integer.parseInt(properties.getProperty("rx2.purge-period-seconds"));
            } catch (NumberFormatException unused) {
                this.f264926b = 1;
            }
        }
    }

    /* compiled from: SchedulerPoolFactory.java */
    /* renamed from: rs3.i$b */
    public static final class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Iterator it = new ArrayList(C65948i.f264924d.keySet()).iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    C65948i.f264924d.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    static {
        Properties properties = System.getProperties();
        a aVar = new a();
        aVar.m206991a(properties);
        f264921a = aVar.f264925a;
        f264922b = aVar.f264926b;
        m206988b();
    }

    /* renamed from: a */
    public static ScheduledExecutorService m206987a(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        m206989c(f264921a, scheduledExecutorServiceNewScheduledThreadPool);
        return scheduledExecutorServiceNewScheduledThreadPool;
    }

    /* renamed from: b */
    public static void m206988b() {
        m206990d(f264921a);
    }

    /* renamed from: c */
    public static void m206989c(boolean z14, ScheduledExecutorService scheduledExecutorService) {
        if (z14 && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
            f264924d.put((ScheduledThreadPoolExecutor) scheduledExecutorService, scheduledExecutorService);
        }
    }

    /* renamed from: d */
    public static void m206990d(boolean z14) {
        if (!z14) {
            return;
        }
        while (true) {
            AtomicReference<ScheduledExecutorService> atomicReference = f264923c;
            ScheduledExecutorService scheduledExecutorService = atomicReference.get();
            if (scheduledExecutorService != null) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new ThreadFactoryC65945f("RxSchedulerPurge"));
            if (C76896e1.m240924a(atomicReference, scheduledExecutorService, scheduledExecutorServiceNewScheduledThreadPool)) {
                b bVar = new b();
                int i14 = f264922b;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(bVar, i14, i14, TimeUnit.SECONDS);
                return;
            }
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
    }
}
