package com.expedia.bookings.launch;

import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.analytics.tracking.data.UISPrimePageDataProvider;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.itin.tripstore.utils.FolderProvider;
import com.expedia.bookings.itin.tripstore.utils.TripFolderStateHelper;
import com.expedia.bookings.launch.displaylogic.HomeScreenTrackNameProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchTrackingImpl_Factory implements InterfaceC86007c<LaunchTrackingImpl> {
    private final InterfaceC83974a<CarnivalTracking> carnivalTrackingProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> duaidProvider;
    private final InterfaceC83974a<FolderProvider> folderProvider;
    private final InterfaceC83974a<LaunchScreenTracking> launchScreenTrackingProvider;
    private final InterfaceC83974a<UISPrimePageDataProvider> launchUISPrimePageDataProvider;
    private final InterfaceC83974a<LaunchTrackingPageEventProvider> pageEventProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;
    private final InterfaceC83974a<HomeScreenTrackNameProvider> trackNameProvider;
    private final InterfaceC83974a<TripFolderStateHelper> tripFolderStateHelperProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public LaunchTrackingImpl_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<FolderProvider> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<CarnivalTracking> interfaceC83974a5, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a6, InterfaceC83974a<LaunchScreenTracking> interfaceC83974a7, InterfaceC83974a<UISPrimePageDataProvider> interfaceC83974a8, InterfaceC83974a<LaunchTrackingPageEventProvider> interfaceC83974a9, InterfaceC83974a<HomeScreenTrackNameProvider> interfaceC83974a10, InterfaceC83974a<TripFolderStateHelper> interfaceC83974a11) {
        this.userStateManagerProvider = interfaceC83974a;
        this.folderProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
        this.duaidProvider = interfaceC83974a4;
        this.carnivalTrackingProvider = interfaceC83974a5;
        this.scopeProvider = interfaceC83974a6;
        this.launchScreenTrackingProvider = interfaceC83974a7;
        this.launchUISPrimePageDataProvider = interfaceC83974a8;
        this.pageEventProvider = interfaceC83974a9;
        this.trackNameProvider = interfaceC83974a10;
        this.tripFolderStateHelperProvider = interfaceC83974a11;
    }

    public static LaunchTrackingImpl_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<FolderProvider> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a4, InterfaceC83974a<CarnivalTracking> interfaceC83974a5, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a6, InterfaceC83974a<LaunchScreenTracking> interfaceC83974a7, InterfaceC83974a<UISPrimePageDataProvider> interfaceC83974a8, InterfaceC83974a<LaunchTrackingPageEventProvider> interfaceC83974a9, InterfaceC83974a<HomeScreenTrackNameProvider> interfaceC83974a10, InterfaceC83974a<TripFolderStateHelper> interfaceC83974a11) {
        return new LaunchTrackingImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static LaunchTrackingImpl newInstance(IUserStateManager iUserStateManager, FolderProvider folderProvider, PointOfSaleSource pointOfSaleSource, DeviceUserAgentIdProvider deviceUserAgentIdProvider, CarnivalTracking carnivalTracking, InterfaceC84103o0 interfaceC84103o0, LaunchScreenTracking launchScreenTracking, UISPrimePageDataProvider uISPrimePageDataProvider, LaunchTrackingPageEventProvider launchTrackingPageEventProvider, HomeScreenTrackNameProvider homeScreenTrackNameProvider, TripFolderStateHelper tripFolderStateHelper) {
        return new LaunchTrackingImpl(iUserStateManager, folderProvider, pointOfSaleSource, deviceUserAgentIdProvider, carnivalTracking, interfaceC84103o0, launchScreenTracking, uISPrimePageDataProvider, launchTrackingPageEventProvider, homeScreenTrackNameProvider, tripFolderStateHelper);
    }

    @Override // xt3.InterfaceC83974a
    public LaunchTrackingImpl get() {
        return newInstance(this.userStateManagerProvider.get(), this.folderProvider.get(), this.pointOfSaleSourceProvider.get(), this.duaidProvider.get(), this.carnivalTrackingProvider.get(), this.scopeProvider.get(), this.launchScreenTrackingProvider.get(), this.launchUISPrimePageDataProvider.get(), this.pageEventProvider.get(), this.trackNameProvider.get(), this.tripFolderStateHelperProvider.get());
    }
}
