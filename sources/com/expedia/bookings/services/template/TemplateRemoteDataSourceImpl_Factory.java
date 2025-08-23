package com.expedia.bookings.services.template;

import com.expedia.bookings.data.template.TemplateContextProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class TemplateRemoteDataSourceImpl_Factory implements InterfaceC86007c<TemplateRemoteDataSourceImpl> {
    private final InterfaceC83974a<TemplateApi> templateApiProvider;
    private final InterfaceC83974a<TemplateContextProvider> templateContextProvider;

    public TemplateRemoteDataSourceImpl_Factory(InterfaceC83974a<TemplateApi> interfaceC83974a, InterfaceC83974a<TemplateContextProvider> interfaceC83974a2) {
        this.templateApiProvider = interfaceC83974a;
        this.templateContextProvider = interfaceC83974a2;
    }

    public static TemplateRemoteDataSourceImpl_Factory create(InterfaceC83974a<TemplateApi> interfaceC83974a, InterfaceC83974a<TemplateContextProvider> interfaceC83974a2) {
        return new TemplateRemoteDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static TemplateRemoteDataSourceImpl newInstance(TemplateApi templateApi, TemplateContextProvider templateContextProvider) {
        return new TemplateRemoteDataSourceImpl(templateApi, templateContextProvider);
    }

    @Override // xt3.InterfaceC83974a
    public TemplateRemoteDataSourceImpl get() {
        return newInstance(this.templateApiProvider.get(), this.templateContextProvider.get());
    }
}
