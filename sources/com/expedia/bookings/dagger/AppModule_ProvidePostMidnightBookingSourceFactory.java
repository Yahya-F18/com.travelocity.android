package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.LocalDateTimeSource;
import com.expedia.hotels.utils.PostMidnightBookingSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidePostMidnightBookingSourceFactory implements InterfaceC86007c<PostMidnightBookingSource> {
    private final InterfaceC83974a<LocalDateTimeSource> localDateTimeSourceProvider;

    public AppModule_ProvidePostMidnightBookingSourceFactory(InterfaceC83974a<LocalDateTimeSource> interfaceC83974a) {
        this.localDateTimeSourceProvider = interfaceC83974a;
    }

    public static AppModule_ProvidePostMidnightBookingSourceFactory create(InterfaceC83974a<LocalDateTimeSource> interfaceC83974a) {
        return new AppModule_ProvidePostMidnightBookingSourceFactory(interfaceC83974a);
    }

    public static PostMidnightBookingSource providePostMidnightBookingSource(LocalDateTimeSource localDateTimeSource) {
        return (PostMidnightBookingSource) C86010f.m270122e(AppModule.INSTANCE.providePostMidnightBookingSource(localDateTimeSource));
    }

    @Override // xt3.InterfaceC83974a
    public PostMidnightBookingSource get() {
        return providePostMidnightBookingSource(this.localDateTimeSourceProvider.get());
    }
}
