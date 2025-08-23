package com.expedia.bookings.deeplink.usertoken;

import com.expedia.bookings.services.usertoken.MatchUserTokenService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class MatchUserTokenManagerImpl_Factory implements InterfaceC86007c<MatchUserTokenManagerImpl> {
    private final InterfaceC83974a<MatchUserTokenService> matchUserTokenServiceProvider;

    public MatchUserTokenManagerImpl_Factory(InterfaceC83974a<MatchUserTokenService> interfaceC83974a) {
        this.matchUserTokenServiceProvider = interfaceC83974a;
    }

    public static MatchUserTokenManagerImpl_Factory create(InterfaceC83974a<MatchUserTokenService> interfaceC83974a) {
        return new MatchUserTokenManagerImpl_Factory(interfaceC83974a);
    }

    public static MatchUserTokenManagerImpl newInstance(MatchUserTokenService matchUserTokenService) {
        return new MatchUserTokenManagerImpl(matchUserTokenService);
    }

    @Override // xt3.InterfaceC83974a
    public MatchUserTokenManagerImpl get() {
        return newInstance(this.matchUserTokenServiceProvider.get());
    }
}
