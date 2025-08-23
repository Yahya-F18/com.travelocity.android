package com.expedia.bookings.dagger;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class SettingsModule_ProvideThemeDelegateFactory implements InterfaceC86007c<Function1<Integer, Unit>> {
    private final SettingsModule module;

    public SettingsModule_ProvideThemeDelegateFactory(SettingsModule settingsModule) {
        this.module = settingsModule;
    }

    public static SettingsModule_ProvideThemeDelegateFactory create(SettingsModule settingsModule) {
        return new SettingsModule_ProvideThemeDelegateFactory(settingsModule);
    }

    public static Function1<Integer, Unit> provideThemeDelegate(SettingsModule settingsModule) {
        return (Function1) C86010f.m270122e(settingsModule.provideThemeDelegate());
    }

    @Override // xt3.InterfaceC83974a
    public Function1<Integer, Unit> get() {
        return provideThemeDelegate(this.module);
    }
}
