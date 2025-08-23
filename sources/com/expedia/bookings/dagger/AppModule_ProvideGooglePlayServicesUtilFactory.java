package com.expedia.bookings.dagger;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideGooglePlayServicesUtilFactory implements InterfaceC86007c<Boolean> {
    private final InterfaceC83974a<Context> contextProvider;

    public AppModule_ProvideGooglePlayServicesUtilFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AppModule_ProvideGooglePlayServicesUtilFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AppModule_ProvideGooglePlayServicesUtilFactory(interfaceC83974a);
    }

    public static boolean provideGooglePlayServicesUtil(Context context) {
        return AppModule.INSTANCE.provideGooglePlayServicesUtil(context);
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provideGooglePlayServicesUtil(this.contextProvider.get()));
    }
}
