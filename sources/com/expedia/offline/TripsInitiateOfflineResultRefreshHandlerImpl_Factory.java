package com.expedia.offline;

import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.template.TemplateRepo;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.offline.template.OfflineTripsTemplateManager;
import com.expedia.offline.util.OfflineNetworkUtil;
import xj0.C83039b;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsInitiateOfflineResultRefreshHandlerImpl_Factory implements InterfaceC86007c<TripsInitiateOfflineResultRefreshHandlerImpl> {
    private final InterfaceC83974a<InterfaceC84103o0> backgroundScopeProvider;
    private final InterfaceC83974a<TemplateRepo> bexTemplateRepoProvider;
    private final InterfaceC83974a<TripsOfflineDataFetchHandler> legacyTripsOfflineDataFetchHandlerProvider;
    private final InterfaceC83974a<OfflineNetworkUtil> offlineUtilProvider;
    private final InterfaceC83974a<OfflineTripsTemplateManager> refreshTripsTemplateHandlerProvider;
    private final InterfaceC83974a<C83039b> remoteTemplateDataSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UserState> userStateProvider;

    public TripsInitiateOfflineResultRefreshHandlerImpl_Factory(InterfaceC83974a<TripsOfflineDataFetchHandler> interfaceC83974a, InterfaceC83974a<TemplateRepo> interfaceC83974a2, InterfaceC83974a<C83039b> interfaceC83974a3, InterfaceC83974a<UserState> interfaceC83974a4, InterfaceC83974a<OfflineTripsTemplateManager> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6, InterfaceC83974a<OfflineNetworkUtil> interfaceC83974a7, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a8) {
        this.legacyTripsOfflineDataFetchHandlerProvider = interfaceC83974a;
        this.bexTemplateRepoProvider = interfaceC83974a2;
        this.remoteTemplateDataSourceProvider = interfaceC83974a3;
        this.userStateProvider = interfaceC83974a4;
        this.refreshTripsTemplateHandlerProvider = interfaceC83974a5;
        this.tnLEvaluatorProvider = interfaceC83974a6;
        this.offlineUtilProvider = interfaceC83974a7;
        this.backgroundScopeProvider = interfaceC83974a8;
    }

    public static TripsInitiateOfflineResultRefreshHandlerImpl_Factory create(InterfaceC83974a<TripsOfflineDataFetchHandler> interfaceC83974a, InterfaceC83974a<TemplateRepo> interfaceC83974a2, InterfaceC83974a<C83039b> interfaceC83974a3, InterfaceC83974a<UserState> interfaceC83974a4, InterfaceC83974a<OfflineTripsTemplateManager> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6, InterfaceC83974a<OfflineNetworkUtil> interfaceC83974a7, InterfaceC83974a<InterfaceC84103o0> interfaceC83974a8) {
        return new TripsInitiateOfflineResultRefreshHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static TripsInitiateOfflineResultRefreshHandlerImpl newInstance(TripsOfflineDataFetchHandler tripsOfflineDataFetchHandler, TemplateRepo templateRepo, C83039b c83039b, UserState userState, OfflineTripsTemplateManager offlineTripsTemplateManager, TnLEvaluator tnLEvaluator, OfflineNetworkUtil offlineNetworkUtil, InterfaceC84103o0 interfaceC84103o0) {
        return new TripsInitiateOfflineResultRefreshHandlerImpl(tripsOfflineDataFetchHandler, templateRepo, c83039b, userState, offlineTripsTemplateManager, tnLEvaluator, offlineNetworkUtil, interfaceC84103o0);
    }

    @Override // xt3.InterfaceC83974a
    public TripsInitiateOfflineResultRefreshHandlerImpl get() {
        return newInstance(this.legacyTripsOfflineDataFetchHandlerProvider.get(), this.bexTemplateRepoProvider.get(), this.remoteTemplateDataSourceProvider.get(), this.userStateProvider.get(), this.refreshTripsTemplateHandlerProvider.get(), this.tnLEvaluatorProvider.get(), this.offlineUtilProvider.get(), this.backgroundScopeProvider.get());
    }
}
