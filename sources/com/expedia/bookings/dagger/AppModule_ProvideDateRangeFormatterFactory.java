package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.dates.DateRangeFormatter;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideDateRangeFormatterFactory implements InterfaceC86007c<DateRangeFormatter> {
    private final InterfaceC83974a<Context> contextProvider;

    public AppModule_ProvideDateRangeFormatterFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AppModule_ProvideDateRangeFormatterFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AppModule_ProvideDateRangeFormatterFactory(interfaceC83974a);
    }

    public static DateRangeFormatter provideDateRangeFormatter(Context context) {
        return (DateRangeFormatter) C86010f.m270122e(AppModule.INSTANCE.provideDateRangeFormatter(context));
    }

    @Override // xt3.InterfaceC83974a
    public DateRangeFormatter get() {
        return provideDateRangeFormatter(this.contextProvider.get());
    }
}
