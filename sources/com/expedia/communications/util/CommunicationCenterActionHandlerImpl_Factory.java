package com.expedia.communications.util;

import com.expedia.bookings.androidcommon.permissions.sharedUI.PushNotificationPersistenceSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.communications.inbox.CommunicationCenterRepo;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationCenterActionHandlerImpl_Factory implements InterfaceC86007c<CommunicationCenterActionHandlerImpl> {
    private final InterfaceC83974a<PushNotificationPersistenceSource> ccPersistenceSourceProvider;
    private final InterfaceC83974a<CommunicationCenterRepo> communicationCenterRepoProvider;
    private final InterfaceC83974a<DeepLinkActionHandler> deeplinkHandlerProvider;
    private final InterfaceC83974a<ExploreTripsDefaultUrlProvider> exploreTripsDefaultUrlProvider;
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public CommunicationCenterActionHandlerImpl_Factory(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a, InterfaceC83974a<PushNotificationPersistenceSource> interfaceC83974a2, InterfaceC83974a<ExploreTripsDefaultUrlProvider> interfaceC83974a3, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a4, InterfaceC83974a<CommunicationCenterRepo> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        this.navUtilsWrapperProvider = interfaceC83974a;
        this.ccPersistenceSourceProvider = interfaceC83974a2;
        this.exploreTripsDefaultUrlProvider = interfaceC83974a3;
        this.deeplinkHandlerProvider = interfaceC83974a4;
        this.communicationCenterRepoProvider = interfaceC83974a5;
        this.tnLEvaluatorProvider = interfaceC83974a6;
    }

    public static CommunicationCenterActionHandlerImpl_Factory create(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a, InterfaceC83974a<PushNotificationPersistenceSource> interfaceC83974a2, InterfaceC83974a<ExploreTripsDefaultUrlProvider> interfaceC83974a3, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a4, InterfaceC83974a<CommunicationCenterRepo> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        return new CommunicationCenterActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static CommunicationCenterActionHandlerImpl newInstance(INavUtilsWrapper iNavUtilsWrapper, PushNotificationPersistenceSource pushNotificationPersistenceSource, ExploreTripsDefaultUrlProvider exploreTripsDefaultUrlProvider, DeepLinkActionHandler deepLinkActionHandler, CommunicationCenterRepo communicationCenterRepo, TnLEvaluator tnLEvaluator) {
        return new CommunicationCenterActionHandlerImpl(iNavUtilsWrapper, pushNotificationPersistenceSource, exploreTripsDefaultUrlProvider, deepLinkActionHandler, communicationCenterRepo, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterActionHandlerImpl get() {
        return newInstance(this.navUtilsWrapperProvider.get(), this.ccPersistenceSourceProvider.get(), this.exploreTripsDefaultUrlProvider.get(), this.deeplinkHandlerProvider.get(), this.communicationCenterRepoProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
