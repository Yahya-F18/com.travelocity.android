package com.expedia.bookings.repo;

import com.expedia.bookings.cache.RateLimiter;
import com.expedia.bookings.datasource.PropertySearchRemoteDataSource;
import com.expedia.bookings.p090vo.RegionAndDateRangeParams;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PropertySearchRepoImpl_Factory implements InterfaceC86007c<PropertySearchRepoImpl> {
    private final InterfaceC83974a<IContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<RateLimiter<RegionAndDateRangeParams>> rateLimiterProvider;
    private final InterfaceC83974a<PropertySearchRemoteDataSource> remoteDataSourceProvider;

    public PropertySearchRepoImpl_Factory(InterfaceC83974a<PropertySearchRemoteDataSource> interfaceC83974a, InterfaceC83974a<IContextInputProvider> interfaceC83974a2, InterfaceC83974a<RateLimiter<RegionAndDateRangeParams>> interfaceC83974a3) {
        this.remoteDataSourceProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.rateLimiterProvider = interfaceC83974a3;
    }

    public static PropertySearchRepoImpl_Factory create(InterfaceC83974a<PropertySearchRemoteDataSource> interfaceC83974a, InterfaceC83974a<IContextInputProvider> interfaceC83974a2, InterfaceC83974a<RateLimiter<RegionAndDateRangeParams>> interfaceC83974a3) {
        return new PropertySearchRepoImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PropertySearchRepoImpl newInstance(PropertySearchRemoteDataSource propertySearchRemoteDataSource, IContextInputProvider iContextInputProvider, RateLimiter<RegionAndDateRangeParams> rateLimiter) {
        return new PropertySearchRepoImpl(propertySearchRemoteDataSource, iContextInputProvider, rateLimiter);
    }

    @Override // xt3.InterfaceC83974a
    public PropertySearchRepoImpl get() {
        return newInstance(this.remoteDataSourceProvider.get(), this.contextInputProvider.get(), this.rateLimiterProvider.get());
    }
}
