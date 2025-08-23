package com.expedia.packages.udp.dagger;

import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.flights.rateDetails.bag.FlightBagSelectionComponent;
import com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBanner;
import com.expedia.flights.rateDetails.dagger.FlightsRateDetailsCommonScope;
import com.expedia.flights.rateDetails.detailsView.ChangeFlight;
import com.expedia.flights.rateDetails.freecancellation.FreeCancellationCard;
import com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCards;
import com.expedia.flights.rateDetails.messagingcard.SplitTicketMessagingCard;
import com.expedia.flights.rateDetails.seatMap.dagger.FlightsSeatMapComponent;
import com.expedia.hotels.dagger.HotelScope;
import com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget;
import com.expedia.packages.udp.PackagesUDPFragment;
import com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl;
import com.expedia.packages.udp.backFlow.BackNavigationDialog;
import com.expedia.packages.udp.priceSummary.PackagesPriceSummaryFragment;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: PackagesUDPComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0001.J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010H&¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u000b\u0010\u0018J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u000b\u0010\u001bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u000b\u0010\u001eJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b\u000b\u0010!J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b\u000b\u0010$J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b\u000b\u0010'J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010)\u001a\u00020(H&¢\u0006\u0004\b\u000b\u0010*J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b\u000b\u0010-¨\u0006/"}, m122960d2 = {"Lcom/expedia/packages/udp/dagger/PackagesUDPComponent;", "", "Lcom/expedia/flights/rateDetails/seatMap/dagger/FlightsSeatMapComponent$Factory;", "flightsSeatMapComponent", "()Lcom/expedia/flights/rateDetails/seatMap/dagger/FlightsSeatMapComponent$Factory;", "Lcom/expedia/flights/rateDetails/bag/FlightBagSelectionComponent$Factory;", "flightsBagSelectionComponent", "()Lcom/expedia/flights/rateDetails/bag/FlightBagSelectionComponent$Factory;", "Lcom/expedia/packages/udp/PackagesUDPFragment;", "packagesUDPFragment", "", "inject", "(Lcom/expedia/packages/udp/PackagesUDPFragment;)V", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModeFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "Lxt3/a;", "Lcom/expedia/packages/udp/PackagesUDPFragmentViewModelImpl;", "udpFragmentViewModel", "()Lxt3/a;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModelImpl;", "udpContainerViewModel", "Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBanner;", "customerNotificationBanner", "(Lcom/expedia/flights/rateDetails/cutomerNotificationBanner/CustomerNotificationBanner;)V", "Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidget;", "bottomPriceSummary", "(Lcom/expedia/packages/udp/PackagesUDPBottomPriceSummaryWidget;)V", "Lcom/expedia/packages/udp/backFlow/BackNavigationDialog;", "backNavigationDialog", "(Lcom/expedia/packages/udp/backFlow/BackNavigationDialog;)V", "Lcom/expedia/flights/rateDetails/detailsView/ChangeFlight;", "changeFlight", "(Lcom/expedia/flights/rateDetails/detailsView/ChangeFlight;)V", "Lcom/expedia/flights/rateDetails/freecancellation/FreeCancellationCard;", "freeCancellationCard", "(Lcom/expedia/flights/rateDetails/freecancellation/FreeCancellationCard;)V", "Lcom/expedia/flights/rateDetails/messagingcard/SplitTicketMessagingCard;", "splitTicketMessagingCard", "(Lcom/expedia/flights/rateDetails/messagingcard/SplitTicketMessagingCard;)V", "Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCards;", "flightsRateDetailsMessagingCards", "(Lcom/expedia/flights/rateDetails/messagingcard/FlightsRateDetailsMessagingCards;)V", "Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragment;", "packagesPriceSummaryFragment", "(Lcom/expedia/packages/udp/priceSummary/PackagesPriceSummaryFragment;)V", "Builder", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@FlightsRateDetailsCommonScope
@PackagesUDPScope
@HotelScope
/* loaded from: classes6.dex */
public interface PackagesUDPComponent {

    /* compiled from: PackagesUDPComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/udp/dagger/PackagesUDPComponent$Builder;", "", "packagesUDPModule", "module", "Lcom/expedia/packages/udp/dagger/PackagesUDPModule;", "build", "Lcom/expedia/packages/udp/dagger/PackagesUDPComponent;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Builder {
        @NotNull
        PackagesUDPComponent build();

        @NotNull
        Builder packagesUDPModule(@NotNull PackagesUDPModule module);
    }

    @NotNull
    FlightBagSelectionComponent.Factory flightsBagSelectionComponent();

    @NotNull
    FlightsSeatMapComponent.Factory flightsSeatMapComponent();

    void inject(@NotNull CustomerNotificationBanner customerNotificationBanner);

    void inject(@NotNull ChangeFlight changeFlight);

    void inject(@NotNull FreeCancellationCard freeCancellationCard);

    void inject(@NotNull FlightsRateDetailsMessagingCards flightsRateDetailsMessagingCards);

    void inject(@NotNull SplitTicketMessagingCard splitTicketMessagingCard);

    void inject(@NotNull PackagesUDPBottomPriceSummaryWidget bottomPriceSummary);

    void inject(@NotNull PackagesUDPFragment packagesUDPFragment);

    void inject(@NotNull BackNavigationDialog backNavigationDialog);

    void inject(@NotNull PackagesPriceSummaryFragment packagesPriceSummaryFragment);

    @NotNull
    InterfaceC83974a<PackageUDPContainerViewModelImpl> udpContainerViewModel();

    @NotNull
    InterfaceC83974a<PackagesUDPFragmentViewModelImpl> udpFragmentViewModel();

    @NotNull
    ViewModelFactory viewModeFactory();
}
