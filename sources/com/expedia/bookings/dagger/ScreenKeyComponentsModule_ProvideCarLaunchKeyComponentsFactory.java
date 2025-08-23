package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import com.expedia.bookings.car.performance.CarLaunchKeyComponents;
import java.util.Set;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenKeyComponentsModule_ProvideCarLaunchKeyComponentsFactory implements InterfaceC86007c<Set<ScreenKeyComponent>> {
    private final InterfaceC83974a<CarLaunchKeyComponents> carLaunchKeyComponentsProvider;

    public ScreenKeyComponentsModule_ProvideCarLaunchKeyComponentsFactory(InterfaceC83974a<CarLaunchKeyComponents> interfaceC83974a) {
        this.carLaunchKeyComponentsProvider = interfaceC83974a;
    }

    public static ScreenKeyComponentsModule_ProvideCarLaunchKeyComponentsFactory create(InterfaceC83974a<CarLaunchKeyComponents> interfaceC83974a) {
        return new ScreenKeyComponentsModule_ProvideCarLaunchKeyComponentsFactory(interfaceC83974a);
    }

    public static Set<ScreenKeyComponent> provideCarLaunchKeyComponents(CarLaunchKeyComponents carLaunchKeyComponents) {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideCarLaunchKeyComponents(carLaunchKeyComponents));
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideCarLaunchKeyComponents(this.carLaunchKeyComponentsProvider.get());
    }
}
