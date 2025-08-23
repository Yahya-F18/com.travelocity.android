package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.utils.IToaster;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideToasterFactory implements InterfaceC86007c<IToaster> {
    private final InterfaceC83974a<Context> contextProvider;

    public AppModule_ProvideToasterFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AppModule_ProvideToasterFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AppModule_ProvideToasterFactory(interfaceC83974a);
    }

    public static IToaster provideToaster(Context context) {
        return (IToaster) C86010f.m270122e(AppModule.INSTANCE.provideToaster(context));
    }

    @Override // xt3.InterfaceC83974a
    public IToaster get() {
        return provideToaster(this.contextProvider.get());
    }
}
