package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.Set;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideCheckoutConfirmationKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11027x952fcc87 implements InterfaceC86007c<Set<ScreenKeyComponent>> {

    /* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideCheckoutConfirmationKeyComponentsFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11027x952fcc87 INSTANCE = new C11027x952fcc87();

        private InstanceHolder() {
        }
    }

    public static C11027x952fcc87 create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ScreenKeyComponent> provideCheckoutConfirmationKeyComponents() {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideCheckoutConfirmationKeyComponents());
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideCheckoutConfirmationKeyComponents();
    }
}
