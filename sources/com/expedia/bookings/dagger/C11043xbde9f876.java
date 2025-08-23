package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.Set;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvidePackagesCarSrpKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11043xbde9f876 implements InterfaceC86007c<Set<ScreenKeyComponent>> {

    /* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvidePackagesCarSrpKeyComponentsFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11043xbde9f876 INSTANCE = new C11043xbde9f876();

        private InstanceHolder() {
        }
    }

    public static C11043xbde9f876 create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ScreenKeyComponent> providePackagesCarSrpKeyComponents() {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.providePackagesCarSrpKeyComponents());
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return providePackagesCarSrpKeyComponents();
    }
}
