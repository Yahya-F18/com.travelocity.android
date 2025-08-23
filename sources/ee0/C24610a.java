package ee0;

import android.os.Process;
import androidx.annotation.NonNull;
import ce0.InterfaceC8013e;
import ee0.C24625p;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import xe0.C82587k;

/* compiled from: ActiveResources.java */
/* renamed from: ee0.a */
/* loaded from: classes17.dex */
public final class C24610a {

    /* renamed from: a */
    public final boolean f87733a;

    /* renamed from: b */
    public final Executor f87734b;

    /* renamed from: c */
    public final Map<InterfaceC8013e, c> f87735c;

    /* renamed from: d */
    public final ReferenceQueue<C24625p<?>> f87736d;

    /* renamed from: e */
    public C24625p.a f87737e;

    /* renamed from: f */
    public volatile boolean f87738f;

    /* compiled from: ActiveResources.java */
    /* renamed from: ee0.a$a */
    public class a implements ThreadFactory {

        /* compiled from: ActiveResources.java */
        /* renamed from: ee0.a$a$a, reason: collision with other inner class name */
        public class RunnableC89659a implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ Runnable f87739d;

            public RunnableC89659a(Runnable runnable) {
                this.f87739d = runnable;
            }

            @Override // java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(10);
                this.f87739d.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(new RunnableC89659a(runnable), "glide-active-resources");
        }
    }

    /* compiled from: ActiveResources.java */
    /* renamed from: ee0.a$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C24610a.this.m72706b();
        }
    }

    /* compiled from: ActiveResources.java */
    /* renamed from: ee0.a$c */
    public static final class c extends WeakReference<C24625p<?>> {

        /* renamed from: a */
        public final InterfaceC8013e f87742a;

        /* renamed from: b */
        public final boolean f87743b;

        /* renamed from: c */
        public InterfaceC24630u<?> f87744c;

        public c(@NonNull InterfaceC8013e interfaceC8013e, @NonNull C24625p<?> c24625p, @NonNull ReferenceQueue<? super C24625p<?>> referenceQueue, boolean z14) {
            super(c24625p, referenceQueue);
            this.f87742a = (InterfaceC8013e) C82587k.m260876d(interfaceC8013e);
            this.f87744c = (c24625p.m72834e() && z14) ? (InterfaceC24630u) C82587k.m260876d(c24625p.m72833d()) : null;
            this.f87743b = c24625p.m72834e();
        }

        /* renamed from: a */
        public void m72711a() {
            this.f87744c = null;
            clear();
        }
    }

    public C24610a(boolean z14) {
        this(z14, Executors.newSingleThreadExecutor(new a()));
    }

    /* renamed from: a */
    public synchronized void m72705a(InterfaceC8013e interfaceC8013e, C24625p<?> c24625p) {
        c cVarPut = this.f87735c.put(interfaceC8013e, new c(interfaceC8013e, c24625p, this.f87736d, this.f87733a));
        if (cVarPut != null) {
            cVarPut.m72711a();
        }
    }

    /* renamed from: b */
    public void m72706b() {
        while (!this.f87738f) {
            try {
                m72707c((c) this.f87736d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* renamed from: c */
    public void m72707c(@NonNull c cVar) {
        InterfaceC24630u<?> interfaceC24630u;
        synchronized (this) {
            this.f87735c.remove(cVar.f87742a);
            if (cVar.f87743b && (interfaceC24630u = cVar.f87744c) != null) {
                this.f87737e.mo72792a(cVar.f87742a, new C24625p<>(interfaceC24630u, true, false, cVar.f87742a, this.f87737e));
            }
        }
    }

    /* renamed from: d */
    public synchronized void m72708d(InterfaceC8013e interfaceC8013e) {
        c cVarRemove = this.f87735c.remove(interfaceC8013e);
        if (cVarRemove != null) {
            cVarRemove.m72711a();
        }
    }

    /* renamed from: e */
    public synchronized C24625p<?> m72709e(InterfaceC8013e interfaceC8013e) {
        c cVar = this.f87735c.get(interfaceC8013e);
        if (cVar == null) {
            return null;
        }
        C24625p<?> c24625p = cVar.get();
        if (c24625p == null) {
            m72707c(cVar);
        }
        return c24625p;
    }

    /* renamed from: f */
    public void m72710f(C24625p.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f87737e = aVar;
            }
        }
    }

    public C24610a(boolean z14, Executor executor) {
        this.f87735c = new HashMap();
        this.f87736d = new ReferenceQueue<>();
        this.f87733a = z14;
        this.f87734b = executor;
        executor.execute(new b());
    }
}
