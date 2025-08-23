package com.expedia.profile.repo;

import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import com.expedia.bookings.services.profile.ProfileDataSource;
import com.expedia.profile.personalinfo.EventFlowProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PersonalInfoSource_Factory implements InterfaceC86007c<PersonalInfoSource> {
    private final InterfaceC83974a<ProfileDataSource> dataSourceProvider;
    private final InterfaceC83974a<EventFlowProvider> eventFlowProvider;
    private final InterfaceC83974a<NetworkUtil> networkUtilProvider;
    private final InterfaceC83974a<ResultProvider> resultProvider;

    public PersonalInfoSource_Factory(InterfaceC83974a<ProfileDataSource> interfaceC83974a, InterfaceC83974a<NetworkUtil> interfaceC83974a2, InterfaceC83974a<ResultProvider> interfaceC83974a3, InterfaceC83974a<EventFlowProvider> interfaceC83974a4) {
        this.dataSourceProvider = interfaceC83974a;
        this.networkUtilProvider = interfaceC83974a2;
        this.resultProvider = interfaceC83974a3;
        this.eventFlowProvider = interfaceC83974a4;
    }

    public static PersonalInfoSource_Factory create(InterfaceC83974a<ProfileDataSource> interfaceC83974a, InterfaceC83974a<NetworkUtil> interfaceC83974a2, InterfaceC83974a<ResultProvider> interfaceC83974a3, InterfaceC83974a<EventFlowProvider> interfaceC83974a4) {
        return new PersonalInfoSource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static PersonalInfoSource newInstance(ProfileDataSource profileDataSource, NetworkUtil networkUtil, ResultProvider resultProvider, EventFlowProvider eventFlowProvider) {
        return new PersonalInfoSource(profileDataSource, networkUtil, resultProvider, eventFlowProvider);
    }

    @Override // xt3.InterfaceC83974a
    public PersonalInfoSource get() {
        return newInstance(this.dataSourceProvider.get(), this.networkUtilProvider.get(), this.resultProvider.get(), this.eventFlowProvider.get());
    }
}
