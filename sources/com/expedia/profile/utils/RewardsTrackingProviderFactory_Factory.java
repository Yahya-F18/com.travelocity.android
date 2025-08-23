package com.expedia.profile.utils;

import com.expedia.bookings.androidcommon.sponsoredcontent.PrivacyTrackingAllowedProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.tnl.TnLEvaluator;
import tz2.InterfaceC74590v;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RewardsTrackingProviderFactory_Factory implements InterfaceC86007c<RewardsTrackingProviderFactory> {
    private final InterfaceC83974a<PrivacyTrackingAllowedProvider> privacyTrackingAllowedProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<InterfaceC74590v> trackingProvider;
    private final InterfaceC83974a<UserState> userStateManagerProvider;

    public RewardsTrackingProviderFactory_Factory(InterfaceC83974a<InterfaceC74590v> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<PrivacyTrackingAllowedProvider> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.trackingProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.privacyTrackingAllowedProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static RewardsTrackingProviderFactory_Factory create(InterfaceC83974a<InterfaceC74590v> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2, InterfaceC83974a<PrivacyTrackingAllowedProvider> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new RewardsTrackingProviderFactory_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static RewardsTrackingProviderFactory newInstance(InterfaceC74590v interfaceC74590v, UserState userState, PrivacyTrackingAllowedProvider privacyTrackingAllowedProvider, TnLEvaluator tnLEvaluator) {
        return new RewardsTrackingProviderFactory(interfaceC74590v, userState, privacyTrackingAllowedProvider, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public RewardsTrackingProviderFactory get() {
        return newInstance(this.trackingProvider.get(), this.userStateManagerProvider.get(), this.privacyTrackingAllowedProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
