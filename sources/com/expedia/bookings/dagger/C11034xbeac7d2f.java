package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.Set;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideGetOnboardingKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11034xbeac7d2f implements InterfaceC86007c<Set<ScreenKeyComponent>> {

    /* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideGetOnboardingKeyComponentsFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11034xbeac7d2f INSTANCE = new C11034xbeac7d2f();

        private InstanceHolder() {
        }
    }

    public static C11034xbeac7d2f create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ScreenKeyComponent> provideGetOnboardingKeyComponents() {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideGetOnboardingKeyComponents());
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideGetOnboardingKeyComponents();
    }
}
