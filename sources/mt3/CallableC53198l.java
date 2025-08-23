package mt3;

import java.util.concurrent.Callable;
import tt3.C74134a;

/* compiled from: ScheduledDirectTask.java */
/* renamed from: mt3.l */
/* loaded from: classes11.dex */
public final class CallableC53198l extends AbstractC53187a implements Callable<Void> {
    private static final long serialVersionUID = 1811839108042568751L;

    public CallableC53198l(Runnable runnable, boolean z14) {
        super(runnable, z14);
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Void call() {
        this.f213273f = Thread.currentThread();
        try {
            try {
                this.f213271d.run();
                return null;
            } finally {
                lazySet(AbstractC53187a.f213269g);
                this.f213273f = null;
            }
        } catch (Throwable th4) {
            C74134a.m233755t(th4);
            throw th4;
        }
    }

    @Override // mt3.AbstractC53187a, java.util.concurrent.atomic.AtomicReference
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
