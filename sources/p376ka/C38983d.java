package p376ka;

import android.os.Handler;
import com.android.volley.VolleyError;
import java.util.concurrent.Executor;

/* compiled from: ExecutorDelivery.java */
/* renamed from: ka.d */
/* loaded from: classes12.dex */
public class C38983d implements InterfaceC38991l {

    /* renamed from: a */
    public final Executor f151070a;

    /* compiled from: ExecutorDelivery.java */
    /* renamed from: ka.d$a */
    public class a implements Executor {

        /* renamed from: d */
        public final /* synthetic */ Handler f151071d;

        public a(Handler handler) {
            this.f151071d = handler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f151071d.post(runnable);
        }
    }

    /* compiled from: ExecutorDelivery.java */
    /* renamed from: ka.d$b */
    public static class b implements Runnable {

        /* renamed from: d */
        public final AbstractC38988i f151073d;

        /* renamed from: e */
        public final C38990k f151074e;

        /* renamed from: f */
        public final Runnable f151075f;

        public b(AbstractC38988i abstractC38988i, C38990k c38990k, Runnable runnable) {
            this.f151073d = abstractC38988i;
            this.f151074e = c38990k;
            this.f151075f = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f151073d.isCanceled()) {
                this.f151073d.finish("canceled-at-delivery");
                return;
            }
            if (this.f151074e.m116489b()) {
                this.f151073d.deliverResponse(this.f151074e.f151108a);
            } else {
                this.f151073d.deliverError(this.f151074e.f151110c);
            }
            if (this.f151074e.f151111d) {
                this.f151073d.addMarker("intermediate-response");
            } else {
                this.f151073d.finish("done");
            }
            Runnable runnable = this.f151075f;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public C38983d(Handler handler) {
        this.f151070a = new a(handler);
    }

    @Override // p376ka.InterfaceC38991l
    /* renamed from: a */
    public void mo116463a(AbstractC38988i<?> abstractC38988i, VolleyError volleyError) {
        abstractC38988i.addMarker("post-error");
        this.f151070a.execute(new b(abstractC38988i, C38990k.m116487a(volleyError), null));
    }

    @Override // p376ka.InterfaceC38991l
    /* renamed from: b */
    public void mo116464b(AbstractC38988i<?> abstractC38988i, C38990k<?> c38990k) {
        mo116465c(abstractC38988i, c38990k, null);
    }

    @Override // p376ka.InterfaceC38991l
    /* renamed from: c */
    public void mo116465c(AbstractC38988i<?> abstractC38988i, C38990k<?> c38990k, Runnable runnable) {
        abstractC38988i.markDelivered();
        abstractC38988i.addMarker("post-response");
        this.f151070a.execute(new b(abstractC38988i, c38990k, runnable));
    }
}
