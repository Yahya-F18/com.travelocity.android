package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.branch.BranchTracking;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinTrackingModule_ProvideBranchTracking$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10964x5c1bd9c7 implements InterfaceC86007c<BranchTracking> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<BaseFeatureConfiguration> flavorFeatureConfigurationProvider;
    private final ItinTrackingModule module;
    private final InterfaceC83974a<PointOfSaleSource> posSourceProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public C10964x5c1bd9c7(ItinTrackingModule itinTrackingModule, InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a4, InterfaceC83974a<Context> interfaceC83974a5) {
        this.module = itinTrackingModule;
        this.userStateManagerProvider = interfaceC83974a;
        this.duaidProvider = interfaceC83974a2;
        this.posSourceProvider = interfaceC83974a3;
        this.flavorFeatureConfigurationProvider = interfaceC83974a4;
        this.contextProvider = interfaceC83974a5;
    }

    public static C10964x5c1bd9c7 create(ItinTrackingModule itinTrackingModule, InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a4, InterfaceC83974a<Context> interfaceC83974a5) {
        return new C10964x5c1bd9c7(itinTrackingModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static BranchTracking provideBranchTracking$project_travelocityRelease(ItinTrackingModule itinTrackingModule, IUserStateManager iUserStateManager, DeviceUserAgentIdProvider deviceUserAgentIdProvider, PointOfSaleSource pointOfSaleSource, BaseFeatureConfiguration baseFeatureConfiguration, Context context) {
        return (BranchTracking) C86010f.m270122e(itinTrackingModule.provideBranchTracking$project_travelocityRelease(iUserStateManager, deviceUserAgentIdProvider, pointOfSaleSource, baseFeatureConfiguration, context));
    }

    @Override // xt3.InterfaceC83974a
    public BranchTracking get() {
        return provideBranchTracking$project_travelocityRelease(this.module, this.userStateManagerProvider.get(), this.duaidProvider.get(), this.posSourceProvider.get(), this.flavorFeatureConfigurationProvider.get(), this.contextProvider.get());
    }
}
