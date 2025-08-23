package dt3;

import java.util.NoSuchElementException;

/* compiled from: ObservableLastStageObserver.java */
/* renamed from: dt3.g */
/* loaded from: classes11.dex */
public final class C23156g<T> extends AbstractC23159j<T> {

    /* renamed from: f */
    public final boolean f80722f;

    /* renamed from: g */
    public final T f80723g;

    public C23156g(boolean z14, T t14) {
        this.f80722f = z14;
        this.f80723g = t14;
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
        } else if (this.f80722f) {
            complete(this.f80723g);
        } else {
            completeExceptionally(new NoSuchElementException());
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        this.f80730e = t14;
    }
}
