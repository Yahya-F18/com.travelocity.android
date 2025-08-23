package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.Set;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ScreenKeyComponentsModule_ProvideLoginKeyComponentsFactory implements InterfaceC86007c<Set<ScreenKeyComponent>> {

    public static final class InstanceHolder {
        private static final ScreenKeyComponentsModule_ProvideLoginKeyComponentsFactory INSTANCE = new ScreenKeyComponentsModule_ProvideLoginKeyComponentsFactory();

        private InstanceHolder() {
        }
    }

    public static ScreenKeyComponentsModule_ProvideLoginKeyComponentsFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ScreenKeyComponent> provideLoginKeyComponents() {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideLoginKeyComponents());
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideLoginKeyComponents();
    }
}
