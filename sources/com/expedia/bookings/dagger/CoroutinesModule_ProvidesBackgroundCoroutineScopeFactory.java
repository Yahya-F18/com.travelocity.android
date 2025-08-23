package com.expedia.bookings.dagger;

import xv3.InterfaceC84103o0;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CoroutinesModule_ProvidesBackgroundCoroutineScopeFactory implements InterfaceC86007c<InterfaceC84103o0> {
    private final CoroutinesModule module;

    public CoroutinesModule_ProvidesBackgroundCoroutineScopeFactory(CoroutinesModule coroutinesModule) {
        this.module = coroutinesModule;
    }

    public static CoroutinesModule_ProvidesBackgroundCoroutineScopeFactory create(CoroutinesModule coroutinesModule) {
        return new CoroutinesModule_ProvidesBackgroundCoroutineScopeFactory(coroutinesModule);
    }

    public static InterfaceC84103o0 providesBackgroundCoroutineScope(CoroutinesModule coroutinesModule) {
        return (InterfaceC84103o0) C86010f.m270122e(coroutinesModule.providesBackgroundCoroutineScope());
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC84103o0 get() {
        return providesBackgroundCoroutineScope(this.module);
    }
}
