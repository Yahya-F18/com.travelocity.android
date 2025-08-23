package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.EventSubscriber;
import com.expedia.profile.personalinfo.ProfileEventSubscriber;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideEventSubscriberFactory implements InterfaceC86007c<EventSubscriber> {
    private final InterfaceC83974a<ProfileEventSubscriber> implProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideEventSubscriberFactory(ProfileModule profileModule, InterfaceC83974a<ProfileEventSubscriber> interfaceC83974a) {
        this.module = profileModule;
        this.implProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideEventSubscriberFactory create(ProfileModule profileModule, InterfaceC83974a<ProfileEventSubscriber> interfaceC83974a) {
        return new ProfileModule_ProvideEventSubscriberFactory(profileModule, interfaceC83974a);
    }

    public static EventSubscriber provideEventSubscriber(ProfileModule profileModule, ProfileEventSubscriber profileEventSubscriber) {
        return (EventSubscriber) C86010f.m270122e(profileModule.provideEventSubscriber(profileEventSubscriber));
    }

    @Override // xt3.InterfaceC83974a
    public EventSubscriber get() {
        return provideEventSubscriber(this.module, this.implProvider.get());
    }
}
