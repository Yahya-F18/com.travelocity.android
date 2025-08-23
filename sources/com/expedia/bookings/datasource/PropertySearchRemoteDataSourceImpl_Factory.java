package com.expedia.bookings.datasource;

import com.expedia.bookings.services.Rx3ApolloSource;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PropertySearchRemoteDataSourceImpl_Factory implements InterfaceC86007c<PropertySearchRemoteDataSourceImpl> {
    private final InterfaceC83974a<C43325c> apolloClientProvider;
    private final InterfaceC83974a<Rx3ApolloSource> rx3ApolloSourceProvider;

    public PropertySearchRemoteDataSourceImpl_Factory(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2) {
        this.apolloClientProvider = interfaceC83974a;
        this.rx3ApolloSourceProvider = interfaceC83974a2;
    }

    public static PropertySearchRemoteDataSourceImpl_Factory create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<Rx3ApolloSource> interfaceC83974a2) {
        return new PropertySearchRemoteDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PropertySearchRemoteDataSourceImpl newInstance(C43325c c43325c, Rx3ApolloSource rx3ApolloSource) {
        return new PropertySearchRemoteDataSourceImpl(c43325c, rx3ApolloSource);
    }

    @Override // xt3.InterfaceC83974a
    public PropertySearchRemoteDataSourceImpl get() {
        return newInstance(this.apolloClientProvider.get(), this.rx3ApolloSourceProvider.get());
    }
}
