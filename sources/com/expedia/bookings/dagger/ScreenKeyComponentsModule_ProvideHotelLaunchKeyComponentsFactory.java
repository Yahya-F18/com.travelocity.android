package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.bookings.shoppingpath.HotelLaunchKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenKeyComponentsModule_ProvideHotelLaunchKeyComponentsFactory implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<HotelLaunchKeyComponents> hotelLaunchKeyComponentsProvider;

    public ScreenKeyComponentsModule_ProvideHotelLaunchKeyComponentsFactory(InterfaceC83974a<HotelLaunchKeyComponents> interfaceC83974a) {
        this.hotelLaunchKeyComponentsProvider = interfaceC83974a;
    }

    public static ScreenKeyComponentsModule_ProvideHotelLaunchKeyComponentsFactory create(InterfaceC83974a<HotelLaunchKeyComponents> interfaceC83974a) {
        return new ScreenKeyComponentsModule_ProvideHotelLaunchKeyComponentsFactory(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideHotelLaunchKeyComponents(HotelLaunchKeyComponents hotelLaunchKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideHotelLaunchKeyComponents(hotelLaunchKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideHotelLaunchKeyComponents(this.hotelLaunchKeyComponentsProvider.get());
    }
}
