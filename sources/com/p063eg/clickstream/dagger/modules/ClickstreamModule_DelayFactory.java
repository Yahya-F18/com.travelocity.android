package com.p063eg.clickstream.dagger.modules;

import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamModule_DelayFactory implements InterfaceC86007c<Long> {
    private final ClickstreamModule module;

    public ClickstreamModule_DelayFactory(ClickstreamModule clickstreamModule) {
        this.module = clickstreamModule;
    }

    public static ClickstreamModule_DelayFactory create(ClickstreamModule clickstreamModule) {
        return new ClickstreamModule_DelayFactory(clickstreamModule);
    }

    public static long delay(ClickstreamModule clickstreamModule) {
        return clickstreamModule.delay();
    }

    @Override // xt3.InterfaceC83974a
    public Long get() {
        return Long.valueOf(delay(this.module));
    }
}
