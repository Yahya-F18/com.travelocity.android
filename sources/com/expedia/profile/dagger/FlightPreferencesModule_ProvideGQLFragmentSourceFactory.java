package com.expedia.profile.dagger;

import com.expedia.profile.personalinfo.GQLFragmentSubmitSource;
import com.expedia.profile.repo.FlightPreferencesSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightPreferencesModule_ProvideGQLFragmentSourceFactory implements InterfaceC86007c<GQLFragmentSubmitSource> {
    private final FlightPreferencesModule module;
    private final InterfaceC83974a<FlightPreferencesSource> sourceProvider;

    public FlightPreferencesModule_ProvideGQLFragmentSourceFactory(FlightPreferencesModule flightPreferencesModule, InterfaceC83974a<FlightPreferencesSource> interfaceC83974a) {
        this.module = flightPreferencesModule;
        this.sourceProvider = interfaceC83974a;
    }

    public static FlightPreferencesModule_ProvideGQLFragmentSourceFactory create(FlightPreferencesModule flightPreferencesModule, InterfaceC83974a<FlightPreferencesSource> interfaceC83974a) {
        return new FlightPreferencesModule_ProvideGQLFragmentSourceFactory(flightPreferencesModule, interfaceC83974a);
    }

    public static GQLFragmentSubmitSource provideGQLFragmentSource(FlightPreferencesModule flightPreferencesModule, FlightPreferencesSource flightPreferencesSource) {
        return (GQLFragmentSubmitSource) C86010f.m270122e(flightPreferencesModule.provideGQLFragmentSource(flightPreferencesSource));
    }

    @Override // xt3.InterfaceC83974a
    public GQLFragmentSubmitSource get() {
        return provideGQLFragmentSource(this.module, this.sourceProvider.get());
    }
}
