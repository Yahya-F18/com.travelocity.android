package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.utils.DateFormatSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesDateSourceFactory implements InterfaceC86007c<DateFormatSource> {
    private final InterfaceC83974a<Context> contextProvider;

    public AppModule_ProvidesDateSourceFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesDateSourceFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AppModule_ProvidesDateSourceFactory(interfaceC83974a);
    }

    public static DateFormatSource providesDateSource(Context context) {
        return (DateFormatSource) C86010f.m270122e(AppModule.INSTANCE.providesDateSource(context));
    }

    @Override // xt3.InterfaceC83974a
    public DateFormatSource get() {
        return providesDateSource(this.contextProvider.get());
    }
}
