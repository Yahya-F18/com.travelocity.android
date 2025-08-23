package ct3;

/* compiled from: CancellableQueueFuseable.java */
/* renamed from: ct3.b */
/* loaded from: classes11.dex */
public final class C20655b<T> extends AbstractC20654a<T> {

    /* renamed from: d */
    public volatile boolean f71286d;

    @Override // ct3.AbstractC20654a, rx3.InterfaceC66732c
    public void cancel() {
        this.f71286d = true;
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        this.f71286d = true;
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return this.f71286d;
    }
}
