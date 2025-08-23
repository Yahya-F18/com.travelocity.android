package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.UserAgentStringProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UserAgentInterceptor_Factory implements InterfaceC86007c<UserAgentInterceptor> {
    private final InterfaceC83974a<UserAgentStringProvider> providerProvider;

    public UserAgentInterceptor_Factory(InterfaceC83974a<UserAgentStringProvider> interfaceC83974a) {
        this.providerProvider = interfaceC83974a;
    }

    public static UserAgentInterceptor_Factory create(InterfaceC83974a<UserAgentStringProvider> interfaceC83974a) {
        return new UserAgentInterceptor_Factory(interfaceC83974a);
    }

    public static UserAgentInterceptor newInstance(UserAgentStringProvider userAgentStringProvider) {
        return new UserAgentInterceptor(userAgentStringProvider);
    }

    @Override // xt3.InterfaceC83974a
    public UserAgentInterceptor get() {
        return newInstance(this.providerProvider.get());
    }
}
