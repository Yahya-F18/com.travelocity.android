package com.expedia.flights.shared.navigation;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.flights.C14424R;
import com.expedia.flights.fdo.domain.SelectedFareData;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.flights.pricedrop.data.PriceDropProtectionInfoDialog;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.flights.shared.FlightsConstants;
import com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar;
import kotlin.C33725d0;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33752u;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p415lq.FlightsAction;

/* compiled from: FlightsNavigationProvider.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u0019\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u000fJ\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u000fJ\u001b\u0010$\u001a\u00020\r2\n\u0010#\u001a\u00060\u001dj\u0002`\"H\u0016¢\u0006\u0004\b$\u0010 J\u001b\u0010%\u001a\u00020\r2\n\u0010#\u001a\u00060\u001dj\u0002`\"H\u0016¢\u0006\u0004\b%\u0010 J\u000f\u0010&\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010\u000fJ\u000f\u0010'\u001a\u00020\rH\u0016¢\u0006\u0004\b'\u0010\u000fJ\u0019\u0010*\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010\u000fJ\u000f\u0010-\u001a\u00020\rH\u0016¢\u0006\u0004\b-\u0010\u000fJ\u000f\u0010.\u001a\u00020\rH\u0016¢\u0006\u0004\b.\u0010\u000fJ\u000f\u0010/\u001a\u00020\rH\u0016¢\u0006\u0004\b/\u0010\u000fJ\u000f\u00100\u001a\u00020\rH\u0016¢\u0006\u0004\b0\u0010\u000fJ\u000f\u00101\u001a\u00020\rH\u0016¢\u0006\u0004\b1\u0010\u000fJ\u000f\u00102\u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010\u000fJ\u0017\u00103\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b3\u0010 J\u001b\u00104\u001a\u00020\r2\n\u0010#\u001a\u00060\u001dj\u0002`\"H\u0016¢\u0006\u0004\b4\u0010 J\u001b\u00105\u001a\u00020\r2\n\u0010\u001e\u001a\u00060\u001dj\u0002`\"H\u0016¢\u0006\u0004\b5\u0010 J\u0017\u00107\u001a\u00020\r2\u0006\u00106\u001a\u00020\u0011H\u0016¢\u0006\u0004\b7\u0010\u0014J\u0017\u00108\u001a\u00020\r2\u0006\u00106\u001a\u00020\u0011H\u0016¢\u0006\u0004\b8\u0010\u0014J\u0017\u0010;\u001a\u00020\r2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\nH\u0016¢\u0006\u0004\b=\u0010\u001cJ\u000f\u0010>\u001a\u00020\rH\u0016¢\u0006\u0004\b>\u0010\u000fJ\u0017\u0010@\u001a\u00020\r2\u0006\u0010?\u001a\u00020\u0011H\u0016¢\u0006\u0004\b@\u0010\u0014J\u0017\u0010C\u001a\u00020\r2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\rH\u0016¢\u0006\u0004\bE\u0010\u000fJ\u000f\u0010F\u001a\u00020\rH\u0016¢\u0006\u0004\bF\u0010\u000fJ\u000f\u0010G\u001a\u00020\rH\u0016¢\u0006\u0004\bG\u0010\u000fJ1\u0010M\u001a\u00020\r2\b\u0010H\u001a\u0004\u0018\u00010\u00112\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020\u00112\u0006\u0010L\u001a\u00020\u001dH\u0016¢\u0006\u0004\bM\u0010NJ1\u0010R\u001a\u00020\r2\u0006\u0010P\u001a\u00020O2\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020\u00112\b\u0010Q\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bR\u0010SJ1\u0010T\u001a\u00020\r2\u0006\u0010P\u001a\u00020O2\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020\u00112\b\u0010Q\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bT\u0010SR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010U\u001a\u0004\bV\u0010WR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010X\u001a\u0004\bY\u0010ZR$\u0010\\\u001a\u0004\u0018\u00010[8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010a¨\u0006b"}, m122960d2 = {"Lcom/expedia/flights/shared/navigation/FlightsNavigationProvider;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "Landroid/content/Context;", "applicationContext", "Li7/p;", "navController", "<init>", "(Landroid/content/Context;Li7/p;)V", "Li7/n;", "currentBackStackEntry", "", "checkIfHostFragmentFound", "(Li7/n;)Z", "", "navigateToSearchFragment", "()V", "navigateFromResultsToResults", "", "tripId", "navigateFromPostAncillaryToSelf", "(Ljava/lang/String;)V", "navigateFromResultsToSortAndFilter", "sessionIdFromRetryAction", "navigateFromResultsToRateDetails", "navigateFromResultsToError", "navigateFromQuickFilterToResultsFiltersApplied", "navigateFromSortAndFilterToResultsFiltersApplied", "navigateUp", "()Z", "", FlightsConstants.LEG_NUMBER, "navigateFromDetailsDialogToResults", "(I)V", "navigateFromErrorToResults", "Lcom/expedia/flights/results/LegNumber;", "changeFlightLegNumber", "handleChangeFlightForFISMetaDeepLink", "handleChangeFlightForNFISMetaDeepLink", "navigateFromErrorToRateDetails", "navigateFromErrorOnRateDetailsToResults", "Llq/p1;", "flightsAction", "navigateFromRateDetailsToResults", "(Llq/p1;)V", "navigateFromRateDetailsToError", "navigateFromRateDetailsToSeatMap", "navigateFromRateDetailsToBagSelection", "navigateFromPackageToSeatSelection", "navigateFromPackageToBagSelection", "navigateFromPostAncillaryToSeatMap", "navigateFromPostAncillaryToBagSelection", "navigateToFSRWithLegNumber", "handleChangeFlight", "handleNearbyAirportChange", "url", "navigateToPriceDropProtectionTerms", "navigateToPriceDropProtectionTermsFromFlightResults", "Lcom/expedia/flights/pricedrop/data/PriceDropProtectionInfoDialog;", "dialog", "navigateFromRateDetailsToPdrpInfo", "(Lcom/expedia/flights/pricedrop/data/PriceDropProtectionInfoDialog;)V", "isFlightsSearchFragmentPresent", "navigateToSearch", "checkoutButtonURI", "navigateToWebCKO", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "action", "handleChangeAction", "(Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;)V", "finishNavControllerActivity", "navigateFromResultsToErrorSafe", "navigateToFlightsInfoSiteFragment", "journeyCriteria", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "toolbar", "tripType", "position", "navigateToFlightDetailSideSheet", "(Ljava/lang/String;Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;Ljava/lang/String;I)V", "Lcom/expedia/flights/fdo/domain/SelectedFareData;", "selectedFareData", "selectedId", "navigateToJourneySummaryDetailFragment", "(Lcom/expedia/flights/fdo/domain/SelectedFareData;Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;Ljava/lang/String;Ljava/lang/String;)V", "navigateFromFlightsInfoSiteToDetailFragment", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "Li7/p;", "getNavController", "()Li7/p;", "Landroid/os/Bundle;", "fragmentArguments", "Landroid/os/Bundle;", "getFragmentArguments", "()Landroid/os/Bundle;", "setFragmentArguments", "(Landroid/os/Bundle;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public class FlightsNavigationProvider implements FlightsNavigationSource {
    public static final int $stable = 8;

    @NotNull
    private final Context applicationContext;
    private Bundle fragmentArguments;

    @NotNull
    private final C33747p navController;

    public FlightsNavigationProvider(@NotNull Context applicationContext, @NotNull C33747p navController) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(navController, "navController");
        this.applicationContext = applicationContext;
        this.navController = navController;
    }

    private final boolean checkIfHostFragmentFound(C33744n currentBackStackEntry) {
        CharSequence label;
        String string = getApplicationContext().getString(C14424R.string.flightResultsFragmentLabel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getApplicationContext().getString(C14424R.string.flightSearchFragmentLabel);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        CharSequence label2 = currentBackStackEntry.getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String();
        return (label2 != null && label2.equals(string)) || ((label = currentBackStackEntry.getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String()) != null && label.equals(string2));
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void finishNavControllerActivity() {
        Context context = getNavController().getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
    }

    @NotNull
    public Context getApplicationContext() {
        return this.applicationContext;
    }

    @Override // com.expedia.bookings.androidcommon.navigation.NavigationSource
    public Bundle getFragmentArguments() {
        return this.fragmentArguments;
    }

    @NotNull
    public C33747p getNavController() {
        return this.navController;
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void handleChangeAction(@NotNull ResultsTemplateActions action) {
        Intrinsics.checkNotNullParameter(action, "action");
        handleChangeFlight(((ResultsTemplateActions.FlightsStepIndicatorItemAction) action).getLegNumber());
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void handleChangeFlight(int changeFlightLegNumber) {
        C33752u destination;
        CharSequence label;
        Bundle arguments;
        String string = getApplicationContext().getString(C14424R.string.flightSearchFragmentLabel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        while (true) {
            getNavController().m100281d0();
            C33744n c33744nM100249A = getNavController().m100249A();
            Integer numValueOf = (c33744nM100249A == null || (arguments = c33744nM100249A.getArguments()) == null) ? null : Integer.valueOf(arguments.getInt(FlightsConstants.LEG_NUMBER));
            Intrinsics.m123812g(c33744nM100249A);
            if (checkIfHostFragmentFound(c33744nM100249A) && numValueOf != null && numValueOf.intValue() == changeFlightLegNumber) {
                break;
            }
        }
        C33744n c33744nM100249A2 = getNavController().m100249A();
        if (c33744nM100249A2 == null || (destination = c33744nM100249A2.getDestination()) == null || (label = destination.getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String()) == null || !label.equals(string)) {
            C33747p navController = getNavController();
            int i14 = C14424R.id.action_flightResultsFragment_to_flightsResultsFragment;
            Bundle bundle = new Bundle();
            bundle.putAll(c33744nM100249A2 != null ? c33744nM100249A2.getArguments() : null);
            Unit unit = Unit.f159932a;
            FlightsNavigationSourceKt.safeNavigate(navController, i14, bundle);
            return;
        }
        C33747p navController2 = getNavController();
        int i15 = C14424R.id.flights_module_navigation;
        Bundle bundle2 = new Bundle();
        bundle2.putInt(FlightsConstants.LEG_NUMBER, 0);
        Unit unit2 = Unit.f159932a;
        navController2.m100268P(i15, bundle2);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void handleChangeFlightForFISMetaDeepLink(int changeFlightLegNumber) {
        C33747p navController = getNavController();
        int i14 = C14424R.id.action_flightsRateDetailsFragment_to_flightResultsFragment;
        Bundle bundle = new Bundle();
        bundle.putInt(FlightsConstants.LEG_NUMBER, changeFlightLegNumber);
        Unit unit = Unit.f159932a;
        FlightsNavigationSourceKt.safeNavigate(navController, i14, bundle);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void handleChangeFlightForNFISMetaDeepLink(int changeFlightLegNumber) {
        C33747p navController = getNavController();
        int i14 = C14424R.id.action_flightsInfoSiteFragment_to_flightResultsFragment;
        Bundle bundle = new Bundle();
        bundle.putInt(FlightsConstants.LEG_NUMBER, changeFlightLegNumber);
        Unit unit = Unit.f159932a;
        FlightsNavigationSourceKt.safeNavigate(navController, i14, bundle);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void handleNearbyAirportChange(int legNumber) {
        C33744n c33744nM100249A = getNavController().m100249A();
        C33725d0 c33725d0M100072a = C33725d0.a.m100070i(new C33725d0.a(), C14424R.id.flightResultsFragment, true, false, 4, null).m100072a();
        C33747p navController = getNavController();
        int i14 = C14424R.id.action_flightResultsFragment_flightResultsFragment_noPop;
        Bundle bundle = new Bundle();
        bundle.putAll(c33744nM100249A != null ? c33744nM100249A.getArguments() : null);
        Unit unit = Unit.f159932a;
        navController.m100269Q(i14, bundle, c33725d0M100072a);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public boolean isFlightsSearchFragmentPresent() {
        ArrayDeque<C33744n> arrayDequeM100304w = getNavController().m100304w();
        if (arrayDequeM100304w != null && arrayDequeM100304w.isEmpty()) {
            return false;
        }
        for (C33744n c33744n : arrayDequeM100304w) {
            if (Intrinsics.m123810e(c33744n.getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String(), getApplicationContext().getString(C14424R.string.flightSearchFragmentLabel)) || Intrinsics.m123810e(c33744n.getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String(), getApplicationContext().getString(C14424R.string.bookingServicingFragmentLabel))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromDetailsDialogToResults(int legNumber) {
        C33747p navController = getNavController();
        int i14 = C14424R.id.action_flightResultsFragment_flightResultsFragment_noPop;
        Bundle bundle = new Bundle();
        bundle.putInt(FlightsConstants.LEG_NUMBER, legNumber);
        Unit unit = Unit.f159932a;
        FlightsNavigationSourceKt.safeNavigate(navController, i14, bundle);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromErrorOnRateDetailsToResults() {
        FlightsNavigationSourceKt.safeNavigate(getNavController(), C14424R.id.action_errorFragment_on_rateDetails_to_FlightResultsFragment, getFragmentArguments());
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromErrorToRateDetails() {
        FlightsNavigationSourceKt.safeNavigate(getNavController(), C14424R.id.action_errorFragment_to_flightsRateDetailsFragment, getFragmentArguments());
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromErrorToResults() {
        FlightsNavigationSourceKt.safeNavigate(getNavController(), C14424R.id.action_errorFragment_to_flightResultsFragment, getFragmentArguments());
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromFlightsInfoSiteToDetailFragment(@NotNull SelectedFareData selectedFareData, @NotNull Toolbar toolbar, @NotNull String tripType, String selectedId) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(selectedFareData, "selectedFareData");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        Bundle fragmentArguments = getFragmentArguments();
        if (fragmentArguments == null || (bundle = fragmentArguments.deepCopy()) == null) {
            bundle = new Bundle();
        }
        C33747p navController = getNavController();
        int i14 = C14424R.id.f51815x97d4c58;
        bundle.putParcelable("FLIGHT_SELECTED_FARE", selectedFareData);
        bundle.putParcelable("toolbar", toolbar);
        bundle.putString("selectedId", selectedId);
        bundle.putString("tripType", tripType);
        Unit unit = Unit.f159932a;
        FlightsNavigationSourceKt.safeNavigate(navController, i14, bundle);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromPackageToBagSelection() {
        C33747p navController = getNavController();
        Uri uri = Uri.parse(FlightsConstants.BAG_SELECTION_FRAGMENT);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        navController.m100271S(uri);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromPackageToSeatSelection() {
        C33747p navController = getNavController();
        Uri uri = Uri.parse(FlightsConstants.SEAT_MAP_FRAGMENT);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        navController.m100271S(uri);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromPostAncillaryToBagSelection() {
        getNavController().m100267O(C14424R.id.action_postMerchHubPage_to_bag_map);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromPostAncillaryToSeatMap() {
        getNavController().m100267O(C14424R.id.action_postMerchHubPage_to_seat_map);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromPostAncillaryToSelf(@NotNull String tripId) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        C33725d0 c33725d0M100072a = C33725d0.a.m100070i(new C33725d0.a(), C14424R.id.flightMerchHub, true, false, 4, null).m100072a();
        C33747p navController = getNavController();
        Uri uri = Uri.parse(FlightsConstants.POST_ANCILLARY_DEEPLINK + tripId);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        navController.m100272T(uri, c33725d0M100072a);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromQuickFilterToResultsFiltersApplied() {
        FlightsNavigationSourceKt.safeNavigate(getNavController(), C14424R.id.action_quickFilter_to_flightResultsFragment_filters_applied, getFragmentArguments());
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromRateDetailsToBagSelection() {
        getNavController().m100267O(C14424R.id.f51817xc55034eb);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromRateDetailsToError() {
        Bundle fragmentArguments = getFragmentArguments();
        int i14 = fragmentArguments != null ? fragmentArguments.getInt(FlightsConstants.LEG_NUMBER) : 0;
        C33752u c33752uM100252C = getNavController().m100252C();
        if (c33752uM100252C == null || c33752uM100252C.m100392q(C14424R.id.action_flightsRateDetailsFragment_to_errorFragment) == null) {
            return;
        }
        C33747p navController = getNavController();
        int i15 = C14424R.id.action_flightsRateDetailsFragment_to_errorFragment;
        Bundle bundle = new Bundle();
        bundle.putInt(FlightsConstants.LEG_NUMBER, i14);
        Unit unit = Unit.f159932a;
        FlightsNavigationSourceKt.safeNavigate(navController, i15, bundle);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromRateDetailsToPdrpInfo(@NotNull PriceDropProtectionInfoDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        getNavController().m100268P(C14424R.id.action_flightsRateDetails_to_priceDropProtectionInfoFragment, C33545c.m99648b(TuplesKt.m122991a(FlightsConstants.PMP_DIALOG_BUNDLE_KEY, dialog)));
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromRateDetailsToResults(FlightsAction flightsAction) {
        handleChangeFlight(0);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromRateDetailsToSeatMap() {
        C33752u c33752uM100252C = getNavController().m100252C();
        if (c33752uM100252C == null || c33752uM100252C.getId() != C14424R.id.flightsRateDetailsFragment) {
            return;
        }
        getNavController().m100267O(C14424R.id.action_flightsRateDetailsFragment_to_flightsSeatMapFragment);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromResultsToError() {
        Bundle fragmentArguments = getFragmentArguments();
        int i14 = fragmentArguments != null ? fragmentArguments.getInt(FlightsConstants.LEG_NUMBER) : 0;
        C33747p navController = getNavController();
        int i15 = C14424R.id.action_flightResultsFragment_to_errorFragment;
        Bundle fragmentArguments2 = getFragmentArguments();
        if (fragmentArguments2 != null) {
            fragmentArguments2.putInt(FlightsConstants.LEG_NUMBER, i14);
            Unit unit = Unit.f159932a;
        } else {
            fragmentArguments2 = null;
        }
        FlightsNavigationSourceKt.safeNavigate(navController, i15, fragmentArguments2);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromResultsToErrorSafe() {
        Bundle fragmentArguments = getFragmentArguments();
        int i14 = fragmentArguments != null ? fragmentArguments.getInt(FlightsConstants.LEG_NUMBER) : 0;
        C33747p navController = getNavController();
        int i15 = C14424R.id.action_flightResultsFragment_to_errorFragment;
        Bundle fragmentArguments2 = getFragmentArguments();
        if (fragmentArguments2 != null) {
            fragmentArguments2.putInt(FlightsConstants.LEG_NUMBER, i14);
            Unit unit = Unit.f159932a;
        } else {
            fragmentArguments2 = null;
        }
        FlightsNavigationSourceKt.safeNavigate(navController, i15, fragmentArguments2);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromResultsToRateDetails(String sessionIdFromRetryAction) {
        FlightsNavigationSourceKt.safeNavigate(getNavController(), C14424R.id.action_flightResultsFragment_to_flightsRateDetailsFragment, getFragmentArguments());
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromResultsToResults() {
        FlightsNavigationSourceKt.safeNavigate(getNavController(), C14424R.id.action_flightResultsFragment_to_flightsResultsFragment, getFragmentArguments());
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromResultsToSortAndFilter() {
        FlightsNavigationSourceKt.safeNavigate(getNavController(), C14424R.id.action_flightResultsFragment_to_flightsSortAndFilter, getFragmentArguments());
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateFromSortAndFilterToResultsFiltersApplied() {
        FlightsNavigationSourceKt.safeNavigate(getNavController(), C14424R.id.f51819x7160f513, getFragmentArguments());
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateToFSRWithLegNumber(int legNumber) {
        Bundle arguments;
        while (true) {
            getNavController().m100281d0();
            C33744n c33744nM100249A = getNavController().m100249A();
            Integer numValueOf = (c33744nM100249A == null || (arguments = c33744nM100249A.getArguments()) == null) ? null : Integer.valueOf(arguments.getInt(FlightsConstants.LEG_NUMBER));
            Intrinsics.m123812g(c33744nM100249A);
            if (checkIfHostFragmentFound(c33744nM100249A) && numValueOf != null && numValueOf.intValue() == legNumber) {
                return;
            }
        }
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateToFlightDetailSideSheet(String journeyCriteria, @NotNull Toolbar toolbar, @NotNull String tripType, int position) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        Bundle fragmentArguments = getFragmentArguments();
        if (fragmentArguments == null || (bundle = fragmentArguments.deepCopy()) == null) {
            bundle = new Bundle();
        }
        C33747p navController = getNavController();
        int i14 = C14424R.id.action_flightResultsFragment_to_flightDetailSideSheetFragment;
        bundle.putString(FlightDetailSideSheetViewModelImpl.FLIGHT_SEARCH_JOURNEY_CRITERIA, journeyCriteria);
        bundle.putString("tripType", tripType);
        bundle.putParcelable("toolbar", toolbar);
        bundle.putInt(FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, position);
        Unit unit = Unit.f159932a;
        FlightsNavigationSourceKt.safeNavigate(navController, i14, bundle);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateToFlightsInfoSiteFragment() {
        FlightsNavigationSourceKt.safeNavigate(getNavController(), C14424R.id.action_flightResultsFragment_to_flightsInfoSiteFragment, getFragmentArguments());
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateToJourneySummaryDetailFragment(@NotNull SelectedFareData selectedFareData, @NotNull Toolbar toolbar, @NotNull String tripType, String selectedId) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(selectedFareData, "selectedFareData");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        Bundle fragmentArguments = getFragmentArguments();
        if (fragmentArguments == null || (bundle = fragmentArguments.deepCopy()) == null) {
            bundle = new Bundle();
        }
        C33747p navController = getNavController();
        int i14 = C14424R.id.f51816xa8d76b7f;
        bundle.putParcelable("FLIGHT_SELECTED_FARE", selectedFareData);
        bundle.putParcelable("toolbar", toolbar);
        bundle.putString("selectedId", selectedId);
        bundle.putString("tripType", tripType);
        Unit unit = Unit.f159932a;
        FlightsNavigationSourceKt.safeNavigate(navController, i14, bundle);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateToPriceDropProtectionTerms(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        FlightsNavigationSourceKt.safeNavigate(getNavController(), C14424R.id.f51818x566fcfb1, C33545c.m99648b(TuplesKt.m122991a("url", url)));
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateToPriceDropProtectionTermsFromFlightResults(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        FlightsNavigationSourceKt.safeNavigate(getNavController(), C14424R.id.action_flightResultsFragment_to_priceDropProtectionTermsFragment, C33545c.m99648b(TuplesKt.m122991a("url", url), TuplesKt.m122991a(PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, Boolean.FALSE)));
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource, com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToSearch() {
        Boolean boolValueOf;
        String string = getApplicationContext().getString(C14424R.string.flightSearchFragmentLabel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getApplicationContext().getString(C14424R.string.bookingServicingFragmentLabel);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (!isFlightsSearchFragmentPresent()) {
            Context context = getNavController().getContext();
            Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).finish();
            return;
        }
        do {
            getNavController().m100281d0();
            C33744n c33744nM100249A = getNavController().m100249A();
            Intrinsics.m123812g(c33744nM100249A);
            CharSequence label = c33744nM100249A.getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String();
            Boolean boolValueOf2 = label != null ? Boolean.valueOf(label.equals(string)) : null;
            Intrinsics.m123812g(boolValueOf2);
            if (boolValueOf2.booleanValue()) {
                return;
            }
            CharSequence label2 = c33744nM100249A.getDestination().getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String();
            boolValueOf = label2 != null ? Boolean.valueOf(label2.equals(string2)) : null;
            Intrinsics.m123812g(boolValueOf);
        } while (!boolValueOf.booleanValue());
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public void navigateToSearchFragment() {
        C33747p navController = getNavController();
        Uri uri = Uri.parse("expda://flightsSearch?isSTChangeSearchClick=true");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        navController.m100271S(uri);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource, com.expedia.packages.shared.PackagesNavigationSource
    public void navigateToWebCKO(@NotNull String checkoutButtonURI) {
        Intrinsics.checkNotNullParameter(checkoutButtonURI, "checkoutButtonURI");
        C33747p navController = getNavController();
        Uri uri = Uri.parse(FlightsConstants.CHECKOUT_DEEPLINK + Uri.encode(checkoutButtonURI));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        navController.m100271S(uri);
    }

    @Override // com.expedia.flights.shared.navigation.FlightsNavigationSource
    public boolean navigateUp() {
        return getNavController().m100281d0();
    }

    @Override // com.expedia.bookings.androidcommon.navigation.NavigationSource
    public void setFragmentArguments(Bundle bundle) {
        this.fragmentArguments = bundle;
    }
}
