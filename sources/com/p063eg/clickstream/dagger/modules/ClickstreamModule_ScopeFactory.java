package com.p063eg.clickstream.dagger.modules;

import xv3.InterfaceC84103o0;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamModule_ScopeFactory implements InterfaceC86007c<InterfaceC84103o0> {
    private final ClickstreamModule module;

    public ClickstreamModule_ScopeFactory(ClickstreamModule clickstreamModule) {
        this.module = clickstreamModule;
    }

    public static ClickstreamModule_ScopeFactory create(ClickstreamModule clickstreamModule) {
        return new ClickstreamModule_ScopeFactory(clickstreamModule);
    }

    public static InterfaceC84103o0 scope(ClickstreamModule clickstreamModule) {
        return (InterfaceC84103o0) C86010f.m270122e(clickstreamModule.scope());
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC84103o0 get() {
        return scope(this.module);
    }
}
