package ws3;

import ct3.InterfaceC20656c;
import et3.C25667h;
import ht3.C33019b;
import ht3.C33020c;
import ht3.C33021d;
import java.util.Objects;
import java.util.concurrent.Callable;
import tt3.C74134a;
import ys3.C86095a;

/* compiled from: Maybe.java */
/* renamed from: ws3.j */
/* loaded from: classes11.dex */
public abstract class AbstractC80842j<T> implements InterfaceC80844l<T> {
    /* renamed from: d */
    public static <T> AbstractC80842j<T> m255811d(Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return C74134a.m233750o(new C33019b(callable));
    }

    /* renamed from: g */
    public static <T> AbstractC80842j<T> m255812g(InterfaceC80844l<T> interfaceC80844l) {
        if (interfaceC80844l instanceof AbstractC80842j) {
            return C74134a.m233750o((AbstractC80842j) interfaceC80844l);
        }
        Objects.requireNonNull(interfaceC80844l, "source is null");
        return C74134a.m233750o(new C33021d(interfaceC80844l));
    }

    @Override // ws3.InterfaceC80844l
    /* renamed from: a */
    public final void mo255813a(InterfaceC80843k<? super T> interfaceC80843k) {
        Objects.requireNonNull(interfaceC80843k, "observer is null");
        InterfaceC80843k<? super T> interfaceC80843kM233761z = C74134a.m233761z(this, interfaceC80843k);
        Objects.requireNonNull(interfaceC80843kM233761z, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            mo97938e(interfaceC80843kM233761z);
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
    public final T m255814c() {
        C25667h c25667h = new C25667h();
        mo255813a(c25667h);
        return (T) c25667h.m76284a();
    }

    /* renamed from: e */
    public abstract void mo97938e(InterfaceC80843k<? super T> interfaceC80843k);

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public final AbstractC80849q<T> m255815f() {
        return this instanceof InterfaceC20656c ? ((InterfaceC20656c) this).mo60559b() : C74134a.m233751p(new C33020c(this));
    }
}
