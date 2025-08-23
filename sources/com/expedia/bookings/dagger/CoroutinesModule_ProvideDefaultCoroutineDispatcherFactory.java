package com.expedia.bookings.dagger;

import xv3.AbstractC84087k0;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CoroutinesModule_ProvideDefaultCoroutineDispatcherFactory implements InterfaceC86007c<AbstractC84087k0> {
    private final CoroutinesModule module;

    public CoroutinesModule_ProvideDefaultCoroutineDispatcherFactory(CoroutinesModule coroutinesModule) {
        this.module = coroutinesModule;
    }

    public static CoroutinesModule_ProvideDefaultCoroutineDispatcherFactory create(CoroutinesModule coroutinesModule) {
        return new CoroutinesModule_ProvideDefaultCoroutineDispatcherFactory(coroutinesModule);
    }

    public static AbstractC84087k0 provideDefaultCoroutineDispatcher(CoroutinesModule coroutinesModule) {
        return (AbstractC84087k0) C86010f.m270122e(coroutinesModule.provideDefaultCoroutineDispatcher());
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC84087k0 get() {
        return provideDefaultCoroutineDispatcher(this.module);
    }
}
