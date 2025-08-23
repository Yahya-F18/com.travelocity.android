package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.Set;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenKeyComponentsModule_ProvidePackagesFSRKeyComponentsFactory implements InterfaceC86007c<Set<ScreenKeyComponent>> {

    public static final class InstanceHolder {
        private static final ScreenKeyComponentsModule_ProvidePackagesFSRKeyComponentsFactory INSTANCE = new ScreenKeyComponentsModule_ProvidePackagesFSRKeyComponentsFactory();

        private InstanceHolder() {
        }
    }

    public static ScreenKeyComponentsModule_ProvidePackagesFSRKeyComponentsFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ScreenKeyComponent> providePackagesFSRKeyComponents() {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.providePackagesFSRKeyComponents());
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return providePackagesFSRKeyComponents();
    }
}
