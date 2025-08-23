package com.expedia.bookings.dagger;

import xv3.AbstractC84087k0;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CoroutinesModule_ProvideMainCoroutineDispatcherFactory implements InterfaceC86007c<AbstractC84087k0> {
    private final CoroutinesModule module;

    public CoroutinesModule_ProvideMainCoroutineDispatcherFactory(CoroutinesModule coroutinesModule) {
        this.module = coroutinesModule;
    }

    public static CoroutinesModule_ProvideMainCoroutineDispatcherFactory create(CoroutinesModule coroutinesModule) {
        return new CoroutinesModule_ProvideMainCoroutineDispatcherFactory(coroutinesModule);
    }

    public static AbstractC84087k0 provideMainCoroutineDispatcher(CoroutinesModule coroutinesModule) {
        return (AbstractC84087k0) C86010f.m270122e(coroutinesModule.provideMainCoroutineDispatcher());
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC84087k0 get() {
        return provideMainCoroutineDispatcher(this.module);
    }
}
