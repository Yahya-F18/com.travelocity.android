package mt3;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RxThreadFactory.java */
/* renamed from: mt3.j */
/* loaded from: classes11.dex */
public final class ThreadFactoryC53196j extends AtomicLong implements ThreadFactory {
    private static final long serialVersionUID = -7789753024099756196L;

    /* renamed from: d */
    public final String f213341d;

    /* renamed from: e */
    public final int f213342e;

    /* renamed from: f */
    public final boolean f213343f;

    /* compiled from: RxThreadFactory.java */
    /* renamed from: mt3.j$a */
    public static final class a extends Thread implements InterfaceC53195i {
        public a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public ThreadFactoryC53196j(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f213341d + '-' + incrementAndGet();
        Thread aVar = this.f213343f ? new a(runnable, str) : new Thread(runnable, str);
        aVar.setPriority(this.f213342e);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return "RxThreadFactory[" + this.f213341d + "]";
    }

    public ThreadFactoryC53196j(String str, int i14) {
        this(str, i14, false);
    }

    public ThreadFactoryC53196j(String str, int i14, boolean z14) {
        this.f213341d = str;
        this.f213342e = i14;
        this.f213343f = z14;
    }
}
