package com.expedia.flights.results.dagger;

import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapterImpl;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.services.NotificationSpinnerService;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.network.codeShare.dataSource.CodeShareCacheDataSource;
import com.expedia.flights.network.codeShare.dataSource.CodeShareCacheDataSourceImpl;
import com.expedia.flights.network.codeShare.domain.CodeShareFlightsSearchUseCase;
import com.expedia.flights.network.search.builder.FlightsSearchParamsBuilder;
import com.expedia.flights.network.search.builder.SearchQueryParamsBuilder;
import com.expedia.flights.network.search.builder.SearchQueryParamsBuilderType;
import com.expedia.flights.results.common.ListingActionFlowProvider;
import com.expedia.flights.results.common.ListingClickedFlowProviderImpl;
import com.expedia.flights.results.dagger.FlightsResultModule;
import com.expedia.flights.results.detailsAndFares.DetailsAndFaresResultsVM;
import com.expedia.flights.results.flexSearch.domain.FlexSearchQueryProvider;
import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchQueryProviderImpl;
import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchUseCase;
import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchUseCaseImpl;
import com.expedia.flights.results.recyclerView.FlightsResultViewHolderFactory;
import com.expedia.flights.results.recyclerView.FlightsResultsAdapterManager;
import com.expedia.flights.results.recyclerView.FlightsResultsAdapterManagerImpl;
import com.expedia.flights.results.recyclerView.viewHolders.FlightCustomerNotificationManager;
import com.expedia.flights.results.sponsoredContent.FlightsSponsoredFlowProvider;
import com.expedia.flights.results.sponsoredContent.SponsoredContentContextMapper;
import com.expedia.flights.results.sponsoredContent.SponsoredContentContextMapperImpl;
import com.expedia.flights.results.sponsoredContent.SponsoredContentViewModel;
import com.expedia.flights.results.sponsoredContent.SponsoredContentViewModelImpl;
import com.expedia.flights.results.sponsoredContent.domain.FlightsBRLResultsUseCase;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTracking;
import com.expedia.flights.results.sponsoredContent.tracking.InterstitialAdTrackingImpl;
import com.expedia.flights.results.trackPricesWidget.TrackPricesManager;
import com.expedia.flights.results.trackPricesWidget.tracking.FlightsPriceAlertTracking;
import com.expedia.flights.results.tracking.FlightStepIndicatorTracking;
import com.expedia.flights.results.tracking.FlightStepIndicatorTrackingImpl;
import com.expedia.flights.results.tracking.FlightsResultsTrackingProvider;
import com.expedia.flights.results.tracking.FlightsResultsTrackingProviderImpl;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.accessibility.ViewType;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTracking;
import com.expedia.flights.shared.customerNotifications.tracking.CustomerNotificationTrackingImpl;
import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import com.expedia.flights.shared.launchers.FlightsLinkLauncherImpl;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.styling.FlightsBadgeStyleSource;
import com.expedia.flights.shared.styling.FlightsBadgeStyleSourceProvider;
import com.expedia.flights.shared.styling.FlightsStringStyleSource;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expedia.flights.shared.tracking.FlightsPageNameProviderImpl;
import com.expedia.flights.shared.tracking.MergeTraces;
import com.expedia.flights.shared.tracking.MergeTracesImpl;
import com.expedia.flights.shared.tracking.PageNameProvider;
import com.expedia.flights.shared.tracking.ResultsExtensionProviderImpl;
import com.google.gson.C19427e;
import e52.C24080m0;
import e52.InterfaceC24057e1;
import k23.C38631d;
import kotlin.Metadata;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.NotificationOptionalContextInput;
import org.jetbrains.annotations.NotNull;
import p026ap.FlightsFlexibleDiscoverySearchQuery;
import p760y0.SnapshotStateMap;
import tj0.InterfaceC72640c0;
import vt3.C78331a;
import xv3.AbstractC84087k0;
import xv3.C84060e1;

