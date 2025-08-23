package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.Set;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideGetVrboInboxKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11037x58a27633 implements InterfaceC86007c<Set<ScreenKeyComponent>> {

    /* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideGetVrboInboxKeyComponentsFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11037x58a27633 INSTANCE = new C11037x58a27633();

        private InstanceHolder() {
        }
    }

    public static C11037x58a27633 create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ScreenKeyComponent> provideGetVrboInboxKeyComponents() {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideGetVrboInboxKeyComponents());
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideGetVrboInboxKeyComponents();
    }
}
