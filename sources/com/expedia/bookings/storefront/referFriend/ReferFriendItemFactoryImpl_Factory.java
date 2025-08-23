package com.expedia.bookings.storefront.referFriend;

import com.expedia.bookings.launch.referral.FriendReferralOmnitureTracking;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ReferFriendItemFactoryImpl_Factory implements InterfaceC86007c<ReferFriendItemFactoryImpl> {
    private final InterfaceC83974a<FriendReferralOmnitureTracking> friendReferralOmnitureTrackingProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ReferFriendItemFactoryImpl_Factory(InterfaceC83974a<FriendReferralOmnitureTracking> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        this.friendReferralOmnitureTrackingProvider = interfaceC83974a;
        this.tnLEvaluatorProvider = interfaceC83974a2;
    }

    public static ReferFriendItemFactoryImpl_Factory create(InterfaceC83974a<FriendReferralOmnitureTracking> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2) {
        return new ReferFriendItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ReferFriendItemFactoryImpl newInstance(FriendReferralOmnitureTracking friendReferralOmnitureTracking, TnLEvaluator tnLEvaluator) {
        return new ReferFriendItemFactoryImpl(friendReferralOmnitureTracking, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public ReferFriendItemFactoryImpl get() {
        return newInstance(this.friendReferralOmnitureTrackingProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
