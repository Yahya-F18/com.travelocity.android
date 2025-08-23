package ns3;

import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import ks3.InterfaceC41706b;
import os3.C58328b;
import ts3.C74126a;

/* compiled from: DisposableHelper.java */
/* renamed from: ns3.b */
/* loaded from: classes11.dex */
public enum EnumC56002b implements InterfaceC41706b {
    DISPOSED;

    /* renamed from: a */
    public static boolean m174789a(AtomicReference<InterfaceC41706b> atomicReference) {
        InterfaceC41706b andSet;
        InterfaceC41706b interfaceC41706b = atomicReference.get();
        EnumC56002b enumC56002b = DISPOSED;
        if (interfaceC41706b == enumC56002b || (andSet = atomicReference.getAndSet(enumC56002b)) == enumC56002b) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    /* renamed from: b */
    public static boolean m174790b(InterfaceC41706b interfaceC41706b) {
        return interfaceC41706b == DISPOSED;
    }

    /* renamed from: i */
    public static boolean m174791i(AtomicReference<InterfaceC41706b> atomicReference, InterfaceC41706b interfaceC41706b) {
        InterfaceC41706b interfaceC41706b2;
        do {
            interfaceC41706b2 = atomicReference.get();
            if (interfaceC41706b2 == DISPOSED) {
                if (interfaceC41706b == null) {
                    return false;
                }
                interfaceC41706b.dispose();
                return false;
            }
        } while (!C76896e1.m240924a(atomicReference, interfaceC41706b2, interfaceC41706b));
        return true;
    }

    /* renamed from: l */
    public static void m174792l() {
        C74126a.m233714k(new ProtocolViolationException("Disposable already set!"));
    }

    /* renamed from: m */
    public static boolean m174793m(AtomicReference<InterfaceC41706b> atomicReference, InterfaceC41706b interfaceC41706b) {
        C58328b.m182548c(interfaceC41706b, "d is null");
        if (C76896e1.m240924a(atomicReference, null, interfaceC41706b)) {
            return true;
        }
        interfaceC41706b.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        m174792l();
        return false;
    }

    @Override // ks3.InterfaceC41706b
    public boolean isDisposed() {
        return true;
    }

    @Override // ks3.InterfaceC41706b
    public void dispose() {
    }
}
