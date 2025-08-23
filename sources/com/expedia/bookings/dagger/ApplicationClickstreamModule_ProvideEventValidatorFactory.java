package com.expedia.bookings.dagger;

import com.p063eg.clickstream.dagger.components.ClickstreamComponent;
import com.p063eg.clickstream.debugger.EventValidator;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ApplicationClickstreamModule_ProvideEventValidatorFactory implements InterfaceC86007c<EventValidator> {
    private final InterfaceC83974a<ClickstreamComponent> clickstreamComponentProvider;
    private final ApplicationClickstreamModule module;

    public ApplicationClickstreamModule_ProvideEventValidatorFactory(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<ClickstreamComponent> interfaceC83974a) {
        this.module = applicationClickstreamModule;
        this.clickstreamComponentProvider = interfaceC83974a;
    }

    public static ApplicationClickstreamModule_ProvideEventValidatorFactory create(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<ClickstreamComponent> interfaceC83974a) {
        return new ApplicationClickstreamModule_ProvideEventValidatorFactory(applicationClickstreamModule, interfaceC83974a);
    }

    public static EventValidator provideEventValidator(ApplicationClickstreamModule applicationClickstreamModule, ClickstreamComponent clickstreamComponent) {
        return (EventValidator) C86010f.m270122e(applicationClickstreamModule.provideEventValidator(clickstreamComponent));
    }

    @Override // xt3.InterfaceC83974a
    public EventValidator get() {
        return provideEventValidator(this.module, this.clickstreamComponentProvider.get());
    }
}
