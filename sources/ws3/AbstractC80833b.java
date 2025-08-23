package ws3;

import bt3.C7014a;
import ct3.InterfaceC20656c;
import et3.C25669j;
import ft3.C28005a;
import ft3.C28006b;
import ft3.C28007c;
import ft3.C28008d;
import ft3.C28009e;
import ft3.C28010f;
import ft3.C28011g;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import tt3.C74134a;
import ut3.C76443a;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;

/* compiled from: Completable.java */
/* renamed from: ws3.b */
/* loaded from: classes11.dex */
public abstract class AbstractC80833b implements InterfaceC80836d {
    /* renamed from: c */
    public static AbstractC80833b m255778c(InterfaceC88511a interfaceC88511a) {
        Objects.requireNonNull(interfaceC88511a, "action is null");
        return C74134a.m233748m(new C28005a(interfaceC88511a));
    }

    /* renamed from: d */
    public static AbstractC80833b m255779d(Callable<?> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return C74134a.m233748m(new C28006b(callable));
    }

    /* renamed from: e */
    public static AbstractC80833b m255780e(Future<?> future) {
        Objects.requireNonNull(future, "future is null");
        return m255778c(C7014a.m29904i(future));
    }

    /* renamed from: k */
    public static AbstractC80833b m255781k(long j14, TimeUnit timeUnit) {
        return m255782l(j14, timeUnit, C76443a.m239497a());
    }

    /* renamed from: l */
    public static AbstractC80833b m255782l(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233748m(new C28010f(j14, timeUnit, abstractC80857y));
    }

    /* renamed from: m */
    public static NullPointerException m255783m(Throwable th4) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th4);
        return nullPointerException;
    }

    /* renamed from: o */
    public static AbstractC80833b m255784o(InterfaceC80836d interfaceC80836d) {
        Objects.requireNonNull(interfaceC80836d, "source is null");
        return interfaceC80836d instanceof AbstractC80833b ? C74134a.m233748m((AbstractC80833b) interfaceC80836d) : C74134a.m233748m(new C28007c(interfaceC80836d));
    }

    @Override // ws3.InterfaceC80836d
    /* renamed from: a */
    public final void mo255785a(InterfaceC80835c interfaceC80835c) {
        Objects.requireNonNull(interfaceC80835c, "observer is null");
        try {
            InterfaceC80835c interfaceC80835cM233760y = C74134a.m233760y(this, interfaceC80835c);
            Objects.requireNonNull(interfaceC80835cM233760y, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo83420i(interfaceC80835cM233760y);
        } catch (NullPointerException e14) {
            throw e14;
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            C74134a.m233755t(th4);
            throw m255783m(th4);
        }
    }

    /* renamed from: f */
    public final AbstractC80833b m255786f(AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233748m(new C28008d(this, abstractC80857y));
    }

    /* renamed from: g */
    public final InterfaceC83962c m255787g(InterfaceC88511a interfaceC88511a) {
        return m255788h(interfaceC88511a, C7014a.f36617f);
    }

    /* renamed from: h */
    public final InterfaceC83962c m255788h(InterfaceC88511a interfaceC88511a, InterfaceC88517g<? super Throwable> interfaceC88517g) {
        Objects.requireNonNull(interfaceC88517g, "onError is null");
        Objects.requireNonNull(interfaceC88511a, "onComplete is null");
        C25669j c25669j = new C25669j(interfaceC88517g, interfaceC88511a);
        mo255785a(c25669j);
        return c25669j;
    }

    /* renamed from: i */
    public abstract void mo83420i(InterfaceC80835c interfaceC80835c);

    /* renamed from: j */
    public final AbstractC80833b m255789j(AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233748m(new C28009e(this, abstractC80857y));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public final <T> AbstractC80849q<T> m255790n() {
        return this instanceof InterfaceC20656c ? ((InterfaceC20656c) this).mo60559b() : C74134a.m233751p(new C28011g(this));
    }
}
