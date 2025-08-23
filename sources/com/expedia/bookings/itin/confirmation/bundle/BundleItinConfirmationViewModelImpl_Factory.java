package com.expedia.bookings.itin.confirmation.bundle;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationRecyclerViewAdapterViewModel;
import com.expedia.bookings.itin.confirmation.common.ItinConfirmationViewModelFactory;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationViewItineraryRouter;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class BundleItinConfirmationViewModelImpl_Factory implements InterfaceC86007c<BundleItinConfirmationViewModelImpl> {
    private final InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> adapterViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationTracking> confirmationTrackingProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<TripsFeatureEligibilityChecker> eligibilityCheckerProvider;
    private final InterfaceC83974a<ItinConfirmationViewModelFactory> itinConfirmationViewModelFactoryProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<ItinConfirmationViewItineraryRouter> viewItineraryRouterProvider;

    public BundleItinConfirmationViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a3, InterfaceC83974a<ItinConfirmationViewModelFactory> interfaceC83974a4, InterfaceC83974a<PageUsableData> interfaceC83974a5, InterfaceC83974a<DateTimeSource> interfaceC83974a6, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a7, InterfaceC83974a<ItinConfirmationViewItineraryRouter> interfaceC83974a8) {
        this.adapterViewModelProvider = interfaceC83974a;
        this.confirmationTrackingProvider = interfaceC83974a2;
        this.repositoryProvider = interfaceC83974a3;
        this.itinConfirmationViewModelFactoryProvider = interfaceC83974a4;
        this.pageUsableDataProvider = interfaceC83974a5;
        this.dateTimeSourceProvider = interfaceC83974a6;
        this.eligibilityCheckerProvider = interfaceC83974a7;
        this.viewItineraryRouterProvider = interfaceC83974a8;
    }

    public static BundleItinConfirmationViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> interfaceC83974a, InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a2, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a3, InterfaceC83974a<ItinConfirmationViewModelFactory> interfaceC83974a4, InterfaceC83974a<PageUsableData> interfaceC83974a5, InterfaceC83974a<DateTimeSource> interfaceC83974a6, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a7, InterfaceC83974a<ItinConfirmationViewItineraryRouter> interfaceC83974a8) {
        return new BundleItinConfirmationViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static BundleItinConfirmationViewModelImpl newInstance(ItinConfirmationRecyclerViewAdapterViewModel itinConfirmationRecyclerViewAdapterViewModel, ItinConfirmationTracking itinConfirmationTracking, ItinConfirmationRepository itinConfirmationRepository, ItinConfirmationViewModelFactory itinConfirmationViewModelFactory, PageUsableData pageUsableData, DateTimeSource dateTimeSource, TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, ItinConfirmationViewItineraryRouter itinConfirmationViewItineraryRouter) {
        return new BundleItinConfirmationViewModelImpl(itinConfirmationRecyclerViewAdapterViewModel, itinConfirmationTracking, itinConfirmationRepository, itinConfirmationViewModelFactory, pageUsableData, dateTimeSource, tripsFeatureEligibilityChecker, itinConfirmationViewItineraryRouter);
    }

    @Override // xt3.InterfaceC83974a
    public BundleItinConfirmationViewModelImpl get() {
        return newInstance(this.adapterViewModelProvider.get(), this.confirmationTrackingProvider.get(), this.repositoryProvider.get(), this.itinConfirmationViewModelFactoryProvider.get(), this.pageUsableDataProvider.get(), this.dateTimeSourceProvider.get(), this.eligibilityCheckerProvider.get(), this.viewItineraryRouterProvider.get());
    }
}
