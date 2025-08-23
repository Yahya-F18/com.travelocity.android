package com.expedia.bookings.dagger;

import com.p063eg.clickstream.Clickstream;
import com.p063eg.clickstream.dagger.components.ClickstreamComponent;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ApplicationClickstreamModule_ProvidesClickStreamFactory implements InterfaceC86007c<Clickstream> {
    private final InterfaceC83974a<ClickstreamComponent> componentProvider;
    private final ApplicationClickstreamModule module;

    public ApplicationClickstreamModule_ProvidesClickStreamFactory(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<ClickstreamComponent> interfaceC83974a) {
        this.module = applicationClickstreamModule;
        this.componentProvider = interfaceC83974a;
    }

    public static ApplicationClickstreamModule_ProvidesClickStreamFactory create(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<ClickstreamComponent> interfaceC83974a) {
        return new ApplicationClickstreamModule_ProvidesClickStreamFactory(applicationClickstreamModule, interfaceC83974a);
    }

    public static Clickstream providesClickStream(ApplicationClickstreamModule applicationClickstreamModule, ClickstreamComponent clickstreamComponent) {
        return (Clickstream) C86010f.m270122e(applicationClickstreamModule.providesClickStream(clickstreamComponent));
    }

    @Override // xt3.InterfaceC83974a
    public Clickstream get() {
        return providesClickStream(this.module, this.componentProvider.get());
    }
}
