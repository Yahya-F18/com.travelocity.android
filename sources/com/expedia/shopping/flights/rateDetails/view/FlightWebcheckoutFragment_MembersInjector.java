package com.expedia.shopping.flights.rateDetails.view;

import androidx.fragment.app.Fragment;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.shopping.flights.rateDetails.p142vm.FlightWebcheckoutFragmentViewModel;
import kotlin.jvm.functions.Function1;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class FlightWebcheckoutFragment_MembersInjector implements InterfaceC53110b<FlightWebcheckoutFragment> {
    private final InterfaceC83974a<FlightWebcheckoutFragmentViewModel> flightWebcheckoutFragmentViewModelProvider;
    private final InterfaceC83974a<ItinCheckoutUtil> itinCheckoutUtilProvider;
    private final InterfaceC83974a<Function1<Fragment, FlightsNavigationSource>> navSourceProvider;

    public FlightWebcheckoutFragment_MembersInjector(InterfaceC83974a<FlightWebcheckoutFragmentViewModel> interfaceC83974a, InterfaceC83974a<ItinCheckoutUtil> interfaceC83974a2, InterfaceC83974a<Function1<Fragment, FlightsNavigationSource>> interfaceC83974a3) {
        this.flightWebcheckoutFragmentViewModelProvider = interfaceC83974a;
        this.itinCheckoutUtilProvider = interfaceC83974a2;
        this.navSourceProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<FlightWebcheckoutFragment> create(InterfaceC83974a<FlightWebcheckoutFragmentViewModel> interfaceC83974a, InterfaceC83974a<ItinCheckoutUtil> interfaceC83974a2, InterfaceC83974a<Function1<Fragment, FlightsNavigationSource>> interfaceC83974a3) {
        return new FlightWebcheckoutFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectFlightWebcheckoutFragmentViewModel(FlightWebcheckoutFragment flightWebcheckoutFragment, FlightWebcheckoutFragmentViewModel flightWebcheckoutFragmentViewModel) {
        flightWebcheckoutFragment.flightWebcheckoutFragmentViewModel = flightWebcheckoutFragmentViewModel;
    }

    public static void injectItinCheckoutUtil(FlightWebcheckoutFragment flightWebcheckoutFragment, ItinCheckoutUtil itinCheckoutUtil) {
        flightWebcheckoutFragment.itinCheckoutUtil = itinCheckoutUtil;
    }

    public static void injectNavSource(FlightWebcheckoutFragment flightWebcheckoutFragment, Function1<Fragment, FlightsNavigationSource> function1) {
        flightWebcheckoutFragment.navSource = function1;
    }

    public void injectMembers(FlightWebcheckoutFragment flightWebcheckoutFragment) {
        injectFlightWebcheckoutFragmentViewModel(flightWebcheckoutFragment, this.flightWebcheckoutFragmentViewModelProvider.get());
        injectItinCheckoutUtil(flightWebcheckoutFragment, this.itinCheckoutUtilProvider.get());
        injectNavSource(flightWebcheckoutFragment, this.navSourceProvider.get());
    }
}
