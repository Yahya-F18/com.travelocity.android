package ws3;

import xs3.InterfaceC83962c;

/* compiled from: Observer.java */
/* renamed from: ws3.x */
/* loaded from: classes11.dex */
public interface InterfaceC80856x<T> {
    void onComplete();

    void onError(Throwable th4);

    void onNext(T t14);

    void onSubscribe(InterfaceC83962c interfaceC83962c);
}
