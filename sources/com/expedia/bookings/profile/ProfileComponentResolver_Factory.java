package com.expedia.bookings.profile;

import com.expedia.bookings.dagger.DeleteAccountComponent;
import com.expedia.bookings.dagger.FlightPreferencesComponent;
import com.expedia.bookings.dagger.PassportComponent;
import com.expedia.bookings.dagger.PersonalInfoComponent;
import com.expedia.bookings.dagger.ProfileFFMComponent;
import com.expedia.bookings.dagger.TSAComponent;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ProfileComponentResolver_Factory implements InterfaceC86007c<ProfileComponentResolver> {
    private final InterfaceC83974a<DeleteAccountComponent.Factory> deleteAccountComponentProvider;
    private final InterfaceC83974a<ProfileFFMComponent.Factory> ffmComponentProvider;
    private final InterfaceC83974a<FlightPreferencesComponent.Factory> flightPreferencesComponentProvider;
    private final InterfaceC83974a<PassportComponent.Factory> passportComponentProvider;
    private final InterfaceC83974a<PersonalInfoComponent.Factory> personalInfoFactoryProvider;
    private final InterfaceC83974a<TSAComponent.Factory> tsaFactoryProvider;

    public ProfileComponentResolver_Factory(InterfaceC83974a<PersonalInfoComponent.Factory> interfaceC83974a, InterfaceC83974a<TSAComponent.Factory> interfaceC83974a2, InterfaceC83974a<FlightPreferencesComponent.Factory> interfaceC83974a3, InterfaceC83974a<ProfileFFMComponent.Factory> interfaceC83974a4, InterfaceC83974a<PassportComponent.Factory> interfaceC83974a5, InterfaceC83974a<DeleteAccountComponent.Factory> interfaceC83974a6) {
        this.personalInfoFactoryProvider = interfaceC83974a;
        this.tsaFactoryProvider = interfaceC83974a2;
        this.flightPreferencesComponentProvider = interfaceC83974a3;
        this.ffmComponentProvider = interfaceC83974a4;
        this.passportComponentProvider = interfaceC83974a5;
        this.deleteAccountComponentProvider = interfaceC83974a6;
    }

    public static ProfileComponentResolver_Factory create(InterfaceC83974a<PersonalInfoComponent.Factory> interfaceC83974a, InterfaceC83974a<TSAComponent.Factory> interfaceC83974a2, InterfaceC83974a<FlightPreferencesComponent.Factory> interfaceC83974a3, InterfaceC83974a<ProfileFFMComponent.Factory> interfaceC83974a4, InterfaceC83974a<PassportComponent.Factory> interfaceC83974a5, InterfaceC83974a<DeleteAccountComponent.Factory> interfaceC83974a6) {
        return new ProfileComponentResolver_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static ProfileComponentResolver newInstance(PersonalInfoComponent.Factory factory, TSAComponent.Factory factory2, FlightPreferencesComponent.Factory factory3, ProfileFFMComponent.Factory factory4, PassportComponent.Factory factory5, DeleteAccountComponent.Factory factory6) {
        return new ProfileComponentResolver(factory, factory2, factory3, factory4, factory5, factory6);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileComponentResolver get() {
        return newInstance(this.personalInfoFactoryProvider.get(), this.tsaFactoryProvider.get(), this.flightPreferencesComponentProvider.get(), this.ffmComponentProvider.get(), this.passportComponentProvider.get(), this.deleteAccountComponentProvider.get());
    }
}
