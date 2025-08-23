package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.Set;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideInsurtechConfirmationKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11038x4f30f094 implements InterfaceC86007c<Set<ScreenKeyComponent>> {

    /* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideInsurtechConfirmationKeyComponentsFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11038x4f30f094 INSTANCE = new C11038x4f30f094();

        private InstanceHolder() {
        }
    }

    public static C11038x4f30f094 create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ScreenKeyComponent> provideInsurtechConfirmationKeyComponents() {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideInsurtechConfirmationKeyComponents());
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideInsurtechConfirmationKeyComponents();
    }
}
