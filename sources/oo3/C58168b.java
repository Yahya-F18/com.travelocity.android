package oo3;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: PoolableExecutors.java */
/* renamed from: oo3.b */
/* loaded from: classes10.dex */
public class C58168b {

    /* renamed from: a */
    public static final InterfaceC58167a f231349a;

    /* renamed from: b */
    public static volatile InterfaceC58167a f231350b;

    /* compiled from: PoolableExecutors.java */
    /* renamed from: oo3.b$b */
    public static class b implements InterfaceC58167a {
        public b() {
        }

        @Override // oo3.InterfaceC58167a
        @NonNull
        /* renamed from: a */
        public ExecutorService mo181952a(ThreadFactory threadFactory, EnumC58169c enumC58169c) {
            return m181954b(1, threadFactory, enumC58169c);
        }

        @NonNull
        @SuppressLint({"ThreadPoolCreation"})
        /* renamed from: b */
        public ExecutorService m181954b(int i14, ThreadFactory threadFactory, EnumC58169c enumC58169c) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i14, i14, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(threadPoolExecutor);
        }
    }

    static {
        b bVar = new b();
        f231349a = bVar;
        f231350b = bVar;
    }

    /* renamed from: a */
    public static InterfaceC58167a m181953a() {
        return f231350b;
    }
}
