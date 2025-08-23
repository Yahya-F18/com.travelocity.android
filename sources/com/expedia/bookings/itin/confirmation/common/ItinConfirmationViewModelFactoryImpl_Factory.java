package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.itin.common.SpacingViewModel;
import com.expedia.bookings.itin.confirmation.car.factory.CarItinConfirmationViewModelFactory;
import com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderViewModel;
import com.expedia.bookings.itin.confirmation.flight.factory.FlightItinConfirmationViewModelFactory;
import com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketViewModel;
import com.expedia.bookings.itin.confirmation.hotel.factory.HotelItinConfirmationViewModelFactory;
import com.expedia.bookings.itin.confirmation.insuranceoptionality.ItinOptionalityViewModel;
import com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextViewModel;
import com.expedia.bookings.itin.confirmation.share.ItinConfirmationShareButtonViewModel;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationFactoryUtil;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.triplist.tripfolderoverview.rightchevronbutton.RightChevronButtonViewModel;
import kotlin.jvm.functions.Function1;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ItinConfirmationViewModelFactoryImpl_Factory implements InterfaceC86007c<ItinConfirmationViewModelFactoryImpl> {
    private final InterfaceC83974a<CarItinConfirmationViewModelFactory> carVMFactoryProvider;
    private final InterfaceC83974a<RightChevronButtonViewModel> carsCrossSellCardViewModelProvider;
    private final InterfaceC83974a<CelebratoryHeaderViewModel> celebratoryHeaderViewModelProvider;
    private final InterfaceC83974a<ConfirmationTitleViewModelFactory> confirmationTitleViewModelFactoryProvider;
    private final InterfaceC83974a<TripsFeatureEligibilityChecker> eligibilityCheckerProvider;
    private final InterfaceC83974a<FailedSplitTicketViewModel> failedSplitTicketViewModelProvider;
    private final InterfaceC83974a<FlightItinConfirmationViewModelFactory> flightVMFactoryProvider;
    private final InterfaceC83974a<HotelItinConfirmationViewModelFactory> hotelVMFactoryProvider;
    private final InterfaceC83974a<ItinConfirmationShareButtonViewModel> itinConfirmationShareButtonViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationFactoryUtil> itinConfirmationUtilProvider;
    private final InterfaceC83974a<ItinOptionalityViewModel> itinOptionalityViewModelProvider;
    private final InterfaceC83974a<ItineraryNumberTextViewModel> itineraryNumberTextViewModelProvider;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<ItinSlimConfirmationTextViewModel> slimConfirmationTextViewModelProvider;
    private final InterfaceC83974a<Function1<Integer, SpacingViewModel>> spacingViewModelFactoryProvider;

    public ItinConfirmationViewModelFactoryImpl_Factory(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<CelebratoryHeaderViewModel> interfaceC83974a2, InterfaceC83974a<HotelItinConfirmationViewModelFactory> interfaceC83974a3, InterfaceC83974a<FlightItinConfirmationViewModelFactory> interfaceC83974a4, InterfaceC83974a<CarItinConfirmationViewModelFactory> interfaceC83974a5, InterfaceC83974a<ItinSlimConfirmationTextViewModel> interfaceC83974a6, InterfaceC83974a<ItineraryNumberTextViewModel> interfaceC83974a7, InterfaceC83974a<RightChevronButtonViewModel> interfaceC83974a8, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a9, InterfaceC83974a<FailedSplitTicketViewModel> interfaceC83974a10, InterfaceC83974a<Function1<Integer, SpacingViewModel>> interfaceC83974a11, InterfaceC83974a<ItinConfirmationFactoryUtil> interfaceC83974a12, InterfaceC83974a<ConfirmationTitleViewModelFactory> interfaceC83974a13, InterfaceC83974a<ItinOptionalityViewModel> interfaceC83974a14, InterfaceC83974a<ItinConfirmationShareButtonViewModel> interfaceC83974a15) {
        this.repositoryProvider = interfaceC83974a;
        this.celebratoryHeaderViewModelProvider = interfaceC83974a2;
        this.hotelVMFactoryProvider = interfaceC83974a3;
        this.flightVMFactoryProvider = interfaceC83974a4;
        this.carVMFactoryProvider = interfaceC83974a5;
        this.slimConfirmationTextViewModelProvider = interfaceC83974a6;
        this.itineraryNumberTextViewModelProvider = interfaceC83974a7;
        this.carsCrossSellCardViewModelProvider = interfaceC83974a8;
        this.eligibilityCheckerProvider = interfaceC83974a9;
        this.failedSplitTicketViewModelProvider = interfaceC83974a10;
        this.spacingViewModelFactoryProvider = interfaceC83974a11;
        this.itinConfirmationUtilProvider = interfaceC83974a12;
        this.confirmationTitleViewModelFactoryProvider = interfaceC83974a13;
        this.itinOptionalityViewModelProvider = interfaceC83974a14;
        this.itinConfirmationShareButtonViewModelProvider = interfaceC83974a15;
    }

    public static ItinConfirmationViewModelFactoryImpl_Factory create(InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<CelebratoryHeaderViewModel> interfaceC83974a2, InterfaceC83974a<HotelItinConfirmationViewModelFactory> interfaceC83974a3, InterfaceC83974a<FlightItinConfirmationViewModelFactory> interfaceC83974a4, InterfaceC83974a<CarItinConfirmationViewModelFactory> interfaceC83974a5, InterfaceC83974a<ItinSlimConfirmationTextViewModel> interfaceC83974a6, InterfaceC83974a<ItineraryNumberTextViewModel> interfaceC83974a7, InterfaceC83974a<RightChevronButtonViewModel> interfaceC83974a8, InterfaceC83974a<TripsFeatureEligibilityChecker> interfaceC83974a9, InterfaceC83974a<FailedSplitTicketViewModel> interfaceC83974a10, InterfaceC83974a<Function1<Integer, SpacingViewModel>> interfaceC83974a11, InterfaceC83974a<ItinConfirmationFactoryUtil> interfaceC83974a12, InterfaceC83974a<ConfirmationTitleViewModelFactory> interfaceC83974a13, InterfaceC83974a<ItinOptionalityViewModel> interfaceC83974a14, InterfaceC83974a<ItinConfirmationShareButtonViewModel> interfaceC83974a15) {
        return new ItinConfirmationViewModelFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15);
    }

    public static ItinConfirmationViewModelFactoryImpl newInstance(ItinConfirmationRepository itinConfirmationRepository, CelebratoryHeaderViewModel celebratoryHeaderViewModel, HotelItinConfirmationViewModelFactory hotelItinConfirmationViewModelFactory, FlightItinConfirmationViewModelFactory flightItinConfirmationViewModelFactory, CarItinConfirmationViewModelFactory carItinConfirmationViewModelFactory, ItinSlimConfirmationTextViewModel itinSlimConfirmationTextViewModel, ItineraryNumberTextViewModel itineraryNumberTextViewModel, RightChevronButtonViewModel rightChevronButtonViewModel, TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker, FailedSplitTicketViewModel failedSplitTicketViewModel, Function1<Integer, SpacingViewModel> function1, ItinConfirmationFactoryUtil itinConfirmationFactoryUtil, ConfirmationTitleViewModelFactory confirmationTitleViewModelFactory, ItinOptionalityViewModel itinOptionalityViewModel, ItinConfirmationShareButtonViewModel itinConfirmationShareButtonViewModel) {
        return new ItinConfirmationViewModelFactoryImpl(itinConfirmationRepository, celebratoryHeaderViewModel, hotelItinConfirmationViewModelFactory, flightItinConfirmationViewModelFactory, carItinConfirmationViewModelFactory, itinSlimConfirmationTextViewModel, itineraryNumberTextViewModel, rightChevronButtonViewModel, tripsFeatureEligibilityChecker, failedSplitTicketViewModel, function1, itinConfirmationFactoryUtil, confirmationTitleViewModelFactory, itinOptionalityViewModel, itinConfirmationShareButtonViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationViewModelFactoryImpl get() {
        return newInstance(this.repositoryProvider.get(), this.celebratoryHeaderViewModelProvider.get(), this.hotelVMFactoryProvider.get(), this.flightVMFactoryProvider.get(), this.carVMFactoryProvider.get(), this.slimConfirmationTextViewModelProvider.get(), this.itineraryNumberTextViewModelProvider.get(), this.carsCrossSellCardViewModelProvider.get(), this.eligibilityCheckerProvider.get(), this.failedSplitTicketViewModelProvider.get(), this.spacingViewModelFactoryProvider.get(), this.itinConfirmationUtilProvider.get(), this.confirmationTitleViewModelFactoryProvider.get(), this.itinOptionalityViewModelProvider.get(), this.itinConfirmationShareButtonViewModelProvider.get());
    }
}
