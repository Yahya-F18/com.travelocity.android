package com.expedia.bookings.dagger;

import kotlin.coroutines.CoroutineContext;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CoroutinesModule_ProvideDefaultCoroutineContextFactory implements InterfaceC86007c<CoroutineContext> {
    private final CoroutinesModule module;

    public CoroutinesModule_ProvideDefaultCoroutineContextFactory(CoroutinesModule coroutinesModule) {
        this.module = coroutinesModule;
    }

    public static CoroutinesModule_ProvideDefaultCoroutineContextFactory create(CoroutinesModule coroutinesModule) {
        return new CoroutinesModule_ProvideDefaultCoroutineContextFactory(coroutinesModule);
    }

    public static CoroutineContext provideDefaultCoroutineContext(CoroutinesModule coroutinesModule) {
        return (CoroutineContext) C86010f.m270122e(coroutinesModule.provideDefaultCoroutineContext());
    }

    @Override // xt3.InterfaceC83974a
    public CoroutineContext get() {
        return provideDefaultCoroutineContext(this.module);
    }
}
