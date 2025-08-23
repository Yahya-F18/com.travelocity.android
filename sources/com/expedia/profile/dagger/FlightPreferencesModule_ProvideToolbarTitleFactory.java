package com.expedia.profile.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FlightPreferencesModule_ProvideToolbarTitleFactory implements InterfaceC86007c<String> {
    private final FlightPreferencesModule module;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public FlightPreferencesModule_ProvideToolbarTitleFactory(FlightPreferencesModule flightPreferencesModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        this.module = flightPreferencesModule;
        this.stringSourceProvider = interfaceC83974a;
    }

    public static FlightPreferencesModule_ProvideToolbarTitleFactory create(FlightPreferencesModule flightPreferencesModule, InterfaceC83974a<StringSource> interfaceC83974a) {
        return new FlightPreferencesModule_ProvideToolbarTitleFactory(flightPreferencesModule, interfaceC83974a);
    }

    public static String provideToolbarTitle(FlightPreferencesModule flightPreferencesModule, StringSource stringSource) {
        return (String) C86010f.m270122e(flightPreferencesModule.provideToolbarTitle(stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideToolbarTitle(this.module, this.stringSourceProvider.get());
    }
}
