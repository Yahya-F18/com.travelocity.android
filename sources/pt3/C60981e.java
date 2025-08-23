package pt3;

import java.util.concurrent.CountDownLatch;
import mt3.InterfaceC53195i;
import tt3.C74134a;
import xs3.InterfaceC83962c;

/* compiled from: BlockingHelper.java */
/* renamed from: pt3.e */
/* loaded from: classes11.dex */
public final class C60981e {
    /* renamed from: a */
    public static void m190445a(CountDownLatch countDownLatch, InterfaceC83962c interfaceC83962c) throws InterruptedException {
        if (countDownLatch.getCount() == 0) {
            return;
        }
        try {
            m190446b();
            countDownLatch.await();
        } catch (InterruptedException e14) {
            interfaceC83962c.dispose();
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for subscription to complete.", e14);
        }
    }

    /* renamed from: b */
    public static void m190446b() {
        if (C74134a.m233746k()) {
            if ((Thread.currentThread() instanceof InterfaceC53195i) || C74134a.m233753r()) {
                throw new IllegalStateException("Attempt to block on a Scheduler " + Thread.currentThread().getName() + " that doesn't support blocking operators as they may lead to deadlock");
            }
        }
    }
}
