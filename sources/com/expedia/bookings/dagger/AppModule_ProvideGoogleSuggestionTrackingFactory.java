package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.IGoogleSuggestionTracking;
import com.expedia.hotels.tracking.GoogleSuggestionTracking;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideGoogleSuggestionTrackingFactory implements InterfaceC86007c<IGoogleSuggestionTracking> {
    private final InterfaceC83974a<GoogleSuggestionTracking> googleSuggestionTrackingProvider;

    public AppModule_ProvideGoogleSuggestionTrackingFactory(InterfaceC83974a<GoogleSuggestionTracking> interfaceC83974a) {
        this.googleSuggestionTrackingProvider = interfaceC83974a;
    }

    public static AppModule_ProvideGoogleSuggestionTrackingFactory create(InterfaceC83974a<GoogleSuggestionTracking> interfaceC83974a) {
        return new AppModule_ProvideGoogleSuggestionTrackingFactory(interfaceC83974a);
    }

    public static IGoogleSuggestionTracking provideGoogleSuggestionTracking(GoogleSuggestionTracking googleSuggestionTracking) {
        return (IGoogleSuggestionTracking) C86010f.m270122e(AppModule.INSTANCE.provideGoogleSuggestionTracking(googleSuggestionTracking));
    }

    @Override // xt3.InterfaceC83974a
    public IGoogleSuggestionTracking get() {
        return provideGoogleSuggestionTracking(this.googleSuggestionTrackingProvider.get());
    }
}
