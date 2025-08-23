package com.expedia.profile.repo;

import com.expedia.bookings.androidcommon.utils.network.NetworkUtil;
import com.expedia.bookings.services.profile.ProfileDataSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class FFMSource_Factory implements InterfaceC86007c<FFMSource> {
    private final InterfaceC83974a<ProfileDataSource> dataSourceProvider;
    private final InterfaceC83974a<NetworkUtil> networkUtilProvider;
    private final InterfaceC83974a<ResultProvider> resultProvider;

    public FFMSource_Factory(InterfaceC83974a<ProfileDataSource> interfaceC83974a, InterfaceC83974a<NetworkUtil> interfaceC83974a2, InterfaceC83974a<ResultProvider> interfaceC83974a3) {
        this.dataSourceProvider = interfaceC83974a;
        this.networkUtilProvider = interfaceC83974a2;
        this.resultProvider = interfaceC83974a3;
    }

    public static FFMSource_Factory create(InterfaceC83974a<ProfileDataSource> interfaceC83974a, InterfaceC83974a<NetworkUtil> interfaceC83974a2, InterfaceC83974a<ResultProvider> interfaceC83974a3) {
        return new FFMSource_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static FFMSource newInstance(ProfileDataSource profileDataSource, NetworkUtil networkUtil, ResultProvider resultProvider) {
        return new FFMSource(profileDataSource, networkUtil, resultProvider);
    }

    @Override // xt3.InterfaceC83974a
    public FFMSource get() {
        return newInstance(this.dataSourceProvider.get(), this.networkUtilProvider.get(), this.resultProvider.get());
    }
}
