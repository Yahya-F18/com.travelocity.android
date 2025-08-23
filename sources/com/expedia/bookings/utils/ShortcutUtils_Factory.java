package com.expedia.bookings.utils;

import android.content.Context;
import android.content.pm.ShortcutManager;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ShortcutUtils_Factory implements InterfaceC86007c<ShortcutUtils> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<BaseFeatureConfiguration> featureConfigurationProvider;
    private final InterfaceC83974a<ShortcutManager> shortcutManagerProvider;

    public ShortcutUtils_Factory(InterfaceC83974a<ShortcutManager> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a3) {
        this.shortcutManagerProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
        this.featureConfigurationProvider = interfaceC83974a3;
    }

    public static ShortcutUtils_Factory create(InterfaceC83974a<ShortcutManager> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<BaseFeatureConfiguration> interfaceC83974a3) {
        return new ShortcutUtils_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ShortcutUtils newInstance(ShortcutManager shortcutManager, Context context, BaseFeatureConfiguration baseFeatureConfiguration) {
        return new ShortcutUtils(shortcutManager, context, baseFeatureConfiguration);
    }

    @Override // xt3.InterfaceC83974a
    public ShortcutUtils get() {
        return newInstance(this.shortcutManagerProvider.get(), this.contextProvider.get(), this.featureConfigurationProvider.get());
    }
}
