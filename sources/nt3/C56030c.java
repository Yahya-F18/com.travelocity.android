package nt3;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;
import ot3.EnumC58361b;
import rx3.InterfaceC66732c;
import tt3.C74134a;
import ws3.InterfaceC80841i;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;

/* compiled from: LambdaSubscriber.java */
/* renamed from: nt3.c */
/* loaded from: classes11.dex */
public final class C56030c<T> extends AtomicReference<InterfaceC66732c> implements InterfaceC80841i<T>, InterfaceC66732c, InterfaceC83962c {
    private static final long serialVersionUID = -7251123623727029452L;

    /* renamed from: d */
    public final InterfaceC88517g<? super T> f222465d;

    /* renamed from: e */
    public final InterfaceC88517g<? super Throwable> f222466e;

    /* renamed from: f */
    public final InterfaceC88511a f222467f;

    /* renamed from: g */
    public final InterfaceC88517g<? super InterfaceC66732c> f222468g;

    public C56030c(InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2, InterfaceC88511a interfaceC88511a, InterfaceC88517g<? super InterfaceC66732c> interfaceC88517g3) {
        this.f222465d = interfaceC88517g;
        this.f222466e = interfaceC88517g2;
        this.f222467f = interfaceC88511a;
        this.f222468g = interfaceC88517g3;
    }

    @Override // ws3.InterfaceC80841i, rx3.InterfaceC66731b
    /* renamed from: a */
    public void mo91540a(InterfaceC66732c interfaceC66732c) {
        if (EnumC58361b.m182627m(this, interfaceC66732c)) {
            try {
                this.f222468g.accept(this);
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                interfaceC66732c.cancel();
                onError(th4);
            }
        }
    }

    @Override // rx3.InterfaceC66732c
    public void cancel() {
        EnumC58361b.m182623a(this);
    }

    @Override // xs3.InterfaceC83962c
    public void dispose() {
        cancel();
    }

    @Override // xs3.InterfaceC83962c
    public boolean isDisposed() {
        return get() == EnumC58361b.CANCELLED;
    }

    @Override // rx3.InterfaceC66731b
    public void onComplete() {
        InterfaceC66732c interfaceC66732c = get();
        EnumC58361b enumC58361b = EnumC58361b.CANCELLED;
        if (interfaceC66732c != enumC58361b) {
            lazySet(enumC58361b);
            try {
                this.f222467f.run();
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                C74134a.m233755t(th4);
            }
        }
    }

    @Override // rx3.InterfaceC66731b
    public void onError(Throwable th4) {
        InterfaceC66732c interfaceC66732c = get();
        EnumC58361b enumC58361b = EnumC58361b.CANCELLED;
        if (interfaceC66732c == enumC58361b) {
            C74134a.m233755t(th4);
            return;
        }
        lazySet(enumC58361b);
        try {
            this.f222466e.accept(th4);
        } catch (Throwable th5) {
            C86095a.m270326b(th5);
            C74134a.m233755t(new CompositeException(th4, th5));
        }
    }

    @Override // rx3.InterfaceC66731b
    public void onNext(T t14) {
        if (isDisposed()) {
            return;
        }
        try {
            this.f222465d.accept(t14);
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            get().cancel();
            onError(th4);
        }
    }

    @Override // rx3.InterfaceC66732c
    public void request(long j14) {
        get().request(j14);
    }
}
