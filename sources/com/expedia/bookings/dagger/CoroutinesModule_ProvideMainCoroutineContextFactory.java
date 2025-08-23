package com.expedia.bookings.dagger;

import kotlin.coroutines.CoroutineContext;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CoroutinesModule_ProvideMainCoroutineContextFactory implements InterfaceC86007c<CoroutineContext> {
    private final CoroutinesModule module;

    public CoroutinesModule_ProvideMainCoroutineContextFactory(CoroutinesModule coroutinesModule) {
        this.module = coroutinesModule;
    }

    public static CoroutinesModule_ProvideMainCoroutineContextFactory create(CoroutinesModule coroutinesModule) {
        return new CoroutinesModule_ProvideMainCoroutineContextFactory(coroutinesModule);
    }

    public static CoroutineContext provideMainCoroutineContext(CoroutinesModule coroutinesModule) {
        return (CoroutineContext) C86010f.m270122e(coroutinesModule.provideMainCoroutineContext());
    }

    @Override // xt3.InterfaceC83974a
    public CoroutineContext get() {
        return provideMainCoroutineContext(this.module);
    }
}
