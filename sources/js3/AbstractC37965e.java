package js3;

import ls3.C45148a;
import os3.C58328b;
import qs3.C63020a;
import qs3.C63021b;
import qs3.C63022c;
import ts3.C74126a;

/* compiled from: Single.java */
/* renamed from: js3.e */
/* loaded from: classes11.dex */
public abstract class AbstractC37965e<T> implements InterfaceC37969i<T> {
    /* renamed from: b */
    public static <T> AbstractC37965e<T> m113800b(InterfaceC37968h<T> interfaceC37968h) {
        C58328b.m182548c(interfaceC37968h, "source is null");
        return C74126a.m233713j(new C63020a(interfaceC37968h));
    }

    @Override // js3.InterfaceC37969i
    /* renamed from: a */
    public final void mo113801a(InterfaceC37967g<? super T> interfaceC37967g) {
        C58328b.m182548c(interfaceC37967g, "observer is null");
        InterfaceC37967g<? super T> interfaceC37967gM233718o = C74126a.m233718o(this, interfaceC37967g);
        C58328b.m182548c(interfaceC37967gM233718o, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            mo113803d(interfaceC37967gM233718o);
        } catch (NullPointerException e14) {
            throw e14;
        } catch (Throwable th4) {
            C45148a.m142528a(th4);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th4);
            throw nullPointerException;
        }
    }

    /* renamed from: c */
    public final AbstractC37965e<T> m113802c(AbstractC37964d abstractC37964d) {
        C58328b.m182548c(abstractC37964d, "scheduler is null");
        return C74126a.m233713j(new C63021b(this, abstractC37964d));
    }

    /* renamed from: d */
    public abstract void mo113803d(InterfaceC37967g<? super T> interfaceC37967g);

    /* renamed from: e */
    public final AbstractC37965e<T> m113804e(AbstractC37964d abstractC37964d) {
        C58328b.m182548c(abstractC37964d, "scheduler is null");
        return C74126a.m233713j(new C63022c(this, abstractC37964d));
    }
}
