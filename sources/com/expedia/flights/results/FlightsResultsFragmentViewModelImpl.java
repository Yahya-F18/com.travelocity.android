package com.expedia.flights.results;

import android.graphics.drawable.Drawable;
import androidx.view.AbstractC4088e0;
import androidx.view.C4089e1;
import androidx.view.C4103j0;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import bq1.FooterLoaderData;
import com.expedia.analytics.RemoteLoggerExtensionsKt;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.IHtmlCompat;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.SuggestionStrUtils;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.C14424R;
import com.expedia.flights.fdo.domain.FlightsDetailSearchParams;
import com.expedia.flights.results.FlightsResultBottomSheetState;
import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchUseCase;
import com.expedia.flights.results.navigation.NavigationEvent;
import com.expedia.flights.results.performance.FlightResultsKeyComponentsKt;
import com.expedia.flights.results.performance.PackagesFSRKeyComponents;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.FlightsSearchHandlerState;
import com.expedia.flights.search.params.FlightExtensions;
import com.expedia.flights.search.params.FlightSearchResponse;
import com.expedia.flights.search.params.FlightSearchTriggerSource;
import com.expedia.flights.search.params.FlightsMetaParams;
import com.expedia.flights.search.params.FlightsSearch;
import com.expedia.flights.search.params.FlightsSearchResult;
import com.expedia.flights.search.params.SlicesHolder;
import com.expedia.flights.search.utils.DurationRecorder;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.Screen;
import com.expedia.flights.shared.ScreenType;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.flights.shared.ToolbarDataProvider;
import com.expedia.flights.shared.accessibility.AccessibilityProvider;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.flights.shared.statemanagers.ResultsErrorHandler;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expedia.flights.shared.tracking.MergeTraces;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.performance.tracker.model.ScreenId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import du3.C23268a;
import e30.AndroidMultiItemStepIndicatorQuery;
import j62.NearbyAirportsCardData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import k62.NearbyAirportsSheetData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l32.Date;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.FlightsSearchContextInput;
import md0.InsuranceCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.b41;
import md0.g31;
import md0.t11;
import md3.AbstractC52073a;
import mr3.InterfaceC53109a;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p307i2.C33519j;
import p415lq.ErrorMessaging;
import p43.InterfaceViewOnClickListenerC59475d;
import p43.StepIndicatorData;
import p714wr.FlightsStandardOffer;
import p714wr.FlightsUniversalSortAndFilterResult;
import p749xq.PackagesNearbyAirportsQuery;
import p819zq.NearbyAirportSelectionFragment;
import p819zq.NearbyAirportStandardMessagingCardFragment;
import ro.AndroidFlightsResultsFlightsSearchQuery;
import tj0.ComponentFailed;
import tj0.ComponentReadyForInteraction;
import tj0.InterfaceC72640c0;
import tj0.ViewUnload;
import tj0.ViewUsable;
import uz2.AbstractC76863d;
import vt3.C78331a;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: FlightsResultsFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001Bç\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u000e\b\u0001\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012$\b\u0001\u00103\u001a\u001e\u0012\u0004\u0012\u00020/\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u000102\u0018\u0001000.¢\u0006\u0004\b4\u00105J\u001d\u0010:\u001a\u0002092\f\u00108\u001a\b\u0012\u0004\u0012\u00020706H\u0002¢\u0006\u0004\b:\u0010;J;\u0010F\u001a\u0002092\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<2\n\u0010A\u001a\u00060?j\u0002`@2\b\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bF\u0010GJ5\u0010I\u001a\u0002092\u0006\u0010>\u001a\u00020H2\n\u0010A\u001a\u00060?j\u0002`@2\b\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bI\u0010JJA\u0010K\u001a\u0002092\"\u00103\u001a\u001e\u0012\u0004\u0012\u00020/\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u000102\u0018\u0001000.2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<H\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u000209H\u0002¢\u0006\u0004\bM\u0010NJ\u001f\u0010Q\u001a\u0002092\u0006\u0010O\u001a\u00020=2\u0006\u0010P\u001a\u00020\u0017H\u0002¢\u0006\u0004\bQ\u0010RJ%\u0010T\u001a\u0002092\b\u0010S\u001a\u0004\u0018\u0001012\n\u0010A\u001a\u00060?j\u0002`@H\u0002¢\u0006\u0004\bT\u0010UJ!\u0010Z\u001a\u0002092\u0006\u0010W\u001a\u00020V2\b\u0010Y\u001a\u0004\u0018\u00010XH\u0002¢\u0006\u0004\bZ\u0010[J\u0017\u0010^\u001a\u0002092\u0006\u0010]\u001a\u00020\\H\u0002¢\u0006\u0004\b^\u0010_JM\u0010g\u001a\u0002092\u0006\u0010`\u001a\u00020V2\u0006\u0010a\u001a\u00020V2\b\u0010b\u001a\u0004\u0018\u00010V2\b\u0010c\u001a\u0004\u0018\u0001012\b\u0010e\u001a\u0004\u0018\u00010d2\u0006\u0010P\u001a\u00020\u00172\u0006\u0010f\u001a\u00020\u0017H\u0002¢\u0006\u0004\bg\u0010hJ\u0019\u0010i\u001a\u0002092\b\u0010C\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bi\u0010jJ1\u0010m\u001a\u0002092\b\u0010>\u001a\u0004\u0018\u00010k2\u0016\u0010l\u001a\u0012\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u000102\u0018\u000100H\u0002¢\u0006\u0004\bm\u0010nJ3\u0010q\u001a\u0012\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u00010p2\b\u0010>\u001a\u0004\u0018\u00010k2\b\u0010o\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020\u0017H\u0002¢\u0006\u0004\bs\u0010tJ\u0019\u0010v\u001a\u0002092\b\u0010u\u001a\u0004\u0018\u00010\\H\u0016¢\u0006\u0004\bv\u0010_J\u001b\u0010w\u001a\u0002092\n\u0010A\u001a\u00060?j\u0002`@H\u0016¢\u0006\u0004\bw\u0010xJ\u0019\u0010{\u001a\u0002092\b\u0010z\u001a\u0004\u0018\u00010yH\u0016¢\u0006\u0004\b{\u0010|J\u0017\u0010~\u001a\u0002092\u0006\u0010}\u001a\u00020\u0017H\u0016¢\u0006\u0004\b~\u0010\u007fJ.\u0010\u0084\u0001\u001a\u001e\u0012\u0019\u0012\u0017\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0005\u0012\u00030\u0083\u00010p0\u0081\u00010\u0080\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001c\u0010\u0088\u0001\u001a\u00030\u0087\u00012\u0007\u0010\u0086\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0012\u0010\u008a\u0001\u001a\u00020\fH\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0011\u0010\u008c\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\b\u008c\u0001\u0010tJ\u0011\u0010\u008d\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\b\u008d\u0001\u0010tJ\u0015\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001e\u0010\u0093\u0001\u001a\u00030\u0092\u00012\t\u0010\u0091\u0001\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0012\u0010\u0095\u0001\u001a\u000201H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0014\u0010\u0097\u0001\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0096\u0001J\u0014\u0010\u0098\u0001\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0096\u0001J(\u0010\u009c\u0001\u001a\u0002092\b\u0010\u009a\u0001\u001a\u00030\u0099\u00012\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0099\u0001H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0011\u0010\u009e\u0001\u001a\u000209H\u0016¢\u0006\u0005\b\u009e\u0001\u0010NJ\u0012\u0010\u009f\u0001\u001a\u00020?H\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0012\u0010¡\u0001\u001a\u000201H\u0016¢\u0006\u0006\b¡\u0001\u0010\u0096\u0001J\u0012\u0010¢\u0001\u001a\u000201H\u0016¢\u0006\u0006\b¢\u0001\u0010\u0096\u0001J\u0015\u0010¤\u0001\u001a\u0005\u0018\u00010£\u0001H\u0016¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u0014\u0010¦\u0001\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0006\b¦\u0001\u0010\u0096\u0001J\u0014\u0010§\u0001\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0006\b§\u0001\u0010\u0096\u0001J\u0014\u0010¨\u0001\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0006\b¨\u0001\u0010\u0096\u0001J\u001c\u0010«\u0001\u001a\u0002092\b\u0010ª\u0001\u001a\u00030©\u0001H\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0011\u0010\u00ad\u0001\u001a\u000209H\u0016¢\u0006\u0005\b\u00ad\u0001\u0010NJ\u0013\u0010¯\u0001\u001a\u00030®\u0001H\u0016¢\u0006\u0006\b¯\u0001\u0010°\u0001J3\u0010²\u0001\u001a\u0002092\r\u0010>\u001a\t\u0012\u0004\u0012\u00020=0±\u00012\b\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0006\b²\u0001\u0010³\u0001J%\u0010¶\u0001\u001a\u0002092\u0011\u0010µ\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010´\u00010\u0081\u0001H\u0016¢\u0006\u0006\b¶\u0001\u0010·\u0001J%\u0010¹\u0001\u001a\u0002092\u0011\u0010µ\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010¸\u00010\u0081\u0001H\u0016¢\u0006\u0006\b¹\u0001\u0010·\u0001J2\u0010¾\u0001\u001a\n\u0012\u0005\u0012\u00030½\u00010¼\u00012\u0016\u0010µ\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030»\u00010º\u00010\u0081\u0001H\u0016¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\"\u0010À\u0001\u001a\u0002092\u000e\u00108\u001a\n\u0012\u0005\u0012\u00030½\u00010¼\u0001H\u0016¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u0011\u0010Â\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\bÂ\u0001\u0010tJ\u0011\u0010Ã\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\bÃ\u0001\u0010tJ\u0011\u0010Ä\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\bÄ\u0001\u0010tJ\u001c\u0010Ç\u0001\u001a\u0002092\b\u0010Æ\u0001\u001a\u00030Å\u0001H\u0016¢\u0006\u0006\bÇ\u0001\u0010È\u0001J$\u0010Í\u0001\u001a\u0002092\b\u0010Ê\u0001\u001a\u00030É\u00012\u0006\u0010C\u001a\u00020BH\u0000¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u0011\u0010Î\u0001\u001a\u000209H\u0014¢\u0006\u0005\bÎ\u0001\u0010NJ\u001d\u0010Ð\u0001\u001a\u0004\u0018\u0001012\u0007\u0010Ï\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J\u0015\u0010Ò\u0001\u001a\u0005\u0018\u00010½\u0001H\u0016¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u0015\u0010Ô\u0001\u001a\u0005\u0018\u00010¸\u0001H\u0016¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J \u0010Ö\u0001\u001a\b\u0012\u0004\u0012\u000201062\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0006\bÖ\u0001\u0010×\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010Ø\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010Ù\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010Ú\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010Û\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010Ü\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010Ý\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010Þ\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010ß\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010à\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010á\u0001R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\u000f\n\u0005\b\u0018\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001R\u0015\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010å\u0001R\u0015\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010æ\u0001R\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010ç\u0001R\u0015\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010è\u0001R\u001b\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010é\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010ê\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010ë\u0001R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010ì\u0001R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010í\u0001R1\u00103\u001a\u001e\u0012\u0004\u0012\u00020/\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u000102\u0018\u0001000.8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010î\u0001R\u001d\u0010ð\u0001\u001a\u00030ï\u00018\u0006¢\u0006\u0010\n\u0006\bð\u0001\u0010ñ\u0001\u001a\u0006\bò\u0001\u0010ó\u0001R\u0019\u0010ô\u0001\u001a\u00020k8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u001a\u0010Æ\u0001\u001a\u00030Å\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÆ\u0001\u0010ö\u0001R\u001c\u0010÷\u0001\u001a\u0005\u0018\u00010½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u001c\u0010ù\u0001\u001a\u0005\u0018\u00010¸\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R%\u0010û\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bû\u0001\u0010â\u0001\u001a\u0006\bü\u0001\u0010ä\u0001R\u0019\u0010ý\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0019\u0010ÿ\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010þ\u0001R\u0019\u0010\u0080\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010þ\u0001R\u001b\u0010\u0081\u0002\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010\u0082\u0002R\u001b\u0010\u0083\u0002\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0084\u0002R\u001b\u0010\u0085\u0002\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0084\u0002R\u001e\u0010\u0087\u0002\u001a\t\u0012\u0004\u0012\u0002010\u0086\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0088\u0002R&\u0010\u008a\u0002\u001a\t\u0012\u0004\u0012\u0002010\u0089\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008a\u0002\u0010\u008b\u0002\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002R%\u0010\u0090\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u0002020\u008f\u00020\u008e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R'\u0010\u0094\u0002\u001a\n\u0012\u0005\u0012\u00030\u0093\u00020\u0092\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0094\u0002\u0010\u0095\u0002\u001a\u0006\b\u0096\u0002\u0010\u0097\u0002R!\u0010\u0099\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0098\u00020\u008e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0002\u0010\u0091\u0002R'\u0010\u009a\u0002\u001a\n\u0012\u0005\u0012\u00030\u0098\u00020\u0089\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009a\u0002\u0010\u008b\u0002\u001a\u0006\b\u009b\u0002\u0010\u008d\u0002R\u001a\u0010\u009d\u0002\u001a\u00030\u009c\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u009e\u0002R#\u0010A\u001a\u00060?j\u0002`@8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009f\u0002\u0010 \u0002\u001a\u0006\b¡\u0002\u0010 \u0001R\u0019\u0010]\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b]\u0010¢\u0002R\u0019\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bz\u0010£\u0002R\u0019\u0010¤\u0002\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010þ\u0001R!\u0010©\u0002\u001a\u00030¥\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¦\u0002\u0010 \u0002\u001a\u0006\b§\u0002\u0010¨\u0002R\u001f\u0010«\u0002\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bª\u0002\u0010 \u0002\u001a\u0005\b«\u0002\u0010tR\u0019\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bC\u0010¬\u0002R3\u0010®\u0002\u001a\u001e\u0012\u0019\u0012\u0017\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030\u0082\u0001\u0012\u0005\u0012\u00030\u0083\u00010p0\u0081\u00010\u00ad\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0002\u0010¯\u0002R'\u0010±\u0002\u001a\n\u0012\u0005\u0012\u00030°\u00020\u008e\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b±\u0002\u0010\u0091\u0002\u001a\u0006\b²\u0002\u0010³\u0002R'\u0010¶\u0002\u001a\n\u0012\u0005\u0012\u00030µ\u00020´\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¶\u0002\u0010·\u0002\u001a\u0006\b¸\u0002\u0010¹\u0002R.\u0010º\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030½\u00010\u0081\u00010´\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bº\u0002\u0010·\u0002\u001a\u0006\b»\u0002\u0010¹\u0002R\u001f\u0010¼\u0002\u001a\u00020V8\u0016X\u0096D¢\u0006\u0010\n\u0006\b¼\u0002\u0010½\u0002\u001a\u0006\b¾\u0002\u0010¿\u0002R%\u0010Ã\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u0002020\u008f\u00020À\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÁ\u0002\u0010Â\u0002¨\u0006Ä\u0002"}, m122960d2 = {"Lcom/expedia/flights/results/FlightsResultsFragmentViewModelImpl;", "Lcom/expedia/flights/results/FlightsResultsFragmentViewModel;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "flightsSharedViewModel", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;", "htmlCompat", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "drawableFinder", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "accessibilityProvider", "Lcom/expedia/flights/shared/statemanagers/ResultsErrorHandler;", "resultsErrorHandler", "Lcom/expedia/flights/shared/ToolbarDataProvider;", "toolbarDataProvider", "Lcom/expedia/flights/shared/tracking/MergeTraces;", "mergeTraces", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "flightsStepIndicatorAdapter", "Lvt3/b;", "", "floatingLoader", "Lcom/expedia/bookings/services/NonFatalLogger;", "nonFatalLogger", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "pageIdentityProvider", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lmr3/a;", "Lcom/expedia/flights/search/utils/DurationRecorder;", "durationRecorder", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchUseCase;", "flightsFlexSearchUseCase", "Lcom/expedia/flights/results/FlightResultsShareDataSource;", "shareDataSource", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "", "extensionsData", "<init>", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;Lcom/expedia/flights/shared/statemanagers/ResultsErrorHandler;Lcom/expedia/flights/shared/ToolbarDataProvider;Lcom/expedia/flights/shared/tracking/MergeTraces;Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;Lvt3/b;Lcom/expedia/bookings/services/NonFatalLogger;Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;Lmr3/a;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchUseCase;Lcom/expedia/flights/results/FlightResultsShareDataSource;Ltj0/c0;Lcom/expedia/bookings/platformfeatures/user/UserState;Ljava/util/Map;)V", "", "Lro/c$m;", "data", "", "chooseAndOpenDesiredSheet", "(Ljava/util/List;)V", "Lcom/expedia/bookings/androidcommon/repository/Result$Success;", "Lcom/expedia/flights/search/params/FlightSearchResponse;", "searchData", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "Lcom/expedia/performance/tracker/model/ScreenId;", "screenId", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "flightsResultsTracking", "processResultSuccessData", "(Lcom/expedia/bookings/androidcommon/repository/Result$Success;ILcom/expedia/performance/tracker/model/ScreenId;Lcom/expedia/flights/results/tracking/FlightsResultsTracking;)V", "Lcom/expedia/bookings/androidcommon/repository/Result$Error;", "processResultErrorData", "(Lcom/expedia/bookings/androidcommon/repository/Result$Error;ILcom/expedia/performance/tracker/model/ScreenId;Lcom/expedia/flights/results/tracking/FlightsResultsTracking;)V", "storeExtensions", "(Ljava/util/Map;Lcom/expedia/bookings/androidcommon/repository/Result$Success;)V", "reportRunningExperiments", "()V", "flightSearchResponse", "isNff", "logPageUsableTime", "(Lcom/expedia/flights/search/params/FlightSearchResponse;Z)V", "journeyContinuationId", "observeSearchHandlerState", "(Ljava/lang/String;I)V", "", "flightSearchDuration", "Lcom/expedia/flights/search/params/SlicesHolder;", "sliceHolder", "logFlightSearchDuration", "(JLcom/expedia/flights/search/params/SlicesHolder;)V", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "flightSearchParams", "refreshOnLogin", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;)V", "put", "so", "nso", "paginationConfigHash", "Lmd0/b41;", "fareSeparationType", "cacheHit", "logPutInSplunk", "(JJLjava/lang/Long;Ljava/lang/String;Lmd0/b41;ZZ)V", "logPerformanceTrackerScreenEvents", "(Lcom/expedia/performance/tracker/model/ScreenId;)V", "Lcom/expedia/flights/search/params/FlightsSearch;", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "saveErrorNode", "(Lcom/expedia/flights/search/params/FlightsSearch;Ljava/util/Map;)V", "pageName", "Lkotlin/Pair;", "getErrorToolbarData", "(Lcom/expedia/flights/search/params/FlightsSearch;Ljava/lang/String;)Lkotlin/Pair;", "checkFlexVisibility", "()Z", "flightSearchParam", "setFlightSearchParam", "setLegNumber", "(I)V", "Lmd0/db3;", "shoppingContextInput", "setShoppingContextInput", "(Lmd0/db3;)V", "isFromPackage", "setIsFromPackage", "(Z)V", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lj62/a;", "Lk62/b;", "getPackagesNearbyAirportsLiveData", "()Landroidx/lifecycle/e0;", "forcePackageFormatting", "Lcom/expedia/flights/shared/ToolbarData;", "getToolBarData", "(Z)Lcom/expedia/flights/shared/ToolbarData;", "getAccessibilityProvider", "()Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "shouldShowShare", "shouldUseSSSButton", "Lcom/expedia/flights/results/FlightsResultsShareData;", "getShareData", "()Lcom/expedia/flights/results/FlightsResultsShareData;", "journeyIdentifier", "Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;", "getFlightsDetailParams", "(Ljava/lang/String;)Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;", "getLoadingLocationString", "()Ljava/lang/String;", "getPinnedFlightUnavailableMessaging", "getCheapestListingPrice", "Ll32/a;", "departureDate", "returnDate", "invokeFlexibleSearchForDate", "(Ll32/a;Ll32/a;)V", "navigateToSortAndFilter", "getFilterCount", "()I", "getFilterTitle", "getFilterAccessibilityMessage", "Landroid/graphics/drawable/Drawable;", "getIconDrawable", "()Landroid/graphics/drawable/Drawable;", "getAccessibilityStringOnResultsReceived", "getAccessibilityStringForSortedBy", "getAccessibilityStringForFilteredBy", "Lwr/cf$b0;", "sheetData", "openFlightsBottomSheet", "(Lwr/cf$b0;)V", "closeFlightBottomSheet", "Lbq1/e;", "getPackageNewLoadingFooterData", "()Lbq1/e;", "Lcom/expedia/bookings/androidcommon/repository/Result;", "processFlightsSearchResultResponse", "(Lcom/expedia/bookings/androidcommon/repository/Result;Lcom/expedia/performance/tracker/model/ScreenId;Lcom/expedia/flights/results/tracking/FlightsResultsTracking;)V", "Lxq/a$c;", "result", "processPackagesNearbyAirportsResponse", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;)V", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "processCustomerNotificationsResponse", "Lma/e;", "Le30/a$e;", "Ljava/util/Optional;", "Lp43/c;", "mapToStepIndicatorData", "(Lcom/expedia/bookings/platformfeatures/result/EGResult;)Ljava/util/Optional;", "processFlightStepIndicatorResult", "(Ljava/util/Optional;)V", "isFlexGridV2AuthEnabled", "isFlexGridV2UnauthEnabled", "getIsFirstSliceSuccessReceived", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "setNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "", "throwable", "logErrorEvent$flights_release", "(Ljava/lang/Throwable;Lcom/expedia/performance/tracker/model/ScreenId;)V", "logErrorEvent", "onCleared", "isLoading", "getFlightResultsLoadingAccessibilityString", "(Z)Ljava/lang/String;", "getStepIndicatorSteps", "()Lp43/c;", "getCustomerNotificationsData", "()Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "getKeyComponentIDs", "(Lcom/expedia/performance/tracker/model/ScreenId;)Ljava/util/List;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/IHtmlCompat;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "Lcom/expedia/flights/shared/accessibility/AccessibilityProvider;", "Lcom/expedia/flights/shared/statemanagers/ResultsErrorHandler;", "Lcom/expedia/flights/shared/ToolbarDataProvider;", "Lcom/expedia/flights/shared/tracking/MergeTraces;", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "Lvt3/b;", "getFloatingLoader", "()Lvt3/b;", "Lcom/expedia/bookings/services/NonFatalLogger;", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lmr3/a;", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchUseCase;", "Lcom/expedia/flights/results/FlightResultsShareDataSource;", "Ltj0/c0;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Ljava/util/Map;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "cachedSearchResult", "Lcom/expedia/flights/search/params/FlightsSearch;", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "stepIndicatorSteps", "Lp43/c;", "customerNotificationsData", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "floatingLoaderSubject", "getFloatingLoaderSubject", "trackPageUsableTime", "Z", "isFirstSliceSuccessReceived", "trackPageLoadedEvent", "cheapestListingPrice", "Ljava/lang/String;", "pageUsableTime", "Ljava/lang/Long;", "nonSupplyOverHead", "Lzv3/g;", "_toastState", "Lzv3/g;", "Law3/i;", "toastState", "Law3/i;", "getToastState", "()Law3/i;", "Law3/e0;", "Luz2/d;", "_packageNewLoaderProgress", "Law3/e0;", "Law3/i0;", "Lcom/expedia/flights/search/FlightsSearchHandlerState;", "searchHandlerSharedFlow", "Law3/i0;", "getSearchHandlerSharedFlow", "()Law3/i0;", "Lcom/expedia/flights/results/navigation/NavigationEvent;", "_navigationEventLiveData", "navigationEventFlow", "getNavigationEventFlow", "", "legNumberSetter", "Ljava/lang/Number;", "legNumber$delegate", "Lkotlin/Lazy;", "getLegNumber", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "Lmd0/db3;", "isFromPackages", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "pageIdentity$delegate", "getPageIdentity", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "isFlexInRTInboundEnabled$delegate", "isFlexInRTInboundEnabled", "Lcom/expedia/performance/tracker/model/ScreenId;", "Landroidx/lifecycle/j0;", "_packagesNearbyAirportsLiveData", "Landroidx/lifecycle/j0;", "Lcom/expedia/flights/results/FlightsResultBottomSheetState;", "sheetFlow", "getSheetFlow", "()Law3/e0;", "Lvt3/a;", "Lcom/expedia/flights/search/params/FlightsSearchResult;", "resultReceived", "Lvt3/a;", "getResultReceived", "()Lvt3/a;", "stepIndicatorObservable", "getStepIndicatorObservable", "onResultAnimDuration", "J", "getOnResultAnimDuration", "()J", "Law3/s0;", "getPackageNewLoaderProgress", "()Law3/s0;", "packageNewLoaderProgress", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public class FlightsResultsFragmentViewModelImpl extends FlightsResultsFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<NavigationEvent> _navigationEventLiveData;

    @NotNull
    private final InterfaceC5597e0<AbstractC76863d<Object>> _packageNewLoaderProgress;

    @NotNull
    private final C4103j0<EGResult<Pair<NearbyAirportsCardData, NearbyAirportsSheetData>>> _packagesNearbyAirportsLiveData;

    @NotNull
    private final InterfaceC88748g<String> _toastState;

    @NotNull
    private final AccessibilityProvider accessibilityProvider;
    private FlightsSearch cachedSearchResult;
    private String cheapestListingPrice;

    @NotNull
    private final C83961b compositeDisposable;
    private CustomerNotificationsData customerNotificationsData;

    @NotNull
    private final NamedDrawableFinder drawableFinder;

    @NotNull
    private final InterfaceC53109a<DurationRecorder> durationRecorder;

    @NotNull
    private final Map<Component, Map<String, Object>> extensionsData;
    private FlightSearchParams flightSearchParams;

    @NotNull
    private final FlightsFlexSearchUseCase flightsFlexSearchUseCase;

    @NotNull
    private final FlightsSharedViewModel flightsSharedViewModel;

    @NotNull
    private final StepIndicatorResponseAdapter flightsStepIndicatorAdapter;

    @NotNull
    private final C78332b<Boolean> floatingLoader;

    @NotNull
    private final C78332b<Boolean> floatingLoaderSubject;

    @NotNull
    private final IHtmlCompat htmlCompat;
    private boolean isFirstSliceSuccessReceived;

    /* renamed from: isFlexInRTInboundEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isFlexInRTInboundEnabled;
    private boolean isFromPackages;

    /* renamed from: legNumber$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy legNumber;
    private Number legNumberSetter;

    @NotNull
    private final MergeTraces mergeTraces;

    @NotNull
    private final InterfaceC5604i<NavigationEvent> navigationEventFlow;
    private FlightsNavigationSource navigationSource;

    @NotNull
    private final NonFatalLogger nonFatalLogger;
    private Long nonSupplyOverHead;
    private final long onResultAnimDuration;

    /* renamed from: pageIdentity$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy pageIdentity;

    @NotNull
    private final FlightsPageIdentityProvider pageIdentityProvider;

    @NotNull
    private final PageUsableData pageUsableData;
    private Long pageUsableTime;
    private final RemoteLogger remoteLogger;

    @NotNull
    private final C78331a<FlightsSearchResult> resultReceived;

    @NotNull
    private final ResultsErrorHandler resultsErrorHandler;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;
    private ScreenId screenId;

    @NotNull
    private final InterfaceC5605i0<FlightsSearchHandlerState> searchHandlerSharedFlow;

    @NotNull
    private final FlightResultsShareDataSource shareDataSource;

    @NotNull
    private final InterfaceC5597e0<FlightsResultBottomSheetState> sheetFlow;
    private ShoppingContextInput shoppingContextInput;

    @NotNull
    private final C78331a<EGResult<StepIndicatorData>> stepIndicatorObservable;
    private StepIndicatorData stepIndicatorSteps;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final InterfaceC5604i<String> toastState;

    @NotNull
    private final ToolbarDataProvider toolbarDataProvider;
    private boolean trackPageLoadedEvent;
    private boolean trackPageUsableTime;

    @NotNull
    private final UserState userState;

    /* compiled from: FlightsResultsFragmentViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlightSearchParams.TripType.values().length];
            try {
                iArr[FlightSearchParams.TripType.ONE_WAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlightSearchParams.TripType.RETURN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: FlightsResultsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$chooseAndOpenDesiredSheet$1", m123675f = "FlightsResultsFragmentViewModelImpl.kt", m123676l = {368}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$chooseAndOpenDesiredSheet$1 */
    public static final class C148671 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<AndroidFlightsResultsFlightsSearchQuery.FlightsSheet> $data;
        Object L$0;
        int label;
        final /* synthetic */ FlightsResultsFragmentViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C148671(List<AndroidFlightsResultsFlightsSearchQuery.FlightsSheet> list, FlightsResultsFragmentViewModelImpl flightsResultsFragmentViewModelImpl, Continuation<? super C148671> continuation) {
            super(2, continuation);
            this.$data = list;
            this.this$0 = flightsResultsFragmentViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C148671(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                List<AndroidFlightsResultsFlightsSearchQuery.FlightsSheet> list = this.$data;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((AndroidFlightsResultsFlightsSearchQuery.FlightsSheet) obj2).getFlightsSheetTypeFragment().getInitialState() == g31.f191447h) {
                        arrayList.add(obj2);
                    }
                }
                InterfaceC5597e0<FlightsResultBottomSheetState> sheetFlow = this.this$0.getSheetFlow();
                FlightsResultBottomSheetState.ShowSheet showSheet = new FlightsResultBottomSheetState.ShowSheet(((AndroidFlightsResultsFlightsSearchQuery.FlightsSheet) CollectionsKt.m123361v0(arrayList)).getFlightsSheetTypeFragment());
                this.L$0 = arrayList;
                this.label = 1;
                if (sheetFlow.emit(showSheet, this) == objM68194g) {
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
            return ((C148671) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsResultsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$closeFlightBottomSheet$1", m123675f = "FlightsResultsFragmentViewModelImpl.kt", m123676l = {381}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$closeFlightBottomSheet$1 */
    public static final class C148681 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C148681(Continuation<? super C148681> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsResultsFragmentViewModelImpl.this.new C148681(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0<FlightsResultBottomSheetState> sheetFlow = FlightsResultsFragmentViewModelImpl.this.getSheetFlow();
                FlightsResultBottomSheetState.HideSheet hideSheet = FlightsResultBottomSheetState.HideSheet.INSTANCE;
                this.label = 1;
                if (sheetFlow.emit(hideSheet, this) == objM68194g) {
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
            return ((C148681) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsResultsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$observeSearchHandlerState$1", m123675f = "FlightsResultsFragmentViewModelImpl.kt", m123676l = {651, 659}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$observeSearchHandlerState$1 */
    public static final class C148691 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $journeyContinuationId;
        final /* synthetic */ int $legNumber;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C148691(int i14, String str, Continuation<? super C148691> continuation) {
            super(2, continuation);
            this.$legNumber = i14;
            this.$journeyContinuationId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsResultsFragmentViewModelImpl.this.new C148691(this.$legNumber, this.$journeyContinuationId, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0089, code lost:
        
            if (r3.collect(r10, r9) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L2e
                if (r1 == r3) goto L1c
                if (r1 == r2) goto L17
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L17:
                kotlin.ResultKt.m122984b(r10)
                goto L8c
            L1c:
                int r1 = r9.I$0
                java.lang.Object r3 = r9.L$2
                aw3.s0 r3 = (aw3.InterfaceC5625s0) r3
                java.lang.Object r5 = r9.L$1
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object r6 = r9.L$0
                com.expedia.flights.results.FlightsResultsFragmentViewModelImpl r6 = (com.expedia.flights.results.FlightsResultsFragmentViewModelImpl) r6
                kotlin.ResultKt.m122984b(r10)
                goto L5e
            L2e:
                kotlin.ResultKt.m122984b(r10)
                com.expedia.flights.results.FlightsResultsFragmentViewModelImpl r10 = com.expedia.flights.results.FlightsResultsFragmentViewModelImpl.this
                com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel r10 = com.expedia.flights.results.FlightsResultsFragmentViewModelImpl.access$getFlightsSharedViewModel$p(r10)
                com.expedia.flights.search.FlightsSearchHandler r10 = r10.getSearchHandler()
                aw3.s0 r10 = r10.getSearchHandlerStateFlow()
                com.expedia.flights.results.FlightsResultsFragmentViewModelImpl r6 = com.expedia.flights.results.FlightsResultsFragmentViewModelImpl.this
                int r1 = r9.$legNumber
                java.lang.String r5 = r9.$journeyContinuationId
                com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$observeSearchHandlerState$1$1$1 r7 = new com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$observeSearchHandlerState$1$1$1
                r7.<init>(r4)
                r9.L$0 = r6
                r9.L$1 = r5
                r9.L$2 = r10
                r9.I$0 = r1
                r9.label = r3
                java.lang.Object r3 = aw3.C5608k.m25656G(r10, r7, r9)
                if (r3 != r0) goto L5b
                goto L8b
            L5b:
                r8 = r3
                r3 = r10
                r10 = r8
            L5e:
                com.expedia.flights.search.FlightsSearchHandlerState r10 = (com.expedia.flights.search.FlightsSearchHandlerState) r10
                if (r10 == 0) goto L78
                com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel r10 = com.expedia.flights.results.FlightsResultsFragmentViewModelImpl.access$getFlightsSharedViewModel$p(r6)
                com.expedia.flights.search.FlightsSearchHandler r10 = r10.getSearchHandler()
                r10.setStepIndicatorJCID(r1, r5)
                com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel r10 = com.expedia.flights.results.FlightsResultsFragmentViewModelImpl.access$getFlightsSharedViewModel$p(r6)
                com.expedia.flights.search.FlightsSearchHandler r10 = r10.getSearchHandler()
                r10.makeStepIndicatorCall(r1)
            L78:
                com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$observeSearchHandlerState$1$1$3 r10 = new com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$observeSearchHandlerState$1$1$3
                r10.<init>()
                r9.L$0 = r4
                r9.L$1 = r4
                r9.L$2 = r4
                r9.label = r2
                java.lang.Object r9 = r3.collect(r10, r9)
                if (r9 != r0) goto L8c
            L8b:
                return r0
            L8c:
                kotlin.KotlinNothingValueException r9 = new kotlin.KotlinNothingValueException
                r9.<init>()
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.FlightsResultsFragmentViewModelImpl.C148691.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C148691) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsResultsFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$openFlightsBottomSheet$1", m123675f = "FlightsResultsFragmentViewModelImpl.kt", m123676l = {375}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$openFlightsBottomSheet$1 */
    public static final class C148721 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlightsStandardOffer.Sheet $sheetData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C148721(FlightsStandardOffer.Sheet sheet, Continuation<? super C148721> continuation) {
            super(2, continuation);
            this.$sheetData = sheet;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsResultsFragmentViewModelImpl.this.new C148721(this.$sheetData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0<FlightsResultBottomSheetState> sheetFlow = FlightsResultsFragmentViewModelImpl.this.getSheetFlow();
                FlightsResultBottomSheetState.ShowSheet showSheet = new FlightsResultBottomSheetState.ShowSheet(this.$sheetData.getFlightsSheetTypeFragment());
                this.label = 1;
                if (sheetFlow.emit(showSheet, this) == objM68194g) {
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
            return ((C148721) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightsResultsFragmentViewModelImpl(@NotNull FlightsSharedViewModel flightsSharedViewModel, @NotNull StringSource stringSource, @NotNull PageUsableData pageUsableData, @NotNull IHtmlCompat htmlCompat, @NotNull NamedDrawableFinder drawableFinder, @NotNull AccessibilityProvider accessibilityProvider, @NotNull ResultsErrorHandler resultsErrorHandler, @NotNull ToolbarDataProvider toolbarDataProvider, @NotNull MergeTraces mergeTraces, @NotNull StepIndicatorResponseAdapter flightsStepIndicatorAdapter, @NotNull C78332b<Boolean> floatingLoader, @NotNull NonFatalLogger nonFatalLogger, @NotNull FlightsPageIdentityProvider pageIdentityProvider, RemoteLogger remoteLogger, @NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC53109a<DurationRecorder> durationRecorder, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull FlightsFlexSearchUseCase flightsFlexSearchUseCase, @NotNull FlightResultsShareDataSource shareDataSource, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull UserState userState, @NotNull Map<Component, Map<String, Object>> extensionsData) {
        Intrinsics.checkNotNullParameter(flightsSharedViewModel, "flightsSharedViewModel");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(htmlCompat, "htmlCompat");
        Intrinsics.checkNotNullParameter(drawableFinder, "drawableFinder");
        Intrinsics.checkNotNullParameter(accessibilityProvider, "accessibilityProvider");
        Intrinsics.checkNotNullParameter(resultsErrorHandler, "resultsErrorHandler");
        Intrinsics.checkNotNullParameter(toolbarDataProvider, "toolbarDataProvider");
        Intrinsics.checkNotNullParameter(mergeTraces, "mergeTraces");
        Intrinsics.checkNotNullParameter(flightsStepIndicatorAdapter, "flightsStepIndicatorAdapter");
        Intrinsics.checkNotNullParameter(floatingLoader, "floatingLoader");
        Intrinsics.checkNotNullParameter(nonFatalLogger, "nonFatalLogger");
        Intrinsics.checkNotNullParameter(pageIdentityProvider, "pageIdentityProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(durationRecorder, "durationRecorder");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(flightsFlexSearchUseCase, "flightsFlexSearchUseCase");
        Intrinsics.checkNotNullParameter(shareDataSource, "shareDataSource");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(extensionsData, "extensionsData");
        this.flightsSharedViewModel = flightsSharedViewModel;
        this.stringSource = stringSource;
        this.pageUsableData = pageUsableData;
        this.htmlCompat = htmlCompat;
        this.drawableFinder = drawableFinder;
        this.accessibilityProvider = accessibilityProvider;
        this.resultsErrorHandler = resultsErrorHandler;
        this.toolbarDataProvider = toolbarDataProvider;
        this.mergeTraces = mergeTraces;
        this.flightsStepIndicatorAdapter = flightsStepIndicatorAdapter;
        this.floatingLoader = floatingLoader;
        this.nonFatalLogger = nonFatalLogger;
        this.pageIdentityProvider = pageIdentityProvider;
        this.remoteLogger = remoteLogger;
        this.tnLEvaluator = tnLEvaluator;
        this.durationRecorder = durationRecorder;
        this.flightsFlexSearchUseCase = flightsFlexSearchUseCase;
        this.shareDataSource = shareDataSource;
        this.rumTrackerProvider = rumTrackerProvider;
        this.userState = userState;
        this.extensionsData = extensionsData;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        this.floatingLoaderSubject = floatingLoader;
        this.trackPageUsableTime = true;
        this.trackPageLoadedEvent = true;
        InterfaceC88748g<String> interfaceC88748gM278926b = C88751j.m278926b(-2, null, null, 6, null);
        this._toastState = interfaceC88748gM278926b;
        this.toastState = C5608k.m25674Y(interfaceC88748gM278926b);
        this._packageNewLoaderProgress = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this.searchHandlerSharedFlow = C5608k.m25677a0(flightsSharedViewModel.getSearchHandler().getSearchHandlerStateFlow(), C4089e1.m18680a(this), InterfaceC5617o0.INSTANCE.m25748c(), 0);
        InterfaceC5597e0<NavigationEvent> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._navigationEventLiveData = interfaceC5597e0M25784a;
        final InterfaceC5604i interfaceC5604iM25669T = C5608k.m25669T(interfaceC5597e0M25784a, new FlightsResultsFragmentViewModelImpl$navigationEventFlow$1(this, null));
        this.navigationEventFlow = new InterfaceC5604i<NavigationEvent>() { // from class: com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$special$$inlined$mapNotNull$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$special$$inlined$mapNotNull$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$special$$inlined$mapNotNull$1$2", m123675f = "FlightsResultsFragmentViewModelImpl.kt", m123676l = {52}, m123677m = "emit")
                /* renamed from: com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.flights.results.C14864x1e1d21ba.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$special$$inlined$mapNotNull$1$2$1 r0 = (com.expedia.flights.results.C14864x1e1d21ba.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$special$$inlined$mapNotNull$1$2$1 r0 = new com.expedia.flights.results.FlightsResultsFragmentViewModelImpl$special$$inlined$mapNotNull$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L43
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.flights.results.navigation.NavigationEvent r5 = (com.expedia.flights.results.navigation.NavigationEvent) r5
                        if (r5 == 0) goto L43
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L43
                        return r1
                    L43:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.C14864x1e1d21ba.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super NavigationEvent> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iM25669T.collect(new AnonymousClass2(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        };
        this.legNumber = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.l0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(FlightsResultsFragmentViewModelImpl.legNumber_delegate$lambda$1(this.f52180d));
            }
        });
        this.pageIdentity = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.m0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsResultsFragmentViewModelImpl.pageIdentity_delegate$lambda$2(this.f52182d);
            }
        });
        this.isFlexInRTInboundEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.results.n0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsResultsFragmentViewModelImpl.isFlexInRTInboundEnabled_delegate$lambda$3(this.f52184d));
            }
        });
        this._packagesNearbyAirportsLiveData = new C4103j0<>(new EGResult.Loading(null));
        this.sheetFlow = C5629u0.m25784a(FlightsResultBottomSheetState.HideSheet.INSTANCE);
        C78331a<FlightsSearchResult> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.resultReceived = c78331aM246046c;
        C78331a<EGResult<StepIndicatorData>> c78331aM246047d = C78331a.m246047d(flightsSharedViewModel.isFlightsStandalone() ? new EGResult.Error(null, new Throwable("Step indicator skipped due to test conditions")) : new EGResult.Loading(null));
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.stepIndicatorObservable = c78331aM246047d;
        this.onResultAnimDuration = 1000L;
        PageUsableData.markPageLoadStarted$default(pageUsableData, 0L, 1, null);
        DurationRecorder.markStart$default(durationRecorder.get(), 0L, null, 3, null);
        mergeTraces.clearRecordedTraces();
        reportRunningExperiments();
        InterfaceC83962c interfaceC83962cSubscribe = userLoginStateChangeListener.getUserLoginStateChanged().distinct().filter(new InterfaceC88527q() { // from class: com.expedia.flights.results.FlightsResultsFragmentViewModelImpl.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.booleanValue();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.results.FlightsResultsFragmentViewModelImpl.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) throws Throwable {
                Intrinsics.checkNotNullParameter(it, "it");
                FlightSearchParams searchParams = FlightsResultsFragmentViewModelImpl.this.flightsSharedViewModel.getSearchHandler().getSearchParams();
                if (searchParams != null) {
                    FlightsResultsFragmentViewModelImpl.this.refreshOnLogin(searchParams);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
    }

    private final boolean checkFlexVisibility() {
        FlightSearchParams flightSearchParams = this.flightSearchParams;
        if ((flightSearchParams != null ? flightSearchParams.getTripType() : null) != FlightSearchParams.TripType.ONE_WAY) {
            FlightSearchParams flightSearchParams2 = this.flightSearchParams;
            if ((flightSearchParams2 != null ? flightSearchParams2.getTripType() : null) != FlightSearchParams.TripType.RETURN) {
                return false;
            }
        }
        if (this.isFromPackages) {
            return false;
        }
        if (!LegNumberKt.isFirstLeg(getLegNumber()) && !isFlexInRTInboundEnabled()) {
            return false;
        }
        FlightSearchParams flightSearchParams3 = this.flightSearchParams;
        return (flightSearchParams3 != null ? flightSearchParams3.getFlightsCabinClass() : null) == t11.f201226i;
    }

    private final void chooseAndOpenDesiredSheet(List<AndroidFlightsResultsFlightsSearchQuery.FlightsSheet> data) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C148671(data, this, null), 3, null);
    }

    private final Pair<String, String> getErrorToolbarData(FlightsSearch searchData, String pageName) {
        AndroidFlightsResultsFlightsSearchQuery.ClientMetadata clientMetadata;
        AndroidFlightsResultsFlightsSearchQuery.OnFlightsPWAMetadata onFlightsPWAMetadata;
        String str;
        Pair<NearbyAirportsCardData, NearbyAirportsSheetData> data;
        StepIndicatorData data2;
        List<InterfaceViewOnClickListenerC59475d> listM186023c;
        EGResult<StepIndicatorData> eGResultM246049e = getStepIndicatorObservable().m246049e();
        boolean z14 = (eGResultM246049e == null || (data2 = eGResultM246049e.getData()) == null || (listM186023c = data2.m186023c()) == null || !listM186023c.isEmpty()) ? false : true;
        EGResult<Pair<NearbyAirportsCardData, NearbyAirportsSheetData>> eGResultM18665f = getPackagesNearbyAirportsLiveData().m18665f();
        boolean z15 = ((eGResultM18665f == null || (data = eGResultM18665f.getData()) == null) ? null : data.m122970e()) != null;
        String title = (z14 && z15) ? getToolBarData(false).getTitle() : (searchData == null || (clientMetadata = searchData.getClientMetadata()) == null || (onFlightsPWAMetadata = clientMetadata.getOnFlightsPWAMetadata()) == null) ? null : onFlightsPWAMetadata.getPageName();
        if (z14 && z15) {
            str = pageName + ", " + getToolBarData(true).getSubtitle();
        } else {
            str = null;
        }
        if (title != null) {
            return new Pair<>(title, str);
        }
        return null;
    }

    private final int getLegNumber() {
        return ((Number) this.legNumber.getValue()).intValue();
    }

    private final UISPrimeData.PageIdentity getPageIdentity() {
        return (UISPrimeData.PageIdentity) this.pageIdentity.getValue();
    }

    private final boolean isFlexInRTInboundEnabled() {
        return ((Boolean) this.isFlexInRTInboundEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFlexInRTInboundEnabled_delegate$lambda$3(FlightsResultsFragmentViewModelImpl flightsResultsFragmentViewModelImpl) {
        return flightsResultsFragmentViewModelImpl.tnLEvaluator.isVariant(TnLMVTValue.FLIGHTS_FSR_FLEX_RT_INBOUND, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int legNumber_delegate$lambda$1(FlightsResultsFragmentViewModelImpl flightsResultsFragmentViewModelImpl) {
        Number number = flightsResultsFragmentViewModelImpl.legNumberSetter;
        if (number == null) {
            Intrinsics.m123828w("legNumberSetter");
            number = null;
        }
        return number.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logFlightSearchDuration(long flightSearchDuration, SlicesHolder sliceHolder) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("plt", flightSearchDuration);
        jSONObject.put("pageName", getPageIdentity().getPageIdentifier());
        jSONObject.put("expectedSliceCount", sliceHolder != null ? Integer.valueOf(sliceHolder.getTotalExpectedSliceCount()) : null);
        jSONObject.put("successfulSliceCount", sliceHolder != null ? Integer.valueOf(sliceHolder.getSliceSuccessCount()) : null);
        jSONObject.put("failedSliceCount", sliceHolder != null ? Integer.valueOf(sliceHolder.getSliceErrorCount()) : null);
        RemoteLogger remoteLogger = this.remoteLogger;
        if (remoteLogger != null) {
            remoteLogger.log(Log.Level.INFO, "page_loaded", jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void logPageUsableTime(com.expedia.flights.search.params.FlightSearchResponse r12, boolean r13) throws org.json.JSONException {
        /*
            r11 = this;
            com.expedia.bookings.androidcommon.utils.PageUsableData r0 = r11.pageUsableData
            java.lang.Long r0 = r0.getLoadTimeInMillis()
            r11.pageUsableTime = r0
            if (r0 == 0) goto L91
            long r2 = r0.longValue()
            com.expedia.flights.search.params.FlightsSearch r0 = r12.getData()
            r1 = 0
            if (r0 == 0) goto L5b
            ro.c$d r0 = r0.getClientMetadata()
            if (r0 == 0) goto L5b
            ro.c$u r0 = r0.getOnFlightsPWAMetadata()
            if (r0 == 0) goto L5b
            java.util.List r0 = r0.m206230d()
            if (r0 == 0) goto L5b
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L2d:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L4b
            java.lang.Object r4 = r0.next()
            r5 = r4
            ro.c$z r5 = (ro.AndroidFlightsResultsFlightsSearchQuery.ResponseMetric) r5
            md0.l71 r5 = r5.getName()
            java.lang.String r5 = r5.name()
            java.lang.String r6 = "LISTINGS_SUPPLY_RESPONSE_TIME"
            boolean r5 = kotlin.jvm.internal.Intrinsics.m123810e(r5, r6)
            if (r5 == 0) goto L2d
            goto L4c
        L4b:
            r4 = r1
        L4c:
            ro.c$z r4 = (ro.AndroidFlightsResultsFlightsSearchQuery.ResponseMetric) r4
            if (r4 == 0) goto L5b
            java.lang.String r0 = r4.getValue()
            if (r0 == 0) goto L5b
            java.lang.Long r0 = kotlin.text.StringsKt.m130275q(r0)
            goto L5c
        L5b:
            r0 = r1
        L5c:
            if (r0 == 0) goto L91
            long r4 = r0.longValue()
            com.expedia.flights.search.params.FlightSearchMetrics r0 = r12.getMetrics()
            java.lang.Long r0 = r0.getFlightSearchDuration()
            if (r0 == 0) goto L75
            long r0 = r0.longValue()
            long r0 = r0 - r4
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L75:
            r6 = r1
            r11.nonSupplyOverHead = r6
            java.lang.String r7 = r12.getPaginationConfigHash()
            com.expedia.flights.search.params.FlightsSearch r0 = r12.getData()
            com.expedia.flights.search.params.SliceInfo r0 = r0.getSliceInfo()
            md0.b41 r8 = r0.getLastSliceReceived()
            boolean r10 = r12.getLoadingCallCacheHit()
            r1 = r11
            r9 = r13
            r1.logPutInSplunk(r2, r4, r6, r7, r8, r9, r10)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.FlightsResultsFragmentViewModelImpl.logPageUsableTime(com.expedia.flights.search.params.FlightSearchResponse, boolean):void");
    }

    private final void logPerformanceTrackerScreenEvents(ScreenId screenId) {
        if (screenId != null) {
            String str = (String) CollectionsKt.firstOrNull(getKeyComponentIDs(screenId));
            if (str != null) {
                this.rumTrackerProvider.trackEvent(new ComponentReadyForInteraction(screenId.getId(), str, 0, null, 12, null));
            }
            this.rumTrackerProvider.trackEvent(new ViewUsable(screenId.getId(), null, 2, null));
        }
    }

    private final void logPutInSplunk(long put, long so4, Long nso, String paginationConfigHash, b41 fareSeparationType, boolean isNff, boolean cacheHit) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("put", put);
        jSONObject.put("so", so4);
        jSONObject.put("nso", nso);
        jSONObject.put("pageName", getPageIdentity().getPageIdentifier());
        jSONObject.put("fareSeparationType", fareSeparationType != null ? fareSeparationType.name() : null);
        jSONObject.put("isNff", isNff);
        Object obj = paginationConfigHash;
        if (paginationConfigHash == null) {
            obj = JSONObject.NULL;
        }
        jSONObject.put("paginationConfigHash", obj);
        jSONObject.put("loadingCallCacheHit", cacheHit);
        RemoteLogger remoteLogger = this.remoteLogger;
        if (remoteLogger != null) {
            remoteLogger.log(Log.Level.INFO, "page_usable", jSONObject);
        }
    }

    private final void observeSearchHandlerState(String journeyContinuationId, int legNumber) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C148691(legNumber, journeyContinuationId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.PageIdentity pageIdentity_delegate$lambda$2(FlightsResultsFragmentViewModelImpl flightsResultsFragmentViewModelImpl) {
        return flightsResultsFragmentViewModelImpl.pageIdentityProvider.getResultsPageIdentity(flightsResultsFragmentViewModelImpl.getLegNumber());
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void processResultErrorData(com.expedia.bookings.androidcommon.repository.Result.Error r8, int r9, com.expedia.performance.tracker.model.ScreenId r10, com.expedia.flights.results.tracking.FlightsResultsTracking r11) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.Throwable r0 = r8.getThrowable()
            boolean r0 = r0 instanceof com.expedia.flights.search.params.SearchFinishedWithErrorException
            if (r0 == 0) goto L12
            vt3.a r7 = r7.getResultReceived()
            com.expedia.flights.search.params.FlightsSearchResult$SearchErrorResult r8 = com.expedia.flights.search.params.FlightsSearchResult.SearchErrorResult.INSTANCE
            r7.onNext(r8)
            return
        L12:
            java.lang.Throwable r0 = r8.getThrowable()
            boolean r1 = r0 instanceof com.expedia.flights.search.params.AllSlicesFailedException
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L2c
            java.lang.Throwable r9 = r8.getThrowable()
            java.lang.String r11 = "null cannot be cast to non-null type com.expedia.flights.search.params.AllSlicesFailedException"
            kotlin.jvm.internal.Intrinsics.m123813h(r9, r11)
            com.expedia.flights.search.params.AllSlicesFailedException r9 = (com.expedia.flights.search.params.AllSlicesFailedException) r9
            com.expedia.flights.search.params.FlightsSearch r9 = r9.getData()
            goto L6f
        L2c:
            boolean r0 = r0 instanceof com.expedia.flights.search.params.NoFlightsFoundException
            if (r0 == 0) goto L6e
            java.lang.Throwable r0 = r8.getThrowable()
            java.lang.String r1 = "null cannot be cast to non-null type com.expedia.flights.search.params.NoFlightsFoundException"
            kotlin.jvm.internal.Intrinsics.m123813h(r0, r1)
            com.expedia.flights.search.params.NoFlightsFoundException r0 = (com.expedia.flights.search.params.NoFlightsFoundException) r0
            com.expedia.flights.search.params.FlightSearchResponse r0 = r0.getData()
            com.expedia.bookings.androidcommon.utils.PageUsableData r1 = r7.pageUsableData
            r4 = 0
            r6 = 1
            com.expedia.bookings.androidcommon.utils.PageUsableData.markAllViewsLoaded$default(r1, r4, r6, r3)
            boolean r1 = r7.trackPageUsableTime
            if (r1 == 0) goto L67
            if (r0 == 0) goto L52
            com.expedia.flights.search.params.FlightsSearch r1 = r0.getData()
            goto L53
        L52:
            r1 = r3
        L53:
            if (r1 == 0) goto L67
            r7.trackPageUsableTime = r2
            r7.logPageUsableTime(r0, r6)
            r7.logPerformanceTrackerScreenEvents(r10)
            java.lang.Long r1 = r7.pageUsableTime
            java.lang.Long r4 = r7.nonSupplyOverHead
            r11.trackPageUsableTime(r1, r4)
            r11.trackPageLoad(r9)
        L67:
            if (r0 == 0) goto L6e
            com.expedia.flights.search.params.FlightsSearch r9 = r0.getData()
            goto L6f
        L6e:
            r9 = r3
        L6f:
            if (r10 == 0) goto L80
            java.lang.Throwable r11 = r8.getThrowable()
            boolean r11 = r11 instanceof com.expedia.flights.search.params.NoFlightsFoundException
            if (r11 != 0) goto L80
            java.lang.Throwable r11 = r8.getThrowable()
            r7.logErrorEvent$flights_release(r11, r10)
        L80:
            java.util.Map<com.expedia.analytics.tracking.uisPrime.Component, java.util.Map<java.lang.String, java.lang.Object>> r10 = r7.extensionsData
            com.expedia.analytics.tracking.uisPrime.Component$Results r11 = com.expedia.analytics.tracking.uisPrime.Component.Results.INSTANCE
            java.lang.Object r10 = r10.get(r11)
            java.util.Map r10 = (java.util.Map) r10
            r7.saveErrorNode(r9, r10)
            com.expedia.bookings.services.NonFatalLogger r9 = r7.nonFatalLogger
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Flight Search ERROR, data = null, response: \n "
            r10.append(r11)
            r10.append(r8)
            java.lang.String r10 = r10.toString()
            r9.log(r10)
            com.expedia.bookings.tnl.TnLEvaluator r9 = r7.tnLEvaluator
            com.expedia.bookings.data.tnl.TnLMVTValue r10 = com.expedia.bookings.data.tnl.TnLMVTValue.FLIGHTS_LOG_NON_FATAL_SEARCH_ERRORS_FEATURE_FLAG
            r11 = 2
            boolean r9 = com.expedia.bookings.tnl.TnLEvaluator.DefaultImpls.isVariant$default(r9, r10, r2, r11, r3)
            if (r9 == 0) goto Lb7
            com.expedia.bookings.services.NonFatalLogger r9 = r7.nonFatalLogger
            java.lang.Throwable r8 = r8.getThrowable()
            r9.logException(r8)
        Lb7:
            aw3.e0<com.expedia.flights.results.navigation.NavigationEvent> r7 = r7._navigationEventLiveData
            com.expedia.flights.results.navigation.NavigationEvent$ResultsToErrorSafe r8 = com.expedia.flights.results.navigation.NavigationEvent.ResultsToErrorSafe.INSTANCE
            r7.setValue(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.FlightsResultsFragmentViewModelImpl.processResultErrorData(com.expedia.bookings.androidcommon.repository.Result$Error, int, com.expedia.performance.tracker.model.ScreenId, com.expedia.flights.results.tracking.FlightsResultsTracking):void");
    }

    private final void processResultSuccessData(Result.Success<FlightSearchResponse> searchData, int legNumber, ScreenId screenId, FlightsResultsTracking flightsResultsTracking) throws JSONException {
        FlightExtensions flightExtensions;
        AndroidFlightsResultsFlightsSearchQuery.Toast toast;
        FlightExtensions flightExtensions2;
        AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult onFlightsLoadedListingResult;
        storeExtensions(this.extensionsData, searchData);
        FlightSearchResponse data = searchData.getData();
        FlightsSearch data2 = data.getData();
        if (data2 != null) {
            AndroidFlightsResultsFlightsSearchQuery.ListingResult listingResult = data2.getListingResult();
            List<AndroidFlightsResultsFlightsSearchQuery.Listing> listM206222e = (listingResult == null || (onFlightsLoadedListingResult = listingResult.getOnFlightsLoadedListingResult()) == null) ? null : onFlightsLoadedListingResult.m206222e();
            if (listM206222e != null && !listM206222e.isEmpty()) {
                this.resultsErrorHandler.resetResultsErrorRetryCount();
                this.cachedSearchResult = data2;
                if (data2.getSliceInfo().isFirstSlice()) {
                    AndroidFlightsResultsFlightsSearchQuery.CheapestListingInfo cheapestListingInfo = data2.getCheapestListingInfo();
                    this.cheapestListingPrice = cheapestListingInfo != null ? cheapestListingInfo.getPrice() : null;
                }
                getResultReceived().onNext(new FlightsSearchResult.SearchSuccessResult(data2));
                this._packageNewLoaderProgress.setValue(new AbstractC76863d.Success(data2, false, null, null, 14, null));
                this.flightsSharedViewModel.getSearchHandler().getSearchSuccessful().onNext(Boolean.TRUE);
                PageUsableData.markAllViewsLoaded$default(this.pageUsableData, 0L, 1, null);
                if (this.trackPageUsableTime) {
                    logPageUsableTime(data, false);
                    logPerformanceTrackerScreenEvents(screenId);
                    AndroidFlightsResultsFlightsSearchQuery.StepIndicator stepIndicator = data.getData().getStepIndicator();
                    observeSearchHandlerState(stepIndicator != null ? stepIndicator.getJourneyContinuationId() : null, legNumber);
                    this.trackPageUsableTime = false;
                }
                if (!this.isFirstSliceSuccessReceived) {
                    this.isFirstSliceSuccessReceived = true;
                    List<AndroidFlightsResultsFlightsSearchQuery.FlightsSheet> flightsSheetList = data2.getFlightsSheetList();
                    if (flightsSheetList != null) {
                        chooseAndOpenDesiredSheet(flightsSheetList);
                    }
                }
                if (!this.trackPageUsableTime) {
                    MergeTraces mergeTraces = this.mergeTraces;
                    Map<Component, Map<String, Object>> map = this.extensionsData;
                    boolean zIsLastSlice = data2.getSliceInfo().isLastSlice();
                    FlightsSearch data3 = searchData.getData().getData();
                    mergeTraces.recordAndPublishTraces(map, zIsLastSlice, (data3 == null || (flightExtensions2 = data3.getFlightExtensions()) == null) ? null : flightExtensions2.getExtensionList(), getPageIdentity());
                }
            }
        }
        if (data2 != null && (toast = data2.getToast()) != null && !this.flightsSharedViewModel.getSearchHandler().areFiltersApplied()) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new FlightsResultsFragmentViewModelImpl$processResultSuccessData$2$1(this, toast, null), 3, null);
        }
        FlightsSearch data4 = searchData.getData().getData();
        if (((data4 == null || (flightExtensions = data4.getFlightExtensions()) == null) ? null : flightExtensions.getResultTrackExtension()) != null && this.trackPageLoadedEvent) {
            flightsResultsTracking.trackPageLoad(legNumber);
            flightsResultsTracking.trackPageUsableTime(this.pageUsableTime, this.nonSupplyOverHead);
            this.trackPageLoadedEvent = false;
        }
        FlightSearchParams searchParams = this.flightsSharedViewModel.getSearchParams();
        flightsResultsTracking.trackAbacusData(searchParams != null ? searchParams.getTripType() : null);
        this.flightsSharedViewModel.getFlightsDetailsFragmentDataHandler().resetJourneyDetails(legNumber);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshOnLogin(FlightSearchParams flightSearchParams) throws Throwable {
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        int legNumber = this.flightsSharedViewModel.getSearchHandler().getFlightSearchQueryParams().getLegNumber();
        ShoppingSearchCriteriaInput sortAndFilterSearchCriteria = this.flightsSharedViewModel.getSearchHandler().getSortAndFilterSearchCriteria(legNumber);
        if (((sortAndFilterSearchCriteria == null || (abstractC46506w0M150482g = sortAndFilterSearchCriteria.m150482g()) == null) ? null : abstractC46506w0M150482g.m146515a()) != null) {
            FlightsSearchHandler.doFlightSearchWithFilters$default(this.flightsSharedViewModel.getSearchHandler(), legNumber, null, null, sortAndFilterSearchCriteria, FlightSearchTriggerSource.LOGIN, null, 38, null);
        } else {
            FlightsSearchHandler.doFlightSearch$default(this.flightsSharedViewModel.getSearchHandler(), legNumber, flightSearchParams, FlightSearchTriggerSource.LOGIN, false, (FlightsMetaParams) null, (InsuranceCriteriaInput) null, (String) null, false, 240, (Object) null);
        }
    }

    private final void reportRunningExperiments() {
        List listM123530q = C41063f.m123530q(TnLMVTValue.FLIGHTS_FSR_AA_TEST, TnLMVTValue.FLIGHTS_SLICE_ORDERING_FEATURE_GATE, TnLMVTValue.FLIGHTS_FSR_FLEX_GRID_OK_UNAUTH_GLOBAL, TnLMVTValue.FLIGHTS_REPOSITION_ONE_KEY_AUTH_USERS, TnLMVTValue.FLIGHTS_OPTIMISED_PRICE_INSIGHTS, TnLMVTValue.FLIGHTS_FSR_FLEX_GRID_AUTH_GLOBAL, TnLMVTValue.FLIGHTS_FSR_NEW_FLIGHT_DETAILS_CARD_TEST, TnLMVTValue.FLIGHTS_FARES_ON_FSR, TnLMVTValue.PACKAGES_NEW_FLIGHTS_DETAILS_CARD_TEST, TnLMVTValue.FLIGHTS_FSR_SEARCH_PLAYBACK_COMPONENT_TEST);
        List listM123527n = C41063f.m123527n();
        List listM123527n2 = C41063f.m123527n();
        List list = listM123530q;
        FlightSearchParams searchParams = this.flightsSharedViewModel.getSearchParams();
        FlightSearchParams.TripType tripType = searchParams != null ? searchParams.getTripType() : null;
        int i14 = tripType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[tripType.ordinal()];
        if (i14 != 1) {
            listM123527n = i14 != 2 ? C41063f.m123527n() : listM123527n2;
        }
        List listV0 = CollectionsKt.m123319V0(list, listM123527n);
        RemoteLogger remoteLogger = this.remoteLogger;
        if (remoteLogger != null) {
            TnLEvaluator tnLEvaluator = this.tnLEvaluator;
            TnLMVTValue[] tnLMVTValueArr = (TnLMVTValue[]) listV0.toArray(new TnLMVTValue[0]);
            RemoteLoggerExtensionsKt.addExperimentsToGlobalPropertiesIfRunning(remoteLogger, tnLEvaluator, (TnLMVTValue[]) Arrays.copyOf(tnLMVTValueArr, tnLMVTValueArr.length));
        }
        Iterator it = listV0.iterator();
        while (it.hasNext()) {
            this.tnLEvaluator.report((TnLMVTValue) it.next());
        }
    }

    private final void saveErrorNode(FlightsSearch searchData, Map<String, ? extends Object> extensions) {
        AndroidFlightsResultsFlightsSearchQuery.ClientMetadata clientMetadata;
        AndroidFlightsResultsFlightsSearchQuery.OnFlightsPWAMetadata onFlightsPWAMetadata;
        AndroidFlightsResultsFlightsSearchQuery.FailedRequestMessaging failedRequestMessaging;
        AndroidFlightsResultsFlightsSearchQuery.NoListingMessaging noListingMessaging;
        String pageName = null;
        ErrorMessaging errorMessaging = (searchData == null || (noListingMessaging = searchData.getNoListingMessaging()) == null) ? null : noListingMessaging.getErrorMessaging();
        ErrorMessaging errorMessaging2 = (searchData == null || (failedRequestMessaging = searchData.getFailedRequestMessaging()) == null) ? null : failedRequestMessaging.getErrorMessaging();
        if (searchData != null && (clientMetadata = searchData.getClientMetadata()) != null && (onFlightsPWAMetadata = clientMetadata.getOnFlightsPWAMetadata()) != null) {
            pageName = onFlightsPWAMetadata.getPageName();
        }
        this.resultsErrorHandler.setErrorData(Screen.RESULTS, errorMessaging, errorMessaging2, extensions, getErrorToolbarData(searchData, pageName));
    }

    private final void storeExtensions(Map<Component, Map<String, Object>> extensionsData, Result.Success<FlightSearchResponse> searchData) {
        FlightExtensions flightExtensions;
        FlightExtensions flightExtensions2;
        Component.Results results = Component.Results.INSTANCE;
        FlightsSearch data = searchData.getData().getData();
        Map<String, Object> resultTrackExtension = null;
        extensionsData.put(results, (data == null || (flightExtensions2 = data.getFlightExtensions()) == null) ? null : flightExtensions2.getLatestExtensionOrNull());
        Component.FlightResults flightResults = Component.FlightResults.INSTANCE;
        FlightsSearch data2 = searchData.getData().getData();
        if (data2 != null && (flightExtensions = data2.getFlightExtensions()) != null) {
            resultTrackExtension = flightExtensions.getResultTrackExtension();
        }
        extensionsData.put(flightResults, resultTrackExtension);
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public void closeFlightBottomSheet() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C148681(null), 3, null);
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public AccessibilityProvider getAccessibilityProvider() {
        return this.accessibilityProvider;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public String getAccessibilityStringForFilteredBy() {
        FlightsSearch flightsSearch = this.cachedSearchResult;
        if (flightsSearch == null) {
            Intrinsics.m123828w("cachedSearchResult");
            flightsSearch = null;
        }
        AndroidFlightsResultsFlightsSearchQuery.ListingResult listingResult = flightsSearch.getListingResult();
        AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult onFlightsLoadedListingResult = listingResult != null ? listingResult.getOnFlightsLoadedListingResult() : null;
        if (onFlightsLoadedListingResult != null) {
            return onFlightsLoadedListingResult.getAppliedFilterAccessibility();
        }
        return null;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public String getAccessibilityStringForSortedBy() {
        FlightsSearch flightsSearch = this.cachedSearchResult;
        if (flightsSearch == null) {
            Intrinsics.m123828w("cachedSearchResult");
            flightsSearch = null;
        }
        AndroidFlightsResultsFlightsSearchQuery.ListingResult listingResult = flightsSearch.getListingResult();
        AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult onFlightsLoadedListingResult = listingResult != null ? listingResult.getOnFlightsLoadedListingResult() : null;
        if (onFlightsLoadedListingResult != null) {
            return onFlightsLoadedListingResult.getAppliedSortingAccessibility();
        }
        return null;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public String getAccessibilityStringOnResultsReceived() {
        FlightsSearch flightsSearch = this.cachedSearchResult;
        if (flightsSearch == null) {
            Intrinsics.m123828w("cachedSearchResult");
            flightsSearch = null;
        }
        AndroidFlightsResultsFlightsSearchQuery.ListingResult listingResult = flightsSearch.getListingResult();
        AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult onFlightsLoadedListingResult = listingResult != null ? listingResult.getOnFlightsLoadedListingResult() : null;
        if (onFlightsLoadedListingResult != null) {
            return onFlightsLoadedListingResult.getAccessibilityMessage();
        }
        return null;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public String getCheapestListingPrice() {
        return this.cheapestListingPrice;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public CustomerNotificationsData getCustomerNotificationsData() {
        return this.customerNotificationsData;
    }

    @Override // com.expedia.bookings.androidcommon.filters.pill.FilterPillViewModel
    @NotNull
    public String getFilterAccessibilityMessage() {
        FlightsUniversalSortAndFilterResult.OnUIFloatingActionButton onUIFloatingActionButton;
        FlightsUniversalSortAndFilterResult.OnUIFloatingActionButton onUIFloatingActionButton2;
        String accessibility;
        FlightsUniversalSortAndFilterResult flightsUniversalSortAndFilterResult;
        List<FlightsUniversalSortAndFilterResult.Container> listM255514a;
        FlightsUniversalSortAndFilterResult.Container container;
        FlightsUniversalSortAndFilterResult.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer;
        FlightsSearch flightsSearch = this.cachedSearchResult;
        String primary = null;
        if (flightsSearch == null) {
            Intrinsics.m123828w("cachedSearchResult");
            flightsSearch = null;
        }
        AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult universalSortAndFilterResult = flightsSearch.getUniversalSortAndFilterResult();
        FlightsUniversalSortAndFilterResult.RevealAction revealAction = (universalSortAndFilterResult == null || (flightsUniversalSortAndFilterResult = universalSortAndFilterResult.getFlightsUniversalSortAndFilterResult()) == null || (listM255514a = flightsUniversalSortAndFilterResult.m255514a()) == null || (container = (FlightsUniversalSortAndFilterResult.Container) CollectionsKt.m123365x0(listM255514a, 0)) == null || (onShoppingSortAndFilterDialogContainer = container.getOnShoppingSortAndFilterDialogContainer()) == null) ? null : onShoppingSortAndFilterDialogContainer.getRevealAction();
        if (revealAction != null && (onUIFloatingActionButton2 = revealAction.getOnUIFloatingActionButton()) != null && (accessibility = onUIFloatingActionButton2.getAccessibility()) != null) {
            return accessibility;
        }
        if (revealAction != null && (onUIFloatingActionButton = revealAction.getOnUIFloatingActionButton()) != null) {
            primary = onUIFloatingActionButton.getPrimary();
        }
        return primary == null ? "" : primary;
    }

    @Override // com.expedia.bookings.androidcommon.filters.pill.FilterPillViewModel
    public int getFilterCount() {
        FlightsUniversalSortAndFilterResult flightsUniversalSortAndFilterResult;
        List<FlightsUniversalSortAndFilterResult.Container> listM255514a;
        FlightsUniversalSortAndFilterResult.Container container;
        FlightsUniversalSortAndFilterResult.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer;
        FlightsUniversalSortAndFilterResult.RevealAction revealAction;
        FlightsUniversalSortAndFilterResult.OnUIFloatingActionButton onUIFloatingActionButton;
        Integer badge;
        FlightsSearch flightsSearch = this.cachedSearchResult;
        if (flightsSearch == null) {
            Intrinsics.m123828w("cachedSearchResult");
            flightsSearch = null;
        }
        AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult universalSortAndFilterResult = flightsSearch.getUniversalSortAndFilterResult();
        if (universalSortAndFilterResult == null || (flightsUniversalSortAndFilterResult = universalSortAndFilterResult.getFlightsUniversalSortAndFilterResult()) == null || (listM255514a = flightsUniversalSortAndFilterResult.m255514a()) == null || (container = (FlightsUniversalSortAndFilterResult.Container) CollectionsKt.m123365x0(listM255514a, 0)) == null || (onShoppingSortAndFilterDialogContainer = container.getOnShoppingSortAndFilterDialogContainer()) == null || (revealAction = onShoppingSortAndFilterDialogContainer.getRevealAction()) == null || (onUIFloatingActionButton = revealAction.getOnUIFloatingActionButton()) == null || (badge = onUIFloatingActionButton.getBadge()) == null) {
            return 0;
        }
        return badge.intValue();
    }

    @Override // com.expedia.bookings.androidcommon.filters.pill.FilterPillViewModel
    @NotNull
    public String getFilterTitle() {
        FlightsUniversalSortAndFilterResult flightsUniversalSortAndFilterResult;
        List<FlightsUniversalSortAndFilterResult.Container> listM255514a;
        FlightsUniversalSortAndFilterResult.Container container;
        FlightsUniversalSortAndFilterResult.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer;
        FlightsUniversalSortAndFilterResult.RevealAction revealAction;
        FlightsUniversalSortAndFilterResult.OnUIFloatingActionButton onUIFloatingActionButton;
        FlightsSearch flightsSearch = this.cachedSearchResult;
        String primary = null;
        if (flightsSearch == null) {
            Intrinsics.m123828w("cachedSearchResult");
            flightsSearch = null;
        }
        AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult universalSortAndFilterResult = flightsSearch.getUniversalSortAndFilterResult();
        if (universalSortAndFilterResult != null && (flightsUniversalSortAndFilterResult = universalSortAndFilterResult.getFlightsUniversalSortAndFilterResult()) != null && (listM255514a = flightsUniversalSortAndFilterResult.m255514a()) != null && (container = (FlightsUniversalSortAndFilterResult.Container) CollectionsKt.m123365x0(listM255514a, 0)) != null && (onShoppingSortAndFilterDialogContainer = container.getOnShoppingSortAndFilterDialogContainer()) != null && (revealAction = onShoppingSortAndFilterDialogContainer.getRevealAction()) != null && (onUIFloatingActionButton = revealAction.getOnUIFloatingActionButton()) != null) {
            primary = onUIFloatingActionButton.getPrimary();
        }
        return primary == null ? "" : primary;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public String getFlightResultsLoadingAccessibilityString(boolean isLoading) {
        String str;
        String str2;
        if (!isLoading) {
            return this.stringSource.fetch(C14424R.string.flight_results__no_loading_open_cont_desc);
        }
        FlightSearchParams flightSearchParams = this.flightSearchParams;
        if (flightSearchParams == null) {
            return null;
        }
        StringSource stringSource = this.stringSource;
        int i14 = C14424R.string.flight_results_open_cont_desc_TEMPLATE;
        IHtmlCompat iHtmlCompat = this.htmlCompat;
        SuggestionV4.RegionNames regionNames = flightSearchParams.getDepartureAirport(getLegNumber()).regionNames;
        String str3 = "";
        if (regionNames == null || (str = regionNames.displayName) == null) {
            str = "";
        }
        Pair pairM122991a = TuplesKt.m122991a("departure_city", SuggestionStrUtils.formatCityName(iHtmlCompat.stripHtml(str)));
        IHtmlCompat iHtmlCompat2 = this.htmlCompat;
        SuggestionV4.RegionNames regionNames2 = flightSearchParams.getArrivalAirport(getLegNumber()).regionNames;
        if (regionNames2 != null && (str2 = regionNames2.displayName) != null) {
            str3 = str2;
        }
        return stringSource.fetchWithPhrase(i14, C41077t.m123594n(pairM122991a, TuplesKt.m122991a("arrival_city", SuggestionStrUtils.formatCityName(iHtmlCompat2.stripHtml(str3)))));
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public FlightsDetailSearchParams getFlightsDetailParams(String journeyIdentifier) {
        FlightsSearchHandler searchHandler = this.flightsSharedViewModel.getSearchHandler();
        return new FlightsDetailSearchParams(journeyIdentifier, searchHandler.getFlightSearchQueryParams(), searchHandler.getSearchQueryParamsBuilder(), searchHandler.getDetailConfig(), searchHandler.getShoppingContextInput(searchHandler.getFlightSearchQueryParams().getLegNumber()), getLegNumber() == 0 ? FlightsSearchContextInput.m154920b(searchHandler.getFlightSearchContextInput(searchHandler.getFlightSearchQueryParams().getLegNumber()), null, AbstractC46506w0.INSTANCE.m146517a(), null, null, null, null, null, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, null) : searchHandler.getFlightSearchContextInput(searchHandler.getFlightSearchQueryParams().getLegNumber()), searchHandler.getSortAndFilterSearchCriteria(searchHandler.getFlightSearchQueryParams().getLegNumber()));
    }

    @NotNull
    public final C78332b<Boolean> getFloatingLoader() {
        return this.floatingLoader;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public C78332b<Boolean> getFloatingLoaderSubject() {
        return this.floatingLoaderSubject;
    }

    @Override // com.expedia.bookings.androidcommon.filters.pill.FilterPillViewModel
    public Drawable getIconDrawable() {
        FlightsUniversalSortAndFilterResult flightsUniversalSortAndFilterResult;
        List<FlightsUniversalSortAndFilterResult.Container> listM255514a;
        FlightsUniversalSortAndFilterResult.Container container;
        FlightsUniversalSortAndFilterResult.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer;
        FlightsUniversalSortAndFilterResult.RevealAction revealAction;
        FlightsUniversalSortAndFilterResult.OnUIFloatingActionButton onUIFloatingActionButton;
        FlightsUniversalSortAndFilterResult.Icon icon;
        NamedDrawableFinder namedDrawableFinder = this.drawableFinder;
        FlightsSearch flightsSearch = this.cachedSearchResult;
        String id4 = null;
        if (flightsSearch == null) {
            Intrinsics.m123828w("cachedSearchResult");
            flightsSearch = null;
        }
        AndroidFlightsResultsFlightsSearchQuery.UniversalSortAndFilterResult universalSortAndFilterResult = flightsSearch.getUniversalSortAndFilterResult();
        if (universalSortAndFilterResult != null && (flightsUniversalSortAndFilterResult = universalSortAndFilterResult.getFlightsUniversalSortAndFilterResult()) != null && (listM255514a = flightsUniversalSortAndFilterResult.m255514a()) != null && (container = (FlightsUniversalSortAndFilterResult.Container) CollectionsKt.m123365x0(listM255514a, 0)) != null && (onShoppingSortAndFilterDialogContainer = container.getOnShoppingSortAndFilterDialogContainer()) != null && (revealAction = onShoppingSortAndFilterDialogContainer.getRevealAction()) != null && (onUIFloatingActionButton = revealAction.getOnUIFloatingActionButton()) != null && (icon = onUIFloatingActionButton.getIcon()) != null) {
            id4 = icon.getId();
        }
        return namedDrawableFinder.getIconDrawableFromName(id4);
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public boolean getIsFirstSliceSuccessReceived() {
        return this.isFirstSliceSuccessReceived;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public List<String> getKeyComponentIDs(@NotNull ScreenId screenId) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        return this.isFromPackages ? PackagesFSRKeyComponents.INSTANCE.getComponentsIds(screenId) : FlightResultsKeyComponentsKt.flightResultsKeyComponentIds(screenId);
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public String getLoadingLocationString() {
        SuggestionV4.Airport airport;
        SuggestionV4.Airport airport2;
        FlightSearchParams searchParams = this.flightsSharedViewModel.getSearchParams();
        if (searchParams == null) {
            return "";
        }
        SuggestionV4.HierarchyInfo hierarchyInfo = searchParams.getDepartureAirport(getLegNumber()).hierarchyInfo;
        String str = null;
        String str2 = (hierarchyInfo == null || (airport2 = hierarchyInfo.airport) == null) ? null : airport2.airportCode;
        if (str2 == null) {
            str2 = "";
        }
        SuggestionV4.HierarchyInfo hierarchyInfo2 = searchParams.getArrivalAirport(getLegNumber()).hierarchyInfo;
        if (hierarchyInfo2 != null && (airport = hierarchyInfo2.airport) != null) {
            str = airport.airportCode;
        }
        return this.stringSource.template(C14424R.string.flights_results_toolbar).put("departure_airport", str2).put("arrival_airport", str != null ? str : "").format().toString();
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public InterfaceC5604i<NavigationEvent> getNavigationEventFlow() {
        return this.navigationEventFlow;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public long getOnResultAnimDuration() {
        return this.onResultAnimDuration;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public InterfaceC5625s0<AbstractC76863d<Object>> getPackageNewLoaderProgress() {
        return this._packageNewLoaderProgress;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public FooterLoaderData getPackageNewLoadingFooterData() {
        return new FooterLoaderData(this.stringSource.fetch(C14424R.string.packages_fsr_new_loading_footer_loader_message), new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), null, 11, null));
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public AbstractC4088e0<EGResult<Pair<NearbyAirportsCardData, NearbyAirportsSheetData>>> getPackagesNearbyAirportsLiveData() {
        return this._packagesNearbyAirportsLiveData;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public String getPinnedFlightUnavailableMessaging() {
        AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult onFlightsLoadedListingResult;
        FlightsSearch flightsSearch = this.cachedSearchResult;
        if (flightsSearch == null) {
            Intrinsics.m123828w("cachedSearchResult");
            flightsSearch = null;
        }
        AndroidFlightsResultsFlightsSearchQuery.ListingResult listingResult = flightsSearch.getListingResult();
        if (listingResult == null || (onFlightsLoadedListingResult = listingResult.getOnFlightsLoadedListingResult()) == null) {
            return null;
        }
        return onFlightsLoadedListingResult.getPinnedListingUnavailableMessage();
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public C78331a<FlightsSearchResult> getResultReceived() {
        return this.resultReceived;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public InterfaceC5605i0<FlightsSearchHandlerState> getSearchHandlerSharedFlow() {
        return this.searchHandlerSharedFlow;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public FlightsResultsShareData getShareData() {
        FlightSearchParams.TripType tripType;
        FlightSearchParams flightSearchParams = this.flightSearchParams;
        if (flightSearchParams == null || (tripType = flightSearchParams.getTripType()) == null) {
            return null;
        }
        return this.shareDataSource.getData(flightSearchParams, this.flightsSharedViewModel.getSearchHandler().getStepIndicatorJourneyContinuationId(getLegNumber()), this.flightsSharedViewModel.getSearchHandler().getSortAndFilterSearchCriteria(getLegNumber()), tripType);
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public C78331a<EGResult<StepIndicatorData>> getStepIndicatorObservable() {
        return this.stepIndicatorObservable;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public StepIndicatorData getStepIndicatorSteps() {
        return this.stepIndicatorSteps;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public InterfaceC5604i<String> getToastState() {
        return this.toastState;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public ToolbarData getToolBarData(boolean forcePackageFormatting) {
        StepIndicatorData stepIndicatorData;
        List<InterfaceViewOnClickListenerC59475d> listM186023c;
        ToolbarDataProvider toolbarDataProvider = this.toolbarDataProvider;
        ScreenType screenType = ScreenType.RESULTS;
        int legNumber = getLegNumber();
        FlightSearchParams searchParams = this.flightsSharedViewModel.getSearchParams();
        boolean z14 = false;
        if (!forcePackageFormatting && (!this.isFromPackages || ((stepIndicatorData = this.stepIndicatorSteps) != null && (listM186023c = stepIndicatorData.m186023c()) != null && listM186023c.isEmpty()))) {
            z14 = true;
        }
        return toolbarDataProvider.getToolbarData(screenType, legNumber, searchParams, z14);
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public void invokeFlexibleSearchForDate(@NotNull Date departureDate, Date returnDate) {
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        this.flightsFlexSearchUseCase.invokeFlexSearchForSelectedDate(departureDate, returnDate, getLegNumber());
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public boolean isFlexGridV2AuthEnabled() {
        return checkFlexVisibility() && this.userState.isUserAuthenticated() && this.tnLEvaluator.isVariant(TnLMVTValue.FLIGHTS_FSR_FLEX_GRID_AUTH_GLOBAL, true);
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public boolean isFlexGridV2UnauthEnabled() {
        return checkFlexVisibility() && !this.userState.isUserAuthenticated() && this.tnLEvaluator.isVariant(TnLMVTValue.FLIGHTS_FSR_FLEX_GRID_OK_UNAUTH_GLOBAL, true);
    }

    public final void logErrorEvent$flights_release(@NotNull Throwable throwable, @NotNull ScreenId screenId) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        String str = (String) CollectionsKt.firstOrNull(getKeyComponentIDs(screenId));
        if (str != null) {
            this.rumTrackerProvider.trackEvent(new ComponentFailed(screenId.getId(), str, 0, throwable, null, 20, null));
        }
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public Optional<StepIndicatorData> mapToStepIndicatorData(@NotNull EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C46469e<AndroidMultiItemStepIndicatorQuery.Data> data = result.getData();
        Intrinsics.m123813h(data, "null cannot be cast to non-null type com.apollographql.apollo.api.ApolloResponse<com.bex.graphqlmodels.spinner.stepIndicator.AndroidMultiItemStepIndicatorQuery.Data>");
        C46469e<AndroidMultiItemStepIndicatorQuery.Data> c46469e = data;
        this.extensionsData.put(Component.StepIndicator.INSTANCE, c46469e.extensions);
        if (c46469e.data == 0) {
            Optional<StepIndicatorData> optionalEmpty = Optional.empty();
            Intrinsics.m123812g(optionalEmpty);
            return optionalEmpty;
        }
        StepIndicatorData mapped$default = StepIndicatorResponseAdapter.DefaultImpls.toMapped$default(this.flightsStepIndicatorAdapter, c46469e, null, false, 6, null);
        Intrinsics.m123812g(mapped$default);
        Optional<StepIndicatorData> optionalOf = Optional.of(mapped$default);
        Intrinsics.m123812g(optionalOf);
        return optionalOf;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public void navigateToSortAndFilter() {
        this._navigationEventLiveData.setValue(NavigationEvent.ResultToSortAndFilter.INSTANCE);
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
        ScreenId screenId = this.screenId;
        if (screenId != null) {
            this.rumTrackerProvider.trackEvent(new ViewUnload(screenId.getId(), null, 2, null));
        }
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public void openFlightsBottomSheet(@NotNull FlightsStandardOffer.Sheet sheetData) {
        Intrinsics.checkNotNullParameter(sheetData, "sheetData");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C148721(sheetData, null), 3, null);
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public void processCustomerNotificationsResponse(@NotNull EGResult<CustomerNotificationsData> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Map<Component, Map<String, Object>> map = this.extensionsData;
        Component.CustomerNotification customerNotification = Component.CustomerNotification.INSTANCE;
        CustomerNotificationsData data = result.getData();
        map.put(customerNotification, data != null ? data.getExtensions() : null);
        this.customerNotificationsData = result.getData();
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public void processFlightStepIndicatorResult(@NotNull Optional<StepIndicatorData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.isPresent()) {
            getStepIndicatorObservable().onNext(new EGResult.Error(null, new Throwable("Empty Step Indicator Data")));
        } else {
            this.stepIndicatorSteps = data.get();
            getStepIndicatorObservable().onNext(new EGResult.Success(data.get()));
        }
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public void processFlightsSearchResultResponse(@NotNull Result<FlightSearchResponse> searchData, ScreenId screenId, @NotNull FlightsResultsTracking flightsResultsTracking) throws JSONException {
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(flightsResultsTracking, "flightsResultsTracking");
        this.screenId = screenId;
        if (searchData instanceof Result.Success) {
            processResultSuccessData((Result.Success) searchData, getLegNumber(), screenId, flightsResultsTracking);
        } else if (searchData instanceof Result.Error) {
            processResultErrorData((Result.Error) searchData, getLegNumber(), screenId, flightsResultsTracking);
        } else if (!Intrinsics.m123810e(searchData, Result.Loading.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public void processPackagesNearbyAirportsResponse(@NotNull EGResult<PackagesNearbyAirportsQuery.Data> result) {
        PackagesNearbyAirportsQuery.NearbyAirportsSuggestion nearbyAirportsSuggestion;
        PackagesNearbyAirportsQuery.Card card;
        NearbyAirportStandardMessagingCardFragment nearbyAirportStandardMessagingCardFragment;
        PackagesNearbyAirportsQuery.Sheet sheet;
        NearbyAirportSelectionFragment nearbyAirportSelectionFragment;
        Intrinsics.checkNotNullParameter(result, "result");
        PackagesNearbyAirportsQuery.Data data = result.getData();
        if (data == null || (nearbyAirportsSuggestion = data.getNearbyAirportsSuggestion()) == null || (card = nearbyAirportsSuggestion.getCard()) == null || (nearbyAirportStandardMessagingCardFragment = card.getNearbyAirportStandardMessagingCardFragment()) == null || (sheet = nearbyAirportsSuggestion.getSheet()) == null || (nearbyAirportSelectionFragment = sheet.getNearbyAirportSelectionFragment()) == null) {
            return;
        }
        this._packagesNearbyAirportsLiveData.mo18673n(new EGResult.Success(new Pair(new NearbyAirportsCardData(nearbyAirportStandardMessagingCardFragment), new NearbyAirportsSheetData(nearbyAirportSelectionFragment))));
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public void setFlightSearchParam(FlightSearchParams flightSearchParam) {
        this.flightSearchParams = flightSearchParam;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public void setIsFromPackage(boolean isFromPackage) {
        this.isFromPackages = isFromPackage;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public void setLegNumber(int legNumber) {
        this.legNumberSetter = Integer.valueOf(legNumber);
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public void setNavigationSource(@NotNull FlightsNavigationSource navigationSource) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        this.navigationSource = navigationSource;
        this.flightsFlexSearchUseCase.setNavigationSource(navigationSource);
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public void setShoppingContextInput(ShoppingContextInput shoppingContextInput) {
        this.shoppingContextInput = shoppingContextInput;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public boolean shouldShowShare() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.ANDROID_FLIGHT_RESULTS_SHARING, true) && !this.isFromPackages;
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    public boolean shouldUseSSSButton() {
        return this.tnLEvaluator.isVariantTwo(TnLMVTValue.ANDROID_FLIGHT_RESULTS_SHARING, true);
    }

    @Override // com.expedia.flights.results.FlightsResultsFragmentViewModel
    @NotNull
    public InterfaceC5597e0<FlightsResultBottomSheetState> getSheetFlow() {
        return this.sheetFlow;
    }
}
