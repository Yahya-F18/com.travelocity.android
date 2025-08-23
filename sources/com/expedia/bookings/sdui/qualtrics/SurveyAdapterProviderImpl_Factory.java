package com.expedia.bookings.sdui.qualtrics;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SurveyAdapterProviderImpl_Factory implements InterfaceC86007c<SurveyAdapterProviderImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<LocaleProvider> localeProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public SurveyAdapterProviderImpl_Factory(InterfaceC83974a<LocaleProvider> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<BuildConfigProvider> interfaceC83974a3, InterfaceC83974a<UserState> interfaceC83974a4) {
        this.localeProvider = interfaceC83974a;
        this.duaidProvider = interfaceC83974a2;
        this.buildConfigProvider = interfaceC83974a3;
        this.userStateProvider = interfaceC83974a4;
    }

    public static SurveyAdapterProviderImpl_Factory create(InterfaceC83974a<LocaleProvider> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<BuildConfigProvider> interfaceC83974a3, InterfaceC83974a<UserState> interfaceC83974a4) {
        return new SurveyAdapterProviderImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static SurveyAdapterProviderImpl newInstance(LocaleProvider localeProvider, DeviceUserAgentIdProvider deviceUserAgentIdProvider, BuildConfigProvider buildConfigProvider, UserState userState) {
        return new SurveyAdapterProviderImpl(localeProvider, deviceUserAgentIdProvider, buildConfigProvider, userState);
    }

    @Override // xt3.InterfaceC83974a
    public SurveyAdapterProviderImpl get() {
        return newInstance(this.localeProvider.get(), this.duaidProvider.get(), this.buildConfigProvider.get(), this.userStateProvider.get());
    }
}
