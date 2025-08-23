package rs3;

import java.util.concurrent.Callable;

/* compiled from: ScheduledDirectTask.java */
/* renamed from: rs3.g */
/* loaded from: classes11.dex */
public final class CallableC65946g extends AbstractC65940a implements Callable<Void> {
    private static final long serialVersionUID = 1811839108042568751L;

    public CallableC65946g(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void call() throws Exception {
        this.f264875e = Thread.currentThread();
        try {
            this.f264874d.run();
            return null;
        } finally {
            lazySet(AbstractC65940a.f264872f);
            this.f264875e = null;
        }
    }
}
