package com.expedia.bookings.dagger;

import xv3.AbstractC84087k0;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CoroutinesModule_ProvideIoCoroutineDispatcherFactory implements InterfaceC86007c<AbstractC84087k0> {
    private final CoroutinesModule module;

    public CoroutinesModule_ProvideIoCoroutineDispatcherFactory(CoroutinesModule coroutinesModule) {
        this.module = coroutinesModule;
    }

    public static CoroutinesModule_ProvideIoCoroutineDispatcherFactory create(CoroutinesModule coroutinesModule) {
        return new CoroutinesModule_ProvideIoCoroutineDispatcherFactory(coroutinesModule);
    }

    public static AbstractC84087k0 provideIoCoroutineDispatcher(CoroutinesModule coroutinesModule) {
        return (AbstractC84087k0) C86010f.m270122e(coroutinesModule.provideIoCoroutineDispatcher());
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC84087k0 get() {
        return provideIoCoroutineDispatcher(this.module);
    }
}
