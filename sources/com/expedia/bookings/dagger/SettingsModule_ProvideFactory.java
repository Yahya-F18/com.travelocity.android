package com.expedia.bookings.dagger;

import com.expedia.profile.settings.IClearRecentSearchesTracking;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SettingsModule_ProvideFactory implements InterfaceC86007c<IClearRecentSearchesTracking> {
    private final SettingsModule module;

    public SettingsModule_ProvideFactory(SettingsModule settingsModule) {
        this.module = settingsModule;
    }

    public static SettingsModule_ProvideFactory create(SettingsModule settingsModule) {
        return new SettingsModule_ProvideFactory(settingsModule);
    }

    public static IClearRecentSearchesTracking provide(SettingsModule settingsModule) {
        return (IClearRecentSearchesTracking) C86010f.m270122e(settingsModule.provide());
    }

    @Override // xt3.InterfaceC83974a
    public IClearRecentSearchesTracking get() {
        return provide(this.module);
    }
}
