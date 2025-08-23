package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import android.os.Process;
import androidx.annotation.NonNull;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.m */
/* loaded from: classes11.dex */
public class C20192m extends ThreadPoolExecutor {

    /* renamed from: a */
    private static final int f68939a = 2;

    /* renamed from: com.salesforce.marketingcloud.media.m$a */
    public class a implements ThreadFactory {

        /* renamed from: com.salesforce.marketingcloud.media.m$a$a, reason: collision with other inner class name */
        public class C89608a extends Thread {
            public C89608a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(10);
                super.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new C89608a(runnable);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.media.m$b */
    public static class b extends FutureTask<RunnableC20184e> implements Comparable<Runnable> {
        public b(RunnableC20184e runnableC20184e) {
            super(runnableC20184e, null);
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NonNull Runnable runnable) {
            return 0;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.media.m$c */
    public static class c extends FutureTask<RunnableC20193n> implements Comparable<Runnable> {

        /* renamed from: a */
        private final RunnableC20193n f68941a;

        public c(RunnableC20193n runnableC20193n) {
            super(runnableC20193n, null);
            this.f68941a = runnableC20193n;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NonNull Runnable runnable) {
            if (runnable instanceof c) {
                return ((c) runnable).f68941a.f68957l.ordinal() - this.f68941a.f68957l.ordinal();
            }
            return 0;
        }
    }

    public C20192m() {
        super(2, 2, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new a());
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    @NonNull
    public Future<?> submit(Runnable runnable) {
        RunnableFuture cVar = runnable instanceof RunnableC20193n ? new c((RunnableC20193n) runnable) : new b((RunnableC20184e) runnable);
        execute(cVar);
        return cVar;
    }
}
