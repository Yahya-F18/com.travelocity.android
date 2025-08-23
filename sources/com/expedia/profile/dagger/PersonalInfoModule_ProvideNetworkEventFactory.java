package com.expedia.profile.dagger;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PersonalInfoModule_ProvideNetworkEventFactory implements InterfaceC86007c<SystemEvent> {
    private final PersonalInfoModule module;

    public PersonalInfoModule_ProvideNetworkEventFactory(PersonalInfoModule personalInfoModule) {
        this.module = personalInfoModule;
    }

    public static PersonalInfoModule_ProvideNetworkEventFactory create(PersonalInfoModule personalInfoModule) {
        return new PersonalInfoModule_ProvideNetworkEventFactory(personalInfoModule);
    }

    public static SystemEvent provideNetworkEvent(PersonalInfoModule personalInfoModule) {
        return (SystemEvent) C86010f.m270122e(personalInfoModule.provideNetworkEvent());
    }

    @Override // xt3.InterfaceC83974a
    public SystemEvent get() {
        return provideNetworkEvent(this.module);
    }
}
