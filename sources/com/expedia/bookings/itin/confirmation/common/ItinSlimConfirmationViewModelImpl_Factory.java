package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationViewItineraryRouter;
import com.expedia.bookings.utils.DateTimeSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinSlimConfirmationViewModelImpl_Factory implements InterfaceC86007c<ItinSlimConfirmationViewModelImpl> {
    private final InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> adapterViewModelProvider;
    private final InterfaceC83974a<CelebratoryHeaderViewModel> celebratoryHeaderViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationTracking> confirmationTrackingProvider;
    private final InterfaceC83974a<DateTimeSource> dateTimeSourceProvider;
    private final InterfaceC83974a<PageUsableData> pageUsableDataProvider;
    private final InterfaceC83974a<ItinSlimConfirmationTextViewModel> slimConfirmationTextViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationViewItineraryRouter> viewItineraryRouterProvider;

    public ItinSlimConfirmationViewModelImpl_Factory(InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a, InterfaceC83974a<PageUsableData> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3, InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> interfaceC83974a4, InterfaceC83974a<CelebratoryHeaderViewModel> interfaceC83974a5, InterfaceC83974a<ItinSlimConfirmationTextViewModel> interfaceC83974a6, InterfaceC83974a<ItinConfirmationViewItineraryRouter> interfaceC83974a7) {
        this.confirmationTrackingProvider = interfaceC83974a;
        this.pageUsableDataProvider = interfaceC83974a2;
        this.dateTimeSourceProvider = interfaceC83974a3;
        this.adapterViewModelProvider = interfaceC83974a4;
        this.celebratoryHeaderViewModelProvider = interfaceC83974a5;
        this.slimConfirmationTextViewModelProvider = interfaceC83974a6;
        this.viewItineraryRouterProvider = interfaceC83974a7;
    }

    public static ItinSlimConfirmationViewModelImpl_Factory create(InterfaceC83974a<ItinConfirmationTracking> interfaceC83974a, InterfaceC83974a<PageUsableData> interfaceC83974a2, InterfaceC83974a<DateTimeSource> interfaceC83974a3, InterfaceC83974a<ItinConfirmationRecyclerViewAdapterViewModel> interfaceC83974a4, InterfaceC83974a<CelebratoryHeaderViewModel> interfaceC83974a5, InterfaceC83974a<ItinSlimConfirmationTextViewModel> interfaceC83974a6, InterfaceC83974a<ItinConfirmationViewItineraryRouter> interfaceC83974a7) {
        return new ItinSlimConfirmationViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static ItinSlimConfirmationViewModelImpl newInstance(ItinConfirmationTracking itinConfirmationTracking, PageUsableData pageUsableData, DateTimeSource dateTimeSource, ItinConfirmationRecyclerViewAdapterViewModel itinConfirmationRecyclerViewAdapterViewModel, CelebratoryHeaderViewModel celebratoryHeaderViewModel, ItinSlimConfirmationTextViewModel itinSlimConfirmationTextViewModel, ItinConfirmationViewItineraryRouter itinConfirmationViewItineraryRouter) {
        return new ItinSlimConfirmationViewModelImpl(itinConfirmationTracking, pageUsableData, dateTimeSource, itinConfirmationRecyclerViewAdapterViewModel, celebratoryHeaderViewModel, itinSlimConfirmationTextViewModel, itinConfirmationViewItineraryRouter);
    }

    @Override // xt3.InterfaceC83974a
    public ItinSlimConfirmationViewModelImpl get() {
        return newInstance(this.confirmationTrackingProvider.get(), this.pageUsableDataProvider.get(), this.dateTimeSourceProvider.get(), this.adapterViewModelProvider.get(), this.celebratoryHeaderViewModelProvider.get(), this.slimConfirmationTextViewModelProvider.get(), this.viewItineraryRouterProvider.get());
    }
}
