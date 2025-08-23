package com.expedia.bookings.shaketoreport;

import android.content.SharedPreferences;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FeatureEnabledController_Factory implements InterfaceC86007c<FeatureEnabledController> {
    private final InterfaceC83974a<Boolean> isDebugProvider;
    private final InterfaceC83974a<SharedPreferences> sharedPreferencesProvider;

    public FeatureEnabledController_Factory(InterfaceC83974a<SharedPreferences> interfaceC83974a, InterfaceC83974a<Boolean> interfaceC83974a2) {
        this.sharedPreferencesProvider = interfaceC83974a;
        this.isDebugProvider = interfaceC83974a2;
    }

    public static FeatureEnabledController_Factory create(InterfaceC83974a<SharedPreferences> interfaceC83974a, InterfaceC83974a<Boolean> interfaceC83974a2) {
        return new FeatureEnabledController_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static FeatureEnabledController newInstance(SharedPreferences sharedPreferences, boolean z14) {
        return new FeatureEnabledController(sharedPreferences, z14);
    }

    @Override // xt3.InterfaceC83974a
    public FeatureEnabledController get() {
        return newInstance(this.sharedPreferencesProvider.get(), this.isDebugProvider.get().booleanValue());
    }
}
