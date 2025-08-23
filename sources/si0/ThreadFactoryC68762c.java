package si0;

import java.util.concurrent.ThreadFactory;

/* compiled from: DaemonThreadFactory.java */
/* renamed from: si0.c */
/* loaded from: classes17.dex */
public final class ThreadFactoryC68762c implements ThreadFactory {

    /* renamed from: e */
    public static final ThreadFactoryC68762c f275581e = new ThreadFactoryC68762c("dd-trace-processor");

    /* renamed from: f */
    public static final ThreadFactoryC68762c f275582f = new ThreadFactoryC68762c("dd-trace-writer");

    /* renamed from: g */
    public static final ThreadFactoryC68762c f275583g = new ThreadFactoryC68762c("dd-task-scheduler");

    /* renamed from: d */
    public final String f275584d;

    public ThreadFactoryC68762c(String str) {
        this.f275584d = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f275584d);
        thread.setDaemon(true);
        thread.setContextClassLoader(null);
        return thread;
    }
}
