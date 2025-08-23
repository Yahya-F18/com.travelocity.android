package com.expedia.bookings.dagger;

import kotlin.coroutines.CoroutineContext;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CoroutinesModule_ProvideIoCoroutineContextFactory implements InterfaceC86007c<CoroutineContext> {
    private final CoroutinesModule module;

    public CoroutinesModule_ProvideIoCoroutineContextFactory(CoroutinesModule coroutinesModule) {
        this.module = coroutinesModule;
    }

    public static CoroutinesModule_ProvideIoCoroutineContextFactory create(CoroutinesModule coroutinesModule) {
        return new CoroutinesModule_ProvideIoCoroutineContextFactory(coroutinesModule);
    }

    public static CoroutineContext provideIoCoroutineContext(CoroutinesModule coroutinesModule) {
        return (CoroutineContext) C86010f.m270122e(coroutinesModule.provideIoCoroutineContext());
    }

    @Override // xt3.InterfaceC83974a
    public CoroutineContext get() {
        return provideIoCoroutineContext(this.module);
    }
}
