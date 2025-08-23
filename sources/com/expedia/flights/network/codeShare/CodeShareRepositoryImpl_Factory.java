package com.expedia.flights.network.codeShare;

import com.expedia.flights.network.codeShare.dataSource.CodeShareCacheDataSource;
import com.expedia.flights.network.codeShare.dataSource.CodeShareNetworkDataSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CodeShareRepositoryImpl_Factory implements InterfaceC86007c<CodeShareRepositoryImpl> {
    private final InterfaceC83974a<CodeShareCacheDataSource> codeShareCacheDataSourceProvider;
    private final InterfaceC83974a<CodeShareNetworkDataSource> codeShareNetworkDataSourceProvider;

    public CodeShareRepositoryImpl_Factory(InterfaceC83974a<CodeShareNetworkDataSource> interfaceC83974a, InterfaceC83974a<CodeShareCacheDataSource> interfaceC83974a2) {
        this.codeShareNetworkDataSourceProvider = interfaceC83974a;
        this.codeShareCacheDataSourceProvider = interfaceC83974a2;
    }

    public static CodeShareRepositoryImpl_Factory create(InterfaceC83974a<CodeShareNetworkDataSource> interfaceC83974a, InterfaceC83974a<CodeShareCacheDataSource> interfaceC83974a2) {
        return new CodeShareRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CodeShareRepositoryImpl newInstance(CodeShareNetworkDataSource codeShareNetworkDataSource, CodeShareCacheDataSource codeShareCacheDataSource) {
        return new CodeShareRepositoryImpl(codeShareNetworkDataSource, codeShareCacheDataSource);
    }

    @Override // xt3.InterfaceC83974a
    public CodeShareRepositoryImpl get() {
        return newInstance(this.codeShareNetworkDataSourceProvider.get(), this.codeShareCacheDataSourceProvider.get());
    }
}
