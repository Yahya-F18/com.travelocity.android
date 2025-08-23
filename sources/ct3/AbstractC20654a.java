package ct3;

import st3.InterfaceC69711b;
import st3.InterfaceC69713d;

/* compiled from: AbstractEmptyQueueFuseable.java */
/* renamed from: ct3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC20654a<T> implements InterfaceC69713d<T>, InterfaceC69711b<T> {
    @Override // st3.InterfaceC69712c
    /* renamed from: b */
    public final int mo25117b(int i14) {
        return i14 & 2;
    }

    @Override // st3.InterfaceC69716g
    public final boolean isEmpty() {
        return true;
    }

    @Override // st3.InterfaceC69716g
    public final boolean offer(T t14) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // st3.InterfaceC69716g
    public final T poll() throws Throwable {
        return null;
    }

    @Override // rx3.InterfaceC66732c
    public void cancel() {
    }

    @Override // st3.InterfaceC69716g
    public final void clear() {
    }

    @Override // rx3.InterfaceC66732c
    public final void request(long j14) {
    }
}
