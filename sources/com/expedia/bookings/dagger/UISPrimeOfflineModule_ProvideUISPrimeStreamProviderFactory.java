package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.analytics.uisprime.UISPrimeStreamProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class UISPrimeOfflineModule_ProvideUISPrimeStreamProviderFactory implements InterfaceC86007c<UISPrimeStreamProvider> {
    private final InterfaceC83974a<Context> contextProvider;
    private final UISPrimeOfflineModule module;

    public UISPrimeOfflineModule_ProvideUISPrimeStreamProviderFactory(UISPrimeOfflineModule uISPrimeOfflineModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = uISPrimeOfflineModule;
        this.contextProvider = interfaceC83974a;
    }

    public static UISPrimeOfflineModule_ProvideUISPrimeStreamProviderFactory create(UISPrimeOfflineModule uISPrimeOfflineModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new UISPrimeOfflineModule_ProvideUISPrimeStreamProviderFactory(uISPrimeOfflineModule, interfaceC83974a);
    }

    public static UISPrimeStreamProvider provideUISPrimeStreamProvider(UISPrimeOfflineModule uISPrimeOfflineModule, Context context) {
        return (UISPrimeStreamProvider) C86010f.m270122e(uISPrimeOfflineModule.provideUISPrimeStreamProvider(context));
    }

    @Override // xt3.InterfaceC83974a
    public UISPrimeStreamProvider get() {
        return provideUISPrimeStreamProvider(this.module, this.contextProvider.get());
    }
}
