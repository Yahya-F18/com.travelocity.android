package com.p063eg.clickstream.dagger.modules;

import com.p063eg.clickstream.time.DateTimeProvider;
import com.p063eg.clickstream.time.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamModule_DateTimeSourceFactory implements InterfaceC86007c<DateTimeSource> {
    private final ClickstreamModule module;
    private final InterfaceC83974a<DateTimeProvider> providerProvider;

    public ClickstreamModule_DateTimeSourceFactory(ClickstreamModule clickstreamModule, InterfaceC83974a<DateTimeProvider> interfaceC83974a) {
        this.module = clickstreamModule;
        this.providerProvider = interfaceC83974a;
    }

    public static DateTimeSource DateTimeSource(ClickstreamModule clickstreamModule, DateTimeProvider dateTimeProvider) {
        return (DateTimeSource) C86010f.m270122e(clickstreamModule.DateTimeSource(dateTimeProvider));
    }

    public static ClickstreamModule_DateTimeSourceFactory create(ClickstreamModule clickstreamModule, InterfaceC83974a<DateTimeProvider> interfaceC83974a) {
        return new ClickstreamModule_DateTimeSourceFactory(clickstreamModule, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public DateTimeSource get() {
        return DateTimeSource(this.module, this.providerProvider.get());
    }
}
