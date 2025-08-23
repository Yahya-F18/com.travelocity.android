package js3;

import ls3.C45148a;
import ms3.InterfaceC53123a;
import os3.C58328b;
import ps3.C60944a;
import ps3.C60945b;
import ps3.C60946c;
import ts3.C74126a;

/* compiled from: Completable.java */
/* renamed from: js3.a */
/* loaded from: classes11.dex */
public abstract class AbstractC37961a implements InterfaceC37963c {
    /* renamed from: b */
    public static AbstractC37961a m113789b(InterfaceC53123a interfaceC53123a) {
        C58328b.m182548c(interfaceC53123a, "run is null");
        return C74126a.m233712i(new C60944a(interfaceC53123a));
    }

    /* renamed from: f */
    public static NullPointerException m113790f(Throwable th4) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th4);
        return nullPointerException;
    }

    @Override // js3.InterfaceC37963c
    /* renamed from: a */
    public final void mo113791a(InterfaceC37962b interfaceC37962b) {
        C58328b.m182548c(interfaceC37962b, "observer is null");
        try {
            InterfaceC37962b interfaceC37962bM233717n = C74126a.m233717n(this, interfaceC37962b);
            C58328b.m182548c(interfaceC37962bM233717n, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo113793d(interfaceC37962bM233717n);
        } catch (NullPointerException e14) {
            throw e14;
        } catch (Throwable th4) {
            C45148a.m142528a(th4);
            C74126a.m233714k(th4);
            throw m113790f(th4);
        }
    }

    /* renamed from: c */
    public final AbstractC37961a m113792c(AbstractC37964d abstractC37964d) {
        C58328b.m182548c(abstractC37964d, "scheduler is null");
        return C74126a.m233712i(new C60945b(this, abstractC37964d));
    }

    /* renamed from: d */
    public abstract void mo113793d(InterfaceC37962b interfaceC37962b);

    /* renamed from: e */
    public final AbstractC37961a m113794e(AbstractC37964d abstractC37964d) {
        C58328b.m182548c(abstractC37964d, "scheduler is null");
        return C74126a.m233712i(new C60946c(this, abstractC37964d));
    }
}
