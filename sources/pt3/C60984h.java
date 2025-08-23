package pt3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import tt3.C74134a;
import xs3.InterfaceC83962c;

/* compiled from: EndConsumerHelper.java */
/* renamed from: pt3.h */
/* loaded from: classes11.dex */
public final class C60984h {
    /* renamed from: a */
    public static String m190449a(String str) {
        return "It is not allowed to subscribe with a(n) " + str + " multiple times. Please create a fresh instance of " + str + " and subscribe that to the target source instead.";
    }

    /* renamed from: b */
    public static void m190450b(Class<?> cls) {
        C74134a.m233755t(new ProtocolViolationException(m190449a(cls.getName())));
    }

    /* renamed from: c */
    public static boolean m190451c(AtomicReference<InterfaceC83962c> atomicReference, InterfaceC83962c interfaceC83962c, Class<?> cls) {
        Objects.requireNonNull(interfaceC83962c, "next is null");
        if (C76896e1.m240924a(atomicReference, null, interfaceC83962c)) {
            return true;
        }
        interfaceC83962c.dispose();
        if (atomicReference.get() == EnumC5403c.DISPOSED) {
            return false;
        }
        m190450b(cls);
        return false;
    }

    /* renamed from: d */
    public static boolean m190452d(InterfaceC83962c interfaceC83962c, InterfaceC83962c interfaceC83962c2, Class<?> cls) {
        Objects.requireNonNull(interfaceC83962c2, "next is null");
        if (interfaceC83962c == null) {
            return true;
        }
        interfaceC83962c2.dispose();
        if (interfaceC83962c == EnumC5403c.DISPOSED) {
            return false;
        }
        m190450b(cls);
        return false;
    }
}
