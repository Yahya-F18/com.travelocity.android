package dt3;

import java.util.NoSuchElementException;

/* compiled from: ObservableFirstStageObserver.java */
/* renamed from: dt3.c */
/* loaded from: classes11.dex */
public final class C23152c<T> extends AbstractC23159j<T> {

    /* renamed from: f */
    public final boolean f80704f;

    /* renamed from: g */
    public final T f80705g;

    public C23152c(boolean z14, T t14) {
        this.f80704f = z14;
        this.f80705g = t14;
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        if (isDone()) {
            return;
        }
        m67817a();
        if (this.f80704f) {
            complete(this.f80705g);
        } else {
            completeExceptionally(new NoSuchElementException());
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        complete(t14);
    }
}
