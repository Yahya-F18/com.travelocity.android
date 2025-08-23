package com.expedia.bookings.dagger;

import android.app.Application;
import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideApplicationContextFactory implements InterfaceC86007c<Context> {
    private final InterfaceC83974a<Application> applicationProvider;

    public AppModule_ProvideApplicationContextFactory(InterfaceC83974a<Application> interfaceC83974a) {
        this.applicationProvider = interfaceC83974a;
    }

    public static AppModule_ProvideApplicationContextFactory create(InterfaceC83974a<Application> interfaceC83974a) {
        return new AppModule_ProvideApplicationContextFactory(interfaceC83974a);
    }

    public static Context provideApplicationContext(Application application) {
        return (Context) C86010f.m270122e(AppModule.INSTANCE.provideApplicationContext(application));
    }

    @Override // xt3.InterfaceC83974a
    public Context get() {
        return provideApplicationContext(this.applicationProvider.get());
    }
}
