package com.expedia.bookings.aerofoil;

import com.expedia.bookings.services.repo.EGCacheDataSource;
import com.expedia.bookings.storefront.mojo.mojofactory.SDUIMojoDataFactory;
import kotlin.coroutines.CoroutineContext;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AerofoilRepoImpl_Factory implements InterfaceC86007c<AerofoilRepoImpl> {
    private final InterfaceC83974a<EGCacheDataSource<String, String>> cacheProvider;
    private final InterfaceC83974a<CoroutineContext> coroutineContextProvider;
    private final InterfaceC83974a<SDUIMojoDataFactory> mojoFactoryProvider;
    private final InterfaceC83974a<AerofoilRemoteDataSource> remoteDataSourceProvider;

    public AerofoilRepoImpl_Factory(InterfaceC83974a<EGCacheDataSource<String, String>> interfaceC83974a, InterfaceC83974a<AerofoilRemoteDataSource> interfaceC83974a2, InterfaceC83974a<CoroutineContext> interfaceC83974a3, InterfaceC83974a<SDUIMojoDataFactory> interfaceC83974a4) {
        this.cacheProvider = interfaceC83974a;
        this.remoteDataSourceProvider = interfaceC83974a2;
        this.coroutineContextProvider = interfaceC83974a3;
        this.mojoFactoryProvider = interfaceC83974a4;
    }

    public static AerofoilRepoImpl_Factory create(InterfaceC83974a<EGCacheDataSource<String, String>> interfaceC83974a, InterfaceC83974a<AerofoilRemoteDataSource> interfaceC83974a2, InterfaceC83974a<CoroutineContext> interfaceC83974a3, InterfaceC83974a<SDUIMojoDataFactory> interfaceC83974a4) {
        return new AerofoilRepoImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AerofoilRepoImpl newInstance(EGCacheDataSource<String, String> eGCacheDataSource, AerofoilRemoteDataSource aerofoilRemoteDataSource, CoroutineContext coroutineContext, SDUIMojoDataFactory sDUIMojoDataFactory) {
        return new AerofoilRepoImpl(eGCacheDataSource, aerofoilRemoteDataSource, coroutineContext, sDUIMojoDataFactory);
    }

    @Override // xt3.InterfaceC83974a
    public AerofoilRepoImpl get() {
        return newInstance(this.cacheProvider.get(), this.remoteDataSourceProvider.get(), this.coroutineContextProvider.get(), this.mojoFactoryProvider.get());
    }
}
