package com.p063eg.clickstream.dagger.modules;

import com.p063eg.clickstream.debugger.DefaultEventValidator;
import com.p063eg.clickstream.debugger.EventValidator;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class NetworkingModule_EventValidatorFactory implements InterfaceC86007c<EventValidator> {
    private final NetworkingModule module;
    private final InterfaceC83974a<DefaultEventValidator> validatorProvider;

    public NetworkingModule_EventValidatorFactory(NetworkingModule networkingModule, InterfaceC83974a<DefaultEventValidator> interfaceC83974a) {
        this.module = networkingModule;
        this.validatorProvider = interfaceC83974a;
    }

    public static NetworkingModule_EventValidatorFactory create(NetworkingModule networkingModule, InterfaceC83974a<DefaultEventValidator> interfaceC83974a) {
        return new NetworkingModule_EventValidatorFactory(networkingModule, interfaceC83974a);
    }

    public static EventValidator eventValidator(NetworkingModule networkingModule, DefaultEventValidator defaultEventValidator) {
        return (EventValidator) C86010f.m270122e(networkingModule.eventValidator(defaultEventValidator));
    }

    @Override // xt3.InterfaceC83974a
    public EventValidator get() {
        return eventValidator(this.module, this.validatorProvider.get());
    }
}
