package com.expedia.referral;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.services.referral.ReferralCodeServiceSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ReferralCodeServiceManager_Factory implements InterfaceC86007c<ReferralCodeServiceManager> {
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<ReferralCodeServiceSource> referralCodeServiceSourceProvider;

    public ReferralCodeServiceManager_Factory(InterfaceC83974a<ReferralCodeServiceSource> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        this.referralCodeServiceSourceProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
    }

    public static ReferralCodeServiceManager_Factory create(InterfaceC83974a<ReferralCodeServiceSource> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2) {
        return new ReferralCodeServiceManager_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ReferralCodeServiceManager newInstance(ReferralCodeServiceSource referralCodeServiceSource, PointOfSaleSource pointOfSaleSource) {
        return new ReferralCodeServiceManager(referralCodeServiceSource, pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public ReferralCodeServiceManager get() {
        return newInstance(this.referralCodeServiceSourceProvider.get(), this.pointOfSaleSourceProvider.get());
    }
}
