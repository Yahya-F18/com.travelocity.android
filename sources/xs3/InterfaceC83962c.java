package xs3;

import at3.EnumC5404d;
import bt3.C7014a;
import java.util.Objects;
import zs3.InterfaceC88511a;

/* compiled from: Disposable.java */
/* renamed from: xs3.c */
/* loaded from: classes11.dex */
public interface InterfaceC83962c {
    static InterfaceC83962c empty() {
        return m264287m(C7014a.f36613b);
    }

    /* renamed from: i */
    static InterfaceC83962c m264285i() {
        return EnumC5404d.INSTANCE;
    }

    /* renamed from: l */
    static InterfaceC83962c m264286l(InterfaceC88511a interfaceC88511a) {
        Objects.requireNonNull(interfaceC88511a, "action is null");
        return new C83960a(interfaceC88511a);
    }

    /* renamed from: m */
    static InterfaceC83962c m264287m(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return new C83965f(runnable);
    }

    void dispose();

    boolean isDisposed();
}
