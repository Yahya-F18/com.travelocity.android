package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.Set;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideCarDropOffKeyKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11024xa9330751 implements InterfaceC86007c<Set<ScreenKeyComponent>> {

    /* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideCarDropOffKeyKeyComponentsFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11024xa9330751 INSTANCE = new C11024xa9330751();

        private InstanceHolder() {
        }
    }

    public static C11024xa9330751 create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ScreenKeyComponent> provideCarDropOffKeyKeyComponents() {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideCarDropOffKeyKeyComponents());
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideCarDropOffKeyKeyComponents();
    }
}
