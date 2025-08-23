package com.expedia.analytics.tracking.uisPrime;

import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingAllowedProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class UserDataProvider_Factory implements InterfaceC86007c<UserDataProvider> {
    private final InterfaceC83974a<PrivacyTrackingAllowedProvider> privacyTrackingAllowedProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UserState> userStateManagerProvider;

    public UserDataProvider_Factory(InterfaceC83974a<UserState> interfaceC83974a, InterfaceC83974a<PrivacyTrackingAllowedProvider> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.userStateManagerProvider = interfaceC83974a;
        this.privacyTrackingAllowedProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static UserDataProvider_Factory create(InterfaceC83974a<UserState> interfaceC83974a, InterfaceC83974a<PrivacyTrackingAllowedProvider> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new UserDataProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static UserDataProvider newInstance(UserState userState, PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider, TnLEvaluator tnLEvaluator) {
        return new UserDataProvider(userState, privacyTrackingAllowedProvider, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public UserDataProvider get() {
        return newInstance(this.userStateManagerProvider.get(), this.privacyTrackingAllowedProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
