package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.EventHandler;
import com.expedia.profile.personalinfo.EventHandlerImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideActionHandlerFactory implements InterfaceC86007c<EventHandler> {
    private final InterfaceC83974a<EventHandlerImpl> handlerProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideActionHandlerFactory(ProfileModule profileModule, InterfaceC83974a<EventHandlerImpl> interfaceC83974a) {
        this.module = profileModule;
        this.handlerProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideActionHandlerFactory create(ProfileModule profileModule, InterfaceC83974a<EventHandlerImpl> interfaceC83974a) {
        return new ProfileModule_ProvideActionHandlerFactory(profileModule, interfaceC83974a);
    }

    public static EventHandler provideActionHandler(ProfileModule profileModule, EventHandlerImpl eventHandlerImpl) {
        return (EventHandler) C86010f.m270122e(profileModule.provideActionHandler(eventHandlerImpl));
    }

    @Override // xt3.InterfaceC83974a
    public EventHandler get() {
        return provideActionHandler(this.module, this.handlerProvider.get());
    }
}
