package mt3;

import tt3.C74134a;

/* compiled from: ScheduledDirectPeriodicTask.java */
/* renamed from: mt3.k */
/* loaded from: classes11.dex */
public final class RunnableC53197k extends AbstractC53187a implements Runnable {
    private static final long serialVersionUID = 1811839108042568751L;

    public RunnableC53197k(Runnable runnable, boolean z14) {
        super(runnable, z14);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f213273f = Thread.currentThread();
        try {
            this.f213271d.run();
            this.f213273f = null;
        } catch (Throwable th4) {
            dispose();
            this.f213273f = null;
            C74134a.m233755t(th4);
            throw th4;
        }
    }

    @Override // mt3.AbstractC53187a, java.util.concurrent.atomic.AtomicReference
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
