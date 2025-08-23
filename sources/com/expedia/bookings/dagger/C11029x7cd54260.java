package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.Set;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideDealDestinationKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11029x7cd54260 implements InterfaceC86007c<Set<ScreenKeyComponent>> {

    /* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideDealDestinationKeyComponentsFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11029x7cd54260 INSTANCE = new C11029x7cd54260();

        private InstanceHolder() {
        }
    }

    public static C11029x7cd54260 create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ScreenKeyComponent> provideDealDestinationKeyComponents() {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideDealDestinationKeyComponents());
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideDealDestinationKeyComponents();
    }
}
