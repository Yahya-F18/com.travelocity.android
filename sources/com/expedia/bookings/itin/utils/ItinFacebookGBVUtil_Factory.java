package com.expedia.bookings.itin.utils;

import com.expedia.analytics.legacy.facebook.IFacebookTracking;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinFacebookGBVUtil_Factory implements InterfaceC86007c<ItinFacebookGBVUtil> {
    private final InterfaceC83974a<IFacebookTracking> facebookTrackingProvider;
    private final InterfaceC83974a<BaseFeatureConfiguration> featureConfigurationProvider;

    public ItinFacebookGBVUtil_Factory(InterfaceC83974a<IFacebookTracking> interfaceC83974a, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a2) {
        this.facebookTrackingProvider = interfaceC83974a;
        this.featureConfigurationProvider = interfaceC83974a2;
    }

    public static ItinFacebookGBVUtil_Factory create(InterfaceC83974a<IFacebookTracking> interfaceC83974a, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a2) {
        return new ItinFacebookGBVUtil_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ItinFacebookGBVUtil newInstance(IFacebookTracking iFacebookTracking, BaseFeatureConfiguration baseFeatureConfiguration) {
        return new ItinFacebookGBVUtil(iFacebookTracking, baseFeatureConfiguration);
    }

    @Override // xt3.InterfaceC83974a
    public ItinFacebookGBVUtil get() {
        return newInstance(this.facebookTrackingProvider.get(), this.featureConfigurationProvider.get());
    }
}
