package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.util.DateFormatProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideDateFormatProviderFactory implements InterfaceC86007c<DateFormatProvider> {
    private final InterfaceC83974a<Context> contextProvider;

    public AppModule_ProvideDateFormatProviderFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AppModule_ProvideDateFormatProviderFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AppModule_ProvideDateFormatProviderFactory(interfaceC83974a);
    }

    public static DateFormatProvider provideDateFormatProvider(Context context) {
        return (DateFormatProvider) C86010f.m270122e(AppModule.INSTANCE.provideDateFormatProvider(context));
    }

    @Override // xt3.InterfaceC83974a
    public DateFormatProvider get() {
        return provideDateFormatProvider(this.contextProvider.get());
    }
}
