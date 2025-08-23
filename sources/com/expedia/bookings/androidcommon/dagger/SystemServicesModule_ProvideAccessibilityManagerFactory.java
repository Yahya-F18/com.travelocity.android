package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SystemServicesModule_ProvideAccessibilityManagerFactory implements InterfaceC86007c<AccessibilityManager> {
    private final InterfaceC83974a<Context> contextProvider;

    public SystemServicesModule_ProvideAccessibilityManagerFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static SystemServicesModule_ProvideAccessibilityManagerFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new SystemServicesModule_ProvideAccessibilityManagerFactory(interfaceC83974a);
    }

    public static AccessibilityManager provideAccessibilityManager(Context context) {
        return (AccessibilityManager) C86010f.m270122e(SystemServicesModule.INSTANCE.provideAccessibilityManager(context));
    }

    @Override // xt3.InterfaceC83974a
    public AccessibilityManager get() {
        return provideAccessibilityManager(this.contextProvider.get());
    }
}
