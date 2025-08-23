package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import android.content.pm.ShortcutManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SystemServicesModule_ProvideShortcutManagerFactory implements InterfaceC86007c<ShortcutManager> {
    private final InterfaceC83974a<Context> contextProvider;

    public SystemServicesModule_ProvideShortcutManagerFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static SystemServicesModule_ProvideShortcutManagerFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new SystemServicesModule_ProvideShortcutManagerFactory(interfaceC83974a);
    }

    public static ShortcutManager provideShortcutManager(Context context) {
        return (ShortcutManager) C86010f.m270122e(SystemServicesModule.INSTANCE.provideShortcutManager(context));
    }

    @Override // xt3.InterfaceC83974a
    public ShortcutManager get() {
        return provideShortcutManager(this.contextProvider.get());
    }
}
