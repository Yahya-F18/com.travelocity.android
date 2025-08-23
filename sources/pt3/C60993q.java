package pt3;

import st3.C69717h;
import st3.C69718i;
import st3.InterfaceC69716g;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: QueueDrainHelper.java */
/* renamed from: pt3.q */
/* loaded from: classes11.dex */
public final class C60993q {
    /* renamed from: a */
    public static <T, U> boolean m190486a(boolean z14, boolean z15, InterfaceC80856x<?> interfaceC80856x, boolean z16, InterfaceC69716g<?> interfaceC69716g, InterfaceC83962c interfaceC83962c, InterfaceC60990n<T, U> interfaceC60990n) {
        if (interfaceC60990n.mo76299d()) {
            interfaceC69716g.clear();
            interfaceC83962c.dispose();
            return true;
        }
        if (!z14) {
            return false;
        }
        if (z16) {
            if (!z15) {
                return false;
            }
            if (interfaceC83962c != null) {
                interfaceC83962c.dispose();
            }
            Throwable thMo76303n = interfaceC60990n.mo76303n();
            if (thMo76303n != null) {
                interfaceC80856x.onError(thMo76303n);
            } else {
                interfaceC80856x.onComplete();
            }
            return true;
        }
        Throwable thMo76303n2 = interfaceC60990n.mo76303n();
        if (thMo76303n2 != null) {
            interfaceC69716g.clear();
            if (interfaceC83962c != null) {
                interfaceC83962c.dispose();
            }
            interfaceC80856x.onError(thMo76303n2);
            return true;
        }
        if (!z15) {
            return false;
        }
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        interfaceC80856x.onComplete();
        return true;
    }

    /* renamed from: b */
    public static <T> InterfaceC69716g<T> m190487b(int i14) {
        return i14 < 0 ? new C69718i(-i14) : new C69717h(i14);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        r1 = r8.mo76297b(-r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (r1 != 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T, U> void m190488c(st3.InterfaceC69715f<T> r9, ws3.InterfaceC80856x<? super U> r10, boolean r11, xs3.InterfaceC83962c r12, pt3.InterfaceC60990n<T, U> r13) {
        /*
            r0 = 1
            r1 = r0
        L2:
            boolean r2 = r13.mo76298c()
            boolean r3 = r9.isEmpty()
            r6 = r9
            r4 = r10
            r5 = r11
            r7 = r12
            r8 = r13
            boolean r9 = m190486a(r2, r3, r4, r5, r6, r7, r8)
            if (r9 == 0) goto L16
            goto L35
        L16:
            boolean r2 = r8.mo76298c()
            java.lang.Object r9 = r6.poll()
            if (r9 != 0) goto L22
            r3 = r0
            goto L24
        L22:
            r10 = 0
            r3 = r10
        L24:
            boolean r10 = m190486a(r2, r3, r4, r5, r6, r7, r8)
            r11 = r3
            if (r10 == 0) goto L2c
            goto L35
        L2c:
            if (r11 == 0) goto L3c
            int r9 = -r1
            int r1 = r8.mo76297b(r9)
            if (r1 != 0) goto L36
        L35:
            return
        L36:
            r10 = r4
            r11 = r5
            r9 = r6
            r12 = r7
            r13 = r8
            goto L2
        L3c:
            r8.mo76296a(r4, r9)
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: pt3.C60993q.m190488c(st3.f, ws3.x, boolean, xs3.c, pt3.n):void");
    }
}
