package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.DateTimeSourceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideDateTimeSourceFactory implements InterfaceC86007c<DateTimeSource> {
    private final InterfaceC83974a<DateTimeSourceImpl> implProvider;

    public AppModule_ProvideDateTimeSourceFactory(InterfaceC83974a<DateTimeSourceImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideDateTimeSourceFactory create(InterfaceC83974a<DateTimeSourceImpl> interfaceC83974a) {
        return new AppModule_ProvideDateTimeSourceFactory(interfaceC83974a);
    }

    public static DateTimeSource provideDateTimeSource(DateTimeSourceImpl dateTimeSourceImpl) {
        return (DateTimeSource) C86010f.m270122e(AppModule.INSTANCE.provideDateTimeSource(dateTimeSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public DateTimeSource get() {
        return provideDateTimeSource(this.implProvider.get());
    }
}
