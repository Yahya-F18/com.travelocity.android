package com.expedia.bookings.launch.referral;

import com.expedia.bookings.androidcommon.tracking.ReferAFriendTracking;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FriendReferralOmnitureTracking_Factory implements InterfaceC86007c<FriendReferralOmnitureTracking> {
    private final InterfaceC83974a<ReferAFriendTracking> referAFriendTrackingProvider;

    public FriendReferralOmnitureTracking_Factory(InterfaceC83974a<ReferAFriendTracking> interfaceC83974a) {
        this.referAFriendTrackingProvider = interfaceC83974a;
    }

    public static FriendReferralOmnitureTracking_Factory create(InterfaceC83974a<ReferAFriendTracking> interfaceC83974a) {
        return new FriendReferralOmnitureTracking_Factory(interfaceC83974a);
    }

    public static FriendReferralOmnitureTracking newInstance(ReferAFriendTracking referAFriendTracking) {
        return new FriendReferralOmnitureTracking(referAFriendTracking);
    }

    @Override // xt3.InterfaceC83974a
    public FriendReferralOmnitureTracking get() {
        return newInstance(this.referAFriendTrackingProvider.get());
    }
}
