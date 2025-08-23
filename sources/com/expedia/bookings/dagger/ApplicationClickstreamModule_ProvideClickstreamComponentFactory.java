package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.analytics.clickstream.ClickstreamAppContextProvider;
import com.p063eg.clickstream.dagger.components.ClickstreamComponent;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ApplicationClickstreamModule_ProvideClickstreamComponentFactory implements InterfaceC86007c<ClickstreamComponent> {
    private final InterfaceC83974a<ClickstreamAppContextProvider> clickstreamAppContextProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final ApplicationClickstreamModule module;
    private final InterfaceC83974a<OkHttpClient> okHttpClientProvider;
    private final InterfaceC83974a<String> subdomainProvider;

    public ApplicationClickstreamModule_ProvideClickstreamComponentFactory(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<ClickstreamAppContextProvider> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3, InterfaceC83974a<OkHttpClient> interfaceC83974a4) {
        this.module = applicationClickstreamModule;
        this.clickstreamAppContextProvider = interfaceC83974a;
        this.subdomainProvider = interfaceC83974a2;
        this.contextProvider = interfaceC83974a3;
        this.okHttpClientProvider = interfaceC83974a4;
    }

    public static ApplicationClickstreamModule_ProvideClickstreamComponentFactory create(ApplicationClickstreamModule applicationClickstreamModule, InterfaceC83974a<ClickstreamAppContextProvider> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<Context> interfaceC83974a3, InterfaceC83974a<OkHttpClient> interfaceC83974a4) {
        return new ApplicationClickstreamModule_ProvideClickstreamComponentFactory(applicationClickstreamModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ClickstreamComponent provideClickstreamComponent(ApplicationClickstreamModule applicationClickstreamModule, ClickstreamAppContextProvider clickstreamAppContextProvider, String str, Context context, OkHttpClient okHttpClient) {
        return (ClickstreamComponent) C86010f.m270122e(applicationClickstreamModule.provideClickstreamComponent(clickstreamAppContextProvider, str, context, okHttpClient));
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamComponent get() {
        return provideClickstreamComponent(this.module, this.clickstreamAppContextProvider.get(), this.subdomainProvider.get(), this.contextProvider.get(), this.okHttpClientProvider.get());
    }
}
