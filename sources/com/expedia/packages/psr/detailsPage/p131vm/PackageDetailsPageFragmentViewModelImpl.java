package com.expedia.packages.psr.detailsPage.p131vm;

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
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.hotels.infosite.widgetManager.InfoSiteWidgetManager;
import com.expedia.hotels.utils.UriParameterExtractor;
import com.expedia.packages.C16389R;
import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandler;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.data.PrepareCheckoutData;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository;
import com.expedia.packages.psr.common.ReqResponseLog;
import com.expedia.packages.psr.common.extension.ThrowableExtKt;
import com.expedia.packages.psr.common.interceptors.PackagesUISPrimeMergeTraceIdInterceptor;
import com.expedia.packages.psr.common.tracking.telemetry.PSRTelemetryLogger;
import com.expedia.packages.psr.common.tracking.telemetry.PackagesDetailsPageUsableTimeEvent;
import com.expedia.packages.psr.detailsPage.compose.lodging.LodgingChangeRoomInput;
import com.expedia.packages.psr.detailsPage.data.PackageDetailsPageSharedState;
import com.expedia.packages.psr.detailsPage.data.PackageDetailsPageSharedStateManager;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageEffect;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageEvent;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageFragmentViewModelImpl;
import com.expedia.packages.psr.detailsPage.tracking.PackageDetailsPageTracking;
import com.expedia.packages.psr.network.primers.PSRPrimersRepository;
import com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductRepository;
import com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesRepository;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.shared.data.CheckoutButtonPrimers;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import defpackage.C84422y;
import du3.C23268a;
import gk2.C30310a;
import java.util.Map;
import ke.UiLinkAction;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.FlightNaturalKeyInput;
import oj2.PackagesErrorButton;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p699wb.PackagePriceSummaryQuery;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: PackageDetailsPageFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000¶\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B¯\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012$\b\u0001\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00140\u0012\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J(\u00104\u001a\u00020*2\u0017\u00103\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020100¢\u0006\u0002\b2H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020*2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020*2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020*2\u0006\u0010>\u001a\u00020\u0015H\u0002¢\u0006\u0004\b?\u0010@J\u001f\u0010D\u001a\u00020*2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020\u0015H\u0002¢\u0006\u0004\bD\u0010EJ%\u0010H\u001a\u00020*2\u0014\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00150FH\u0002¢\u0006\u0004\bH\u0010IJ\u001f\u0010N\u001a\u00020*2\u0006\u0010K\u001a\u00020J2\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ\u0018\u0010R\u001a\u00020*2\u0006\u0010Q\u001a\u00020PH\u0082@¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020*H\u0002¢\u0006\u0004\bT\u0010,J\u001f\u0010W\u001a\u00020*2\u0006\u00107\u001a\u00020U2\u0006\u0010V\u001a\u00020\u0016H\u0002¢\u0006\u0004\bW\u0010XJ+\u0010\\\u001a\u00020*2\u0006\u00107\u001a\u00020U2\u0006\u0010Z\u001a\u00020Y2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010_\u001a\u00020*2\u0006\u0010^\u001a\u00020PH\u0002¢\u0006\u0004\b_\u0010`J\u001f\u0010c\u001a\u00020*2\u0006\u0010a\u001a\u00020\u00152\u0006\u0010b\u001a\u00020\u0015H\u0002¢\u0006\u0004\bc\u0010dJ\u0017\u0010f\u001a\u00020*2\u0006\u00107\u001a\u00020eH\u0002¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020*H\u0002¢\u0006\u0004\bh\u0010,J\u0017\u0010i\u001a\u00020*2\u0006\u0010Z\u001a\u00020YH\u0002¢\u0006\u0004\bi\u0010jJ\u000f\u0010l\u001a\u00020kH\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020*2\u0006\u0010V\u001a\u00020nH\u0002¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020*H\u0014¢\u0006\u0004\bq\u0010,J\r\u0010r\u001a\u00020*¢\u0006\u0004\br\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010s\u001a\u0004\bt\u0010uR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010v\u001a\u0004\bw\u0010xR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010y\u001a\u0004\bz\u0010{R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010|R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010}R\u001b\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\r\n\u0004\b\r\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0081\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u0082\u0001R6\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00140\u00128\u0006¢\u0006\u000f\n\u0005\b\u0017\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u0086\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010\u0087\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010\u0088\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010\u0089\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010\u008a\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010\u008b\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010\u008c\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010\u008d\u0001R \u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001e\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u0002010\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001e\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u0002060\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u0002060\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001e\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020:0\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R$\u0010;\u001a\t\u0012\u0004\u0012\u00020:0\u009f\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b;\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R\u001b\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u0002010£\u00018F¢\u0006\b\u001a\u0006\b¤\u0001\u0010¥\u0001R#\u0010©\u0001\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020*008VX\u0096\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010¨\u0001¨\u0006ª\u0001"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageFragmentViewModelImpl;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageFragmentViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedStateManager;", "detailStateManager", "Lcom/expedia/packages/psr/network/primers/PSRPrimersRepository;", "primersRepository", "Lcom/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTracking;", "trackingProvider", "Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;", "psrSelectPackagesRepository", "Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;", "psrMishopUIUpdateProductRepository", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "packagesTelemetryLogger", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "infoSiteWidgetManager", "Lcom/expedia/packages/psr/common/interceptors/PackagesUISPrimeMergeTraceIdInterceptor;", "packagesMergeTraceIdInterceptor", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "pkgSharedViewModel", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "packagesNavSource", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;", "checkoutRepository", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandler;", "flightCardInterInteractionHandler", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedStateManager;Lcom/expedia/packages/psr/network/primers/PSRPrimersRepository;Lcom/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTracking;Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;Ljava/util/Map;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;Lcom/expedia/packages/psr/common/interceptors/PackagesUISPrimeMergeTraceIdInterceptor;Lcom/expedia/packages/shared/PackagesSharedViewModel;Lcom/expedia/packages/shared/PackagesNavigationSource;Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandler;)V", "", "initSubscriptions", "()V", "Lcom/expedia/flights/shared/ToolbarData;", "getToolBarData", "()Lcom/expedia/flights/shared/ToolbarData;", "Lkotlin/Function1;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageState;", "Lkotlin/ExtensionFunctionType;", "reducer", "setState", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "event", "sendEvent", "(Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;)V", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEffect;", "effect", "showEffect", "(Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEffect;)V", "packageOfferID", "updatePackageData", "(Ljava/lang/String;)V", "Lmd0/py0;", "flightsInput", "sessionId", "updateFareChangeData", "(Lmd0/py0;Ljava/lang/String;)V", "Lkotlin/Pair;", "sessionIDWithToken", "extractAndUpdateDetailsSharedData", "(Lkotlin/Pair;)V", "Llq/p1;", "linkAction", "", "isInbound", "handleChangeFlightButtonClicks", "(Llq/p1;Z)V", "Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedState;", "inState", "fetchPrimersData", "(Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logPageUsableData", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "data", "logSuccessfulAPICalls", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;Ljava/lang/Object;)V", "", "error", "errorMessage", "logFailedAPICalls", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;Ljava/lang/Throwable;Ljava/lang/String;)V", "state", "updateSharedState", "(Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedState;)V", "actionId", "misId", "handleSummaryDetailsButtonClicks", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$SummaryDetailsLinkAction;", "handleSummaryDetailsLinkAction", "(Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent$SummaryDetailsLinkAction;)V", "handleModuleRenderFailedActionForCard", "handleModuleRenderFailedAction", "(Ljava/lang/Throwable;)V", "Lcom/expedia/packages/psr/detailsPage/compose/lodging/LodgingChangeRoomInput;", "createLodgingChangeRoomInput", "()Lcom/expedia/packages/psr/detailsPage/compose/lodging/LodgingChangeRoomInput;", "Lwb/s0$b;", "handleCheckoutAction", "(Lwb/s0$b;)V", "onCleared", "handleEvents", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedStateManager;", "Lcom/expedia/packages/psr/network/primers/PSRPrimersRepository;", "Lcom/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTracking;", "getTrackingProvider", "()Lcom/expedia/packages/psr/detailsPage/tracking/PackageDetailsPageTracking;", "Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;", "Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;", "Ljava/util/Map;", "getExtensions", "()Ljava/util/Map;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/packages/psr/common/tracking/telemetry/PSRTelemetryLogger;", "Lcom/expedia/hotels/infosite/widgetManager/InfoSiteWidgetManager;", "Lcom/expedia/packages/psr/common/interceptors/PackagesUISPrimeMergeTraceIdInterceptor;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandler;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Law3/e0;", "_viewState", "Law3/e0;", "Law3/d0;", "_onEvents", "Law3/d0;", "Law3/i0;", "onEvents", "Law3/i0;", "Lzv3/g;", "_effect", "Lzv3/g;", "Law3/i;", "Law3/i;", "getEffect", "()Law3/i;", "Law3/s0;", "getViewState", "()Law3/s0;", "viewState", "getAction", "()Lkotlin/jvm/functions/Function1;", "action", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public class PackageDetailsPageFragmentViewModelImpl extends PackageDetailsPageFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC88748g<PackageDetailsPageEffect> _effect;

    @NotNull
    private final InterfaceC5595d0<PackageDetailsPageEvent> _onEvents;

    @NotNull
    private final InterfaceC5597e0<PackageDetailsPageState> _viewState;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final PackagesPrepareCheckoutRepository checkoutRepository;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final PackageDetailsPageSharedStateManager detailStateManager;

    @NotNull
    private final InterfaceC5604i<PackageDetailsPageEffect> effect;

    @NotNull
    private final Map<Component, Map<String, Object>> extensions;

    @NotNull
    private final FlightCardInterInteractionHandler flightCardInterInteractionHandler;

    @NotNull
    private final InfoSiteWidgetManager infoSiteWidgetManager;

    @NotNull
    private final InterfaceC5605i0<PackageDetailsPageEvent> onEvents;

    @NotNull
    private final PackagesUISPrimeMergeTraceIdInterceptor packagesMergeTraceIdInterceptor;

    @NotNull
    private final PackagesNavigationSource packagesNavSource;

    @NotNull
    private final PSRTelemetryLogger packagesTelemetryLogger;

    @NotNull
    private final PageUsableData pageUsableData;

    @NotNull
    private final PackagesSharedViewModel pkgSharedViewModel;

    @NotNull
    private final PSRPrimersRepository primersRepository;

    @NotNull
    private final PSRMishopUIUpdateProductRepository psrMishopUIUpdateProductRepository;

    @NotNull
    private final PSRSelectPackagesRepository psrSelectPackagesRepository;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final PackageDetailsPageTracking trackingProvider;

    /* compiled from: PackageDetailsPageFragmentViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$handleCheckoutAction$1 */
    public static final class C167091<T> implements InterfaceC88517g {
        public C167091() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PackageDetailsPageState accept$lambda$0(PackageDetailsPageState setState) {
            Intrinsics.checkNotNullParameter(setState, "$this$setState");
            return PackageDetailsPageState.copy$default(setState, false, null, false, null, true, null, null, null, null, null, null, null, null, null, null, null, false, 131055, null);
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(InterfaceC83962c it) {
            Intrinsics.checkNotNullParameter(it, "it");
            PackageDetailsPageFragmentViewModelImpl.this.setState(new Function1() { // from class: com.expedia.packages.psr.detailsPage.vm.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackageDetailsPageFragmentViewModelImpl.C167091.accept$lambda$0((PackageDetailsPageState) obj);
                }
            });
        }
    }

    /* compiled from: PackageDetailsPageFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$handleEvents$1", m123675f = "PackageDetailsPageFragmentViewModelImpl.kt", m123676l = {133}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$handleEvents$1 */
    public static final class C167111 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C167111(Continuation<? super C167111> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackageDetailsPageFragmentViewModelImpl.this.new C167111(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0 interfaceC5605i0 = PackageDetailsPageFragmentViewModelImpl.this.onEvents;
                final PackageDetailsPageFragmentViewModelImpl packageDetailsPageFragmentViewModelImpl = PackageDetailsPageFragmentViewModelImpl.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl.handleEvents.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((PackageDetailsPageEvent) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(PackageDetailsPageEvent packageDetailsPageEvent, Continuation<? super Unit> continuation) {
                        UiLinkAction action;
                        if (packageDetailsPageEvent instanceof PackageDetailsPageEvent.RoomDetailsRoomUpdate) {
                            packageDetailsPageFragmentViewModelImpl.updatePackageData(((PackageDetailsPageEvent.RoomDetailsRoomUpdate) packageDetailsPageEvent).getPackageOfferID());
                        } else if (packageDetailsPageEvent instanceof PackageDetailsPageEvent.SummaryFooterViewButtonAction) {
                            PackageDetailsPageEvent.SummaryFooterViewButtonAction summaryFooterViewButtonAction = (PackageDetailsPageEvent.SummaryFooterViewButtonAction) packageDetailsPageEvent;
                            packageDetailsPageFragmentViewModelImpl.handleSummaryDetailsButtonClicks(summaryFooterViewButtonAction.getActionId(), summaryFooterViewButtonAction.getMisId());
                        } else if (packageDetailsPageEvent instanceof PackageDetailsPageEvent.SummaryDetailsLinkAction) {
                            packageDetailsPageFragmentViewModelImpl.handleSummaryDetailsLinkAction((PackageDetailsPageEvent.SummaryDetailsLinkAction) packageDetailsPageEvent);
                        } else if (packageDetailsPageEvent instanceof PackageDetailsPageEvent.ErrorAction) {
                            packageDetailsPageFragmentViewModelImpl.showEffect(PackageDetailsPageEffect.GoToSRP.INSTANCE);
                        } else if (packageDetailsPageEvent instanceof PackageDetailsPageEvent.ModuleRenderingFailed) {
                            packageDetailsPageFragmentViewModelImpl.handleModuleRenderFailedAction(((PackageDetailsPageEvent.ModuleRenderingFailed) packageDetailsPageEvent).getError());
                        } else if (packageDetailsPageEvent instanceof PackageDetailsPageEvent.FlightModuleRenderFailed) {
                            packageDetailsPageFragmentViewModelImpl.handleModuleRenderFailedActionForCard();
                        } else if (packageDetailsPageEvent instanceof PackageDetailsPageEvent.ChangeRoomError) {
                            packageDetailsPageFragmentViewModelImpl.showEffect(new PackageDetailsPageEffect.ErrorToast(((PackageDetailsPageEvent.ChangeRoomError) packageDetailsPageEvent).getMessage()));
                        } else if (packageDetailsPageEvent instanceof PackageDetailsPageEvent.CheckoutButtonAction) {
                            packageDetailsPageFragmentViewModelImpl.handleCheckoutAction(((PackageDetailsPageEvent.CheckoutButtonAction) packageDetailsPageEvent).getData());
                        } else if (packageDetailsPageEvent instanceof PackageDetailsPageEvent.ErrorActionForCard) {
                            PackageDetailsPageTracking trackingProvider = packageDetailsPageFragmentViewModelImpl.getTrackingProvider();
                            PackageDetailsPageEvent.ErrorActionForCard errorActionForCard = (PackageDetailsPageEvent.ErrorActionForCard) packageDetailsPageEvent;
                            PackagesErrorButton button = errorActionForCard.getData().getButton();
                            trackingProvider.trackClickEvent(button != null ? button.getClientSideAnalytics() : null);
                            PackagesErrorButton button2 = errorActionForCard.getData().getButton();
                            if (button2 != null && (action = button2.getAction()) != null) {
                                packageDetailsPageFragmentViewModelImpl.handleChangeFlightButtonClicks(C30310a.f113355a.m90566b(action), true);
                            }
                        } else if (packageDetailsPageEvent instanceof PackageDetailsPageEvent.ChangeFlightButtonAction) {
                            PackageDetailsPageEvent.ChangeFlightButtonAction changeFlightButtonAction = (PackageDetailsPageEvent.ChangeFlightButtonAction) packageDetailsPageEvent;
                            packageDetailsPageFragmentViewModelImpl.handleChangeFlightButtonClicks(changeFlightButtonAction.getLinkAction(), changeFlightButtonAction.getIsInbound());
                        } else {
                            if (!(packageDetailsPageEvent instanceof PackageDetailsPageEvent.FareSheetButtonAction)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            PackageDetailsPageEvent.FareSheetButtonAction fareSheetButtonAction = (PackageDetailsPageEvent.FareSheetButtonAction) packageDetailsPageEvent;
                            FlightNaturalKeyInput flightsInput = fareSheetButtonAction.getFlightsInput();
                            if (flightsInput != null) {
                                packageDetailsPageFragmentViewModelImpl.updateFareChangeData(flightsInput, fareSheetButtonAction.getSessionId());
                            }
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5605i0.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C167111) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackageDetailsPageFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$initSubscriptions$1", m123675f = "PackageDetailsPageFragmentViewModelImpl.kt", m123676l = {119}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$initSubscriptions$1 */
    public static final class C167121 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C167121(Continuation<? super C167121> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackageDetailsPageFragmentViewModelImpl.this.new C167121(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<PackageDetailsPageSharedState> state = PackageDetailsPageFragmentViewModelImpl.this.detailStateManager.getState();
                final PackageDetailsPageFragmentViewModelImpl packageDetailsPageFragmentViewModelImpl = PackageDetailsPageFragmentViewModelImpl.this;
                InterfaceC5606j<? super PackageDetailsPageSharedState> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl.initSubscriptions.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((PackageDetailsPageSharedState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(PackageDetailsPageSharedState packageDetailsPageSharedState, Continuation<? super Unit> continuation) {
                        Object objFetchPrimersData = packageDetailsPageFragmentViewModelImpl.fetchPrimersData(packageDetailsPageSharedState, continuation);
                        return objFetchPrimersData == C23268a.m68194g() ? objFetchPrimersData : Unit.f159932a;
                    }
                };
                this.label = 1;
                if (state.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C167121) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackageDetailsPageFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$initSubscriptions$2", m123675f = "PackageDetailsPageFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$initSubscriptions$2 */
    public static final class C167132 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C167132(Continuation<? super C167132> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackageDetailsPageFragmentViewModelImpl.this.new C167132(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C78332b<Pair<String, String>> sessionIDAndPriceTokenSubscription = PackageDetailsPageFragmentViewModelImpl.this.pkgSharedViewModel.getSessionIDAndPriceTokenSubscription();
            final PackageDetailsPageFragmentViewModelImpl packageDetailsPageFragmentViewModelImpl = PackageDetailsPageFragmentViewModelImpl.this;
            InterfaceC83962c interfaceC83962cSubscribe = sessionIDAndPriceTokenSubscription.subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl.initSubscriptions.2.1
                @Override // zs3.InterfaceC88517g
                public final void accept(Pair<String, String> pair) {
                    PackageDetailsPageFragmentViewModelImpl packageDetailsPageFragmentViewModelImpl2 = packageDetailsPageFragmentViewModelImpl;
                    Intrinsics.m123812g(pair);
                    packageDetailsPageFragmentViewModelImpl2.extractAndUpdateDetailsSharedData(pair);
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, PackageDetailsPageFragmentViewModelImpl.this.getCompositeDisposable());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C167132) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackageDetailsPageFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$sendEvent$1", m123675f = "PackageDetailsPageFragmentViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$sendEvent$1 */
    public static final class C167141 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PackageDetailsPageEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C167141(PackageDetailsPageEvent packageDetailsPageEvent, Continuation<? super C167141> continuation) {
            super(2, continuation);
            this.$event = packageDetailsPageEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackageDetailsPageFragmentViewModelImpl.this.new C167141(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PackageDetailsPageFragmentViewModelImpl.this._onEvents.mo25601h(this.$event);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C167141) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackageDetailsPageFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$showEffect$1", m123675f = "PackageDetailsPageFragmentViewModelImpl.kt", m123676l = {190}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$showEffect$1 */
    public static final class C167151 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PackageDetailsPageEffect $effect;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C167151(PackageDetailsPageEffect packageDetailsPageEffect, Continuation<? super C167151> continuation) {
            super(2, continuation);
            this.$effect = packageDetailsPageEffect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackageDetailsPageFragmentViewModelImpl.this.new C167151(this.$effect, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g interfaceC88748g = PackageDetailsPageFragmentViewModelImpl.this._effect;
                PackageDetailsPageEffect packageDetailsPageEffect = this.$effect;
                this.label = 1;
                if (interfaceC88748g.mo136340t(packageDetailsPageEffect, this) == objM68194g) {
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
            return ((C167151) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackageDetailsPageFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$updateSharedState$1", m123675f = "PackageDetailsPageFragmentViewModelImpl.kt", m123676l = {392}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl$updateSharedState$1 */
    public static final class C167181 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PackageDetailsPageSharedState $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C167181(PackageDetailsPageSharedState packageDetailsPageSharedState, Continuation<? super C167181> continuation) {
            super(2, continuation);
            this.$state = packageDetailsPageSharedState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackageDetailsPageFragmentViewModelImpl.this.new C167181(this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PackageDetailsPageSharedStateManager packageDetailsPageSharedStateManager = PackageDetailsPageFragmentViewModelImpl.this.detailStateManager;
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
            return ((C167181) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public PackageDetailsPageFragmentViewModelImpl(@NotNull StringSource stringSource, @NotNull TnLEvaluator tnLEvaluator, @NotNull ABTestEvaluator abTestEvaluator, @NotNull PackageDetailsPageSharedStateManager detailStateManager, @NotNull PSRPrimersRepository primersRepository, @NotNull PackageDetailsPageTracking trackingProvider, @NotNull PSRSelectPackagesRepository psrSelectPackagesRepository, @NotNull PSRMishopUIUpdateProductRepository psrMishopUIUpdateProductRepository, @NotNull Map<Component, Map<String, Object>> extensions, @NotNull PageUsableData pageUsableData, @NotNull PSRTelemetryLogger packagesTelemetryLogger, @NotNull InfoSiteWidgetManager infoSiteWidgetManager, @NotNull PackagesUISPrimeMergeTraceIdInterceptor packagesMergeTraceIdInterceptor, @NotNull PackagesSharedViewModel pkgSharedViewModel, @NotNull PackagesNavigationSource packagesNavSource, @NotNull PackagesPrepareCheckoutRepository checkoutRepository, @NotNull FlightCardInterInteractionHandler flightCardInterInteractionHandler) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(detailStateManager, "detailStateManager");
        Intrinsics.checkNotNullParameter(primersRepository, "primersRepository");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(psrSelectPackagesRepository, "psrSelectPackagesRepository");
        Intrinsics.checkNotNullParameter(psrMishopUIUpdateProductRepository, "psrMishopUIUpdateProductRepository");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(packagesTelemetryLogger, "packagesTelemetryLogger");
        Intrinsics.checkNotNullParameter(infoSiteWidgetManager, "infoSiteWidgetManager");
        Intrinsics.checkNotNullParameter(packagesMergeTraceIdInterceptor, "packagesMergeTraceIdInterceptor");
        Intrinsics.checkNotNullParameter(pkgSharedViewModel, "pkgSharedViewModel");
        Intrinsics.checkNotNullParameter(packagesNavSource, "packagesNavSource");
        Intrinsics.checkNotNullParameter(checkoutRepository, "checkoutRepository");
        Intrinsics.checkNotNullParameter(flightCardInterInteractionHandler, "flightCardInterInteractionHandler");
        this.stringSource = stringSource;
        this.tnLEvaluator = tnLEvaluator;
        this.abTestEvaluator = abTestEvaluator;
        this.detailStateManager = detailStateManager;
        this.primersRepository = primersRepository;
        this.trackingProvider = trackingProvider;
        this.psrSelectPackagesRepository = psrSelectPackagesRepository;
        this.psrMishopUIUpdateProductRepository = psrMishopUIUpdateProductRepository;
        this.extensions = extensions;
        this.pageUsableData = pageUsableData;
        this.packagesTelemetryLogger = packagesTelemetryLogger;
        this.infoSiteWidgetManager = infoSiteWidgetManager;
        this.packagesMergeTraceIdInterceptor = packagesMergeTraceIdInterceptor;
        this.pkgSharedViewModel = pkgSharedViewModel;
        this.packagesNavSource = packagesNavSource;
        this.checkoutRepository = checkoutRepository;
        this.flightCardInterInteractionHandler = flightCardInterInteractionHandler;
        this.compositeDisposable = new C83961b();
        this._viewState = C5629u0.m25784a(new PackageDetailsPageState(false, null, false, null, false, null, getToolBarData(), null, null, null, null, createLodgingChangeRoomInput(), null, null, null, flightCardInterInteractionHandler, false, 96191, null));
        InterfaceC5595d0<PackageDetailsPageEvent> interfaceC5595d0M25715b = C5609k0.m25715b(1, 32, null, 4, null);
        this._onEvents = interfaceC5595d0M25715b;
        this.onEvents = interfaceC5595d0M25715b;
        InterfaceC88748g<PackageDetailsPageEffect> interfaceC88748gM278926b = C88751j.m278926b(0, null, null, 7, null);
        this._effect = interfaceC88748gM278926b;
        this.effect = C5608k.m25674Y(interfaceC88748gM278926b);
        initSubscriptions();
        handleEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_action_$lambda$0(PackageDetailsPageFragmentViewModelImpl packageDetailsPageFragmentViewModelImpl, PackageDetailsPageEvent act) {
        Intrinsics.checkNotNullParameter(act, "act");
        packageDetailsPageFragmentViewModelImpl.sendEvent(act);
        return Unit.f159932a;
    }

    private final LodgingChangeRoomInput createLodgingChangeRoomInput() {
        return new LodgingChangeRoomInput(this.infoSiteWidgetManager.shouldShowPriceDetails(), false, true, null, true, false, TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null), true, true, true, TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.LEGACY_FALLBACK_DEPRECATED_ON_SUVR, false, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void extractAndUpdateDetailsSharedData(Pair<String, String> sessionIDWithToken) {
        String strM122970e = sessionIDWithToken.m122970e();
        String strM122971f = sessionIDWithToken.m122971f();
        if (strM122971f == null) {
            strM122971f = "";
        }
        updateSharedState(new PackageDetailsPageSharedState(strM122970e, strM122971f, this.detailStateManager.getState().getValue().getPropertySearchCriteriaInput(), this.detailStateManager.getState().getValue().getFlightSearchCriteriaInput()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchPrimersData(PackageDetailsPageSharedState packageDetailsPageSharedState, Continuation<? super Unit> continuation) {
        if (packageDetailsPageSharedState.getSessionId() == null) {
            return Unit.f159932a;
        }
        getRoutineJobs().add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new C16705x7c66c90d(null, this, packageDetailsPageSharedState, this, packageDetailsPageSharedState), 3, null));
        return Unit.f159932a;
    }

    private final ToolbarData getToolBarData() {
        return new ToolbarData(this.stringSource.fetch(C16389R.string.nav_package_details), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleChangeFlightButtonClicks(FlightsAction linkAction, boolean isInbound) {
        String orDefault;
        FlightsAction.RelativeURI relativeURI = linkAction.getRelativeURI();
        if (relativeURI == null || (orDefault = new UriParameterExtractor(relativeURI.getRelativePath()).extractParameters().getOrDefault("misId", null)) == null) {
            return;
        }
        this.packagesNavSource.navigateFromPackageSearchResultsToFlightResults(orDefault, linkAction, isInbound);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCheckoutAction(final PackagePriceSummaryQuery.CheckoutButtonPrimer data) {
        CheckoutButtonPrimers checkoutButtonPrimers = PackageDetailsGraphQLExtensionsKt.toCheckoutButtonPrimers(data);
        InterfaceC83962c interfaceC83962cSubscribe = this.checkoutRepository.prepareCheckout(checkoutButtonPrimers.getProducts(), checkoutButtonPrimers.getTotalPrice(), checkoutButtonPrimers.getCheckoutOptions()).doOnSubscribe(new C167091()).doOnComplete(new InterfaceC88511a() { // from class: com.expedia.packages.psr.detailsPage.vm.a
            @Override // zs3.InterfaceC88511a
            public final void run() {
                PackageDetailsPageFragmentViewModelImpl.handleCheckoutAction$lambda$16(this.f53691d);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.psr.detailsPage.vm.PackageDetailsPageFragmentViewModelImpl.handleCheckoutAction.3
            @Override // zs3.InterfaceC88517g
            public final void accept(PrepareCheckoutData it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.getFailureReason() != null) {
                    PackageDetailsPageFragmentViewModelImpl.this.getTrackingProvider().trackClickEvent(data.getErrorAnalytics().getClientSideAnalytics());
                } else if (it.getCheckoutUrl() != null) {
                    PackageDetailsPageFragmentViewModelImpl.this.packagesNavSource.navigateToWebCKOFromDetailsPage(it.getCheckoutUrl());
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCheckoutAction$lambda$16(PackageDetailsPageFragmentViewModelImpl packageDetailsPageFragmentViewModelImpl) {
        packageDetailsPageFragmentViewModelImpl.setState(new Function1() { // from class: com.expedia.packages.psr.detailsPage.vm.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageDetailsPageFragmentViewModelImpl.handleCheckoutAction$lambda$16$lambda$15((PackageDetailsPageState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageDetailsPageState handleCheckoutAction$lambda$16$lambda$15(PackageDetailsPageState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return PackageDetailsPageState.copy$default(setState, false, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, false, 131055, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleModuleRenderFailedAction(final Throwable error) {
        setState(new Function1() { // from class: com.expedia.packages.psr.detailsPage.vm.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageDetailsPageFragmentViewModelImpl.handleModuleRenderFailedAction$lambda$14(error, this, (PackageDetailsPageState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageDetailsPageState handleModuleRenderFailedAction$lambda$14(Throwable th4, PackageDetailsPageFragmentViewModelImpl packageDetailsPageFragmentViewModelImpl, PackageDetailsPageState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return PackageDetailsPageState.copy$default(setState, false, ThrowableExtKt.ifNoConnectivity(th4) ? PackageDetailsPageStateKt.getDetailsNetworkError(packageDetailsPageFragmentViewModelImpl.stringSource) : packageDetailsPageFragmentViewModelImpl._viewState.getValue().getDefaultErrorData(), false, null, false, null, null, null, null, null, null, null, null, null, null, null, false, 131068, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleModuleRenderFailedActionForCard() {
        setState(new Function1() { // from class: com.expedia.packages.psr.detailsPage.vm.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageDetailsPageFragmentViewModelImpl.handleModuleRenderFailedActionForCard$lambda$13(this.f53695d, (PackageDetailsPageState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageDetailsPageState handleModuleRenderFailedActionForCard$lambda$13(PackageDetailsPageFragmentViewModelImpl packageDetailsPageFragmentViewModelImpl, PackageDetailsPageState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return PackageDetailsPageState.copy$default(setState, false, null, false, null, false, null, null, null, null, null, null, null, null, packageDetailsPageFragmentViewModelImpl._viewState.getValue().getFlightDefaultError(), null, null, false, 122878, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSummaryDetailsButtonClicks(String actionId, String misId) {
        if (Intrinsics.m123810e(actionId, PackagesConstants.CHANGE_STAY_ACTION_ID)) {
            this.packagesNavSource.navigateFromPackageSearchResultsToHotelResults(misId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSummaryDetailsLinkAction(PackageDetailsPageEvent.SummaryDetailsLinkAction event) {
        ShoppingPathPrimers.PropertyPrimers propertyPrimers;
        PropertyNaturalKey propertyNaturalKey;
        if (Intrinsics.m123810e(event.getLinkAction().getActionId(), "propertyDetailsId")) {
            String propertyId = null;
            String orDefault = new UriParameterExtractor(event.getLinkAction().getResource().getValue()).extractParameters().getOrDefault("misId", null);
            if (orDefault != null) {
                ShoppingPathPrimers shoppingPathPrimers = this._viewState.getValue().getShoppingPathPrimers();
                if (shoppingPathPrimers != null && (propertyPrimers = shoppingPathPrimers.getPropertyPrimers()) != null && (propertyNaturalKey = propertyPrimers.getPropertyNaturalKey()) != null) {
                    propertyId = propertyNaturalKey.getPropertyId();
                }
                if (propertyId == null) {
                    propertyId = "";
                }
                this.packagesNavSource.navigateFromPackageSearchResultsToHotelDetails(propertyId, orDefault);
            }
        }
    }

    private final void initSubscriptions() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C167121(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C167132(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logFailedAPICalls(SystemEvent event, Throwable error, String errorMessage) {
        PSRTelemetryLogger pSRTelemetryLogger = this.packagesTelemetryLogger;
        ShoppingPathPrimers shoppingPathPrimers = this._viewState.getValue().getShoppingPathPrimers();
        String strM265625a = shoppingPathPrimers != null ? C84422y.m265625a(shoppingPathPrimers) : null;
        if (strM265625a == null) {
            strM265625a = "";
        }
        Pair pair = new Pair(ReqResponseLog.DETAILS_PAGE_KEY_REQUEST_PARAM, strM265625a);
        if (errorMessage == null && (errorMessage = error.getMessage()) == null) {
            errorMessage = "";
        }
        pSRTelemetryLogger.log(event, C41077t.m123594n(pair, new Pair(ReqResponseLog.DETAILS_PAGE_KEY_ERROR, errorMessage)), error);
    }

    public static /* synthetic */ void logFailedAPICalls$default(PackageDetailsPageFragmentViewModelImpl packageDetailsPageFragmentViewModelImpl, SystemEvent systemEvent, Throwable th4, String str, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logFailedAPICalls");
        }
        if ((i14 & 4) != 0) {
            str = null;
        }
        packageDetailsPageFragmentViewModelImpl.logFailedAPICalls(systemEvent, th4, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logPageUsableData() {
        PageUsableData.markAllViewsLoaded$default(this.pageUsableData, 0L, 1, null);
        Long loadTimeInMillis = this.pageUsableData.getLoadTimeInMillis();
        if (loadTimeInMillis != null) {
            getTrackingProvider().trackPackageDetailsPageLoad();
            getTrackingProvider().trackPackageDetailsPageUsableTime(loadTimeInMillis, 0L);
            PSRTelemetryLogger.DefaultImpls.log$default(this.packagesTelemetryLogger, new PackagesDetailsPageUsableTimeEvent(), C41077t.m123594n(new Pair("PUT", loadTimeInMillis.toString()), new Pair("pageName", getTrackingProvider().getPageName())), null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logSuccessfulAPICalls(SystemEvent event, Object data) {
        PSRTelemetryLogger.DefaultImpls.log$default(this.packagesTelemetryLogger, event, C41076s.m123584f(new Pair(ReqResponseLog.KEY_REQUEST_PARAM, C84422y.m265625a(data))), null, 4, null);
    }

    private final void sendEvent(PackageDetailsPageEvent event) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C167141(event, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(Function1<? super PackageDetailsPageState, PackageDetailsPageState> reducer) {
        this._viewState.setValue(reducer.invoke(getViewState().getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(PackageDetailsPageEffect effect) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C167151(effect, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateFareChangeData(FlightNaturalKeyInput flightsInput, String sessionId) {
        getRoutineJobs().add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new C16706xabaaef0e(null, this, sessionId, flightsInput, this), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePackageData(String packageOfferID) {
        String sessionId = this.detailStateManager.getState().getValue().getSessionId();
        if (sessionId == null) {
            sessionId = "";
        }
        getRoutineJobs().add(C84086k.m264625d(C4089e1.m18680a(this), null, null, new C16707xb2c3dace(null, this, sessionId, packageOfferID, this), 3, null));
    }

    private final void updateSharedState(PackageDetailsPageSharedState state) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C167181(state, null), 3, null);
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @Override // com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageFragmentViewModel
    @NotNull
    public Function1<PackageDetailsPageEvent, Unit> getAction() {
        return new Function1() { // from class: com.expedia.packages.psr.detailsPage.vm.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackageDetailsPageFragmentViewModelImpl._get_action_$lambda$0(this.f53692d, (PackageDetailsPageEvent) obj);
            }
        };
    }

    @Override // com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageFragmentViewModel
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageFragmentViewModel
    @NotNull
    public InterfaceC5604i<PackageDetailsPageEffect> getEffect() {
        return this.effect;
    }

    @NotNull
    public final Map<Component, Map<String, Object>> getExtensions() {
        return this.extensions;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @Override // com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageFragmentViewModel
    @NotNull
    public PackageDetailsPageTracking getTrackingProvider() {
        return this.trackingProvider;
    }

    @Override // com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageFragmentViewModel
    @NotNull
    public final InterfaceC5625s0<PackageDetailsPageState> getViewState() {
        return this._viewState;
    }

    public final void handleEvents() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C167111(null), 3, null);
    }

    @Override // com.expedia.packages.common.BaseViewModel, androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        getCompositeDisposable().dispose();
    }
}
