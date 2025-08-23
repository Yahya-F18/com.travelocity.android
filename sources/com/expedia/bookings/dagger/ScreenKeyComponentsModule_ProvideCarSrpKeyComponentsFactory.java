package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.Set;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenKeyComponentsModule_ProvideCarSrpKeyComponentsFactory implements InterfaceC86007c<Set<ScreenKeyComponent>> {

    public static final class InstanceHolder {
        private static final ScreenKeyComponentsModule_ProvideCarSrpKeyComponentsFactory INSTANCE = new ScreenKeyComponentsModule_ProvideCarSrpKeyComponentsFactory();

        private InstanceHolder() {
        }
    }

    public static ScreenKeyComponentsModule_ProvideCarSrpKeyComponentsFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ScreenKeyComponent> provideCarSrpKeyComponents() {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideCarSrpKeyComponents());
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideCarSrpKeyComponents();
    }
}
