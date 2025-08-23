package com.expedia.packages.psr.search.p132vm.results;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.packages.navigation.NavigationController;
import com.expedia.packages.psr.Routes;
import com.expedia.packages.psr.ViewType;
import com.expedia.packages.psr.common.ReqResponseLog;
import com.expedia.packages.psr.common.extension.ThrowableExtKt;
import com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapData;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.common.tracking.telemetry.PackagesSearchResultsAPIError;
import com.expedia.packages.psr.common.tracking.telemetry.PackagesSearchResultsPageUsableTimeEvent;
import com.expedia.packages.psr.common.tracking.telemetry.PackagesSearchResultsSuccess;
import com.expedia.packages.psr.detailsPage.data.PackageDetailsPageSharedState;
import com.expedia.packages.psr.detailsPage.data.PackageDetailsPageSharedStateManager;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesRepository;
import com.expedia.packages.psr.network.sortAndFilter.PSRSortAndFilterRepository;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsEffect;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsEvent;
import com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModelImpl;
import com.expedia.packages.psr.search.shared.PSRSortAndFilterSharedState;
import com.expedia.packages.psr.search.shared.PSRSortAndFilterSharedStateHandler;
import com.expedia.packages.psr.search.tracking.PackageSearchResultsScreenTracking;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.shared.PkgScreen;
import com.expedia.packages.toolbar.PackageToolbarDataProvider;
import com.expedia.packages.utils.PackageSearchParamsUtilsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import defpackage.C84422y;
import du3.C23268a;
import fw3.C28469j;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import ke.EgdsBasicMap;
import kotlin.C33721b0;
import kotlin.C33752u;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.PackageSearchCardAction;
import kotlin.PackagesMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.FlightSearchCriteriaInput;
import md0.MultiItemSearchContextInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import md0.vr0;
import oj2.PackagesError;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import p699wb.PackageSearchResultsQuery;
import tj2.C72719a;
import tz2.InterfaceC74584p;
import uz2.AbstractC76863d;
import xs3.C83961b;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: PackagesSearchResultsFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000Ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B©\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0014\u0012$\b\u0001\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u00180\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020*2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J(\u00105\u001a\u00020*2\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020201¢\u0006\u0002\b3H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020*H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020*H\u0002¢\u0006\u0004\b9\u00108J\u0017\u0010<\u001a\u00020*2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J+\u0010B\u001a\u00020*2\u0006\u0010)\u001a\u00020>2\u0006\u0010@\u001a\u00020?2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020*2\u0006\u0010)\u001a\u00020>H\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020*H\u0002¢\u0006\u0004\bF\u00108J!\u0010J\u001a\u00020*2\b\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010)\u001a\u00020IH\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020*2\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ%\u0010R\u001a\u00020*2\u0014\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00190PH\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020*2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bV\u0010WJ\u001b\u0010Z\u001a\u0004\u0018\u00010Y2\b\u0010M\u001a\u0004\u0018\u00010XH\u0002¢\u0006\u0004\bZ\u0010[J\u0017\u0010]\u001a\u00020Y2\u0006\u0010\\\u001a\u00020YH\u0002¢\u0006\u0004\b]\u0010^J\u000f\u0010`\u001a\u00020_H\u0002¢\u0006\u0004\b`\u0010aJ\u000f\u0010c\u001a\u00020bH\u0016¢\u0006\u0004\bc\u0010dJ\u0017\u0010g\u001a\u00020*2\u0006\u0010f\u001a\u00020eH\u0016¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020*H\u0014¢\u0006\u0004\bi\u00108J\u0015\u0010k\u001a\u00020*2\u0006\u0010j\u001a\u00020\u0019¢\u0006\u0004\bk\u0010lR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010m\u001a\u0004\bn\u0010oR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010p\u001a\u0004\bq\u0010rR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010s\u001a\u0004\bt\u0010uR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010vR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010wR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010xR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010yR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010zR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010{R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010|\u001a\u0004\b}\u0010~R5\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u00180\u00168\u0006¢\u0006\u000e\n\u0004\b\u001b\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010\u0082\u0001R\u001d\u0010\u001f\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u001f\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001d\u0010!\u001a\u00020 8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b!\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001d\u0010#\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b#\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010\u008c\u0001R \u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001e\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001e\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020-0\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R$\u0010.\u001a\t\u0012\u0004\u0012\u00020-0¢\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b.\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R'\u0010¨\u0001\u001a\n\u0012\u0005\u0012\u00030§\u00010¦\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001R\u001e\u0010\u00ad\u0001\u001a\t\u0012\u0004\u0012\u0002020¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001b\u0010²\u0001\u001a\t\u0012\u0004\u0012\u0002020¯\u00018F¢\u0006\b\u001a\u0006\b°\u0001\u0010±\u0001R#\u0010µ\u0001\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020*018VX\u0096\u0004¢\u0006\b\u001a\u0006\b³\u0001\u0010´\u0001¨\u0006¶\u0001"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsFragmentViewModelImpl;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsFragmentViewModel;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "pkgSharedViewModel", "Lcom/expedia/packages/toolbar/PackageToolbarDataProvider;", "toolbarDataProvider", "Lcom/expedia/packages/psr/search/tracking/PackageSearchResultsScreenTracking;", "trackingProvider", "Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;", "psrSelectPackagesRepository", "Lcom/expedia/packages/psr/network/sortAndFilter/PSRSortAndFilterRepository;", "psrSortAndFilterRepository", "Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedStateHandler;", "sharedStateHandler", "Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedStateManager;", "packageDetailSharedStateManager", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "psrTelemetryLogger", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "calendarRules", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Ltz2/p;", "httpClientProvider", "<init>", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;Lcom/expedia/packages/toolbar/PackageToolbarDataProvider;Lcom/expedia/packages/psr/search/tracking/PackageSearchResultsScreenTracking;Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;Lcom/expedia/packages/psr/network/sortAndFilter/PSRSortAndFilterRepository;Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedStateHandler;Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedStateManager;Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Ljava/util/Map;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Ltz2/p;)V", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "event", "", "sendEvent", "(Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;)V", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect;", "effect", "showEffect", "(Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect;)V", "Lkotlin/Function1;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsState;", "Lkotlin/ExtensionFunctionType;", "reducer", "setState", "(Lkotlin/jvm/functions/Function1;)V", "initSubscriptions", "()V", "handleEvents", "", "showLoader", "handleLoadingSpinnerState", "(Z)V", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "", "error", "errorMessage", "logPSRFailedAPICalls", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;Ljava/lang/Throwable;Ljava/lang/String;)V", "logPSRSuccessfulAPICalls", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;)V", "logPageUsableData", "Lke/l;", "analytics", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$SendAnalytics;", "logAnalytics", "(Lke/l;Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$SendAnalytics;)V", "Ldh1/l;", "data", "handleCardClickEvent", "(Ldh1/l;)V", "Lkotlin/Pair;", "sessionIDWithToken", "extractAndRouteToDetailsPage", "(Lkotlin/Pair;)V", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "fetchSortAndFilters", "(Lmd0/ge3;)V", "Lwb/t0$e;", "Lcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;", "getMapData", "(Lwb/t0$e;)Lcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;", "mapData", "resetMapState", "(Lcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;)Lcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;", "Lcom/expedia/flights/shared/ToolbarData;", "provideToolbarData", "()Lcom/expedia/flights/shared/ToolbarData;", "Lmd0/nd2;", "multiItemSearchContextInput", "()Lmd0/nd2;", "Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedState;", "state", "setDetailState", "(Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedState;)V", "onCleared", "url", "fireRenderBeacon", "(Ljava/lang/String;)V", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "getPkgSharedViewModel", "()Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Lcom/expedia/packages/toolbar/PackageToolbarDataProvider;", "getToolbarDataProvider", "()Lcom/expedia/packages/toolbar/PackageToolbarDataProvider;", "Lcom/expedia/packages/psr/search/tracking/PackageSearchResultsScreenTracking;", "getTrackingProvider", "()Lcom/expedia/packages/psr/search/tracking/PackageSearchResultsScreenTracking;", "Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;", "Lcom/expedia/packages/psr/network/sortAndFilter/PSRSortAndFilterRepository;", "Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedStateHandler;", "Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedStateManager;", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "getCalendarRules", "()Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "Ljava/util/Map;", "getExtensions", "()Ljava/util/Map;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "getSignInLauncher", "()Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "getUserLoginStateChangeListener", "()Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Ltz2/p;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "getPackageSearchParams", "()Lcom/expedia/bookings/data/packages/PackageSearchParams;", "setPackageSearchParams", "(Lcom/expedia/bookings/data/packages/PackageSearchParams;)V", "Law3/d0;", "_onEvents", "Law3/d0;", "Law3/i0;", "onEvents", "Law3/i0;", "Lzv3/g;", "_effect", "Lzv3/g;", "Law3/i;", "Law3/i;", "getEffect", "()Law3/i;", "Ln0/i1;", "Lcom/expedia/packages/psr/ViewType;", "currentScreen", "Ln0/i1;", "getCurrentScreen", "()Ln0/i1;", "Law3/e0;", "_viewState", "Law3/e0;", "Law3/s0;", "getViewState", "()Law3/s0;", "viewState", "getAction", "()Lkotlin/jvm/functions/Function1;", "action", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public class PackagesSearchResultsFragmentViewModelImpl extends PackagesSearchResultsFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC88748g<PackagesSearchResultsEffect> _effect;

    @NotNull
    private final InterfaceC5595d0<PackagesSearchResultsEvent> _onEvents;

    @NotNull
    private final InterfaceC5597e0<PackagesSearchResultsState> _viewState;

    @NotNull
    private final CalendarRules calendarRules;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final InterfaceC53449i1<ViewType> currentScreen;

    @NotNull
    private final InterfaceC5604i<PackagesSearchResultsEffect> effect;

    @NotNull
    private final Map<Component, Map<String, Object>> extensions;

    @NotNull
    private final InterfaceC74584p httpClientProvider;

    @NotNull
    private final InterfaceC5605i0<PackagesSearchResultsEvent> onEvents;

    @NotNull
    private final PackageDetailsPageSharedStateManager packageDetailSharedStateManager;

    @NotNull
    private PackageSearchParams packageSearchParams;

    @NotNull
    private final PageUsableData pageUsableData;

    @NotNull
    private final PackagesSharedViewModel pkgSharedViewModel;

    @NotNull
    private final PSRSelectPackagesRepository psrSelectPackagesRepository;

    @NotNull
    private final PSRSortAndFilterRepository psrSortAndFilterRepository;

    @NotNull
    private final PSRTelemetryLogger psrTelemetryLogger;

    @NotNull
    private final PSRSortAndFilterSharedStateHandler sharedStateHandler;

    @NotNull
    private final SignInLauncher signInLauncher;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final PackageToolbarDataProvider toolbarDataProvider;

    @NotNull
    private final PackageSearchResultsScreenTracking trackingProvider;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    /* compiled from: PackagesSearchResultsFragmentViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[vr0.values().length];
            try {
                iArr[vr0.f205000g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vr0.f205001h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: PackagesSearchResultsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$handleEvents$1", m123675f = "PackagesSearchResultsFragmentViewModelImpl.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$handleEvents$1 */
    public static final class C167991 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: PackagesSearchResultsFragmentViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$handleEvents$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ PackagesSearchResultsFragmentViewModelImpl this$0;

            public AnonymousClass1(PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl) {
                this.this$0 = packagesSearchResultsFragmentViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final PackagesSearchResultsState emit$lambda$0(PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl, PackagesSearchResultsState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return PackagesSearchResultsState.copy$default(setState, false, false, PackagesSearchResultsStateKt.defaultError(packagesSearchResultsFragmentViewModelImpl.stringSource), false, null, null, null, null, false, null, null, null, 4090, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final PackagesSearchResultsState emit$lambda$1(PackagesSearchResultsEvent packagesSearchResultsEvent, PackagesSearchResultsState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return PackagesSearchResultsState.copy$default(setState, false, false, ((PackagesSearchResultsEvent.HandleErrorState) packagesSearchResultsEvent).getData(), false, null, null, null, null, false, null, null, null, 4090, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static final com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsState emit$lambda$2(com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsEvent r16, com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModelImpl r17, com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsState r18) {
                /*
                    java.lang.String r0 = "$this$setState"
                    r1 = r18
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    r0 = r16
                    com.expedia.packages.psr.search.vm.results.PackagesSearchResultsEvent$HandleLoadingState r0 = (com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsEvent.HandleLoadingState) r0
                    boolean r2 = r0.isLoading()
                    boolean r0 = r0.isLoading()
                    if (r0 == 0) goto L37
                    com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapData r0 = r1.getMapData()
                    if (r0 == 0) goto L28
                    uz2.d r0 = r0.getMapData()
                    if (r0 == 0) goto L28
                    java.lang.Object r0 = r0.mo240752a()
                    ke.n0 r0 = (ke.EgdsBasicMap) r0
                    goto L29
                L28:
                    r0 = 0
                L29:
                    if (r0 == 0) goto L37
                    com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapData r0 = r1.getMapData()
                    r3 = r17
                    com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapData r0 = com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModelImpl.access$resetMapState(r3, r0)
                L35:
                    r11 = r0
                    goto L3c
                L37:
                    com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapData r0 = r1.getMapData()
                    goto L35
                L3c:
                    r14 = 3582(0xdfe, float:5.02E-42)
                    r15 = 0
                    r3 = 0
                    r4 = 0
                    r5 = 0
                    r6 = 0
                    r7 = 0
                    r8 = 0
                    r9 = 0
                    r10 = 0
                    r12 = 0
                    r13 = 0
                    com.expedia.packages.psr.search.vm.results.PackagesSearchResultsState r0 = com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsState.copy$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModelImpl.C167991.AnonymousClass1.emit$lambda$2(com.expedia.packages.psr.search.vm.results.PackagesSearchResultsEvent, com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl, com.expedia.packages.psr.search.vm.results.PackagesSearchResultsState):com.expedia.packages.psr.search.vm.results.PackagesSearchResultsState");
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final PackagesSearchResultsState emit$lambda$3(PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl, PackagesSearchResultsEvent packagesSearchResultsEvent, PackagesMapData packagesMapData, PackagesSearchResultsState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return PackagesSearchResultsState.copy$default(setState, false, false, null, false, packagesSearchResultsFragmentViewModelImpl.provideToolbarData(), null, null, ((PackagesSearchResultsEvent.PSRListingLoaded) packagesSearchResultsEvent).getData(), packagesMapData != null, packagesMapData, null, null, 3175, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final PackagesSearchResultsState emit$lambda$4(PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl, PackagesSearchResultsState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return PackagesSearchResultsState.copy$default(setState, true, false, null, true, null, null, null, null, false, null, packagesSearchResultsFragmentViewModelImpl.multiItemSearchContextInput(), null, 3058, null);
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((PackagesSearchResultsEvent) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(final PackagesSearchResultsEvent packagesSearchResultsEvent, Continuation<? super Unit> continuation) {
                List<String> listM180887c;
                if (packagesSearchResultsEvent instanceof PackagesSearchResultsEvent.SendAnalytics) {
                    PackagesSearchResultsEvent.SendAnalytics sendAnalytics = (PackagesSearchResultsEvent.SendAnalytics) packagesSearchResultsEvent;
                    this.this$0.logAnalytics(sendAnalytics.getAnalytics(), sendAnalytics);
                } else if (packagesSearchResultsEvent instanceof PackagesSearchResultsEvent.SendSponsoredListingsAnalytics) {
                    this.this$0.fireRenderBeacon(((PackagesSearchResultsEvent.SendSponsoredListingsAnalytics) packagesSearchResultsEvent).getUrl());
                } else if (packagesSearchResultsEvent instanceof PackagesSearchResultsEvent.PackageCardClick) {
                    this.this$0.handleLoadingSpinnerState(true);
                    this.this$0.handleCardClickEvent(((PackagesSearchResultsEvent.PackageCardClick) packagesSearchResultsEvent).getData());
                } else {
                    String strE0 = null;
                    if (packagesSearchResultsEvent instanceof PackagesSearchResultsEvent.OpenSortAndFilter) {
                        this.this$0.showEffect(new PackagesSearchResultsEffect.Navigate(Routes.SortAndFilter.INSTANCE, null, 2, null));
                    } else if (packagesSearchResultsEvent instanceof PackagesSearchResultsEvent.GoToNativeDetailsPage) {
                        this.this$0.showEffect(new PackagesSearchResultsEffect.Navigate(Routes.PSRDetailsPage.INSTANCE, null, 2, null));
                    } else if (packagesSearchResultsEvent instanceof PackagesSearchResultsEvent.HandleErrorState) {
                        PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl = this.this$0;
                        PackagesSearchResultsAPIError packagesSearchResultsAPIError = new PackagesSearchResultsAPIError();
                        PackagesSearchResultsEvent.HandleErrorState handleErrorState = (PackagesSearchResultsEvent.HandleErrorState) packagesSearchResultsEvent;
                        Throwable error = handleErrorState.getError();
                        PackagesError data = handleErrorState.getData();
                        if (data != null && (listM180887c = data.m180887c()) != null) {
                            strE0 = CollectionsKt.m123302E0(listM180887c, ", ", null, null, 0, null, null, 62, null);
                        }
                        if (strE0 == null) {
                            strE0 = "";
                        }
                        packagesSearchResultsFragmentViewModelImpl.logPSRFailedAPICalls(packagesSearchResultsAPIError, error, strE0);
                        if (ThrowableExtKt.ifNoConnectivity(handleErrorState.getError()) || handleErrorState.getData() == null) {
                            final PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl2 = this.this$0;
                            packagesSearchResultsFragmentViewModelImpl2.setState(new Function1() { // from class: com.expedia.packages.psr.search.vm.results.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return PackagesSearchResultsFragmentViewModelImpl.C167991.AnonymousClass1.emit$lambda$0(packagesSearchResultsFragmentViewModelImpl2, (PackagesSearchResultsState) obj);
                                }
                            });
                        } else {
                            this.this$0.setState(new Function1() { // from class: com.expedia.packages.psr.search.vm.results.e
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return PackagesSearchResultsFragmentViewModelImpl.C167991.AnonymousClass1.emit$lambda$1(packagesSearchResultsEvent, (PackagesSearchResultsState) obj);
                                }
                            });
                        }
                    } else if (packagesSearchResultsEvent instanceof PackagesSearchResultsEvent.HandleLoadingState) {
                        final PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl3 = this.this$0;
                        packagesSearchResultsFragmentViewModelImpl3.setState(new Function1() { // from class: com.expedia.packages.psr.search.vm.results.f
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesSearchResultsFragmentViewModelImpl.C167991.AnonymousClass1.emit$lambda$2(packagesSearchResultsEvent, packagesSearchResultsFragmentViewModelImpl3, (PackagesSearchResultsState) obj);
                            }
                        });
                    } else if (packagesSearchResultsEvent instanceof PackagesSearchResultsEvent.PSRListingLoaded) {
                        final PackagesMapData mapData = this.this$0.getMapData(((PackagesSearchResultsEvent.PSRListingLoaded) packagesSearchResultsEvent).getData());
                        final PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl4 = this.this$0;
                        packagesSearchResultsFragmentViewModelImpl4.setState(new Function1() { // from class: com.expedia.packages.psr.search.vm.results.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesSearchResultsFragmentViewModelImpl.C167991.AnonymousClass1.emit$lambda$3(packagesSearchResultsFragmentViewModelImpl4, packagesSearchResultsEvent, mapData, (PackagesSearchResultsState) obj);
                            }
                        });
                        this.this$0.logPageUsableData();
                        this.this$0.logPSRSuccessfulAPICalls(new PackagesSearchResultsSuccess());
                    } else if (Intrinsics.m123810e(packagesSearchResultsEvent, PackagesSearchResultsEvent.ResetFiltersAction.INSTANCE)) {
                        PSRSortAndFilterSharedStateHandler.DefaultImpls.setSearchCriteria$default(this.this$0.sharedStateHandler, this.this$0.getViewState().getValue().getShoppingSearchCriteriaInput(), null, true, 2, null);
                    } else if (Intrinsics.m123810e(packagesSearchResultsEvent, PackagesSearchResultsEvent.GoToPackageSearch.INSTANCE)) {
                        this.this$0.showEffect(PackagesSearchResultsEffect.GoToSearchWizard.INSTANCE);
                    } else if (Intrinsics.m123810e(packagesSearchResultsEvent, PackagesSearchResultsEvent.OnUserSignInStateChange.INSTANCE)) {
                        final PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl5 = this.this$0;
                        packagesSearchResultsFragmentViewModelImpl5.setState(new Function1() { // from class: com.expedia.packages.psr.search.vm.results.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesSearchResultsFragmentViewModelImpl.C167991.AnonymousClass1.emit$lambda$4(packagesSearchResultsFragmentViewModelImpl5, (PackagesSearchResultsState) obj);
                            }
                        });
                    } else {
                        if (!(packagesSearchResultsEvent instanceof PackagesSearchResultsEvent.SendAdaptExEvent)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.this$0.getTrackingProvider().trackMicroMessages(((PackagesSearchResultsEvent.SendAdaptExEvent) packagesSearchResultsEvent).getEvents());
                    }
                }
                return Unit.f159932a;
            }
        }

        public C167991(Continuation<? super C167991> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesSearchResultsFragmentViewModelImpl.this.new C167991(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0 interfaceC5605i0 = PackagesSearchResultsFragmentViewModelImpl.this.onEvents;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PackagesSearchResultsFragmentViewModelImpl.this);
                this.label = 1;
                if (interfaceC5605i0.collect(anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C167991) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesSearchResultsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/expedia/packages/psr/search/shared/PSRSortAndFilterSharedState;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$initSubscriptions$2", m123675f = "PackagesSearchResultsFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$initSubscriptions$2 */
    public static final class C168002 extends SuspendLambda implements Function2<PSRSortAndFilterSharedState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C168002(Continuation<? super C168002> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PackagesSearchResultsState invokeSuspend$lambda$0(PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl, PackagesSearchResultsState packagesSearchResultsState) {
            return PackagesSearchResultsState.copy$default(packagesSearchResultsState, false, false, null, true, null, null, null, null, false, null, packagesSearchResultsFragmentViewModelImpl.multiItemSearchContextInput(), null, 3059, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C168002 c168002 = PackagesSearchResultsFragmentViewModelImpl.this.new C168002(continuation);
            c168002.L$0 = obj;
            return c168002;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PSRSortAndFilterSharedState pSRSortAndFilterSharedState, Continuation<? super Unit> continuation) {
            return ((C168002) create(pSRSortAndFilterSharedState, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PSRSortAndFilterSharedState pSRSortAndFilterSharedState = (PSRSortAndFilterSharedState) this.L$0;
            if (pSRSortAndFilterSharedState.getFetchResults()) {
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = pSRSortAndFilterSharedState.getShoppingSearchCriteriaInput();
                if (shoppingSearchCriteriaInput == null) {
                    shoppingSearchCriteriaInput = PackagesSearchResultsFragmentViewModelImpl.this.getViewState().getValue().getShoppingSearchCriteriaInput();
                }
                PackagesSearchResultsFragmentViewModelImpl.this.getPackageSearchParams().setFilterCriteria(shoppingSearchCriteriaInput);
                PackagesSearchResultsFragmentViewModelImpl.this.fetchSortAndFilters(shoppingSearchCriteriaInput);
                PageUsableData.markPageLoadStarted$default(PackagesSearchResultsFragmentViewModelImpl.this.pageUsableData, 0L, 1, null);
                final PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl = PackagesSearchResultsFragmentViewModelImpl.this;
                packagesSearchResultsFragmentViewModelImpl.setState(new Function1() { // from class: com.expedia.packages.psr.search.vm.results.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PackagesSearchResultsFragmentViewModelImpl.C168002.invokeSuspend$lambda$0(packagesSearchResultsFragmentViewModelImpl, (PackagesSearchResultsState) obj2);
                    }
                });
            }
            return Unit.f159932a;
        }
    }

    /* compiled from: PackagesSearchResultsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$initSubscriptions$3", m123675f = "PackagesSearchResultsFragmentViewModelImpl.kt", m123676l = {191}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$initSubscriptions$3 */
    public static final class C168013 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C168013(Continuation<? super C168013> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesSearchResultsFragmentViewModelImpl.this.new C168013(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C28469j.m84800b(PackagesSearchResultsFragmentViewModelImpl.this.getUserLoginStateChangeListener().getUserLoginStateChanged()));
                final PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl = PackagesSearchResultsFragmentViewModelImpl.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl.initSubscriptions.3.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Boolean) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Boolean bool, Continuation<? super Unit> continuation) {
                        packagesSearchResultsFragmentViewModelImpl.getAction().invoke(PackagesSearchResultsEvent.OnUserSignInStateChange.INSTANCE);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM25707t.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C168013) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesSearchResultsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$initSubscriptions$4", m123675f = "PackagesSearchResultsFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$initSubscriptions$4 */
    public static final class C168024 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: PackagesSearchResultsFragmentViewModelImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u000124\u0010\u0002\u001a0\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0006*\u0017\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\b\u00050\u0003¢\u0006\u0002\b\u0005H\n"}, m122960d2 = {"<anonymous>", "", "sessionIDWithToken", "Lkotlin/Pair;", "", "Lkotlin/jvm/internal/EnhancedNullability;", "kotlin.jvm.PlatformType"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$initSubscriptions$4$1", m123675f = "PackagesSearchResultsFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$initSubscriptions$4$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PackagesSearchResultsFragmentViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = packagesSearchResultsFragmentViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Pair<? extends String, ? extends String> pair, Continuation<? super Unit> continuation) {
                return invoke2((Pair<String, String>) pair, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                Pair pair = (Pair) this.L$0;
                PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl = this.this$0;
                Intrinsics.m123812g(pair);
                packagesSearchResultsFragmentViewModelImpl.extractAndRouteToDetailsPage(pair);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Pair<String, String> pair, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(pair, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C168024(Continuation<? super C168024> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesSearchResultsFragmentViewModelImpl.this.new C168024(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C5608k.m25664O(C5608k.m25669T(C5608k.m25707t(C28469j.m84800b(PackagesSearchResultsFragmentViewModelImpl.this.getPkgSharedViewModel().getSessionIDAndPriceTokenSubscription())), new AnonymousClass1(PackagesSearchResultsFragmentViewModelImpl.this, null)), C4089e1.m18680a(PackagesSearchResultsFragmentViewModelImpl.this));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C168024) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesSearchResultsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$sendEvent$1", m123675f = "PackagesSearchResultsFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$sendEvent$1 */
    public static final class C168031 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PackagesSearchResultsEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C168031(PackagesSearchResultsEvent packagesSearchResultsEvent, Continuation<? super C168031> continuation) {
            super(2, continuation);
            this.$event = packagesSearchResultsEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesSearchResultsFragmentViewModelImpl.this.new C168031(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PackagesSearchResultsFragmentViewModelImpl.this._onEvents.mo25601h(this.$event);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C168031) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesSearchResultsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$setDetailState$1", m123675f = "PackagesSearchResultsFragmentViewModelImpl.kt", m123676l = {144}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$setDetailState$1 */
    public static final class C168041 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PackageDetailsPageSharedState $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C168041(PackageDetailsPageSharedState packageDetailsPageSharedState, Continuation<? super C168041> continuation) {
            super(2, continuation);
            this.$state = packageDetailsPageSharedState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesSearchResultsFragmentViewModelImpl.this.new C168041(this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PackageDetailsPageSharedStateManager packageDetailsPageSharedStateManager = PackagesSearchResultsFragmentViewModelImpl.this.packageDetailSharedStateManager;
                PackageDetailsPageSharedState packageDetailsPageSharedState = this.$state;
                this.label = 1;
                if (packageDetailsPageSharedStateManager.setDetailState(packageDetailsPageSharedState, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C168041) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesSearchResultsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$showEffect$1", m123675f = "PackagesSearchResultsFragmentViewModelImpl.kt", m123676l = {160}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl$showEffect$1 */
    public static final class C168051 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PackagesSearchResultsEffect $effect;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C168051(PackagesSearchResultsEffect packagesSearchResultsEffect, Continuation<? super C168051> continuation) {
            super(2, continuation);
            this.$effect = packagesSearchResultsEffect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesSearchResultsFragmentViewModelImpl.this.new C168051(this.$effect, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g interfaceC88748g = PackagesSearchResultsFragmentViewModelImpl.this._effect;
                PackagesSearchResultsEffect packagesSearchResultsEffect = this.$effect;
                this.label = 1;
                if (interfaceC88748g.mo136340t(packagesSearchResultsEffect, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C168051) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PackagesSearchResultsFragmentViewModelImpl(@NotNull PackagesSharedViewModel pkgSharedViewModel, @NotNull PackageToolbarDataProvider toolbarDataProvider, @NotNull PackageSearchResultsScreenTracking trackingProvider, @NotNull PSRSelectPackagesRepository psrSelectPackagesRepository, @NotNull PSRSortAndFilterRepository psrSortAndFilterRepository, @NotNull PSRSortAndFilterSharedStateHandler sharedStateHandler, @NotNull PackageDetailsPageSharedStateManager packageDetailSharedStateManager, @NotNull PSRTelemetryLogger psrTelemetryLogger, @NotNull PageUsableData pageUsableData, @NotNull CalendarRules calendarRules, @NotNull Map<Component, Map<String, Object>> extensions, @NotNull StringSource stringSource, @NotNull SignInLauncher signInLauncher, @NotNull TnLEvaluator tnLEvaluator, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull InterfaceC74584p httpClientProvider) {
        Intrinsics.checkNotNullParameter(pkgSharedViewModel, "pkgSharedViewModel");
        Intrinsics.checkNotNullParameter(toolbarDataProvider, "toolbarDataProvider");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(psrSelectPackagesRepository, "psrSelectPackagesRepository");
        Intrinsics.checkNotNullParameter(psrSortAndFilterRepository, "psrSortAndFilterRepository");
        Intrinsics.checkNotNullParameter(sharedStateHandler, "sharedStateHandler");
        Intrinsics.checkNotNullParameter(packageDetailSharedStateManager, "packageDetailSharedStateManager");
        Intrinsics.checkNotNullParameter(psrTelemetryLogger, "psrTelemetryLogger");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(httpClientProvider, "httpClientProvider");
        this.pkgSharedViewModel = pkgSharedViewModel;
        this.toolbarDataProvider = toolbarDataProvider;
        this.trackingProvider = trackingProvider;
        this.psrSelectPackagesRepository = psrSelectPackagesRepository;
        this.psrSortAndFilterRepository = psrSortAndFilterRepository;
        this.sharedStateHandler = sharedStateHandler;
        this.packageDetailSharedStateManager = packageDetailSharedStateManager;
        this.psrTelemetryLogger = psrTelemetryLogger;
        this.pageUsableData = pageUsableData;
        this.calendarRules = calendarRules;
        this.extensions = extensions;
        this.stringSource = stringSource;
        this.signInLauncher = signInLauncher;
        this.tnLEvaluator = tnLEvaluator;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.httpClientProvider = httpClientProvider;
        this.compositeDisposable = new C83961b();
        this.packageSearchParams = pkgSharedViewModel.getPackageSearchParams();
        InterfaceC5595d0<PackagesSearchResultsEvent> interfaceC5595d0M25715b = C5609k0.m25715b(1, 32, null, 4, null);
        this._onEvents = interfaceC5595d0M25715b;
        this.onEvents = interfaceC5595d0M25715b;
        InterfaceC88748g<PackagesSearchResultsEffect> interfaceC88748gM278926b = C88751j.m278926b(0, null, null, 7, null);
        this._effect = interfaceC88748gM278926b;
        this.effect = C5608k.m25674Y(interfaceC88748gM278926b);
        this.currentScreen = C53513x2.m167685f(ViewType.PSR, null, 2, null);
        ToolbarData toolbarDataProvideToolbarData = provideToolbarData();
        ShoppingSearchCriteriaInput filterCriteria = PackageSearchParamsUtilsKt.getHotelSearchParams(this.packageSearchParams, calendarRules).getFilterCriteria();
        this._viewState = C5629u0.m25784a(new PackagesSearchResultsState(false, false, null, false, toolbarDataProvideToolbarData, null, null, null, false, null, PackageSearchParamsUtilsKt.multiItemSearchContextInput(this.packageSearchParams, calendarRules, psrTelemetryLogger, getTnLEvaluator()), filterCriteria == null ? new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null) : filterCriteria, 1007, null));
        PageUsableData.markPageLoadStarted$default(pageUsableData, 0L, 1, null);
        handleEvents();
        initSubscriptions();
        PSRSortAndFilterSharedStateHandler.DefaultImpls.setSearchCriteria$default(sharedStateHandler, getViewState().getValue().getShoppingSearchCriteriaInput(), null, true, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_action_$lambda$0(PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl, PackagesSearchResultsEvent act) {
        Intrinsics.checkNotNullParameter(act, "act");
        packagesSearchResultsFragmentViewModelImpl.sendEvent(act);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void extractAndRouteToDetailsPage(Pair<String, String> sessionIDWithToken) {
        C33721b0 navHostController;
        C33752u c33752uM100252C;
        String str;
        NavigationController mNavigationController = getMNavigationController();
        if (mNavigationController == null || (navHostController = mNavigationController.getNavHostController()) == null || (c33752uM100252C = navHostController.m100252C()) == null || (str = c33752uM100252C.getCom.google.android.libraries.places.api.model.PlaceTypes.ROUTE java.lang.String()) == null || !str.equals("psrListing")) {
            return;
        }
        MultiItemSearchContextInput multiItemSearchContextInput = multiItemSearchContextInput();
        String strM122970e = sessionIDWithToken.m122970e();
        String strM122971f = sessionIDWithToken.m122971f();
        List<PropertySearchCriteriaInput> listM146515a = multiItemSearchContextInput.m154352c().m146515a();
        PropertySearchCriteriaInput propertySearchCriteriaInput = listM146515a != null ? (PropertySearchCriteriaInput) CollectionsKt.firstOrNull(listM146515a) : null;
        List<FlightSearchCriteriaInput> listM146515a2 = multiItemSearchContextInput.m154351b().m146515a();
        setDetailState(new PackageDetailsPageSharedState(strM122970e, strM122971f, propertySearchCriteriaInput, listM146515a2 != null ? (FlightSearchCriteriaInput) CollectionsKt.firstOrNull(listM146515a2) : null));
        showEffect(new PackagesSearchResultsEffect.Navigate(Routes.PSRDetailsPage.INSTANCE, null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchSortAndFilters(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        getRoutineJobs().add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new C16792x808f8a8d(null, this, this, shoppingSearchCriteriaInput), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PackagesMapData getMapData(PackageSearchResultsQuery.Data data) {
        PackageSearchResultsQuery.MapAction mapAction;
        if (data == null) {
            return null;
        }
        PackageSearchResultsQuery.OnPackageSearchResultsSuccessResponse onPackageSearchResultsSuccessResponse = data.getPackageSearchResults().getPackageSearch().getOnPackageSearchResultsSuccessResponse();
        PackagesMap packagesMapM229069m = (onPackageSearchResultsSuccessResponse == null || (mapAction = onPackageSearchResultsSuccessResponse.getMapAction()) == null) ? null : C72719a.f293621a.m229069m(mapAction);
        if (packagesMapM229069m == null) {
            return null;
        }
        return new PackagesMapData(new AbstractC76863d.Success(packagesMapM229069m.getMap(), false, null, null, C41077t.m123590j(), 14, null), packagesMapM229069m.m64150a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCardClickEvent(PackageSearchCardAction data) {
        getRoutineJobs().add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new C16793x5d6098fd(null, this, data, this), 3, null));
    }

    private final void handleEvents() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C167991(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLoadingSpinnerState(final boolean showLoader) {
        setState(new Function1() { // from class: com.expedia.packages.psr.search.vm.results.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesSearchResultsFragmentViewModelImpl.handleLoadingSpinnerState$lambda$2(showLoader, (PackagesSearchResultsState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackagesSearchResultsState handleLoadingSpinnerState$lambda$2(boolean z14, PackagesSearchResultsState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return PackagesSearchResultsState.copy$default(setState, false, z14, null, false, null, null, null, null, false, null, null, null, 4093, null);
    }

    private final void initSubscriptions() {
        C5608k.m25664O(C5608k.m25669T(C5608k.m25709v(this.sharedStateHandler.getViewState(), new Function1() { // from class: com.expedia.packages.psr.search.vm.results.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesSearchResultsFragmentViewModelImpl.initSubscriptions$lambda$1((PSRSortAndFilterSharedState) obj);
            }
        }), new C168002(null)), C4089e1.m18680a(this));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C168013(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C168024(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PSRSortAndFilterSharedState initSubscriptions$lambda$1(PSRSortAndFilterSharedState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logAnalytics(ClientSideAnalytics analytics, PackagesSearchResultsEvent.SendAnalytics event) {
        vr0 eventType;
        if (analytics == null || (eventType = analytics.getEventType()) == null) {
            return;
        }
        int i14 = WhenMappings.$EnumSwitchMapping$0[eventType.ordinal()];
        if (i14 == 1) {
            getTrackingProvider().trackPSRClickEvent(event.getAnalytics());
        } else {
            if (i14 != 2) {
                return;
            }
            getTrackingProvider().trackPSRImpression(event.getAnalytics());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logPSRFailedAPICalls(SystemEvent event, Throwable error, String errorMessage) {
        PSRTelemetryLogger pSRTelemetryLogger = this.psrTelemetryLogger;
        Pair pair = new Pair(ReqResponseLog.KEY_REQUEST_PARAM, C84422y.m265625a(this.packageSearchParams));
        if (errorMessage == null && (errorMessage = error.getMessage()) == null) {
            errorMessage = "";
        }
        pSRTelemetryLogger.log(event, C41077t.m123594n(pair, new Pair(ReqResponseLog.KEY_ERROR, errorMessage)), error);
    }

    public static /* synthetic */ void logPSRFailedAPICalls$default(PackagesSearchResultsFragmentViewModelImpl packagesSearchResultsFragmentViewModelImpl, SystemEvent systemEvent, Throwable th4, String str, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logPSRFailedAPICalls");
        }
        if ((i14 & 4) != 0) {
            str = null;
        }
        packagesSearchResultsFragmentViewModelImpl.logPSRFailedAPICalls(systemEvent, th4, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logPSRSuccessfulAPICalls(SystemEvent event) {
        PSRTelemetryLogger.DefaultImpls.log$default(this.psrTelemetryLogger, event, C41076s.m123584f(new Pair(ReqResponseLog.KEY_REQUEST_PARAM, C84422y.m265625a(this.packageSearchParams))), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logPageUsableData() {
        PageUsableData.markAllViewsLoaded$default(this.pageUsableData, 0L, 1, null);
        Long loadTimeInMillis = this.pageUsableData.getLoadTimeInMillis();
        if (loadTimeInMillis != null) {
            getTrackingProvider().trackPSRPageLoad();
            getTrackingProvider().trackPSRPageUsableTime(loadTimeInMillis, 0L);
            PSRTelemetryLogger.DefaultImpls.log$default(this.psrTelemetryLogger, new PackagesSearchResultsPageUsableTimeEvent(), C41077t.m123594n(new Pair("PUT", loadTimeInMillis.toString()), new Pair("pageName", getTrackingProvider().getPageName())), null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ToolbarData provideToolbarData() {
        return getToolbarDataProvider().getToolbarData(PkgScreen.PSR, this.packageSearchParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PackagesMapData resetMapState(PackagesMapData mapData) {
        AbstractC76863d<EgdsBasicMap> mapData2 = mapData.getMapData();
        Intrinsics.m123813h(mapData2, "null cannot be cast to non-null type com.eg.shareduicore.services.EGResult.Success<com.bex.graphqlmodels.egds.fragment.EgdsBasicMap>");
        return mapData.copy(new AbstractC76863d.Success(EgdsBasicMap.m120762b((EgdsBasicMap) ((AbstractC76863d.Success) mapData2).mo240752a(), null, null, null, null, C41063f.m123527n(), null, null, null, null, 492, null), false, null, null, C41077t.m123590j(), 14, null), C41063f.m123527n());
    }

    private final void sendEvent(PackagesSearchResultsEvent event) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C168031(event, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(Function1<? super PackagesSearchResultsState, PackagesSearchResultsState> reducer) {
        this._viewState.setValue(reducer.invoke(getViewState().getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(PackagesSearchResultsEffect effect) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C168051(effect, null), 3, null);
    }

    public final void fireRenderBeacon(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            FirebasePerfOkHttpClient.enqueue(InterfaceC74584p.a.m234658a(this.httpClientProvider, null, 1, null).newCall(new Request.Builder().url(url).build()), new Callback() { // from class: com.expedia.packages.psr.search.vm.results.PackagesSearchResultsFragmentViewModelImpl.fireRenderBeacon.1
                @Override // okhttp3.Callback
                public void onFailure(Call call, IOException e14) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(e14, "e");
                }

                @Override // okhttp3.Callback
                public void onResponse(Call call, Response response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                }
            });
        } catch (Exception e14) {
            e14.printStackTrace();
        }
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    @NotNull
    public Function1<PackagesSearchResultsEvent, Unit> getAction() {
        return new Function1() { // from class: com.expedia.packages.psr.search.vm.results.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesSearchResultsFragmentViewModelImpl._get_action_$lambda$0(this.f53790d, (PackagesSearchResultsEvent) obj);
            }
        };
    }

    @NotNull
    public final CalendarRules getCalendarRules() {
        return this.calendarRules;
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    @NotNull
    public InterfaceC53449i1<ViewType> getCurrentScreen() {
        return this.currentScreen;
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    @NotNull
    public InterfaceC5604i<PackagesSearchResultsEffect> getEffect() {
        return this.effect;
    }

    @NotNull
    public final Map<Component, Map<String, Object>> getExtensions() {
        return this.extensions;
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    @NotNull
    public final PackageSearchParams getPackageSearchParams() {
        return this.packageSearchParams;
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    @NotNull
    public final PackagesSharedViewModel getPkgSharedViewModel() {
        return this.pkgSharedViewModel;
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    @NotNull
    public SignInLauncher getSignInLauncher() {
        return this.signInLauncher;
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    @NotNull
    public TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    @NotNull
    public PackageToolbarDataProvider getToolbarDataProvider() {
        return this.toolbarDataProvider;
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    @NotNull
    public PackageSearchResultsScreenTracking getTrackingProvider() {
        return this.trackingProvider;
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    @NotNull
    public UserLoginStateChangeListener getUserLoginStateChangeListener() {
        return this.userLoginStateChangeListener;
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    @NotNull
    public final InterfaceC5625s0<PackagesSearchResultsState> getViewState() {
        return this._viewState;
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    @NotNull
    public MultiItemSearchContextInput multiItemSearchContextInput() {
        return PackageSearchParamsUtilsKt.multiItemSearchContextInput(this.packageSearchParams, this.calendarRules, this.psrTelemetryLogger, getTnLEvaluator());
    }

    @Override // com.expedia.packages.common.BaseViewModel, androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        getCompositeDisposable().dispose();
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    public void setDetailState(@NotNull PackageDetailsPageSharedState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C168041(state, null), 3, null);
    }

    @Override // com.expedia.packages.psr.search.p132vm.results.PackagesSearchResultsFragmentViewModel
    public final void setPackageSearchParams(@NotNull PackageSearchParams packageSearchParams) {
        Intrinsics.checkNotNullParameter(packageSearchParams, "<set-?>");
        this.packageSearchParams = packageSearchParams;
    }
}
