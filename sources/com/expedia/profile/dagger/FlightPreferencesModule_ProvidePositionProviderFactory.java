package com.expedia.profile.dagger;

import com.expedia.profile.utils.DefaultPositionProvider;
import com.expedia.profile.utils.PositionProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightPreferencesModule_ProvidePositionProviderFactory implements InterfaceC86007c<PositionProvider> {
    private final InterfaceC83974a<DefaultPositionProvider> implProvider;
    private final FlightPreferencesModule module;

    public FlightPreferencesModule_ProvidePositionProviderFactory(FlightPreferencesModule flightPreferencesModule, InterfaceC83974a<DefaultPositionProvider> interfaceC83974a) {
        this.module = flightPreferencesModule;
        this.implProvider = interfaceC83974a;
    }

    public static FlightPreferencesModule_ProvidePositionProviderFactory create(FlightPreferencesModule flightPreferencesModule, InterfaceC83974a<DefaultPositionProvider> interfaceC83974a) {
        return new FlightPreferencesModule_ProvidePositionProviderFactory(flightPreferencesModule, interfaceC83974a);
    }

    public static PositionProvider providePositionProvider(FlightPreferencesModule flightPreferencesModule, DefaultPositionProvider defaultPositionProvider) {
        return (PositionProvider) C86010f.m270122e(flightPreferencesModule.providePositionProvider(defaultPositionProvider));
    }

    @Override // xt3.InterfaceC83974a
    public PositionProvider get() {
        return providePositionProvider(this.module, this.implProvider.get());
    }
}
