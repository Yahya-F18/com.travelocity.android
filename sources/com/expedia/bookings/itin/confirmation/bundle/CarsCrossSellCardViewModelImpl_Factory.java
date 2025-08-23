package com.expedia.bookings.itin.confirmation.bundle;

import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationFactoryUtil;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CarsCrossSellCardViewModelImpl_Factory implements InterfaceC86007c<CarsCrossSellCardViewModelImpl> {
    private final InterfaceC83974a<ItinConfirmationTracking> confirmationTrackingProvider;
    private final InterfaceC83974a<ItinConfirmationFactoryUtil> itinConfirmationUtilProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<IFetchResources> resourcesProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<WebViewLauncher> webViewLauncherProvider;

    public CarsCrossSellCardViewModelImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a3, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a4, InterfaceC83974a<ItinConfirmationFactoryUtil> interfaceC83974a5, InterfaceC83974a<WebViewLauncher> interfaceC83974a6) {
        this.stringSourceProvider = interfaceC83974a;
        this.resourcesProvider = interfaceC83974a2;
        this.confirmationTrackingProvider = interfaceC83974a3;
        this.repositoryProvider = interfaceC83974a4;
        this.itinConfirmationUtilProvider = interfaceC83974a5;
        this.webViewLauncherProvider = interfaceC83974a6;
    }

    public static CarsCrossSellCardViewModelImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a3, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a4, InterfaceC83974a<ItinConfirmationFactoryUtil> interfaceC83974a5, InterfaceC83974a<WebViewLauncher> interfaceC83974a6) {
        return new CarsCrossSellCardViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static CarsCrossSellCardViewModelImpl newInstance(StringSource stringSource, IFetchResources iFetchResources, ItinConfirmationTracking itinConfirmationTracking, ItinConfirmationRepository itinConfirmationRepository, ItinConfirmationFactoryUtil itinConfirmationFactoryUtil, WebViewLauncher webViewLauncher) {
        return new CarsCrossSellCardViewModelImpl(stringSource, iFetchResources, itinConfirmationTracking, itinConfirmationRepository, itinConfirmationFactoryUtil, webViewLauncher);
    }

    @Override // xt3.InterfaceC83974a
    public CarsCrossSellCardViewModelImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.resourcesProvider.get(), this.confirmationTrackingProvider.get(), this.repositoryProvider.get(), this.itinConfirmationUtilProvider.get(), this.webViewLauncherProvider.get());
    }
}
