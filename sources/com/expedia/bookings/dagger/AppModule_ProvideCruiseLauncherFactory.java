package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.navigation.CruiseLauncher;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.navigation.CruiseNavUtils;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideCruiseLauncherFactory implements InterfaceC86007c<CruiseLauncher> {
    private final InterfaceC83974a<CruiseNavUtils> cruiseNavUtilsProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public AppModule_ProvideCruiseLauncherFactory(InterfaceC83974a<CruiseNavUtils> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3) {
        this.cruiseNavUtilsProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
    }

    public static AppModule_ProvideCruiseLauncherFactory create(InterfaceC83974a<CruiseNavUtils> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3) {
        return new AppModule_ProvideCruiseLauncherFactory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CruiseLauncher provideCruiseLauncher(CruiseNavUtils cruiseNavUtils, StringSource stringSource, PointOfSaleSource pointOfSaleSource) {
        return (CruiseLauncher) C86010f.m270122e(AppModule.INSTANCE.provideCruiseLauncher(cruiseNavUtils, stringSource, pointOfSaleSource));
    }

    @Override // xt3.InterfaceC83974a
    public CruiseLauncher get() {
        return provideCruiseLauncher(this.cruiseNavUtilsProvider.get(), this.stringSourceProvider.get(), this.pointOfSaleSourceProvider.get());
    }
}
