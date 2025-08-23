package ot3;

import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import pt3.C60980d;
import rx3.InterfaceC66732c;
import tt3.C74134a;

/* compiled from: SubscriptionHelper.java */
/* renamed from: ot3.b */
/* loaded from: classes11.dex */
public enum EnumC58361b implements InterfaceC66732c {
    CANCELLED;

    /* renamed from: a */
    public static boolean m182623a(AtomicReference<InterfaceC66732c> atomicReference) {
        InterfaceC66732c andSet;
        InterfaceC66732c interfaceC66732c = atomicReference.get();
        EnumC58361b enumC58361b = CANCELLED;
        if (interfaceC66732c == enumC58361b || (andSet = atomicReference.getAndSet(enumC58361b)) == enumC58361b) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    /* renamed from: b */
    public static void m182624b(AtomicReference<InterfaceC66732c> atomicReference, AtomicLong atomicLong, long j14) {
        InterfaceC66732c interfaceC66732c = atomicReference.get();
        if (interfaceC66732c != null) {
            interfaceC66732c.request(j14);
            return;
        }
        if (m182628p(j14)) {
            C60980d.m190442a(atomicLong, j14);
            InterfaceC66732c interfaceC66732c2 = atomicReference.get();
            if (interfaceC66732c2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    interfaceC66732c2.request(andSet);
                }
            }
        }
    }

    /* renamed from: i */
    public static boolean m182625i(AtomicReference<InterfaceC66732c> atomicReference, AtomicLong atomicLong, InterfaceC66732c interfaceC66732c) {
        if (!m182627m(atomicReference, interfaceC66732c)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        interfaceC66732c.request(andSet);
        return true;
    }

    /* renamed from: l */
    public static void m182626l() {
        C74134a.m233755t(new ProtocolViolationException("Subscription already set!"));
    }

    /* renamed from: m */
    public static boolean m182627m(AtomicReference<InterfaceC66732c> atomicReference, InterfaceC66732c interfaceC66732c) {
        Objects.requireNonNull(interfaceC66732c, "s is null");
        if (C76896e1.m240924a(atomicReference, null, interfaceC66732c)) {
            return true;
        }
        interfaceC66732c.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        m182626l();
        return false;
    }

    /* renamed from: p */
    public static boolean m182628p(long j14) {
        if (j14 > 0) {
            return true;
        }
        C74134a.m233755t(new IllegalArgumentException("n > 0 required but it was " + j14));
        return false;
    }

    /* renamed from: q */
    public static boolean m182629q(InterfaceC66732c interfaceC66732c, InterfaceC66732c interfaceC66732c2) {
        if (interfaceC66732c2 == null) {
            C74134a.m233755t(new NullPointerException("next is null"));
            return false;
        }
        if (interfaceC66732c == null) {
            return true;
        }
        interfaceC66732c2.cancel();
        m182626l();
        return false;
    }

    @Override // rx3.InterfaceC66732c
    public void cancel() {
    }

    @Override // rx3.InterfaceC66732c
    public void request(long j14) {
    }
}
