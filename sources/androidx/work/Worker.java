package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4956u;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import p803z8.C86922c;

/* loaded from: classes12.dex */
public abstract class Worker extends AbstractC4956u {
    C86922c<AbstractC4956u.a> mFuture;

    /* renamed from: androidx.work.Worker$a */
    public class RunnableC4887a implements Runnable {
        public RunnableC4887a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Worker.this.mFuture.mo272755o(Worker.this.doWork());
            } catch (Throwable th4) {
                Worker.this.mFuture.mo272756p(th4);
            }
        }
    }

    /* renamed from: androidx.work.Worker$b */
    public class RunnableC4888b implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ C86922c f26783d;

        public RunnableC4888b(C86922c c86922c) {
            this.f26783d = c86922c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f26783d.mo272755o(Worker.this.getForegroundInfo());
            } catch (Throwable th4) {
                this.f26783d.mo272756p(th4);
            }
        }
    }

    public Worker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @NonNull
    public abstract AbstractC4956u.a doWork();

    @NonNull
    public C4945l getForegroundInfo() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
    }

    @Override // androidx.work.AbstractC4956u
    @NonNull
    public InterfaceFutureC19207o<C4945l> getForegroundInfoAsync() {
        C86922c c86922cM272766s = C86922c.m272766s();
        getBackgroundExecutor().execute(new RunnableC4888b(c86922cM272766s));
        return c86922cM272766s;
    }

    @Override // androidx.work.AbstractC4956u
    @NonNull
    public final InterfaceFutureC19207o<AbstractC4956u.a> startWork() {
        this.mFuture = C86922c.m272766s();
        getBackgroundExecutor().execute(new RunnableC4887a());
        return this.mFuture;
    }
}