/* compiled from: FlightsResultModule.kt */
@Metadata(m122959d1 = {"\u0000Ê\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016JÉ\u0001\u0010A\u001a\u00020@2\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>H\u0007¢\u0006\u0004\bA\u0010BJ\u000f\u0010D\u001a\u00020CH\u0007¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\u001f2\u0006\u0010G\u001a\u00020FH\u0007¢\u0006\u0004\bH\u0010IJ\u000f\u0010K\u001a\u00020JH\u0007¢\u0006\u0004\bK\u0010LJ_\u0010W\u001a\u00020V2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010M\u001a\u00020\u001d2\u0006\u0010O\u001a\u00020N2\u0006\u0010Q\u001a\u00020P2\u0006\u00101\u001a\u0002002\u000e\b\u0001\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\f2\u0006\u0010?\u001a\u00020>2\u0006\u0010U\u001a\u00020TH\u0007¢\u0006\u0004\bW\u0010XJ\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0[2\u0006\u0010Z\u001a\u00020YH\u0007¢\u0006\u0004\b]\u0010^J'\u0010a\u001a\u00020%2\u0006\u0010M\u001a\u00020\u001d2\u0006\u0010O\u001a\u00020N2\u0006\u0010`\u001a\u00020_H\u0007¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020(H\u0007¢\u0006\u0004\bc\u0010dJ\u0017\u0010f\u001a\u00020!2\u0006\u0010G\u001a\u00020eH\u0007¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020#2\u0006\u0010G\u001a\u00020hH\u0007¢\u0006\u0004\bi\u0010jJ\u0017\u0010m\u001a\u00020l2\u0006\u0010G\u001a\u00020kH\u0007¢\u0006\u0004\bm\u0010nJ\u0017\u0010p\u001a\u00020_2\u0006\u0010G\u001a\u00020oH\u0007¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020*H\u0007¢\u0006\u0004\br\u0010sJ\u0017\u0010w\u001a\u00020v2\u0006\u0010u\u001a\u00020tH\u0007¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020<H\u0007¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020.H\u0007¢\u0006\u0004\b{\u0010|J\u000f\u0010}\u001a\u000202H\u0007¢\u0006\u0004\b}\u0010~J\u001a\u0010\u0080\u0001\u001a\u0002082\u0006\u0010G\u001a\u00020\u007fH\u0007¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001JC\u0010\u0089\u0001\u001a\u00030\u0088\u00012\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u00101\u001a\u0002002\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\n\b\u0001\u0010\u0085\u0001\u001a\u00030\u0084\u00012\b\u0010\u0087\u0001\u001a\u00030\u0086\u0001H\u0007¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001c\u0010\u008f\u0001\u001a\u00030\u008c\u00012\u0007\u0010G\u001a\u00030\u008b\u0001H\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0013\u0010\u0093\u0001\u001a\u00030\u0090\u0001H\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J8\u0010\u009c\u0001\u001a\u00030\u0099\u00012\b\u0010\u0095\u0001\u001a\u00030\u0094\u00012\u0007\u0010\u0096\u0001\u001a\u00020>2\b\u0010\u0098\u0001\u001a\u00030\u0097\u00012\u0006\u0010`\u001a\u00020_H\u0001¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001Jq\u0010«\u0001\u001a\u00030¨\u00012\b\u0010\u009d\u0001\u001a\u00030\u0090\u00012\b\u0010\u009f\u0001\u001a\u00030\u009e\u00012\b\u0010¡\u0001\u001a\u00030 \u00012\b\u0010¢\u0001\u001a\u00030\u008c\u00012\b\u0010£\u0001\u001a\u00030\u0099\u00012\b\u0010¥\u0001\u001a\u00030¤\u00012\b\u0010§\u0001\u001a\u00030¦\u00012\u0006\u0010 \u001a\u00020\u001f2\u0006\u00101\u001a\u0002002\u0006\u00107\u001a\u000206H\u0001¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u0013\u0010\u00ad\u0001\u001a\u00030¬\u0001H\u0007¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u0013\u0010°\u0001\u001a\u00030¯\u0001H\u0007¢\u0006\u0006\b°\u0001\u0010±\u0001¨\u0006²\u0001"}, m122960d2 = {"Lcom/expedia/flights/results/dagger/FlightsResultModule;", "", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "provideFlightsStepIndicatorAdapter", "(Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "Lcom/expedia/flights/shared/styling/FlightsBadgeStyleSource;", "provideFlightsBadgeStyleSource", "()Lcom/expedia/flights/shared/styling/FlightsBadgeStyleSource;", "Lvt3/a;", "Lmd0/ef2;", "notificationOptionalContextSubject", "Lcom/expedia/bookings/services/NotificationSpinnerService;", "notificationSpinnerService", "Lcom/google/gson/e;", "gson", "Lkotlin/Function0;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightCustomerNotificationManager;", "provideFlightCustomerNotificationViewModelFactory", "(Lvt3/a;Lcom/expedia/bookings/services/NotificationSpinnerService;Lcom/google/gson/e;)Lkotlin/jvm/functions/Function0;", "Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;", "flightsStringStyleSource", "Lkotlin/Function1;", "", "Lcom/expedia/bookings/androidcommon/utils/chromestab/ChromeTabsHelper;", "chromeTabsHelper", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "flightsSharedViewModel", "Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;", "flightsResultsTrackingProvider", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "customerNotificationTracking", "Lcom/expedia/flights/results/tracking/FlightStepIndicatorTracking;", "stepIndicatorTracking", "Lcom/expedia/flights/results/trackPricesWidget/TrackPricesManager;", "manager", "flightCustomerNotificationManagerFactory", "Landroid/text/method/MovementMethod;", "linkMovementMethod", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "accessibilityProvider", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "listingClickedSharedFlow", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;", "flightsSponsoredFlowProvider", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "egWebViewLauncher", "Ltj0/c0;", "rumTrackable", "Le52/e1;", "flightsLinkLauncher", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "deepLinkIntentFactory", "Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "flightsDialogStateProvider", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "pageIdentityProvider", "Lcom/expedia/flights/results/recyclerView/FlightsResultViewHolderFactory;", "provideFlightsResultViewHolderFactory", "(Lcom/expedia/flights/shared/styling/FlightsStringStyleSource;Lkotlin/jvm/functions/Function1;Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;Lcom/expedia/flights/results/tracking/FlightStepIndicatorTracking;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lcom/expedia/flights/results/trackPricesWidget/TrackPricesManager;Lkotlin/jvm/functions/Function0;Landroid/text/method/MovementMethod;Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/flights/results/common/ListingActionFlowProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Ltj0/c0;Le52/e1;Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;)Lcom/expedia/flights/results/recyclerView/FlightsResultViewHolderFactory;", "Lk23/d;", "provideProgressBarAnimator", "()Lk23/d;", "Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProviderImpl;", "impl", "provideFlightsResultsTracking", "(Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProviderImpl;)Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "providePageUsableData", "()Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "sharedViewModel", "Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;", "priceAlertTracking", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "", "upsellSliceMonitor", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/flights/results/recyclerView/FlightsResultsAdapterManager;", "provideFlightsResultsAdapterViewModel", "(Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/tnl/TnLEvaluator;Lvt3/a;Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;)Lcom/expedia/flights/results/recyclerView/FlightsResultsAdapterManager;", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchQueryProviderImpl;", "flightsFlexSearchQueryProviderImpl", "Lcom/expedia/flights/results/flexSearch/domain/FlexSearchQueryProvider;", "Lap/a;", "provideFlexSearchQueryProvider", "(Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchQueryProviderImpl;)Lcom/expedia/flights/results/flexSearch/domain/FlexSearchQueryProvider;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "provideTrackPricesViewModel", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;Lcom/expedia/flights/results/trackPricesWidget/tracking/FlightsPriceAlertTracking;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)Lcom/expedia/flights/results/trackPricesWidget/TrackPricesManager;", "provideLinkMovementMethod", "()Landroid/text/method/MovementMethod;", "Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTrackingImpl;", "provideCustomerNotificationTracking", "(Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTrackingImpl;)Lcom/expedia/flights/shared/customerNotifications/tracking/CustomerNotificationTracking;", "Lcom/expedia/flights/results/tracking/FlightStepIndicatorTrackingImpl;", "provideFlightsStepIndicatorTracking", "(Lcom/expedia/flights/results/tracking/FlightStepIndicatorTrackingImpl;)Lcom/expedia/flights/results/tracking/FlightStepIndicatorTracking;", "Lcom/expedia/flights/shared/tracking/MergeTracesImpl;", "Lcom/expedia/flights/shared/tracking/MergeTraces;", "provideMergeTraces", "(Lcom/expedia/flights/shared/tracking/MergeTracesImpl;)Lcom/expedia/flights/shared/tracking/MergeTraces;", "Lcom/expedia/flights/shared/tracking/ResultsExtensionProviderImpl;", "provideExtensionProvider", "(Lcom/expedia/flights/shared/tracking/ResultsExtensionProviderImpl;)Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "provideAccessibilityProvider", "()Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchUseCaseImpl;", "flightsFlexSearchUseCaseImpl", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchUseCase;", "provideFlightsFlexSearchUseCase", "(Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchUseCaseImpl;)Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchUseCase;", "provideDialogStateProvider", "()Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "providesListingClickedFlowProvider", "()Lcom/expedia/flights/results/common/ListingActionFlowProvider;", "providesFlightsBRLClickedFlowProvider", "()Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;", "Lcom/expedia/flights/shared/launchers/FlightsLinkLauncherImpl;", "provideFlightsLinkLauncher", "(Lcom/expedia/flights/shared/launchers/FlightsLinkLauncherImpl;)Le52/e1;", "Lcom/expedia/flights/network/codeShare/domain/CodeShareFlightsSearchUseCase;", "codeShareFlightsSearchUseCase", "Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "searchQueryBuilder", "Lcom/expedia/bookings/services/NonFatalLogger;", "logger", "Lcom/expedia/flights/results/detailsAndFares/DetailsAndFaresResultsVM;", "provideDetailsAndFaresResultsVM", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/flights/network/codeShare/domain/CodeShareFlightsSearchUseCase;Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;Lcom/expedia/bookings/services/NonFatalLogger;)Lcom/expedia/flights/results/detailsAndFares/DetailsAndFaresResultsVM;", "Lcom/expedia/flights/shared/tracking/FlightsPageNameProviderImpl;", "Lcom/expedia/flights/shared/tracking/PageNameProvider;", "provideResultsPageNameProvider$flights_release", "(Lcom/expedia/flights/shared/tracking/FlightsPageNameProviderImpl;)Lcom/expedia/flights/shared/tracking/PageNameProvider;", "provideResultsPageNameProvider", "Lcom/expedia/flights/results/sponsoredContent/SponsoredContentContextMapper;", "provideSponsoredContentContextMapper$flights_release", "()Lcom/expedia/flights/results/sponsoredContent/SponsoredContentContextMapper;", "provideSponsoredContentContextMapper", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "flightsPageIdentityProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/flights/results/sponsoredContent/tracking/InterstitialAdTracking;", "provideInterstitialAdTracking$flights_release", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;)Lcom/expedia/flights/results/sponsoredContent/tracking/InterstitialAdTracking;", "provideInterstitialAdTracking", "sponsoredContentContextMapper", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "mesoEventCollectorDataSource", "pageNameProvider", "interstitialAdTracking", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/flights/results/sponsoredContent/domain/FlightsBRLResultsUseCase;", "flightsBRLResultsUseCase", "Lcom/expedia/flights/results/sponsoredContent/SponsoredContentViewModel;", "provideSponsoredContentViewModel$flights_release", "(Lcom/expedia/flights/results/sponsoredContent/SponsoredContentContextMapper;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;Lcom/expedia/flights/shared/tracking/PageNameProvider;Lcom/expedia/flights/results/sponsoredContent/tracking/InterstitialAdTracking;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/flights/results/sponsoredContent/domain/FlightsBRLResultsUseCase;Lcom/expedia/flights/results/tracking/FlightsResultsTrackingProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;Ltj0/c0;)Lcom/expedia/flights/results/sponsoredContent/SponsoredContentViewModel;", "provideSponsoredContentViewModel", "Lxv3/k0;", "provideIoCoroutineDispatcher", "()Lxv3/k0;", "Lcom/expedia/flights/network/codeShare/dataSource/CodeShareCacheDataSource;", "providesCodeShareCacheDataSourceImpl", "()Lcom/expedia/flights/network/codeShare/dataSource/CodeShareCacheDataSource;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsResultModule {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightCustomerNotificationManager provideFlightCustomerNotificationViewModelFactory$lambda$0(C78331a c78331a, NotificationSpinnerService notificationSpinnerService, C19427e c19427e) {
        return new FlightCustomerNotificationManager(c78331a, notificationSpinnerService, c19427e);
    }

    @FlightsResultScope
    @NotNull
    public final AccessibilityProvider provideAccessibilityProvider() {
        return new AccessibilityProvider() { // from class: com.expedia.flights.results.dagger.FlightsResultModule.provideAccessibilityProvider.1
            private ViewType lastItemFocused;

            @Override // com.expedia.flights.shared.accessibility.AccessibilityProvider
            public ViewType getLastItemFocused() {
                return this.lastItemFocused;
            }

            @Override // com.expedia.flights.shared.accessibility.AccessibilityProvider
            public void setLastItemFocused(ViewType viewType) {
                this.lastItemFocused = viewType;
            }
        };
    }

    @FlightsResultScope
    @NotNull
    public final CustomerNotificationTracking provideCustomerNotificationTracking(@NotNull CustomerNotificationTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsResultScope
    @NotNull
    public final DetailsAndFaresResultsVM provideDetailsAndFaresResultsVM(@NotNull FlightsSharedViewModel flightsSharedViewModel, @NotNull TnLEvaluator tnLEvaluator, @NotNull CodeShareFlightsSearchUseCase codeShareFlightsSearchUseCase, @FlightsSearchParamsBuilder(searchQueryParamsBuilder = SearchQueryParamsBuilderType.CodeShare) @NotNull SearchQueryParamsBuilder searchQueryBuilder, @NotNull NonFatalLogger logger) {
        Intrinsics.checkNotNullParameter(flightsSharedViewModel, "flightsSharedViewModel");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(codeShareFlightsSearchUseCase, "codeShareFlightsSearchUseCase");
        Intrinsics.checkNotNullParameter(searchQueryBuilder, "searchQueryBuilder");
        Intrinsics.checkNotNullParameter(logger, "logger");
        return new DetailsAndFaresResultsVM(flightsSharedViewModel, tnLEvaluator, codeShareFlightsSearchUseCase, searchQueryBuilder, logger);
    }

    @FlightsResultScope
    @NotNull
    public final FlightsDialogStateProvider provideDialogStateProvider() {
        return new FlightsDialogStateProvider() { // from class: com.expedia.flights.results.dagger.FlightsResultModule.provideDialogStateProvider.1
            private final SnapshotStateMap<String, Boolean> dialogState = C24080m0.f85030a.m70969b();

            @Override // com.expedia.flights.shared.dialogState.FlightsDialogStateProvider
            public SnapshotStateMap<String, Boolean> getDialogState() {
                return this.dialogState;
            }
        };
    }

    @FlightsResultScope
    @NotNull
    public final ExtensionProvider provideExtensionProvider(@NotNull ResultsExtensionProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsResultScope
    @NotNull
    public final FlexSearchQueryProvider<FlightsFlexibleDiscoverySearchQuery> provideFlexSearchQueryProvider(@NotNull FlightsFlexSearchQueryProviderImpl flightsFlexSearchQueryProviderImpl) {
        Intrinsics.checkNotNullParameter(flightsFlexSearchQueryProviderImpl, "flightsFlexSearchQueryProviderImpl");
        return flightsFlexSearchQueryProviderImpl;
    }

    @FlightsResultScope
    @NotNull
    public final Function0<FlightCustomerNotificationManager> provideFlightCustomerNotificationViewModelFactory(@NotNull final C78331a<NotificationOptionalContextInput> notificationOptionalContextSubject, @NotNull final NotificationSpinnerService notificationSpinnerService, @NotNull final C19427e gson) {
        Intrinsics.checkNotNullParameter(notificationOptionalContextSubject, "notificationOptionalContextSubject");
        Intrinsics.checkNotNullParameter(notificationSpinnerService, "notificationSpinnerService");
        Intrinsics.checkNotNullParameter(gson, "gson");
        return new Function0() { // from class: l73.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsResultModule.provideFlightCustomerNotificationViewModelFactory$lambda$0(notificationOptionalContextSubject, notificationSpinnerService, gson);
            }
        };
    }

    @FlightsResultScope
    @NotNull
    public final FlightsBadgeStyleSource provideFlightsBadgeStyleSource() {
        return new FlightsBadgeStyleSourceProvider();
    }

    @FlightsResultScope
    @NotNull
    public final FlightsFlexSearchUseCase provideFlightsFlexSearchUseCase(@NotNull FlightsFlexSearchUseCaseImpl flightsFlexSearchUseCaseImpl) {
        Intrinsics.checkNotNullParameter(flightsFlexSearchUseCaseImpl, "flightsFlexSearchUseCaseImpl");
        return flightsFlexSearchUseCaseImpl;
    }

    @FlightsResultScope
    @NotNull
    public final InterfaceC24057e1 provideFlightsLinkLauncher(@NotNull FlightsLinkLauncherImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsResultScope
    @JvmSuppressWildcards
    @NotNull
    public final FlightsResultViewHolderFactory provideFlightsResultViewHolderFactory(@NotNull FlightsStringStyleSource flightsStringStyleSource, @NotNull Function1<String, ChromeTabsHelper> chromeTabsHelper, @NotNull FlightsSharedViewModel flightsSharedViewModel, @NotNull FlightsResultsTrackingProvider flightsResultsTrackingProvider, @NotNull CustomerNotificationTracking customerNotificationTracking, @NotNull FlightStepIndicatorTracking stepIndicatorTracking, @NotNull NamedDrawableFinder namedDrawableFinder, @NotNull TrackPricesManager manager, @NotNull Function0<FlightCustomerNotificationManager> flightCustomerNotificationManagerFactory, @NotNull MovementMethod linkMovementMethod, @NotNull AccessibilityProvider accessibilityProvider, @NotNull SignInLauncher signInLauncher, @NotNull ListingActionFlowProvider listingClickedSharedFlow, @NotNull TnLEvaluator tnLEvaluator, @NotNull FlightsSponsoredFlowProvider flightsSponsoredFlowProvider, @NotNull EGWebViewLauncher egWebViewLauncher, @NotNull InterfaceC72640c0 rumTrackable, @NotNull InterfaceC24057e1 flightsLinkLauncher, @NotNull DeepLinkIntentFactory deepLinkIntentFactory, @NotNull FlightsDialogStateProvider flightsDialogStateProvider, @NotNull FlightsPageIdentityProvider pageIdentityProvider) {
        Intrinsics.checkNotNullParameter(flightsStringStyleSource, "flightsStringStyleSource");
        Intrinsics.checkNotNullParameter(chromeTabsHelper, "chromeTabsHelper");
        Intrinsics.checkNotNullParameter(flightsSharedViewModel, "flightsSharedViewModel");
        Intrinsics.checkNotNullParameter(flightsResultsTrackingProvider, "flightsResultsTrackingProvider");
        Intrinsics.checkNotNullParameter(customerNotificationTracking, "customerNotificationTracking");
        Intrinsics.checkNotNullParameter(stepIndicatorTracking, "stepIndicatorTracking");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(flightCustomerNotificationManagerFactory, "flightCustomerNotificationManagerFactory");
        Intrinsics.checkNotNullParameter(linkMovementMethod, "linkMovementMethod");
        Intrinsics.checkNotNullParameter(accessibilityProvider, "accessibilityProvider");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(listingClickedSharedFlow, "listingClickedSharedFlow");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(flightsSponsoredFlowProvider, "flightsSponsoredFlowProvider");
        Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
        Intrinsics.checkNotNullParameter(rumTrackable, "rumTrackable");
        Intrinsics.checkNotNullParameter(flightsLinkLauncher, "flightsLinkLauncher");
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "deepLinkIntentFactory");
        Intrinsics.checkNotNullParameter(flightsDialogStateProvider, "flightsDialogStateProvider");
        Intrinsics.checkNotNullParameter(pageIdentityProvider, "pageIdentityProvider");
        return new FlightsResultViewHolderFactory(flightsStringStyleSource, chromeTabsHelper, flightsSharedViewModel.getFlightsDetailsFragmentDataHandler(), flightsSharedViewModel.getSearchHandler(), flightsResultsTrackingProvider, customerNotificationTracking, stepIndicatorTracking, namedDrawableFinder, manager, flightCustomerNotificationManagerFactory, linkMovementMethod, accessibilityProvider, signInLauncher, listingClickedSharedFlow, tnLEvaluator, flightsSponsoredFlowProvider, egWebViewLauncher, rumTrackable, flightsLinkLauncher, deepLinkIntentFactory, flightsDialogStateProvider, pageIdentityProvider);
    }

    @FlightsResultScope
    @NotNull
    public final FlightsResultsAdapterManager provideFlightsResultsAdapterViewModel(@NotNull FlightsResultsTrackingProvider flightsResultsTrackingProvider, @NotNull CustomerNotificationTracking customerNotificationTracking, @NotNull FlightsSharedViewModel sharedViewModel, @NotNull FlightsPriceAlertTracking priceAlertTracking, @NotNull UserState userState, @NotNull TnLEvaluator tnLEvaluator, @NotNull C78331a<Boolean> upsellSliceMonitor, @NotNull FlightsPageIdentityProvider pageIdentityProvider, @NotNull UserLoginStateChangeListener userLoginStateChangeListener) {
        Intrinsics.checkNotNullParameter(flightsResultsTrackingProvider, "flightsResultsTrackingProvider");
        Intrinsics.checkNotNullParameter(customerNotificationTracking, "customerNotificationTracking");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(priceAlertTracking, "priceAlertTracking");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(upsellSliceMonitor, "upsellSliceMonitor");
        Intrinsics.checkNotNullParameter(pageIdentityProvider, "pageIdentityProvider");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        return new FlightsResultsAdapterManagerImpl(flightsResultsTrackingProvider, customerNotificationTracking, sharedViewModel, priceAlertTracking, userState, tnLEvaluator, upsellSliceMonitor, pageIdentityProvider, userLoginStateChangeListener);
    }

    @FlightsResultScope
    @NotNull
    public final FlightsResultsTrackingProvider provideFlightsResultsTracking(@NotNull FlightsResultsTrackingProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsResultScope
    @NotNull
    public final StepIndicatorResponseAdapter provideFlightsStepIndicatorAdapter(@NotNull NamedDrawableFinder namedDrawableFinder) {
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        return new StepIndicatorResponseAdapterImpl(namedDrawableFinder);
    }

    @FlightsResultScope
    @NotNull
    public final FlightStepIndicatorTracking provideFlightsStepIndicatorTracking(@NotNull FlightStepIndicatorTrackingImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsResultScope
    @NotNull
    public final InterstitialAdTracking provideInterstitialAdTracking$flights_release(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull FlightsPageIdentityProvider flightsPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(flightsPageIdentityProvider, "flightsPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        return new InterstitialAdTrackingImpl(uisPrimeTracking, flightsPageIdentityProvider, parentViewProvider, extensionProvider);
    }

    @BexDispatcher(BexDispatchers.f48983IO)
    @FlightsResultScope
    @NotNull
    public final AbstractC84087k0 provideIoCoroutineDispatcher() {
        return C84060e1.m264495b();
    }

    @FlightsResultScope
    @NotNull
    public final MovementMethod provideLinkMovementMethod() {
        MovementMethod linkMovementMethod = LinkMovementMethod.getInstance();
        Intrinsics.checkNotNullExpressionValue(linkMovementMethod, "getInstance(...)");
        return linkMovementMethod;
    }

    @FlightsResultScope
    @NotNull
    public final MergeTraces provideMergeTraces(@NotNull MergeTracesImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsResultScope
    @NotNull
    public final PageUsableData providePageUsableData() {
        return new PageUsableData();
    }

    @NotNull
    public final C38631d provideProgressBarAnimator() {
        return new C38631d();
    }

    @FlightsResultScope
    @NotNull
    public final PageNameProvider provideResultsPageNameProvider$flights_release(@NotNull FlightsPageNameProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @FlightsResultScope
    @NotNull
    public final SponsoredContentContextMapper provideSponsoredContentContextMapper$flights_release() {
        return new SponsoredContentContextMapperImpl();
    }

    @FlightsResultScope
    @NotNull
    public final SponsoredContentViewModel provideSponsoredContentViewModel$flights_release(@NotNull SponsoredContentContextMapper sponsoredContentContextMapper, @NotNull BuildConfigProvider buildConfigProvider, @NotNull MesoEventCollectorDataSource mesoEventCollectorDataSource, @NotNull PageNameProvider pageNameProvider, @NotNull InterstitialAdTracking interstitialAdTracking, @NotNull RemoteLogger remoteLogger, @NotNull FlightsBRLResultsUseCase flightsBRLResultsUseCase, @NotNull FlightsResultsTrackingProvider flightsResultsTrackingProvider, @NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC72640c0 rumTrackable) {
        Intrinsics.checkNotNullParameter(sponsoredContentContextMapper, "sponsoredContentContextMapper");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(mesoEventCollectorDataSource, "mesoEventCollectorDataSource");
        Intrinsics.checkNotNullParameter(pageNameProvider, "pageNameProvider");
        Intrinsics.checkNotNullParameter(interstitialAdTracking, "interstitialAdTracking");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(flightsBRLResultsUseCase, "flightsBRLResultsUseCase");
        Intrinsics.checkNotNullParameter(flightsResultsTrackingProvider, "flightsResultsTrackingProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(rumTrackable, "rumTrackable");
        return new SponsoredContentViewModelImpl(sponsoredContentContextMapper, buildConfigProvider, mesoEventCollectorDataSource, pageNameProvider, remoteLogger, interstitialAdTracking, flightsBRLResultsUseCase, flightsResultsTrackingProvider, tnLEvaluator, rumTrackable);
    }

    @FlightsResultScope
    @NotNull
    public final TrackPricesManager provideTrackPricesViewModel(@NotNull FlightsSharedViewModel sharedViewModel, @NotNull FlightsPriceAlertTracking priceAlertTracking, @NotNull ExtensionProvider extensionProvider) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(priceAlertTracking, "priceAlertTracking");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        return new TrackPricesManager(sharedViewModel, priceAlertTracking, extensionProvider);
    }

    @FlightsResultScope
    @NotNull
    public final CodeShareCacheDataSource providesCodeShareCacheDataSourceImpl() {
        return new CodeShareCacheDataSourceImpl(0, 1, null);
    }

    @FlightsResultScope
    @NotNull
    public final FlightsSponsoredFlowProvider providesFlightsBRLClickedFlowProvider() {
        return new FlightsSponsoredFlowProvider();
    }

    @FlightsResultScope
    @NotNull
    public final ListingActionFlowProvider providesListingClickedFlowProvider() {
        return new ListingClickedFlowProviderImpl(1, 1);
    }
}
