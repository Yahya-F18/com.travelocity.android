package dt3;

import java.util.NoSuchElementException;

/* compiled from: ObservableSingleStageObserver.java */
/* renamed from: dt3.i */
/* loaded from: classes11.dex */
public final class C23158i<T> extends AbstractC23159j<T> {

    /* renamed from: f */
    public final boolean f80727f;

    /* renamed from: g */
    public final T f80728g;

    public C23158i(boolean z14, T t14) {
        this.f80727f = z14;
        this.f80728g = t14;
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        if (isDone()) {
            return;
        }
        T t14 = this.f80730e;
        m67817a();
        if (t14 != null) {
            complete(t14);
        } else if (this.f80727f) {
            complete(this.f80728g);
        } else {
            completeExceptionally(new NoSuchElementException());
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        if (this.f80730e == null) {
            this.f80730e = t14;
        } else {
            this.f80730e = null;
            completeExceptionally(new IllegalArgumentException("Sequence contains more than one element!"));
        }
    }
}
