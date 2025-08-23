package at3;

import st3.InterfaceC69711b;
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80835c;
import ws3.InterfaceC80856x;

/* compiled from: EmptyDisposable.java */
/* renamed from: at3.d */
/* loaded from: classes11.dex */
public enum EnumC5404d implements InterfaceC69711b<Object> {
    INSTANCE,
    NEVER;

    /* renamed from: a */
    public static void m25112a(InterfaceC80835c interfaceC80835c) {
        interfaceC80835c.onSubscribe(INSTANCE);
        interfaceC80835c.onComplete();
    }

    /* renamed from: p */
    public static void m25113p(InterfaceC80856x<?> interfaceC80856x) {
        interfaceC80856x.onSubscribe(INSTANCE);
        interfaceC80856x.onComplete();
    }

    /* renamed from: q */
    public static void m25114q(Throwable th4, InterfaceC80835c interfaceC80835c) {
        interfaceC80835c.onSubscribe(INSTANCE);
        interfaceC80835c.onError(th4);
    }

    /* renamed from: r */
    public static void m25115r(Throwable th4, InterfaceC80856x<?> interfaceC80856x) {
        interfaceC80856x.onSubscribe(INSTANCE);
        interfaceC80856x.onError(th4);
    }

    /* renamed from: s */
    public static void m25116s(Throwable th4, InterfaceC80832a0<?> interfaceC80832a0) {
        interfaceC80832a0.onSubscribe(INSTANCE);
        interfaceC80832a0.onError(th4);
    }

    @Override // st3.InterfaceC69712c
    /* renamed from: b */
    public int mo25117b(int i14) {
        return i14 & 2;
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // st3.InterfaceC69716g
    public boolean isEmpty() {
        return true;
    }

    @Override // st3.InterfaceC69716g
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // st3.InterfaceC69716g
    public Object poll() {
        return null;
    }

    @Override // st3.InterfaceC69716g
    public void clear() {
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
    }
}
