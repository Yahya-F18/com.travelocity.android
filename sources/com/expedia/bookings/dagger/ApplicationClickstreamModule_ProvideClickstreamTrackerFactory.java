package com.expedia.bookings.dagger;

import com.p063eg.clickstream.Tracker;
import com.p063eg.clickstream.dagger.components.ClickstreamComponent;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ApplicationClickstreamModule_ProvideClickstreamTrackerFactory implements InterfaceC86007c<Tracker> {
    private final InterfaceC83974a<ClickstreamComponent> clickstreamComponentProvider;
    private final ApplicationClickstreamModule module;

    public ApplicationClickstreamModule_ProvideClickstreamTrackerFactory(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<ClickstreamComponent> interfaceC83974a) {
        this.module = applicationClickstreamModule;
        this.clickstreamComponentProvider = interfaceC83974a;
    }

    public static ApplicationClickstreamModule_ProvideClickstreamTrackerFactory create(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<ClickstreamComponent> interfaceC83974a) {
        return new ApplicationClickstreamModule_ProvideClickstreamTrackerFactory(applicationClickstreamModule, interfaceC83974a);
    }

    public static Tracker provideClickstreamTracker(ApplicationClickstreamModule applicationClickstreamModule, ClickstreamComponent clickstreamComponent) {
        return (Tracker) C86010f.m270122e(applicationClickstreamModule.provideClickstreamTracker(clickstreamComponent));
    }

    @Override // xt3.InterfaceC83974a
    public Tracker get() {
        return provideClickstreamTracker(this.module, this.clickstreamComponentProvider.get());
    }
}
