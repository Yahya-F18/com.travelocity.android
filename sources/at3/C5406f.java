package at3;

import java.util.concurrent.atomic.AtomicReference;
import xs3.InterfaceC83962c;

/* compiled from: SequentialDisposable.java */
/* renamed from: at3.f */
/* loaded from: classes11.dex */
public final class C5406f extends AtomicReference<InterfaceC83962c> implements InterfaceC83962c {
    private static final long serialVersionUID = -754898800686245608L;

    public C5406f() {
    }

    /* renamed from: a */
    public boolean m25122a(InterfaceC83962c interfaceC83962c) {
        return EnumC5403c.m25106p(this, interfaceC83962c);
    }

    /* renamed from: b */
    public boolean m25123b(InterfaceC83962c interfaceC83962c) {
        return EnumC5403c.m25108r(this, interfaceC83962c);
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        EnumC5403c.m25104a(this);
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return EnumC5403c.m25105b(get());
    }

    public C5406f(InterfaceC83962c interfaceC83962c) {
        lazySet(interfaceC83962c);
    }
}
