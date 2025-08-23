package et3;

/* compiled from: BlockingLastObserver.java */
/* renamed from: et3.g */
/* loaded from: classes11.dex */
public final class C25666g<T> extends AbstractC25664e<T> {
    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        this.f92766d = null;
        this.f92767e = th4;
        countDown();
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        this.f92766d = t14;
    }
}
