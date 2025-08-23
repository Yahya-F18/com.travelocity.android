package et3;

import at3.EnumC5403c;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83963d;
import ys3.C86095a;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;

/* compiled from: DisposableAutoReleaseObserver.java */
/* renamed from: et3.m */
/* loaded from: classes11.dex */
public final class C25672m<T> extends AbstractC25660a implements InterfaceC80856x<T> {
    private static final long serialVersionUID = 8924480688481408726L;

    /* renamed from: g */
    public final InterfaceC88517g<? super T> f92782g;

    public C25672m(InterfaceC83963d interfaceC83963d, InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2, InterfaceC88511a interfaceC88511a) {
        super(interfaceC83963d, interfaceC88517g2, interfaceC88511a);
        this.f92782g = interfaceC88517g;
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        if (get() != EnumC5403c.DISPOSED) {
            try {
                this.f92782g.accept(t14);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                get().dispose();
                onError(th4);
            }
        }
    }
}
