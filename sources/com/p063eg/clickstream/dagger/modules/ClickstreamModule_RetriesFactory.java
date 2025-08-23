package com.p063eg.clickstream.dagger.modules;

import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamModule_RetriesFactory implements InterfaceC86007c<Integer> {
    private final ClickstreamModule module;

    public ClickstreamModule_RetriesFactory(ClickstreamModule clickstreamModule) {
        this.module = clickstreamModule;
    }

    public static ClickstreamModule_RetriesFactory create(ClickstreamModule clickstreamModule) {
        return new ClickstreamModule_RetriesFactory(clickstreamModule);
    }

    public static int retries(ClickstreamModule clickstreamModule) {
        return clickstreamModule.retries();
    }

    @Override // xt3.InterfaceC83974a
    public Integer get() {
        return Integer.valueOf(retries(this.module));
    }
}
