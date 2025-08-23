package com.expedia.bookings.utils;

import com.expedia.bookings.androidcommon.navigation.CruiseLauncher;
import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.utils.navigation.CarNavUtils;
import com.expedia.bookings.utils.navigation.FlightNavUtils;
import com.expedia.bookings.utils.navigation.SDUISearchFormRouter;
import com.expedia.p125lx.common.LXNavigator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class LobNavigationHelper_Factory implements InterfaceC86007c<LobNavigationHelper> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<CarNavUtils> carNavUtilsProvider;
    private final InterfaceC83974a<CruiseLauncher> cruiseLauncherProvider;
    private final InterfaceC83974a<FlightNavUtils> flightNavUtilsProvider;
    private final InterfaceC83974a<HotelLauncher> hotelLauncherProvider;
    private final InterfaceC83974a<LXNavigator> lxNavigatorProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<SDUISearchFormRouter> sduiSearchFormRouterProvider;

    public LobNavigationHelper_Factory(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<HotelLauncher> interfaceC83974a2, InterfaceC83974a<BrandNameSource> interfaceC83974a3, InterfaceC83974a<CruiseLauncher> interfaceC83974a4, InterfaceC83974a<SDUISearchFormRouter> interfaceC83974a5, InterfaceC83974a<LXNavigator> interfaceC83974a6, InterfaceC83974a<FlightNavUtils> interfaceC83974a7, InterfaceC83974a<CarNavUtils> interfaceC83974a8) {
        this.pointOfSaleSourceProvider = interfaceC83974a;
        this.hotelLauncherProvider = interfaceC83974a2;
        this.brandNameSourceProvider = interfaceC83974a3;
        this.cruiseLauncherProvider = interfaceC83974a4;
        this.sduiSearchFormRouterProvider = interfaceC83974a5;
        this.lxNavigatorProvider = interfaceC83974a6;
        this.flightNavUtilsProvider = interfaceC83974a7;
        this.carNavUtilsProvider = interfaceC83974a8;
    }

    public static LobNavigationHelper_Factory create(InterfaceC83974a<PointOfSaleSource> interfaceC83974a, InterfaceC83974a<HotelLauncher> interfaceC83974a2, InterfaceC83974a<BrandNameSource> interfaceC83974a3, InterfaceC83974a<CruiseLauncher> interfaceC83974a4, InterfaceC83974a<SDUISearchFormRouter> interfaceC83974a5, InterfaceC83974a<LXNavigator> interfaceC83974a6, InterfaceC83974a<FlightNavUtils> interfaceC83974a7, InterfaceC83974a<CarNavUtils> interfaceC83974a8) {
        return new LobNavigationHelper_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static LobNavigationHelper newInstance(PointOfSaleSource pointOfSaleSource, HotelLauncher hotelLauncher, BrandNameSource brandNameSource, CruiseLauncher cruiseLauncher, SDUISearchFormRouter sDUISearchFormRouter, LXNavigator lXNavigator, FlightNavUtils flightNavUtils, CarNavUtils carNavUtils) {
        return new LobNavigationHelper(pointOfSaleSource, hotelLauncher, brandNameSource, cruiseLauncher, sDUISearchFormRouter, lXNavigator, flightNavUtils, carNavUtils);
    }

    @Override // xt3.InterfaceC83974a
    public LobNavigationHelper get() {
        return newInstance(this.pointOfSaleSourceProvider.get(), this.hotelLauncherProvider.get(), this.brandNameSourceProvider.get(), this.cruiseLauncherProvider.get(), this.sduiSearchFormRouterProvider.get(), this.lxNavigatorProvider.get(), this.flightNavUtilsProvider.get(), this.carNavUtilsProvider.get());
    }
}
