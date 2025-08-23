package androidx.work.rxjava3;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4956u;
import androidx.work.C4902g;
import androidx.work.C4945l;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.concurrent.Executor;
import p768y8.ExecutorC84976y;
import p803z8.C86922c;
import ut3.C76443a;
import ws3.AbstractC80833b;
import ws3.AbstractC80857y;
import ws3.AbstractC80858z;
import ws3.InterfaceC80832a0;
import xs3.InterfaceC83962c;

/* loaded from: classes12.dex */
public abstract class RxWorker extends AbstractC4956u {
    static final Executor INSTANT_EXECUTOR = new ExecutorC84976y();
    private RunnableC4952a<AbstractC4956u.a> mSingleFutureObserverAdapter;

    /* renamed from: androidx.work.rxjava3.RxWorker$a */
    public static class RunnableC4952a<T> implements InterfaceC80832a0<T>, Runnable {

        /* renamed from: d */
        public final C86922c<T> f27047d;

        /* renamed from: e */
        public InterfaceC83962c f27048e;

        public RunnableC4952a() {
            C86922c<T> c86922cM272766s = C86922c.m272766s();
            this.f27047d = c86922cM272766s;
            c86922cM272766s.addListener(this, RxWorker.INSTANT_EXECUTOR);
        }

        /* renamed from: a */
        public void m23591a() {
            InterfaceC83962c interfaceC83962c = this.f27048e;
            if (interfaceC83962c != null) {
                interfaceC83962c.dispose();
            }
        }

        @Override // ws3.InterfaceC80832a0
        public void onError(Throwable th4) {
            this.f27047d.mo272756p(th4);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSubscribe(InterfaceC83962c interfaceC83962c) {
            this.f27048e = interfaceC83962c;
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(T t14) {
            this.f27047d.mo272755o(t14);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f27047d.isCancelled()) {
                m23591a();
            }
        }
    }

    public RxWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    private <T> InterfaceFutureC19207o<T> convert(RunnableC4952a<T> runnableC4952a, AbstractC80858z<T> abstractC80858z) {
        abstractC80858z.m255848s(getBackgroundScheduler()).m255844n(C76443a.m239499c(getTaskExecutor().mo955d(), true, true)).mo255791a(runnableC4952a);
        return runnableC4952a.f27047d;
    }

    @NonNull
    public abstract AbstractC80858z<AbstractC4956u.a> createWork();

    @NonNull
    public AbstractC80857y getBackgroundScheduler() {
        return C76443a.m239499c(getBackgroundExecutor(), true, true);
    }

    @NonNull
    public AbstractC80858z<C4945l> getForegroundInfo() {
        return AbstractC80858z.m255832h(new IllegalStateException("Expedited WorkRequests require a RxWorker to provide an implementation for `getForegroundInfo()`"));
    }

    @Override // androidx.work.AbstractC4956u
    @NonNull
    public InterfaceFutureC19207o<C4945l> getForegroundInfoAsync() {
        return convert(new RunnableC4952a(), getForegroundInfo());
    }

    @Override // androidx.work.AbstractC4956u
    public void onStopped() {
        super.onStopped();
        RunnableC4952a<AbstractC4956u.a> runnableC4952a = this.mSingleFutureObserverAdapter;
        if (runnableC4952a != null) {
            runnableC4952a.m23591a();
            this.mSingleFutureObserverAdapter = null;
        }
    }

    @NonNull
    public final AbstractC80833b setCompletableProgress(@NonNull C4902g c4902g) {
        return AbstractC80833b.m255780e(setProgressAsync(c4902g));
    }

    @NonNull
    public final AbstractC80833b setForeground(@NonNull C4945l c4945l) {
        return AbstractC80833b.m255780e(setForegroundAsync(c4945l));
    }

    @Override // androidx.work.AbstractC4956u
    @NonNull
    public final InterfaceFutureC19207o<AbstractC4956u.a> startWork() {
        RunnableC4952a<AbstractC4956u.a> runnableC4952a = new RunnableC4952a<>();
        this.mSingleFutureObserverAdapter = runnableC4952a;
        return convert(runnableC4952a, createWork());
    }
}
