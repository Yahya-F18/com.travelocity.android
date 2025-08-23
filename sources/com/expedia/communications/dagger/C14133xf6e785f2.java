package com.expedia.communications.dagger;

import com.expedia.communications.util.DarkModeChecker;
import com.expedia.communications.util.DarkModeCheckerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationsModule_ProvideDarkModeChecker$communications_releaseFactory */
/* loaded from: classes5.dex */
public final class C14133xf6e785f2 implements InterfaceC86007c<DarkModeChecker> {
    private final InterfaceC83974a<DarkModeCheckerImpl> implProvider;
    private final CommunicationsModule module;

    public C14133xf6e785f2(CommunicationsModule communicationsModule, InterfaceC83974a<DarkModeCheckerImpl> interfaceC83974a) {
        this.module = communicationsModule;
        this.implProvider = interfaceC83974a;
    }

    public static C14133xf6e785f2 create(CommunicationsModule communicationsModule, InterfaceC83974a<DarkModeCheckerImpl> interfaceC83974a) {
        return new C14133xf6e785f2(communicationsModule, interfaceC83974a);
    }

    public static DarkModeChecker provideDarkModeChecker$communications_release(CommunicationsModule communicationsModule, DarkModeCheckerImpl darkModeCheckerImpl) {
        return (DarkModeChecker) C86010f.m270122e(communicationsModule.provideDarkModeChecker$communications_release(darkModeCheckerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public DarkModeChecker get() {
        return provideDarkModeChecker$communications_release(this.module, this.implProvider.get());
    }
}
