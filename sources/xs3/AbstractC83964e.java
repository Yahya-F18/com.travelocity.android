package xs3;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ReferenceDisposable.java */
/* renamed from: xs3.e */
/* loaded from: classes11.dex */
public abstract class AbstractC83964e<T> extends AtomicReference<T> implements InterfaceC83962c {
    private static final long serialVersionUID = 6537757548749041217L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC83964e(T t14) {
        super(t14);
        Objects.requireNonNull(t14, "value is null");
    }

    /* renamed from: a */
    public abstract void mo264279a(T t14);

    @Override // xs3.InterfaceC83962c
    public final void dispose() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        mo264279a(andSet);
    }

    @Override // xs3.InterfaceC83962c
    public final boolean isDisposed() {
        return get() == null;
    }
}
