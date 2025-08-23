package com.expedia.bookings.sharedui;

import vj0.C77833b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SignalProviderModule_ProvideSignalProviderFactory implements InterfaceC86007c<C77833b> {
    private final SignalProviderModule module;

    public SignalProviderModule_ProvideSignalProviderFactory(SignalProviderModule signalProviderModule) {
        this.module = signalProviderModule;
    }

    public static SignalProviderModule_ProvideSignalProviderFactory create(SignalProviderModule signalProviderModule) {
        return new SignalProviderModule_ProvideSignalProviderFactory(signalProviderModule);
    }

    public static C77833b provideSignalProvider(SignalProviderModule signalProviderModule) {
        return (C77833b) C86010f.m270122e(signalProviderModule.provideSignalProvider());
    }

    @Override // xt3.InterfaceC83974a
    public C77833b get() {
        return provideSignalProvider(this.module);
    }
}
