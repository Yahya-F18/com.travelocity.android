package com.expedia.bookings.androidcommon.dagger;

import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.GooglePlacesApiQueryParams;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AndroidCommonHelperModule_ProvideGoogleQueryParamsFactory implements InterfaceC86007c<GooglePlacesApiQueryParams> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public AndroidCommonHelperModule_ProvideGoogleQueryParamsFactory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static AndroidCommonHelperModule_ProvideGoogleQueryParamsFactory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new AndroidCommonHelperModule_ProvideGoogleQueryParamsFactory(interfaceC83974a);
    }

    public static GooglePlacesApiQueryParams provideGoogleQueryParams(StringSource stringSource) {
        return (GooglePlacesApiQueryParams) C86010f.m270122e(AndroidCommonHelperModule.INSTANCE.provideGoogleQueryParams(stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public GooglePlacesApiQueryParams get() {
        return provideGoogleQueryParams(this.stringSourceProvider.get());
    }
}
