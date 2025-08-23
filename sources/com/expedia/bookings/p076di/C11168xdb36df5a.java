package com.expedia.bookings.p076di;

import com.expedia.bookings.data.template.TemplateContextProvider;
import com.expedia.bookings.services.template.TemplateRemoteDataSource;
import com.expedia.bookings.services.trips.template.TripsTemplateApi;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.di.ExpediaBookingsNetworkServiceModule_ProvideTripsTemplateRemoteDataSourceFactory */
/* loaded from: classes4.dex */
public final class C11168xdb36df5a implements InterfaceC86007c<TemplateRemoteDataSource> {
    private final InterfaceC83974a<TripsTemplateApi> templateApiProvider;
    private final InterfaceC83974a<TemplateContextProvider> templateContextProvider;

    public C11168xdb36df5a(InterfaceC83974a<TripsTemplateApi> interfaceC83974a, InterfaceC83974a<TemplateContextProvider> interfaceC83974a2) {
        this.templateApiProvider = interfaceC83974a;
        this.templateContextProvider = interfaceC83974a2;
    }

    public static C11168xdb36df5a create(InterfaceC83974a<TripsTemplateApi> interfaceC83974a, InterfaceC83974a<TemplateContextProvider> interfaceC83974a2) {
        return new C11168xdb36df5a(interfaceC83974a, interfaceC83974a2);
    }

    public static TemplateRemoteDataSource provideTripsTemplateRemoteDataSource(TripsTemplateApi tripsTemplateApi, TemplateContextProvider templateContextProvider) {
        return (TemplateRemoteDataSource) C86010f.m270122e(ExpediaBookingsNetworkServiceModule.INSTANCE.provideTripsTemplateRemoteDataSource(tripsTemplateApi, templateContextProvider));
    }

    @Override // xt3.InterfaceC83974a
    public TemplateRemoteDataSource get() {
        return provideTripsTemplateRemoteDataSource(this.templateApiProvider.get(), this.templateContextProvider.get());
    }
}
