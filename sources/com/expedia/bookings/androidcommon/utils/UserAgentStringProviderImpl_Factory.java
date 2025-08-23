package com.expedia.bookings.androidcommon.utils;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UserAgentStringProviderImpl_Factory implements InterfaceC86007c<UserAgentStringProviderImpl> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;

    public UserAgentStringProviderImpl_Factory(InterfaceC83974a<BuildConfigProvider> interfaceC83974a) {
        this.buildConfigProvider = interfaceC83974a;
    }

    public static UserAgentStringProviderImpl_Factory create(InterfaceC83974a<BuildConfigProvider> interfaceC83974a) {
        return new UserAgentStringProviderImpl_Factory(interfaceC83974a);
    }

    public static UserAgentStringProviderImpl newInstance(BuildConfigProvider buildConfigProvider) {
        return new UserAgentStringProviderImpl(buildConfigProvider);
    }

    @Override // xt3.InterfaceC83974a
    public UserAgentStringProviderImpl get() {
        return newInstance(this.buildConfigProvider.get());
    }
}
