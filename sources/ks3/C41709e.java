package ks3;

/* compiled from: RunnableDisposable.java */
/* renamed from: ks3.e */
/* loaded from: classes11.dex */
public final class C41709e extends AbstractC41708d<Runnable> {
    private static final long serialVersionUID = -8219729196779211169L;

    public C41709e(Runnable runnable) {
        super(runnable);
    }

    @Override // ks3.AbstractC41708d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo131454a(Runnable runnable) {
        runnable.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + isDisposed() + ", " + get() + ")";
    }
}
