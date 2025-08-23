package com.expedia.flights.results.recyclerView;

import android.content.Context;
import android.text.method.MovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import com.egcomponents.C9494R;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.android.design.component.UDSBanner;
import com.expedia.android.design.component.UDSPriceLockup;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.C14424R;
import com.expedia.flights.details.FlightsDetailsFragmentDataHandler;
import com.expedia.flights.results.common.ListingActionFlowProvider;
import com.expedia.flights.results.flexSearch.presentation.view.FlightsFlexSearchComponentView;
import com.expedia.flights.results.flexSearch.presentation.view.FlightsFlexSearchViewHolder;
import com.expedia.flights.results.managedBanner.presentation.view.ManagedBannerView;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyView;
import com.expedia.flights.results.priceInsights.presentation.view.PriceInsightsSummaryView;
import com.expedia.flights.results.recyclerView.viewHolders.FlightCustomerNotificationManager;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsBRLAdViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsBargainFareListingViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsBookingServicingCardViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsCarryOverFilterViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsCustomerNotificationViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsHeaderListingViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsListingMessageViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsNearbyAirportsCardViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsBannerViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsInsurtechPrimingCardViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsKlarnaViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsLoadingSpinnerViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsManagedBannerViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsOneKeyLoyaltyViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsPriceInsightsViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsQuickFiltersViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsStepIndicatorViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsSubTitleViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsTitleViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder;
import com.expedia.flights.results.recyclerView.viewHolders.PackageCrossSellBannerViewHolder;
import com.expedia.flights.results.sponsoredContent.FlightsSponsoredFlowProvider;
import com.expedia.flights.results.sponsoredContent.SponsoredContentActionHandler;
import com.expedia.flights.results.trackPricesWidget.TrackPricesManager;
import com.expedia.flights.results.trackPricesWidget.TrackPricesViewHolder;
import com.expedia.flights.results.trackPricesWidget.TrackPricesWidget;
import com.expedia.flights.results.tracking.FlightStepIndicatorTracking;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import com.expedia.flights.results.tracking.FlightsResultsTrackingProvider;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.FlightsResultsViewTypes;
import com.expedia.flights.shared.ViewHolderFactory;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.styling.FlightsStringStyleSource;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import e52.InterfaceC24057e1;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;

