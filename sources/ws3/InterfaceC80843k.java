package ws3;

import xs3.InterfaceC83962c;

/* compiled from: MaybeObserver.java */
/* renamed from: ws3.k */
/* loaded from: classes11.dex */
public interface InterfaceC80843k<T> {
    void onComplete();

    void onError(Throwable th4);

    void onSubscribe(InterfaceC83962c interfaceC83962c);

    void onSuccess(T t14);
}
