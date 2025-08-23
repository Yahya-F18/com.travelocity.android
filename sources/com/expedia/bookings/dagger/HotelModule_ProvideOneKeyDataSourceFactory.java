package com.expedia.bookings.dagger;

import com.expedia.bookings.services.Rx3ApolloSource;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.hotels.onekey.OneKeyDataSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class HotelModule_ProvideOneKeyDataSourceFactory implements InterfaceC86007c<OneKeyDataSource> {
    private final InterfaceC83974a<Rx3ApolloSource> apolloSourceProvider;
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final HotelModule module;

    public HotelModule_ProvideOneKeyDataSourceFactory(HotelModule hotelModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        this.module = hotelModule;
        this.clientProvider = interfaceC83974a;
        this.apolloSourceProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
    }

    public static HotelModule_ProvideOneKeyDataSourceFactory create(HotelModule hotelModule, InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3) {
        return new HotelModule_ProvideOneKeyDataSourceFactory(hotelModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static OneKeyDataSource provideOneKeyDataSource(HotelModule hotelModule, C43325c c43325c, Rx3ApolloSource rx3ApolloSource, BexApiContextInputProvider bexApiContextInputProvider) {
        return (OneKeyDataSource) C86010f.m270122e(hotelModule.provideOneKeyDataSource(c43325c, rx3ApolloSource, bexApiContextInputProvider));
    }

    @Override // xt3.InterfaceC83974a
    public OneKeyDataSource get() {
        return provideOneKeyDataSource(this.module, this.clientProvider.get(), this.apolloSourceProvider.get(), this.contextInputProvider.get());
    }
}
