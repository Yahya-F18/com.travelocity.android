package pt3;

import java.util.concurrent.atomic.AtomicInteger;
import rx3.InterfaceC66731b;
import ws3.InterfaceC80856x;

/* compiled from: HalfSerializer.java */
/* renamed from: pt3.k */
/* loaded from: classes11.dex */
public final class C60987k {
    /* renamed from: a */
    public static void m190460a(InterfaceC66731b<?> interfaceC66731b, AtomicInteger atomicInteger, C60979c c60979c) {
        if (atomicInteger.getAndIncrement() == 0) {
            c60979c.m190439e(interfaceC66731b);
        }
    }

    /* renamed from: b */
    public static void m190461b(InterfaceC80856x<?> interfaceC80856x, AtomicInteger atomicInteger, C60979c c60979c) {
        if (atomicInteger.getAndIncrement() == 0) {
            c60979c.m190441g(interfaceC80856x);
        }
    }

    /* renamed from: c */
    public static void m190462c(InterfaceC66731b<?> interfaceC66731b, Throwable th4, AtomicInteger atomicInteger, C60979c c60979c) {
        if (c60979c.m190437c(th4) && atomicInteger.getAndIncrement() == 0) {
            c60979c.m190439e(interfaceC66731b);
        }
    }

    /* renamed from: d */
    public static void m190463d(InterfaceC80856x<?> interfaceC80856x, Throwable th4, AtomicInteger atomicInteger, C60979c c60979c) {
        if (c60979c.m190437c(th4) && atomicInteger.getAndIncrement() == 0) {
            c60979c.m190441g(interfaceC80856x);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static <T> void m190464e(InterfaceC80856x<? super T> interfaceC80856x, T t14, AtomicInteger atomicInteger, C60979c c60979c) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            interfaceC80856x.onNext(t14);
            if (atomicInteger.decrementAndGet() != 0) {
                c60979c.m190441g(interfaceC80856x);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static <T> boolean m190465f(InterfaceC66731b<? super T> interfaceC66731b, T t14, AtomicInteger atomicInteger, C60979c c60979c) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            interfaceC66731b.onNext(t14);
            if (atomicInteger.decrementAndGet() == 0) {
                return true;
            }
            c60979c.m190439e(interfaceC66731b);
        }
        return false;
    }
}
