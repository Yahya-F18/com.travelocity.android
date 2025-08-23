package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.navigation.HotelLauncher;
import com.expedia.bookings.utils.navigation.HotelNavUtils;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_HotelLauncherFactory implements InterfaceC86007c<HotelLauncher> {
    private final InterfaceC83974a<HotelNavUtils> navUtilsProvider;

    public AppModule_HotelLauncherFactory(InterfaceC83974a<HotelNavUtils> interfaceC83974a) {
        this.navUtilsProvider = interfaceC83974a;
    }

    public static AppModule_HotelLauncherFactory create(InterfaceC83974a<HotelNavUtils> interfaceC83974a) {
        return new AppModule_HotelLauncherFactory(interfaceC83974a);
    }

    public static HotelLauncher hotelLauncher(HotelNavUtils hotelNavUtils) {
        return (HotelLauncher) C86010f.m270122e(AppModule.INSTANCE.hotelLauncher(hotelNavUtils));
    }

    @Override // xt3.InterfaceC83974a
    public HotelLauncher get() {
        return hotelLauncher(this.navUtilsProvider.get());
    }
}
