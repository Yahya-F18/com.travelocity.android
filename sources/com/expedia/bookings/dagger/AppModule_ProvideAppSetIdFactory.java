package com.expedia.bookings.dagger;

import android.content.Context;
import com.google.android.gms.appset.AppSetIdClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAppSetIdFactory implements InterfaceC86007c<AppSetIdClient> {
    private final InterfaceC83974a<Context> contextProvider;

    public AppModule_ProvideAppSetIdFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AppModule_ProvideAppSetIdFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AppModule_ProvideAppSetIdFactory(interfaceC83974a);
    }

    public static AppSetIdClient provideAppSetId(Context context) {
        return (AppSetIdClient) C86010f.m270122e(AppModule.INSTANCE.provideAppSetId(context));
    }

    @Override // xt3.InterfaceC83974a
    public AppSetIdClient get() {
        return provideAppSetId(this.contextProvider.get());
    }
}
