package ws3;

import bt3.C7014a;
import ct3.InterfaceC20656c;
import et3.C25667h;
import et3.C25670k;
import java.util.Objects;
import java.util.concurrent.Callable;
import kt3.C41811a;
import kt3.C41812b;
import kt3.C41813c;
import kt3.C41814d;
import kt3.C41815e;
import kt3.C41816f;
import kt3.C41817g;
import kt3.C41818h;
import kt3.C41819i;
import kt3.C41820j;
import kt3.C41821k;
import kt3.C41822l;
import kt3.C41823m;
import kt3.C41824n;
import kt3.C41825o;
import tt3.C74134a;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88528r;

/* compiled from: Single.java */
/* renamed from: ws3.z */
/* loaded from: classes11.dex */
public abstract class AbstractC80858z<T> implements InterfaceC80834b0<T> {
    /* renamed from: h */
    public static <T> AbstractC80858z<T> m255832h(Throwable th4) {
        Objects.requireNonNull(th4, "throwable is null");
        return m255833i(C7014a.m29908m(th4));
    }

    /* renamed from: i */
    public static <T> AbstractC80858z<T> m255833i(InterfaceC88528r<? extends Throwable> interfaceC88528r) {
        Objects.requireNonNull(interfaceC88528r, "supplier is null");
        return C74134a.m233752q(new C41816f(interfaceC88528r));
    }

    /* renamed from: k */
    public static <T> AbstractC80858z<T> m255834k(Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return C74134a.m233752q(new C41818h(callable));
    }

    /* renamed from: l */
    public static <T> AbstractC80858z<T> m255835l(T t14) {
        Objects.requireNonNull(t14, "item is null");
        return C74134a.m233752q(new C41820j(t14));
    }

    /* renamed from: u */
    public static <T> AbstractC80858z<T> m255836u(InterfaceC80834b0<T> interfaceC80834b0) {
        Objects.requireNonNull(interfaceC80834b0, "source is null");
        return interfaceC80834b0 instanceof AbstractC80858z ? C74134a.m233752q((AbstractC80858z) interfaceC80834b0) : C74134a.m233752q(new C41819i(interfaceC80834b0));
    }

    @Override // ws3.InterfaceC80834b0
    /* renamed from: a */
    public final void mo255791a(InterfaceC80832a0<? super T> interfaceC80832a0) {
        Objects.requireNonNull(interfaceC80832a0, "observer is null");
        InterfaceC80832a0<? super T> interfaceC80832a0M233733B = C74134a.m233733B(this, interfaceC80832a0);
        Objects.requireNonNull(interfaceC80832a0M233733B, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            mo67811r(interfaceC80832a0M233733B);
        } catch (NullPointerException e14) {
            throw e14;
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th4);
            throw nullPointerException;
        }
    }

    /* renamed from: c */
    public final T m255837c() {
        C25667h c25667h = new C25667h();
        mo255791a(c25667h);
        return (T) c25667h.m76284a();
    }

    /* renamed from: d */
    public final AbstractC80858z<T> m255838d(InterfaceC88511a interfaceC88511a) {
        Objects.requireNonNull(interfaceC88511a, "onFinally is null");
        return C74134a.m233752q(new C41812b(this, interfaceC88511a));
    }

    /* renamed from: e */
    public final AbstractC80858z<T> m255839e(InterfaceC88517g<? super Throwable> interfaceC88517g) {
        Objects.requireNonNull(interfaceC88517g, "onError is null");
        return C74134a.m233752q(new C41813c(this, interfaceC88517g));
    }

    /* renamed from: f */
    public final AbstractC80858z<T> m255840f(InterfaceC88517g<? super InterfaceC83962c> interfaceC88517g) {
        Objects.requireNonNull(interfaceC88517g, "onSubscribe is null");
        return C74134a.m233752q(new C41814d(this, interfaceC88517g));
    }

    /* renamed from: g */
    public final AbstractC80858z<T> m255841g(InterfaceC88517g<? super T> interfaceC88517g) {
        Objects.requireNonNull(interfaceC88517g, "onSuccess is null");
        return C74134a.m233752q(new C41815e(this, interfaceC88517g));
    }

    /* renamed from: j */
    public final <R> AbstractC80858z<R> m255842j(InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233752q(new C41817g(this, interfaceC88525o));
    }

    /* renamed from: m */
    public final <R> AbstractC80858z<R> m255843m(InterfaceC88525o<? super T, ? extends R> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233752q(new C41821k(this, interfaceC88525o));
    }

    /* renamed from: n */
    public final AbstractC80858z<T> m255844n(AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233752q(new C41822l(this, abstractC80857y));
    }

    /* renamed from: o */
    public final AbstractC80858z<T> m255845o(T t14) {
        Objects.requireNonNull(t14, "item is null");
        return C74134a.m233752q(new C41823m(this, null, t14));
    }

    /* renamed from: p */
    public final AbstractC80858z<T> m255846p() {
        return C74134a.m233752q(new C41811a(this));
    }

    /* renamed from: q */
    public final InterfaceC83962c m255847q(InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2) {
        Objects.requireNonNull(interfaceC88517g, "onSuccess is null");
        Objects.requireNonNull(interfaceC88517g2, "onError is null");
        C25670k c25670k = new C25670k(interfaceC88517g, interfaceC88517g2);
        mo255791a(c25670k);
        return c25670k;
    }

    /* renamed from: r */
    public abstract void mo67811r(InterfaceC80832a0<? super T> interfaceC80832a0);

    /* renamed from: s */
    public final AbstractC80858z<T> m255848s(AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233752q(new C41824n(this, abstractC80857y));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final AbstractC80849q<T> m255849t() {
        return this instanceof InterfaceC20656c ? ((InterfaceC20656c) this).mo60559b() : C74134a.m233751p(new C41825o(this));
    }
}
