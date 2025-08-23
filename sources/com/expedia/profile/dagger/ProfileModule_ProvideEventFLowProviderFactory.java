package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.EventFlowProvider;
import com.expedia.profile.personalinfo.EventFlowProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideEventFLowProviderFactory implements InterfaceC86007c<EventFlowProvider> {
    private final InterfaceC83974a<EventFlowProviderImpl> implProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideEventFLowProviderFactory(ProfileModule profileModule, InterfaceC83974a<EventFlowProviderImpl> interfaceC83974a) {
        this.module = profileModule;
        this.implProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideEventFLowProviderFactory create(ProfileModule profileModule, InterfaceC83974a<EventFlowProviderImpl> interfaceC83974a) {
        return new ProfileModule_ProvideEventFLowProviderFactory(profileModule, interfaceC83974a);
    }

    public static EventFlowProvider provideEventFLowProvider(ProfileModule profileModule, EventFlowProviderImpl eventFlowProviderImpl) {
        return (EventFlowProvider) C86010f.m270122e(profileModule.provideEventFLowProvider(eventFlowProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public EventFlowProvider get() {
        return provideEventFLowProvider(this.module, this.implProvider.get());
    }
}
