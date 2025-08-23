package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.analytics.platformentry.PlatformEntryDataCollector;
import com.expedia.bookings.interfaces.ButtonMerchantProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideButtonMerchantFactory implements InterfaceC86007c<ButtonMerchantProvider> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<PlatformEntryDataCollector> platformEntryDataCollectorProvider;

    public AppModule_ProvideButtonMerchantFactory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a2) {
        this.contextProvider = interfaceC83974a;
        this.platformEntryDataCollectorProvider = interfaceC83974a2;
    }

    public static AppModule_ProvideButtonMerchantFactory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<PlatformEntryDataCollector> interfaceC83974a2) {
        return new AppModule_ProvideButtonMerchantFactory(interfaceC83974a, interfaceC83974a2);
    }

    public static ButtonMerchantProvider provideButtonMerchant(Context context, PlatformEntryDataCollector platformEntryDataCollector) {
        return (ButtonMerchantProvider) C86010f.m270122e(AppModule.INSTANCE.provideButtonMerchant(context, platformEntryDataCollector));
    }

    @Override // xt3.InterfaceC83974a
    public ButtonMerchantProvider get() {
        return provideButtonMerchant(this.contextProvider.get(), this.platformEntryDataCollectorProvider.get());
    }
}
