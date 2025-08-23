package pt3;

import rx3.InterfaceC66732c;
import tt3.C74134a;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80841i;
import ws3.InterfaceC80843k;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: EmptyComponent.java */
/* renamed from: pt3.g */
/* loaded from: classes11.dex */
public enum EnumC60983g implements InterfaceC80841i<Object>, InterfaceC80856x<Object>, InterfaceC80843k<Object>, InterfaceC80832a0<Object>, InterfaceC80835c, InterfaceC66732c, InterfaceC83962c {
    INSTANCE;

    /* renamed from: b */
    public static <T> InterfaceC80856x<T> m190448b() {
        return INSTANCE;
    }

    @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
    /* renamed from: a */
    public void mo91540a(InterfaceC66732c interfaceC66732c) {
        interfaceC66732c.cancel();
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return true;
    }

    @Override // rx3.InterfaceC66731b
    public void onError(Throwable th4) {
        C74134a.m233755t(th4);
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        interfaceC83962c.dispose();
    }

    @Override // rx3.InterfaceC66732c
    public void cancel() {
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
    }

    @Override // rx3.InterfaceC66731b
    public void onComplete() {
    }

    @Override // rx3.InterfaceC66731b
    public void onNext(Object obj) {
    }

    @Override // ws3.InterfaceC80843k
    public void onSuccess(Object obj) {
    }

    @Override // rx3.InterfaceC66732c
    public void request(long j14) {
    }
}
