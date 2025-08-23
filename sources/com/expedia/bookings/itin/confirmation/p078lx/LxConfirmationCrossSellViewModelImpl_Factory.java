package com.expedia.bookings.itin.confirmation.p078lx;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.deeplink.DeepLinkHandlerUtil;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LxConfirmationCrossSellViewModelImpl_Factory implements InterfaceC86007c<LxConfirmationCrossSellViewModelImpl> {
    private final InterfaceC83974a<ItinConfirmationTracking> confirmationTrackingProvider;
    private final InterfaceC83974a<DeepLinkHandlerUtil> deepLinkHandlerUtilProvider;
    private final InterfaceC83974a<BaseFeatureConfigurationInterface> featureConfigurationProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public LxConfirmationCrossSellViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<DeepLinkHandlerUtil> interfaceC83974a3, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a4, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a5) {
        this.repositoryProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.deepLinkHandlerUtilProvider = interfaceC83974a3;
        this.featureConfigurationProvider = interfaceC83974a4;
        this.confirmationTrackingProvider = interfaceC83974a5;
    }

    public static LxConfirmationCrossSellViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<DeepLinkHandlerUtil> interfaceC83974a3, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a4, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a5) {
        return new LxConfirmationCrossSellViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static LxConfirmationCrossSellViewModelImpl newInstance(ItinConfirmationRepository itinConfirmationRepository, StringSource stringSource, DeepLinkHandlerUtil deepLinkHandlerUtil, BaseFeatureConfigurationInterface baseFeatureConfigurationInterface, ItinConfirmationTracking itinConfirmationTracking) {
        return new LxConfirmationCrossSellViewModelImpl(itinConfirmationRepository, stringSource, deepLinkHandlerUtil, baseFeatureConfigurationInterface, itinConfirmationTracking);
    }

    @Override // xt3.InterfaceC83974a
    public LxConfirmationCrossSellViewModelImpl get() {
        return newInstance(this.repositoryProvider.get(), this.stringSourceProvider.get(), this.deepLinkHandlerUtilProvider.get(), this.featureConfigurationProvider.get(), this.confirmationTrackingProvider.get());
    }
}
