package com.expedia.bookings.analytics.branch;

import android.content.Context;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class BranchTrackingImpl_Factory implements InterfaceC86007c<BranchTrackingImpl> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<BaseFeatureConfiguration> flavorFeatureConfigurationProvider;
    private final InterfaceC83974a<PointOfSaleSource> posSourceProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public BranchTrackingImpl_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a4, InterfaceC83974a<Context> interfaceC83974a5) {
        this.userStateManagerProvider = interfaceC83974a;
        this.deviceUserAgentIdProvider = interfaceC83974a2;
        this.posSourceProvider = interfaceC83974a3;
        this.flavorFeatureConfigurationProvider = interfaceC83974a4;
        this.contextProvider = interfaceC83974a5;
    }

    public static BranchTrackingImpl_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a4, InterfaceC83974a<Context> interfaceC83974a5) {
        return new BranchTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static BranchTrackingImpl newInstance(IUserStateManager iUserStateManager, DeviceUserAgentIdProvider deviceUserAgentIdProvider, PointOfSaleSource pointOfSaleSource, BaseFeatureConfiguration baseFeatureConfiguration, Context context) {
        return new BranchTrackingImpl(iUserStateManager, deviceUserAgentIdProvider, pointOfSaleSource, baseFeatureConfiguration, context);
    }

    @Override // xt3.InterfaceC83974a
    public BranchTrackingImpl get() {
        return newInstance(this.userStateManagerProvider.get(), this.deviceUserAgentIdProvider.get(), this.posSourceProvider.get(), this.flavorFeatureConfigurationProvider.get(), this.contextProvider.get());
    }
}
