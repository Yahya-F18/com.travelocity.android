package com.expedia.bookings.dagger;

import com.expedia.bookings.data.template.TemplateContextProvider;
import com.expedia.bookings.template.TemplateContextProviderImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesTemplateCtxProviderFactory implements InterfaceC86007c<TemplateContextProvider> {
    private final InterfaceC83974a<TemplateContextProviderImpl> implProvider;

    public AppModule_ProvidesTemplateCtxProviderFactory(InterfaceC83974a<TemplateContextProviderImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesTemplateCtxProviderFactory create(InterfaceC83974a<TemplateContextProviderImpl> interfaceC83974a) {
        return new AppModule_ProvidesTemplateCtxProviderFactory(interfaceC83974a);
    }

    public static TemplateContextProvider providesTemplateCtxProvider(TemplateContextProviderImpl templateContextProviderImpl) {
        return (TemplateContextProvider) C86010f.m270122e(AppModule.INSTANCE.providesTemplateCtxProvider(templateContextProviderImpl));
    }

    @Override // xt3.InterfaceC83974a
    public TemplateContextProvider get() {
        return providesTemplateCtxProvider(this.implProvider.get());
    }
}
