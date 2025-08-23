package com.expedia.profile.dashboard;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileDashboardRepo_Factory implements InterfaceC86007c<ProfileDashboardRepo> {
    private final InterfaceC83974a<AbstractC84087k0> coroutineContextProvider;
    private final InterfaceC83974a<ProfileDashboardOfflineDataSource> offlineDataSourceProvider;
    private final InterfaceC83974a<ProfileDashboardParser> parserProvider;
    private final InterfaceC83974a<ProfileDashboardNetworkDataSource> profileDashboardNetworkDataSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ProfileDashboardRepo_Factory(InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<ProfileDashboardOfflineDataSource> interfaceC83974a2, InterfaceC83974a<ProfileDashboardNetworkDataSource> interfaceC83974a3, InterfaceC83974a<ProfileDashboardParser> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5) {
        this.coroutineContextProvider = interfaceC83974a;
        this.offlineDataSourceProvider = interfaceC83974a2;
        this.profileDashboardNetworkDataSourceProvider = interfaceC83974a3;
        this.parserProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
    }

    public static ProfileDashboardRepo_Factory create(InterfaceC83974a<AbstractC84087k0> interfaceC83974a, InterfaceC83974a<ProfileDashboardOfflineDataSource> interfaceC83974a2, InterfaceC83974a<ProfileDashboardNetworkDataSource> interfaceC83974a3, InterfaceC83974a<ProfileDashboardParser> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5) {
        return new ProfileDashboardRepo_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static ProfileDashboardRepo newInstance(AbstractC84087k0 abstractC84087k0, ProfileDashboardOfflineDataSource profileDashboardOfflineDataSource, ProfileDashboardNetworkDataSource profileDashboardNetworkDataSource, ProfileDashboardParser profileDashboardParser, TnLEvaluator tnLEvaluator) {
        return new ProfileDashboardRepo(abstractC84087k0, profileDashboardOfflineDataSource, profileDashboardNetworkDataSource, profileDashboardParser, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileDashboardRepo get() {
        return newInstance(this.coroutineContextProvider.get(), this.offlineDataSourceProvider.get(), this.profileDashboardNetworkDataSourceProvider.get(), this.parserProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
