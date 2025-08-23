package com.expedia.packages.hotels.details;

import uz2.C76871l;
import uz2.InterfaceC76870k;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.packages.hotels.details.PackagesHotelDetailFragmentModule_ProvideSharedUIRemoteDataSourceFactory */
/* loaded from: classes6.dex */
public final class C16504xcce5f050 implements InterfaceC86007c<InterfaceC76870k> {
    private final InterfaceC83974a<C76871l> dataSourceProvider;
    private final PackagesHotelDetailFragmentModule module;

    public C16504xcce5f050(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<C76871l> interfaceC83974a) {
        this.module = packagesHotelDetailFragmentModule;
        this.dataSourceProvider = interfaceC83974a;
    }

    public static C16504xcce5f050 create(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, InterfaceC83974a<C76871l> interfaceC83974a) {
        return new C16504xcce5f050(packagesHotelDetailFragmentModule, interfaceC83974a);
    }

    public static InterfaceC76870k provideSharedUIRemoteDataSource(PackagesHotelDetailFragmentModule packagesHotelDetailFragmentModule, C76871l c76871l) {
        return (InterfaceC76870k) C86010f.m270122e(packagesHotelDetailFragmentModule.provideSharedUIRemoteDataSource(c76871l));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC76870k get() {
        return provideSharedUIRemoteDataSource(this.module, this.dataSourceProvider.get());
    }
}
