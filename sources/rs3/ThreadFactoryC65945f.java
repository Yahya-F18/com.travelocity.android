package rs3;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RxThreadFactory.java */
/* renamed from: rs3.f */
/* loaded from: classes11.dex */
public final class ThreadFactoryC65945f extends AtomicLong implements ThreadFactory {
    private static final long serialVersionUID = -7789753024099756196L;

    /* renamed from: d */
    public final String f264913d;

    /* renamed from: e */
    public final int f264914e;

    /* renamed from: f */
    public final boolean f264915f;

    /* compiled from: RxThreadFactory.java */
    /* renamed from: rs3.f$a */
    public static final class a extends Thread {
        public a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public ThreadFactoryC65945f(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f264913d + '-' + incrementAndGet();
        Thread aVar = this.f264915f ? new a(runnable, str) : new Thread(runnable, str);
        aVar.setPriority(this.f264914e);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return "RxThreadFactory[" + this.f264913d + "]";
    }

    public ThreadFactoryC65945f(String str, int i14) {
        this(str, i14, false);
    }

    public ThreadFactoryC65945f(String str, int i14, boolean z14) {
        this.f264913d = str;
        this.f264914e = i14;
        this.f264915f = z14;
    }
}