/* compiled from: FlightsResultViewHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0004\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BÉ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0017\u00107\u001a\u0002062\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002092\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020\u00022\u0006\u00105\u001a\u0002042\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010C\u001a\u00020B2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bC\u0010DJ\u001b\u0010G\u001a\u00020B2\n\u0010F\u001a\u00060<j\u0002`EH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020B2\b\u0010J\u001a\u0004\u0018\u00010I¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020<¢\u0006\u0004\bM\u0010NR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010OR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010PR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010QR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010RR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010SR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010TR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010UR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010VR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010WR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010XR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010YR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010ZR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010[R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\\R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010]R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010^R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010_R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010`R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010aR\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010bR\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010cR\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010dR\u0016\u0010e\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010g\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u001f\u0010F\u001a\u00060<j\u0002`E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010NR\u001b\u0010s\u001a\u00020o8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010m\u001a\u0004\bq\u0010rR\u001b\u0010x\u001a\u00020t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010m\u001a\u0004\bv\u0010w¨\u0006y"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/FlightsResultViewHolderFactory;", "Lcom/expedia/flights/shared/ViewHolderFactory;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;", "flightsPhraseStyleSource", "Lkotlin/Function1;", "", "Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;", "chromeTabsHelper", "Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "flightsDetailsFragmentDataHandler", "Lcom/expedia/flights/search/FlightsSearchHandler;", "flightsSearchHandler", "Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;", "flightsResultsTrackingProvider", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "customerNotificationTracking", "Lcom/expedia/flights/results/tracking/FlightStepIndicatorTracking;", "stepIndicatorTracking", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lcom/expedia/flights/results/trackPricesWidget/TrackPricesManager;", "manager", "Lkotlin/Function0;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightCustomerNotificationManager;", "flightCustomerNotificationManagerFactory", "Landroid/text/method/MovementMethod;", "linkMovementMethod", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "accessibilityProvider", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "onClickStateFlowProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;", "flightsSponsoredFlowProvider", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "egWebViewLauncher", "Ltj0/c0;", "rumTrackable", "Le52/e1;", "flightsLinkLauncher", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "deepLinkIntentFactory", "Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "dialogStateProvider", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "pageIdentityProvider", "<init>", "(Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;Lkotlin/jvm/functions/Function1;Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;Lcom/expedia/flights/search/FlightsSearchHandler;Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;Lcom/expedia/flights/results/tracking/FlightStepIndicatorTracking;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lcom/expedia/flights/results/trackPricesWidget/TrackPricesManager;Lkotlin/jvm/functions/Function0;Landroid/text/method/MovementMethod;Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/flights/results/common/ListingActionFlowProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Ltj0/c0;Le52/e1;Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsOneKeyLoyaltyViewHolder;", "createOneKeyLoyaltyViewHolder", "(Landroid/view/ViewGroup;)Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsOneKeyLoyaltyViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsManagedBannerViewHolder;", "createManagedBannerViewHolder", "(Landroid/view/ViewGroup;)Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsManagedBannerViewHolder;", "", "viewType", "create", "(Landroid/view/ViewGroup;I)Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "", "setFlightsNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "setLegNumber", "(I)V", "Landroidx/fragment/app/FragmentManager;", "fm", "setFragmentManager", "(Landroidx/fragment/app/FragmentManager;)V", "obtainVariantFaresOnFSR", "()I", "Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;", "Lkotlin/jvm/functions/Function1;", "Lcom/expedia/flights/details/FlightsDetailsFragmentDataHandler;", "Lcom/expedia/flights/search/FlightsSearchHandler;", "Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "Lcom/expedia/flights/results/tracking/FlightStepIndicatorTracking;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "Lcom/expedia/flights/results/trackPricesWidget/TrackPricesManager;", "Lkotlin/jvm/functions/Function0;", "Landroid/text/method/MovementMethod;", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "Ltj0/c0;", "Le52/e1;", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "flightsNavigationSource", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "", "legNumberSetter", "Ljava/lang/Number;", "legNumber$delegate", "Lkotlin/Lazy;", "getLegNumber", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "flightsResultsTracking$delegate", "getFlightsResultsTracking", "()Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "flightsResultsTracking", "Lcom/expedia/flights/results/sponsoredContent/SponsoredContentActionHandler;", "sponsoredContentActionHandler$delegate", "getSponsoredContentActionHandler", "()Lcom/expedia/flights/results/sponsoredContent/SponsoredContentActionHandler;", "sponsoredContentActionHandler", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsResultViewHolderFactory implements ViewHolderFactory<FlightsResultsViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private final AccessibilityProvider accessibilityProvider;

    @NotNull
    private final Function1<String, ChromeTabsHelper> chromeTabsHelper;

    @NotNull
    private final CustomerNotificationTracking customerNotificationTracking;

    @NotNull
    private final DeepLinkIntentFactory deepLinkIntentFactory;

    @NotNull
    private final FlightsDialogStateProvider dialogStateProvider;

    @NotNull
    private final EGWebViewLauncher egWebViewLauncher;

    @NotNull
    private final Function0<FlightCustomerNotificationManager> flightCustomerNotificationManagerFactory;

    @NotNull
    private final FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler;

    @NotNull
    private final InterfaceC24057e1 flightsLinkLauncher;
    private FlightsNavigationSource flightsNavigationSource;

    @NotNull
    private final FlightsStringStyleSource flightsPhraseStyleSource;

    /* renamed from: flightsResultsTracking$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightsResultsTracking;

    @NotNull
    private final FlightsResultsTrackingProvider flightsResultsTrackingProvider;

    @NotNull
    private final FlightsSearchHandler flightsSearchHandler;

    @NotNull
    private final FlightsSponsoredFlowProvider flightsSponsoredFlowProvider;
    private FragmentManager fragmentManager;

    /* renamed from: legNumber$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legNumber;
    private Number legNumberSetter;

    @NotNull
    private final MovementMethod linkMovementMethod;

    @NotNull
    private final TrackPricesManager manager;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;

    @NotNull
    private final ListingActionFlowProvider onClickStateFlowProvider;

    @NotNull
    private final FlightsPageIdentityProvider pageIdentityProvider;

    @NotNull
    private final InterfaceC72640c0 rumTrackable;

    @NotNull
    private final SignInLauncher signInLauncher;

    /* renamed from: sponsoredContentActionHandler$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sponsoredContentActionHandler;

    @NotNull
    private final FlightStepIndicatorTracking stepIndicatorTracking;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsResultViewHolderFactory(@NotNull FlightsStringStyleSource flightsPhraseStyleSource, @NotNull Function1<? super String, ChromeTabsHelper> chromeTabsHelper, @NotNull FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler, @NotNull FlightsSearchHandler flightsSearchHandler, @NotNull FlightsResultsTrackingProvider flightsResultsTrackingProvider, @NotNull CustomerNotificationTracking customerNotificationTracking, @NotNull FlightStepIndicatorTracking stepIndicatorTracking, @NotNull NamedDrawableFinder namedDrawableFinder, @NotNull TrackPricesManager manager, @NotNull Function0<FlightCustomerNotificationManager> flightCustomerNotificationManagerFactory, @NotNull MovementMethod linkMovementMethod, @NotNull AccessibilityProvider accessibilityProvider, @NotNull SignInLauncher signInLauncher, @NotNull ListingActionFlowProvider onClickStateFlowProvider, @NotNull TnLEvaluator tnLEvaluator, @NotNull FlightsSponsoredFlowProvider flightsSponsoredFlowProvider, @NotNull EGWebViewLauncher egWebViewLauncher, @NotNull InterfaceC72640c0 rumTrackable, @NotNull InterfaceC24057e1 flightsLinkLauncher, @NotNull DeepLinkIntentFactory deepLinkIntentFactory, @NotNull FlightsDialogStateProvider dialogStateProvider, @NotNull FlightsPageIdentityProvider pageIdentityProvider) {
        Intrinsics.checkNotNullParameter(flightsPhraseStyleSource, "flightsPhraseStyleSource");
        Intrinsics.checkNotNullParameter(chromeTabsHelper, "chromeTabsHelper");
        Intrinsics.checkNotNullParameter(flightsDetailsFragmentDataHandler, "flightsDetailsFragmentDataHandler");
        Intrinsics.checkNotNullParameter(flightsSearchHandler, "flightsSearchHandler");
        Intrinsics.checkNotNullParameter(flightsResultsTrackingProvider, "flightsResultsTrackingProvider");
        Intrinsics.checkNotNullParameter(customerNotificationTracking, "customerNotificationTracking");
        Intrinsics.checkNotNullParameter(stepIndicatorTracking, "stepIndicatorTracking");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(flightCustomerNotificationManagerFactory, "flightCustomerNotificationManagerFactory");
        Intrinsics.checkNotNullParameter(linkMovementMethod, "linkMovementMethod");
        Intrinsics.checkNotNullParameter(accessibilityProvider, "accessibilityProvider");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(onClickStateFlowProvider, "onClickStateFlowProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(flightsSponsoredFlowProvider, "flightsSponsoredFlowProvider");
        Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
        Intrinsics.checkNotNullParameter(rumTrackable, "rumTrackable");
        Intrinsics.checkNotNullParameter(flightsLinkLauncher, "flightsLinkLauncher");
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "deepLinkIntentFactory");
        Intrinsics.checkNotNullParameter(dialogStateProvider, "dialogStateProvider");
        Intrinsics.checkNotNullParameter(pageIdentityProvider, "pageIdentityProvider");
        this.flightsPhraseStyleSource = flightsPhraseStyleSource;
        this.chromeTabsHelper = chromeTabsHelper;
        this.flightsDetailsFragmentDataHandler = flightsDetailsFragmentDataHandler;
        this.flightsSearchHandler = flightsSearchHandler;
        this.flightsResultsTrackingProvider = flightsResultsTrackingProvider;
        this.customerNotificationTracking = customerNotificationTracking;
        this.stepIndicatorTracking = stepIndicatorTracking;
        this.namedDrawableFinder = namedDrawableFinder;
        this.manager = manager;
        this.flightCustomerNotificationManagerFactory = flightCustomerNotificationManagerFactory;
        this.linkMovementMethod = linkMovementMethod;
        this.accessibilityProvider = accessibilityProvider;
        this.signInLauncher = signInLauncher;
        this.onClickStateFlowProvider = onClickStateFlowProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.flightsSponsoredFlowProvider = flightsSponsoredFlowProvider;
        this.egWebViewLauncher = egWebViewLauncher;
        this.rumTrackable = rumTrackable;
        this.flightsLinkLauncher = flightsLinkLauncher;
        this.deepLinkIntentFactory = deepLinkIntentFactory;
        this.dialogStateProvider = dialogStateProvider;
        this.pageIdentityProvider = pageIdentityProvider;
        this.legNumber = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.recyclerView.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(FlightsResultViewHolderFactory.legNumber_delegate$lambda$0(this.f52204d));
            }
        });
        this.flightsResultsTracking = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.recyclerView.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsResultViewHolderFactory.flightsResultsTracking_delegate$lambda$1(this.f52205d);
            }
        });
        this.sponsoredContentActionHandler = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.recyclerView.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsResultViewHolderFactory.sponsoredContentActionHandler_delegate$lambda$2(this.f52206d);
            }
        });
    }

    private final FlightsResultsManagedBannerViewHolder createManagedBannerViewHolder(ViewGroup parent) {
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ManagedBannerView managedBannerView = new ManagedBannerView(context, null, new WeakReference(this.fragmentManager));
        ViewGroup.LayoutParams layoutParams = ((FragmentContainerView) managedBannerView.findViewById(C14424R.id.managed_banner_fragment)).getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        managedBannerView.setLayoutParams((FrameLayout.LayoutParams) layoutParams);
        return new FlightsResultsManagedBannerViewHolder(managedBannerView);
    }

    private final FlightsResultsOneKeyLoyaltyViewHolder createOneKeyLoyaltyViewHolder(ViewGroup parent) {
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        OneKeyLoyaltyView oneKeyLoyaltyView = new OneKeyLoyaltyView(context, null, new WeakReference(this.fragmentManager));
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_FLEX_GRID_OK_UNAUTH_GLOBAL, false, 2, null) || TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_REPOSITION_ONE_KEY_AUTH_USERS, false, 2, null) || this.flightsSearchHandler.isPackagesFlow(getLegNumber())) {
            ViewGroup.LayoutParams layoutParams = ((FragmentContainerView) oneKeyLoyaltyView.findViewById(C14424R.id.one_key_loyalty_fragment)).getLayoutParams();
            Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.bottomMargin = parent.getResources().getDimensionPixelSize(C18515R.dimen.spacing__2x);
            oneKeyLoyaltyView.setLayoutParams(layoutParams2);
        }
        return new FlightsResultsOneKeyLoyaltyViewHolder(oneKeyLoyaltyView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightsResultsTracking flightsResultsTracking_delegate$lambda$1(FlightsResultViewHolderFactory flightsResultViewHolderFactory) {
        return flightsResultViewHolderFactory.flightsResultsTrackingProvider.provide(flightsResultViewHolderFactory.getLegNumber());
    }

    private final FlightsResultsTracking getFlightsResultsTracking() {
        return (FlightsResultsTracking) this.flightsResultsTracking.getValue();
    }

    private final int getLegNumber() {
        return ((Number) this.legNumber.getValue()).intValue();
    }

    private final SponsoredContentActionHandler getSponsoredContentActionHandler() {
        return (SponsoredContentActionHandler) this.sponsoredContentActionHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int legNumber_delegate$lambda$0(FlightsResultViewHolderFactory flightsResultViewHolderFactory) {
        Number number = flightsResultViewHolderFactory.legNumberSetter;
        if (number == null) {
            Intrinsics.m123828w("legNumberSetter");
            number = null;
        }
        return number.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SponsoredContentActionHandler sponsoredContentActionHandler_delegate$lambda$2(FlightsResultViewHolderFactory flightsResultViewHolderFactory) {
        return new SponsoredContentActionHandler(flightsResultViewHolderFactory.onClickStateFlowProvider, flightsResultViewHolderFactory.getFlightsResultsTracking(), flightsResultViewHolderFactory.flightsSponsoredFlowProvider);
    }

    public final int obtainVariantFaresOnFSR() {
        if (this.flightsSearchHandler.isPackagesFlow(getLegNumber())) {
            return 0;
        }
        return this.flightsSearchHandler.getFaresOnFSRExperimentBucketValue();
    }

    @Override // com.expedia.flights.shared.ViewHolderFactory
    public void setFlightsNavigationSource(@NotNull FlightsNavigationSource navigationSource) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        this.flightsNavigationSource = navigationSource;
    }

    public final void setFragmentManager(FragmentManager fm4) {
        this.fragmentManager = fm4;
    }

    @Override // com.expedia.flights.shared.ViewHolderFactory
    public void setLegNumber(int legNumber) {
        this.legNumberSetter = Integer.valueOf(legNumber);
    }

    @Override // com.expedia.flights.shared.ViewHolderFactory
    @NotNull
    public FlightsResultsViewHolder create(@NotNull ViewGroup parent, int viewType) {
        FlightsNavigationSource flightsNavigationSource;
        FlightsNavigationSource flightsNavigationSource2;
        FlightsNavigationSource flightsNavigationSource3;
        FlightsNavigationSource flightsNavigationSource4;
        FlightsNavigationSource flightsNavigationSource5;
        FlightsNavigationSource flightsNavigationSource6;
        Intrinsics.checkNotNullParameter(parent, "parent");
        UISPrimeData.PageIdentity resultsPageIdentity = this.pageIdentityProvider.getResultsPageIdentity(getLegNumber());
        if (viewType == FlightsResultsViewTypes.OneKeyLoyaltyCard.ordinal()) {
            return createOneKeyLoyaltyViewHolder(parent);
        }
        if (viewType == FlightsResultsViewTypes.ManagedBanner.ordinal()) {
            return createManagedBannerViewHolder(parent);
        }
        if (viewType == FlightsResultsViewTypes.PriceInsightsCard.ordinal()) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new FlightsResultsPriceInsightsViewHolder(new PriceInsightsSummaryView(context, new WeakReference(this.fragmentManager), null));
        }
        if (viewType == FlightsResultsViewTypes.FlexSearch.ordinal()) {
            if (this.fragmentManager == null) {
                throw new RuntimeException("Fragment Manger not initialised");
            }
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            FragmentManager fragmentManager = this.fragmentManager;
            Intrinsics.m123812g(fragmentManager);
            FlightsNavigationSource flightsNavigationSource7 = this.flightsNavigationSource;
            if (flightsNavigationSource7 == null) {
                Intrinsics.m123828w("flightsNavigationSource");
                flightsNavigationSource7 = null;
            }
            return new FlightsFlexSearchViewHolder(new FlightsFlexSearchComponentView(context2, fragmentManager, flightsNavigationSource7.getFragmentArguments(), null));
        }
        if (viewType == FlightsResultsViewTypes.CustomerNotification.ordinal()) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C14424R.layout.flights_customer_notification_card, parent, false);
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.android.design.component.UDSBanner");
            FlightsCustomerNotificationViewHolder flightsCustomerNotificationViewHolder = new FlightsCustomerNotificationViewHolder((UDSBanner) viewInflate, this.chromeTabsHelper, this.customerNotificationTracking, resultsPageIdentity);
            flightsCustomerNotificationViewHolder.setManager(this.flightCustomerNotificationManagerFactory.invoke());
            return flightsCustomerNotificationViewHolder;
        }
        if (viewType == FlightsResultsViewTypes.Banner.ordinal()) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(C14424R.layout.flights_results_banner_card, parent, false);
            Intrinsics.m123813h(viewInflate2, "null cannot be cast to non-null type com.expedia.android.design.component.UDSBanner");
            return new FlightsResultsBannerViewHolder((UDSBanner) viewInflate2, this.namedDrawableFinder);
        }
        if (viewType == FlightsResultsViewTypes.StepIndicator.ordinal()) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(C14424R.layout.fights_results_step_indicator, parent, false);
            Intrinsics.m123813h(viewInflate3, "null cannot be cast to non-null type android.widget.FrameLayout");
            FrameLayout frameLayout = (FrameLayout) viewInflate3;
            FlightsNavigationSource flightsNavigationSource8 = this.flightsNavigationSource;
            if (flightsNavigationSource8 == null) {
                Intrinsics.m123828w("flightsNavigationSource");
                flightsNavigationSource6 = null;
            } else {
                flightsNavigationSource6 = flightsNavigationSource8;
            }
            return new FlightsResultsStepIndicatorViewHolder(frameLayout, flightsNavigationSource6, this.flightsSearchHandler, this.stepIndicatorTracking, this.namedDrawableFinder, resultsPageIdentity);
        }
        if (viewType == FlightsResultsViewTypes.KlarnaBanner.ordinal()) {
            View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(C9494R.layout.klarna_banner, parent, false);
            Intrinsics.m123813h(viewInflate4, "null cannot be cast to non-null type android.widget.LinearLayout");
            return new FlightsResultsKlarnaViewHolder((LinearLayout) viewInflate4, this.flightsSearchHandler, getLegNumber());
        }
        if (viewType == FlightsResultsViewTypes.ResultSubTitle.ordinal()) {
            View viewInflate5 = LayoutInflater.from(parent.getContext()).inflate(C14424R.layout.flights_result_sub_title, parent, false);
            Intrinsics.m123812g(viewInflate5);
            return new FlightsResultsSubTitleViewHolder(viewInflate5, this.flightsPhraseStyleSource, this.chromeTabsHelper, this.linkMovementMethod, false);
        }
        if (viewType == FlightsResultsViewTypes.NearbyAirportsCard.ordinal()) {
            Context context3 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            ComposeView composeView = new ComposeView(context3, null, 0, 6, null);
            FlightsNavigationSource flightsNavigationSource9 = this.flightsNavigationSource;
            if (flightsNavigationSource9 == null) {
                Intrinsics.m123828w("flightsNavigationSource");
                flightsNavigationSource5 = null;
            } else {
                flightsNavigationSource5 = flightsNavigationSource9;
            }
            return new FlightsNearbyAirportsCardViewHolder(composeView, flightsNavigationSource5, this.flightsSearchHandler, getFlightsResultsTracking());
        }
        if (viewType == FlightsResultsViewTypes.ListingMessage.ordinal()) {
            View viewInflate6 = LayoutInflater.from(parent.getContext()).inflate(C14424R.layout.listing_banner_messaging_card, parent, false);
            Intrinsics.m123813h(viewInflate6, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
            Context context4 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            return new FlightsListingMessageViewHolder((ComposeView) viewInflate6, context4, this.signInLauncher, getFlightsResultsTracking());
        }
        if (viewType == FlightsResultsViewTypes.CarryOverFilter.ordinal()) {
            View viewInflate7 = LayoutInflater.from(parent.getContext()).inflate(C14424R.layout.flights_results_carry_over_filter_card, parent, false);
            Intrinsics.m123813h(viewInflate7, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
            ComposeView composeView2 = (ComposeView) viewInflate7;
            FlightsSearchHandler flightsSearchHandler = this.flightsSearchHandler;
            FlightsNavigationSource flightsNavigationSource10 = this.flightsNavigationSource;
            if (flightsNavigationSource10 == null) {
                Intrinsics.m123828w("flightsNavigationSource");
                flightsNavigationSource4 = null;
            } else {
                flightsNavigationSource4 = flightsNavigationSource10;
            }
            return new FlightsCarryOverFilterViewHolder(composeView2, flightsSearchHandler, flightsNavigationSource4, getLegNumber(), getFlightsResultsTracking());
        }
        if (viewType == FlightsResultsViewTypes.QuickFilter.ordinal()) {
            View viewInflate8 = LayoutInflater.from(parent.getContext()).inflate(C14424R.layout.flights_quick_filters_compose_view, parent, false);
            Intrinsics.m123813h(viewInflate8, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
            return new FlightsResultsQuickFiltersViewHolder((ComposeView) viewInflate8);
        }
        if (viewType == FlightsResultsViewTypes.ResultListing.ordinal() || viewType == FlightsResultsViewTypes.SponsoredResultListing.ordinal()) {
            View viewInflate9 = LayoutInflater.from(parent.getContext()).inflate(C14424R.layout.flights_result_card, parent, false);
            int iObtainVariantFaresOnFSR = obtainVariantFaresOnFSR();
            Intrinsics.m123812g(viewInflate9);
            FlightsSponsoredFlowProvider flightsSponsoredFlowProvider = this.flightsSponsoredFlowProvider;
            SponsoredContentActionHandler sponsoredContentActionHandler = getSponsoredContentActionHandler();
            FlightsNavigationSource flightsNavigationSource11 = this.flightsNavigationSource;
            if (flightsNavigationSource11 == null) {
                Intrinsics.m123828w("flightsNavigationSource");
                flightsNavigationSource = null;
            } else {
                flightsNavigationSource = flightsNavigationSource11;
            }
            return new FlightsResultsListingViewHolder(viewInflate9, flightsSponsoredFlowProvider, sponsoredContentActionHandler, flightsNavigationSource, this.flightsPhraseStyleSource, this.flightsDetailsFragmentDataHandler, getFlightsResultsTracking(), getLegNumber(), this.flightsSearchHandler, this.accessibilityProvider, this.onClickStateFlowProvider, this.tnLEvaluator, iObtainVariantFaresOnFSR, this.dialogStateProvider.getDialogState(), this.flightsLinkLauncher, this.flightsSearchHandler.isPackagesFlow(getLegNumber()), null, 65536, null);
        }
        if (viewType == FlightsResultsViewTypes.PackageCrossSellCard.ordinal()) {
            View viewInflate10 = LayoutInflater.from(parent.getContext()).inflate(C14424R.layout.package_cross_sell_banner, parent, false);
            Intrinsics.m123813h(viewInflate10, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
            return new PackageCrossSellBannerViewHolder((ComposeView) viewInflate10, getFlightsResultsTracking(), this.deepLinkIntentFactory);
        }
        if (viewType == FlightsResultsViewTypes.ResultPageTitle.ordinal()) {
            View viewInflate11 = LayoutInflater.from(parent.getContext()).inflate(C14424R.layout.flights_result_title, parent, false);
            Intrinsics.m123812g(viewInflate11);
            return new FlightsResultsTitleViewHolder(viewInflate11);
        }
        if (viewType == FlightsResultsViewTypes.BargainFare.ordinal()) {
            View viewInflate12 = LayoutInflater.from(parent.getContext()).inflate(C14424R.layout.bargain_fare_card, parent, false);
            boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_PRICE_LOCKUP, false, 2, null);
            Intrinsics.m123812g(viewInflate12);
            View viewFindViewById = viewInflate12.findViewById(C14424R.id.bargainFareHeading);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            View viewFindViewById2 = viewInflate12.findViewById(C14424R.id.bargainFareDesc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            TextView textView2 = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate12.findViewById(C14424R.id.bargainFarePriceImportant);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            UDSPriceLockup uDSPriceLockup = (UDSPriceLockup) viewFindViewById3;
            View viewFindViewById4 = viewInflate12.findViewById(C14424R.id.bargainFarePriceStandard);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            TextView textView3 = (TextView) viewFindViewById4;
            FlightsResultsTracking flightsResultsTracking = getFlightsResultsTracking();
            FlightsNavigationSource flightsNavigationSource12 = this.flightsNavigationSource;
            if (flightsNavigationSource12 == null) {
                Intrinsics.m123828w("flightsNavigationSource");
                flightsNavigationSource3 = null;
            } else {
                flightsNavigationSource3 = flightsNavigationSource12;
            }
            return new FlightsBargainFareListingViewHolder(viewInflate12, textView, textView2, uDSPriceLockup, textView3, flightsResultsTracking, flightsNavigationSource3, this.flightsDetailsFragmentDataHandler, this.accessibilityProvider, this.onClickStateFlowProvider, obtainVariantFaresOnFSR(), zIsVariant$default, this.flightsLinkLauncher, this.tnLEvaluator);
        }
        if (viewType == FlightsResultsViewTypes.PriceAlert.ordinal()) {
            Context context5 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            return new TrackPricesViewHolder(new TrackPricesWidget(context5, null), this.manager);
        }
        if (viewType == FlightsResultsViewTypes.LoadingSpinner.ordinal()) {
            View viewInflate13 = LayoutInflater.from(parent.getContext()).inflate(C14424R.layout.flights_results_loading_spinner_widget, parent, false);
            Intrinsics.m123812g(viewInflate13);
            return new FlightsResultsLoadingSpinnerViewHolder(viewInflate13);
        }
        if (viewType == FlightsResultsViewTypes.BookingServicingCard.ordinal()) {
            Context context6 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            ComposeView composeView3 = new ComposeView(context6, null, 0, 6, null);
            String obid = this.flightsSearchHandler.getObid();
            FlightsNavigationSource flightsNavigationSource13 = this.flightsNavigationSource;
            if (flightsNavigationSource13 == null) {
                Intrinsics.m123828w("flightsNavigationSource");
                flightsNavigationSource2 = null;
            } else {
                flightsNavigationSource2 = flightsNavigationSource13;
            }
            return new FlightsBookingServicingCardViewHolder(composeView3, obid, flightsNavigationSource2, getFlightsResultsTracking());
        }
        if (viewType == FlightsResultsViewTypes.ResultSubTitleReducedSize.ordinal()) {
            View viewInflate14 = LayoutInflater.from(parent.getContext()).inflate(C14424R.layout.flights_result_sub_title, parent, false);
            Intrinsics.m123812g(viewInflate14);
            return new FlightsResultsSubTitleViewHolder(viewInflate14, this.flightsPhraseStyleSource, this.chromeTabsHelper, this.linkMovementMethod, true);
        }
        if (viewType == FlightsResultsViewTypes.InsurtechPrimingCard.ordinal()) {
            Context context7 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            return new FlightsResultsInsurtechPrimingCardViewHolder(new ComposeView(context7, null, 0, 6, null), parent);
        }
        if (viewType == FlightsResultsViewTypes.FlightsBRLSponsoredContent.ordinal()) {
            Context context8 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
            return new FlightsBRLAdViewHolder(new ComposeView(context8, null, 0, 6, null), this.egWebViewLauncher, this.rumTrackable, this.flightsSponsoredFlowProvider);
        }
        if (viewType != FlightsResultsViewTypes.FlightsHeaderListing.ordinal()) {
            throw new RuntimeException("ViewType not supported/recognised");
        }
        Context context9 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
        return new FlightsHeaderListingViewHolder(new ComposeView(context9, null, 0, 6, null));
    }
}
