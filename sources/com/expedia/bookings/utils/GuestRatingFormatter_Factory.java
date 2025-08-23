package com.expedia.bookings.utils;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class GuestRatingFormatter_Factory implements InterfaceC86007c<GuestRatingFormatter> {
    private final InterfaceC83974a<BuildConfigProvider> buildConfigProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public GuestRatingFormatter_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2) {
        this.stringSourceProvider = interfaceC83974a;
        this.buildConfigProvider = interfaceC83974a2;
    }

    public static GuestRatingFormatter_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<BuildConfigProvider> interfaceC83974a2) {
        return new GuestRatingFormatter_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static GuestRatingFormatter newInstance(StringSource stringSource, BuildConfigProvider buildConfigProvider) {
        return new GuestRatingFormatter(stringSource, buildConfigProvider);
    }

    @Override // xt3.InterfaceC83974a
    public GuestRatingFormatter get() {
        return newInstance(this.stringSourceProvider.get(), this.buildConfigProvider.get());
    }
}
