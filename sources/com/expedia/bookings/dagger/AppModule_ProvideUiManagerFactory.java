package com.expedia.bookings.dagger;

import android.app.UiModeManager;
import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideUiManagerFactory implements InterfaceC86007c<UiModeManager> {
    private final InterfaceC83974a<Context> contextProvider;

    public AppModule_ProvideUiManagerFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AppModule_ProvideUiManagerFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AppModule_ProvideUiManagerFactory(interfaceC83974a);
    }

    public static UiModeManager provideUiManager(Context context) {
        return (UiModeManager) C86010f.m270122e(AppModule.INSTANCE.provideUiManager(context));
    }

    @Override // xt3.InterfaceC83974a
    public UiModeManager get() {
        return provideUiManager(this.contextProvider.get());
    }
}
