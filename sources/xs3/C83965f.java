package xs3;

/* compiled from: RunnableDisposable.java */
/* renamed from: xs3.f */
/* loaded from: classes11.dex */
public final class C83965f extends AbstractC83964e<Runnable> {
    private static final long serialVersionUID = -8219729196779211169L;

    public C83965f(Runnable runnable) {
        super(runnable);
    }

    @Override // xs3.AbstractC83964e
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo264279a(Runnable runnable) {
        runnable.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + isDisposed() + ", " + get() + ")";
    }
}
