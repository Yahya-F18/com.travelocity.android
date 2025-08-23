package p768y8;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4956u;
import androidx.work.AbstractC4957v;
import androidx.work.C4945l;
import androidx.work.InterfaceC4946m;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import p011a9.InterfaceC0345b;
import p731x8.C81815u;
import p803z8.C86922c;

/* compiled from: WorkForegroundRunnable.java */
/* renamed from: y8.c0 */
/* loaded from: classes12.dex */
public class RunnableC84951c0 implements Runnable {

    /* renamed from: j */
    public static final String f349870j = AbstractC4957v.m23600i("WorkForegroundRunnable");

    /* renamed from: d */
    public final C86922c<Void> f349871d = C86922c.m272766s();

    /* renamed from: e */
    public final Context f349872e;

    /* renamed from: f */
    public final C81815u f349873f;

    /* renamed from: g */
    public final AbstractC4956u f349874g;

    /* renamed from: h */
    public final InterfaceC4946m f349875h;

    /* renamed from: i */
    public final InterfaceC0345b f349876i;

    /* compiled from: WorkForegroundRunnable.java */
    /* renamed from: y8.c0$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ C86922c f349877d;

        public a(C86922c c86922c) {
            this.f349877d = c86922c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            if (RunnableC84951c0.this.f349871d.isCancelled()) {
                return;
            }
            try {
                C4945l c4945l = (C4945l) this.f349877d.get();
                if (c4945l == null) {
                    throw new IllegalStateException("Worker was marked important (" + RunnableC84951c0.this.f349873f.workerClassName + ") but did not provide ForegroundInfo");
                }
                AbstractC4957v.m23598e().mo23601a(RunnableC84951c0.f349870j, "Updating notification for " + RunnableC84951c0.this.f349873f.workerClassName);
                RunnableC84951c0 runnableC84951c0 = RunnableC84951c0.this;
                runnableC84951c0.f349871d.mo272757q(runnableC84951c0.f349875h.mo23585a(runnableC84951c0.f349872e, runnableC84951c0.f349874g.getId(), c4945l));
            } catch (Throwable th4) {
                RunnableC84951c0.this.f349871d.mo272756p(th4);
            }
        }
    }

    @SuppressLint({"LambdaLast"})
    public RunnableC84951c0(@NonNull Context context, @NonNull C81815u c81815u, @NonNull AbstractC4956u abstractC4956u, @NonNull InterfaceC4946m interfaceC4946m, @NonNull InterfaceC0345b interfaceC0345b) {
        this.f349872e = context;
        this.f349873f = c81815u;
        this.f349874g = abstractC4956u;
        this.f349875h = interfaceC4946m;
        this.f349876i = interfaceC0345b;
    }

    /* renamed from: a */
    public static /* synthetic */ void m267201a(RunnableC84951c0 runnableC84951c0, C86922c c86922c) {
        if (runnableC84951c0.f349871d.isCancelled()) {
            c86922c.cancel(true);
        } else {
            c86922c.mo272757q(runnableC84951c0.f349874g.getForegroundInfoAsync());
        }
    }

    @NonNull
    /* renamed from: b */
    public InterfaceFutureC19207o<Void> m267202b() {
        return this.f349871d;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"UnsafeExperimentalUsageError"})
    public void run() {
        if (!this.f349873f.expedited || Build.VERSION.SDK_INT >= 31) {
            this.f349871d.mo272755o(null);
            return;
        }
        final C86922c c86922cM272766s = C86922c.m272766s();
        this.f349876i.mo954c().execute(new Runnable() { // from class: y8.b0
            @Override // java.lang.Runnable
            public final void run() {
                RunnableC84951c0.m267201a(this.f349868d, c86922cM272766s);
            }
        });
        c86922cM272766s.addListener(new a(c86922cM272766s), this.f349876i.mo954c());
    }
}
