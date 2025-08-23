package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.Set;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideInsurtechPostPurchaseKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11039x3fa18820 implements InterfaceC86007c<Set<ScreenKeyComponent>> {

    /* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideInsurtechPostPurchaseKeyComponentsFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11039x3fa18820 INSTANCE = new C11039x3fa18820();

        private InstanceHolder() {
        }
    }

    public static C11039x3fa18820 create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ScreenKeyComponent> provideInsurtechPostPurchaseKeyComponents() {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideInsurtechPostPurchaseKeyComponents());
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideInsurtechPostPurchaseKeyComponents();
    }
}
