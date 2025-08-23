package com.expedia.bookings.dagger;

import xv3.InterfaceC84103o0;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CoroutinesModule_ProvidesIOScopeFactory implements InterfaceC86007c<InterfaceC84103o0> {
    private final CoroutinesModule module;

    public CoroutinesModule_ProvidesIOScopeFactory(CoroutinesModule coroutinesModule) {
        this.module = coroutinesModule;
    }

    public static CoroutinesModule_ProvidesIOScopeFactory create(CoroutinesModule coroutinesModule) {
        return new CoroutinesModule_ProvidesIOScopeFactory(coroutinesModule);
    }

    public static InterfaceC84103o0 providesIOScope(CoroutinesModule coroutinesModule) {
        return (InterfaceC84103o0) C86010f.m270122e(coroutinesModule.providesIOScope());
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC84103o0 get() {
        return providesIOScope(this.module);
    }
}
