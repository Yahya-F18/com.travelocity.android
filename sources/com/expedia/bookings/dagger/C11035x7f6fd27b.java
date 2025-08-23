package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.Set;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideGetPreSignInKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11035x7f6fd27b implements InterfaceC86007c<Set<ScreenKeyComponent>> {

    /* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideGetPreSignInKeyComponentsFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11035x7f6fd27b INSTANCE = new C11035x7f6fd27b();

        private InstanceHolder() {
        }
    }

    public static C11035x7f6fd27b create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ScreenKeyComponent> provideGetPreSignInKeyComponents() {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideGetPreSignInKeyComponents());
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideGetPreSignInKeyComponents();
    }
}
