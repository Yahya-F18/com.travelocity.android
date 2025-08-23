package at3;

import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import tt3.C74134a;
import xs3.InterfaceC83962c;

/* compiled from: DisposableHelper.java */
/* renamed from: at3.c */
/* loaded from: classes11.dex */
public enum EnumC5403c implements InterfaceC83962c {
    DISPOSED;

    /* renamed from: a */
    public static boolean m25104a(AtomicReference<InterfaceC83962c> atomicReference) {
        InterfaceC83962c andSet;
        InterfaceC83962c interfaceC83962c = atomicReference.get();
        EnumC5403c enumC5403c = DISPOSED;
        if (interfaceC83962c == enumC5403c || (andSet = atomicReference.getAndSet(enumC5403c)) == enumC5403c) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    /* renamed from: b */
    public static boolean m25105b(InterfaceC83962c interfaceC83962c) {
        return interfaceC83962c == DISPOSED;
    }

    /* renamed from: p */
    public static boolean m25106p(AtomicReference<InterfaceC83962c> atomicReference, InterfaceC83962c interfaceC83962c) {
        InterfaceC83962c interfaceC83962c2;
        do {
            interfaceC83962c2 = atomicReference.get();
            if (interfaceC83962c2 == DISPOSED) {
                if (interfaceC83962c == null) {
                    return false;
                }
                interfaceC83962c.dispose();
                return false;
            }
        } while (!C76896e1.m240924a(atomicReference, interfaceC83962c2, interfaceC83962c));
        return true;
    }

    /* renamed from: q */
    public static void m25107q() {
        C74134a.m233755t(new ProtocolViolationException("Disposable already set!"));
    }

    /* renamed from: r */
    public static boolean m25108r(AtomicReference<InterfaceC83962c> atomicReference, InterfaceC83962c interfaceC83962c) {
        InterfaceC83962c interfaceC83962c2;
        do {
            interfaceC83962c2 = atomicReference.get();
            if (interfaceC83962c2 == DISPOSED) {
                if (interfaceC83962c == null) {
                    return false;
                }
                interfaceC83962c.dispose();
                return false;
            }
        } while (!C76896e1.m240924a(atomicReference, interfaceC83962c2, interfaceC83962c));
        if (interfaceC83962c2 == null) {
            return true;
        }
        interfaceC83962c2.dispose();
        return true;
    }

    /* renamed from: s */
    public static boolean m25109s(AtomicReference<InterfaceC83962c> atomicReference, InterfaceC83962c interfaceC83962c) {
        Objects.requireNonNull(interfaceC83962c, "d is null");
        if (C76896e1.m240924a(atomicReference, null, interfaceC83962c)) {
            return true;
        }
        interfaceC83962c.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        m25107q();
        return false;
    }

    /* renamed from: t */
    public static boolean m25110t(AtomicReference<InterfaceC83962c> atomicReference, InterfaceC83962c interfaceC83962c) {
        if (C76896e1.m240924a(atomicReference, null, interfaceC83962c)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        interfaceC83962c.dispose();
        return false;
    }

    /* renamed from: u */
    public static boolean m25111u(InterfaceC83962c interfaceC83962c, InterfaceC83962c interfaceC83962c2) {
        if (interfaceC83962c2 == null) {
            C74134a.m233755t(new NullPointerException("next is null"));
            return false;
        }
        if (interfaceC83962c == null) {
            return true;
        }
        interfaceC83962c2.dispose();
        m25107q();
        return false;
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return true;
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
    }
}
