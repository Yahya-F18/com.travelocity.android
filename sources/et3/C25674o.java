package et3;

import at3.EnumC5403c;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import tt3.C74134a;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: ForEachWhileObserver.java */
/* renamed from: et3.o */
/* loaded from: classes11.dex */
public final class C25674o<T> extends AtomicReference<InterfaceC83962c> implements InterfaceC80856x<T>, InterfaceC83962c {
    private static final long serialVersionUID = -4403180040475402120L;

    /* renamed from: d */
    public final InterfaceC88527q<? super T> f92787d;

    /* renamed from: e */
    public final InterfaceC88517g<? super Throwable> f92788e;

    /* renamed from: f */
    public final InterfaceC88511a f92789f;

    /* renamed from: g */
    public boolean f92790g;

    public C25674o(InterfaceC88527q<? super T> interfaceC88527q, InterfaceC88517g<? super Throwable> interfaceC88517g, InterfaceC88511a interfaceC88511a) {
        this.f92787d = interfaceC88527q;
        this.f92788e = interfaceC88517g;
        this.f92789f = interfaceC88511a;
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        EnumC5403c.m25104a(this);
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return EnumC5403c.m25105b(get());
    }

    @Override // ws3.InterfaceC80856x
    public void onComplete() {
        if (this.f92790g) {
            return;
        }
        this.f92790g = true;
        try {
            this.f92789f.run();
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            C74134a.m233755t(th4);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onError(Throwable th4) {
        if (this.f92790g) {
            C74134a.m233755t(th4);
            return;
        }
        this.f92790g = true;
        try {
            this.f92788e.accept(th4);
        } catch (Throwable th5) {
            C86095a.m270326b(th5);
            C74134a.m233755t(new CompositeException(th4, th5));
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onNext(T t14) {
        if (this.f92790g) {
            return;
        }
        try {
            if (this.f92787d.test(t14)) {
                return;
            }
            dispose();
            onComplete();
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            dispose();
            onError(th4);
        }
    }

    @Override // ws3.InterfaceC80856x
    public void onSubscribe(InterfaceC83962c interfaceC83962c) {
        EnumC5403c.m25109s(this, interfaceC83962c);
    }
}
