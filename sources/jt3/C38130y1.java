package jt3;

import tt3.C74134a;
import ws3.InterfaceC80853u;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import ys3.C86095a;

/* compiled from: ObservableLift.java */
/* renamed from: jt3.y1 */
/* loaded from: classes11.dex */
public final class C38130y1<R, T> extends AbstractC37990a<T, R> {
    public C38130y1(InterfaceC80854v<T> interfaceC80854v, InterfaceC80853u<? extends R, ? super T> interfaceC80853u) {
        super(interfaceC80854v);
    }

    @Override // ws3.AbstractC80849q
    public void subscribeActual(InterfaceC80856x<? super R> interfaceC80856x) {
        try {
            throw null;
        } catch (NullPointerException e14) {
            throw e14;
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            C74134a.m233755t(th4);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th4);
            throw nullPointerException;
        }
    }
}
