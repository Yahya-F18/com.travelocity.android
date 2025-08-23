package com.expedia.bookings.growth.utils;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.services.NewGrowthShareService;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ShareRepoImpl_Factory implements InterfaceC86007c<ShareRepoImpl> {
    private final InterfaceC83974a<NewGrowthShareService> shareServiceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public ShareRepoImpl_Factory(InterfaceC83974a<NewGrowthShareService> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.shareServiceProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static ShareRepoImpl_Factory create(InterfaceC83974a<NewGrowthShareService> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new ShareRepoImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ShareRepoImpl newInstance(NewGrowthShareService newGrowthShareService, StringSource stringSource) {
        return new ShareRepoImpl(newGrowthShareService, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public ShareRepoImpl get() {
        return newInstance(this.shareServiceProvider.get(), this.stringSourceProvider.get());
    }
}
