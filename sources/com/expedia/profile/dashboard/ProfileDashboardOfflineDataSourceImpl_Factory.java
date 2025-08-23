package com.expedia.profile.dashboard;

import p199e4.InterfaceC23924e;
import p278h4.AbstractC31320d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileDashboardOfflineDataSourceImpl_Factory implements InterfaceC86007c<ProfileDashboardOfflineDataSourceImpl> {
    private final InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> dataStoreProvider;

    public ProfileDashboardOfflineDataSourceImpl_Factory(InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> interfaceC83974a) {
        this.dataStoreProvider = interfaceC83974a;
    }

    public static ProfileDashboardOfflineDataSourceImpl_Factory create(InterfaceC83974a<InterfaceC23924e<AbstractC31320d>> interfaceC83974a) {
        return new ProfileDashboardOfflineDataSourceImpl_Factory(interfaceC83974a);
    }

    public static ProfileDashboardOfflineDataSourceImpl newInstance(InterfaceC23924e<AbstractC31320d> interfaceC23924e) {
        return new ProfileDashboardOfflineDataSourceImpl(interfaceC23924e);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileDashboardOfflineDataSourceImpl get() {
        return newInstance(this.dataStoreProvider.get());
    }
}
