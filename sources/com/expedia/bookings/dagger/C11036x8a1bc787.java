package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.Set;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideGetVrboInboxConversationDetailKeyComponentsFactory */
/* loaded from: classes4.dex */
public final class C11036x8a1bc787 implements InterfaceC86007c<Set<ScreenKeyComponent>> {

    /* renamed from: com.expedia.bookings.dagger.ScreenKeyComponentsModule_ProvideGetVrboInboxConversationDetailKeyComponentsFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C11036x8a1bc787 INSTANCE = new C11036x8a1bc787();

        private InstanceHolder() {
        }
    }

    public static C11036x8a1bc787 create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<ScreenKeyComponent> provideGetVrboInboxConversationDetailKeyComponents() {
        return (Set) C86010f.m270122e(ScreenKeyComponentsModule.INSTANCE.provideGetVrboInboxConversationDetailKeyComponents());
    }

    @Override // xt3.InterfaceC83974a
    public Set<ScreenKeyComponent> get() {
        return provideGetVrboInboxConversationDetailKeyComponents();
    }
}
