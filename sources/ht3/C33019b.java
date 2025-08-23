package ht3;

import java.util.concurrent.Callable;
import tt3.C74134a;
import ws3.AbstractC80842j;
import ws3.InterfaceC80843k;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88528r;

/* compiled from: MaybeFromCallable.java */
/* renamed from: ht3.b */
/* loaded from: classes11.dex */
public final class C33019b<T> extends AbstractC80842j<T> implements InterfaceC88528r<T> {

    /* renamed from: d */
    public final Callable<? extends T> f124501d;

    public C33019b(Callable<? extends T> callable) {
        this.f124501d = callable;
    }

    @Override // ws3.AbstractC80842j
    /* renamed from: e */
    public void mo97938e(InterfaceC80843k<? super T> interfaceC80843k) {
        InterfaceC83962c interfaceC83962cEmpty = InterfaceC83962c.empty();
        interfaceC80843k.onSubscribe(interfaceC83962cEmpty);
        if (interfaceC83962cEmpty.isDisposed()) {
            return;
        }
        try {
            T tCall = this.f124501d.call();
            if (interfaceC83962cEmpty.isDisposed()) {
                return;
            }
            if (tCall == null) {
                interfaceC80843k.onComplete();
            } else {
                interfaceC80843k.onSuccess(tCall);
            }
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            if (interfaceC83962cEmpty.isDisposed()) {
                C74134a.m233755t(th4);
            } else {
                interfaceC80843k.onError(th4);
            }
        }
    }

    @Override // zs3.InterfaceC88528r
    public T get() throws Exception {
        return this.f124501d.call();
    }
}
