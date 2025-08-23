package com.expedia.flights.search;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.flights.FlightSearchParamsBexExtensionsKt;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.ObserverExtensionsKt;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.IContextInputProvider;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.data.FlightsSearchQueryParams;
import com.expedia.flights.data.JourneySearchCriteria;
import com.expedia.flights.network.customerNotifications.FlightsCustomerNotificationsRepository;
import com.expedia.flights.network.search.FlightSearchRepository;
import com.expedia.flights.network.search.builder.SearchQueryParamsBuilder;
import com.expedia.flights.results.FlightSearchLoadingResult;
import com.expedia.flights.results.LegNumberKt;
import com.expedia.flights.results.Pagination;
import com.expedia.flights.results.PaginationConfig;
import com.expedia.flights.results.trackPricesWidget.FlightTrackPricesServiceManager;
import com.expedia.flights.results.trackPricesWidget.TrackPricesUtil;
import com.expedia.flights.search.params.AllSlicesFailedException;
import com.expedia.flights.search.params.FlightSearchMetrics;
import com.expedia.flights.search.params.FlightSearchQueryParams;
import com.expedia.flights.search.params.FlightSearchResponse;
import com.expedia.flights.search.params.FlightSearchTriggerSource;
import com.expedia.flights.search.params.FlightsMetaParams;
import com.expedia.flights.search.params.FlightsSearch;
import com.expedia.flights.search.params.NoFlightsFoundException;
import com.expedia.flights.search.params.SearchFinishedWithErrorException;
import com.expedia.flights.search.params.SliceDetail;
import com.expedia.flights.search.params.SlicesHolder;
import com.expedia.flights.search.params.converter.JourneySearchCriteriaConverter;
import com.expedia.flights.search.params.converter.SortAndFilterInputTypeConverterKt;
import com.expedia.flights.search.utils.DurationRecorder;
import com.expedia.flights.search.utils.JourneySearchCriteriaExtensionsKt;
import com.expedia.flights.search.utils.ShoppingSearchCriteriaInputExtensionsKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.customerNotifications.CustomerNotificationsData;
import com.expedia.flights.shared.tracking.PageNameProvider;
import com.expedia.flights.sortAndFilter.BYOTCallParams;
import com.expedia.flights.sortAndFilter.LegSearchParams;
import com.expedia.legacy.data.FlightResultsMapper;
import com.expedia.util.Optional;
import com.google.gson.C19427e;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import defpackage.C86409z;
import e30.AndroidMultiItemStepIndicatorQuery;
import ge.EgdsToast;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import ma.C46469e;
import ma.Error;
import md0.ContextInput;
import md0.ExposureInput;
import md0.FlightsJourneyCriteriaInput;
import md0.FlightsSearchComponentCriteriaInput;
import md0.FlightsSearchContextInput;
import md0.FlightsSearchPreferencesInput;
import md0.FlightsTravelerDetailsInput;
import md0.GraphQLPairInput;
import md0.InsuranceCriteriaInput;
import md0.MultiItemContextInput;
import md0.NotificationOptionalContextInput;
import md0.NotificationOptionalContextJourneyCriteriaInput;
import md0.NotificationOptionalContextJourneyCriteriaLocationInput;
import md0.PaginationInput;
import md0.RangeValueInput;
import md0.SelectedValueInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.af2;
import md0.ak2;
import md0.b41;
import md0.i91;
import md0.s71;
import md0.ud1;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneySearchCriteria;
import p573rf.AndroidPriceAlertsOptInMutation;
import p714wr.C80500ld;
import p714wr.FlightsSearchFilterValues;
import p749xq.PackagesNearbyAirportsQuery;
import p809zf.InlineNotificationQuery;
import p813zj.ShoppingSortAndFilters;
import ro.AndroidFlightsResultsFlightsSearchQuery;
import ro.AndroidFlightsSearchResultsLoadingQuery;
import vt3.AbstractC78335e;
import vt3.C78331a;
import vt3.C78332b;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80854v;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84107p0;
import xv3.C84137w2;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: FlightsSearchHandler.kt */
@Metadata(m122959d1 = {"\u0000Î\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0013\u001a\u00020\u00062\u001c\u0010\u0012\u001a\u0018\u0012\b\u0012\u00060\u000ej\u0002`\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\"\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060 H\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010$\u001a\u00020\t2\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000fH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003J#\u0010-\u001a\u00020,2\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u0019\u00103\u001a\u00020\u00062\b\b\u0002\u00102\u001a\u00020\tH\u0002¢\u0006\u0004\b3\u00104J1\u0010<\u001a\u00020;2\b\u00106\u001a\u0004\u0018\u0001052\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020*H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020/H\u0002¢\u0006\u0004\b>\u00101J\u000f\u0010?\u001a\u00020\u0006H&¢\u0006\u0004\b?\u0010\u0003J\u001d\u0010A\u001a\u0004\u0018\u00010@2\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000fH&¢\u0006\u0004\bA\u0010BJ\u001d\u0010C\u001a\u0004\u0018\u0001072\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000fH&¢\u0006\u0004\bC\u0010DJ\u001f\u0010H\u001a\u00020\u00062\u0006\u0010E\u001a\u0002072\u0006\u0010G\u001a\u00020FH&¢\u0006\u0004\bH\u0010IJ\u0011\u0010J\u001a\u0004\u0018\u000107H&¢\u0006\u0004\bJ\u0010KJ#\u0010O\u001a\u00020\u00062\u0006\u0010M\u001a\u00020L2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\bO\u0010PJ\u001b\u0010Q\u001a\u00020\t2\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000fH&¢\u0006\u0004\bQ\u0010%J\u000f\u0010R\u001a\u00020\tH&¢\u0006\u0004\bR\u0010SJ\u001b\u0010U\u001a\u0004\u0018\u00010T2\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0004\bU\u0010VJ\u001b\u0010X\u001a\u0004\u0018\u00010W2\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0004\bX\u0010YJ#\u0010[\u001a\u00020\u00062\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f2\b\u0010Z\u001a\u0004\u0018\u00010W¢\u0006\u0004\b[\u0010\\J\r\u0010]\u001a\u00020\t¢\u0006\u0004\b]\u0010SJi\u0010h\u001a\u00020\u00062\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f2\b\u0010^\u001a\u0004\u0018\u0001072\b\u0010_\u001a\u0004\u0018\u0001072\u000e\u0010a\u001a\n\u0012\u0004\u0012\u00020`\u0018\u00010\u00152\u0006\u0010c\u001a\u00020b2\n\b\u0002\u0010d\u001a\u0004\u0018\u0001072\n\b\u0002\u0010f\u001a\u0004\u0018\u00010e2\n\b\u0002\u0010g\u001a\u0004\u0018\u000107¢\u0006\u0004\bh\u0010iJa\u0010h\u001a\u00020\u00062\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010+\u001a\u00020*2\u0006\u0010c\u001a\u00020b2\b\b\u0002\u0010j\u001a\u00020\t2\n\b\u0002\u0010l\u001a\u0004\u0018\u00010k2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010e2\n\b\u0002\u0010g\u001a\u0004\u0018\u0001072\b\b\u0002\u0010m\u001a\u00020\t¢\u0006\u0004\bh\u0010nJ#\u0010p\u001a\u00020\u00062\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f2\b\b\u0002\u0010o\u001a\u00020\t¢\u0006\u0004\bp\u0010qJ#\u0010p\u001a\u00020\u00062\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f2\b\u0010s\u001a\u0004\u0018\u00010r¢\u0006\u0004\bp\u0010tJ\u001b\u0010u\u001a\u0004\u0018\u0001072\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0004\bu\u0010DJ#\u0010w\u001a\u00020\u00062\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f2\b\u0010v\u001a\u0004\u0018\u000107¢\u0006\u0004\bw\u0010xJW\u0010~\u001a\u00020\u00062\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f2\n\b\u0002\u0010z\u001a\u0004\u0018\u00010y2\u000e\b\u0002\u0010|\u001a\b\u0012\u0004\u0012\u00020{0\u00152\n\b\u0002\u0010}\u001a\u0004\u0018\u00010W2\b\b\u0002\u0010c\u001a\u00020b2\n\b\u0002\u0010g\u001a\u0004\u0018\u000107¢\u0006\u0004\b~\u0010\u007fJ6\u0010\u0080\u0001\u001a\u00020\u00062\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f2\u0006\u00108\u001a\u0002072\b\u00106\u001a\u0004\u0018\u0001052\u0006\u00109\u001a\u00020\t¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J,\u0010\u0082\u0001\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010c\u001a\u00020b2\b\b\u0002\u0010m\u001a\u00020\tH\u0007¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J=\u0010\u008b\u0001\u001a\u00030\u008a\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\u0016\u0010\u0089\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0088\u00010\u0087\u00010\u0086\u0001H\u0007¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001JU\u0010\u008d\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0088\u00010\u0087\u00010\u0086\u00012\b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\t2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060 H\u0007¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J+\u0010\u0092\u0001\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000e2\u0007\u0010\u008f\u0001\u001a\u0002072\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J \u0010\u0094\u0001\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J+\u0010\u0096\u0001\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000e2\u0007\u0010\u008f\u0001\u001a\u0002072\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0093\u0001J\u001c\u0010\u0097\u0001\u001a\u00020\u00062\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001d\u0010\u0099\u0001\u001a\u0004\u0018\u0001072\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0005\b\u0099\u0001\u0010DJ\u0018\u0010\u009a\u0001\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001d\u0010\u009d\u0001\u001a\u00030\u009c\u00012\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J&\u0010¡\u0001\u001a\u0002072\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f2\b\u0010 \u0001\u001a\u00030\u009f\u0001¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001b\u0010£\u0001\u001a\u00020\t2\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0005\b£\u0001\u0010%J\u001b\u0010¤\u0001\u001a\u00020\t2\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0005\b¤\u0001\u0010%J\u001c\u0010¥\u0001\u001a\u00020\u00062\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0006\b¥\u0001\u0010\u0098\u0001J\u001b\u0010¦\u0001\u001a\u00020\t2\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0005\b¦\u0001\u0010%J!\u0010¨\u0001\u001a\u00020\t2\u0007\u0010§\u0001\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u001b\u0010ª\u0001\u001a\u00020\t2\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0005\bª\u0001\u0010%J\u001b\u0010«\u0001\u001a\u00020\t2\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0005\b«\u0001\u0010%J\u001b\u0010¬\u0001\u001a\u00020\t2\n\u0010\u001b\u001a\u00060\u000ej\u0002`\u000f¢\u0006\u0005\b¬\u0001\u0010%J\u0011\u0010\u00ad\u0001\u001a\u0004\u0018\u000107¢\u0006\u0005\b\u00ad\u0001\u0010KJ \u0010°\u0001\u001a\u00020\u00062\u000e\u0010¯\u0001\u001a\t\u0012\u0005\u0012\u00030®\u00010\u0015¢\u0006\u0006\b°\u0001\u0010±\u0001R9\u0010³\u0001\u001a\u001f\u0012\u001a\u0012\u0018\u0012\b\u0012\u00060\u000ej\u0002`\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\r0²\u00018\u0006¢\u0006\u0010\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001R\u001d\u0010¸\u0001\u001a\u00030·\u00018\u0006¢\u0006\u0010\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001R&\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0016\n\u0005\b\u0005\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0005\b¿\u0001\u0010\bR\u001f\u0010Â\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010À\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R'\u0010Ä\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0005\bÄ\u0001\u0010S\"\u0005\bÆ\u0001\u00104R'\u0010Ç\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\bÇ\u0001\u0010Å\u0001\u001a\u0005\bÈ\u0001\u0010S\"\u0005\bÉ\u0001\u00104R!\u0010Ï\u0001\u001a\u00030Ê\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001R!\u0010Ò\u0001\u001a\u0004\u0018\u0001078FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bÐ\u0001\u0010Ì\u0001\u001a\u0005\bÑ\u0001\u0010KR \u0010Ö\u0001\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÓ\u0001\u0010Ì\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001R\u001f\u0010Ù\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b×\u0001\u0010Ì\u0001\u001a\u0005\bØ\u0001\u0010SR\u0019\u0010Ú\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Å\u0001R\u001f\u0010Ü\u0001\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bÛ\u0001\u0010Ì\u0001\u001a\u0005\bÜ\u0001\u0010SR'\u0010Ý\u0001\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÝ\u0001\u0010Å\u0001\u001a\u0005\bÞ\u0001\u0010S\"\u0005\bß\u0001\u00104R \u0010á\u0001\u001a\u00030à\u00018\u0004X\u0084\u0004¢\u0006\u0010\n\u0006\bá\u0001\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001R\u0018\u0010è\u0001\u001a\u00030å\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bæ\u0001\u0010ç\u0001R\u0018\u0010ì\u0001\u001a\u00030é\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bê\u0001\u0010ë\u0001R\u0018\u0010ð\u0001\u001a\u00030í\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bî\u0001\u0010ï\u0001R\u0018\u0010ô\u0001\u001a\u00030ñ\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bò\u0001\u0010ó\u0001R\u0018\u0010ø\u0001\u001a\u00030õ\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bö\u0001\u0010÷\u0001R\u0018\u0010ü\u0001\u001a\u00030ù\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bú\u0001\u0010û\u0001R\u0018\u0010\u0080\u0002\u001a\u00030ý\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u0018\u0010\u0084\u0002\u001a\u00030\u0081\u00028&X¦\u0004¢\u0006\b\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002R\u0018\u0010\u0088\u0002\u001a\u00030\u0085\u00028&X¦\u0004¢\u0006\b\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002R\u0018\u0010\u008c\u0002\u001a\u00030\u0089\u00028&X¦\u0004¢\u0006\b\u001a\u0006\b\u008a\u0002\u0010\u008b\u0002R\u0018\u0010\u0090\u0002\u001a\u00030\u008d\u00028&X¦\u0004¢\u0006\b\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002R\u0018\u0010\u0094\u0002\u001a\u00030\u0091\u00028&X¦\u0004¢\u0006\b\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002R\u0018\u0010\u0098\u0002\u001a\u00030\u0095\u00028&X¦\u0004¢\u0006\b\u001a\u0006\b\u0096\u0002\u0010\u0097\u0002R4\u0010\u009c\u0002\u001a\u001f\u0012\u001a\u0012\u0018\u0012\b\u0012\u00060\u000ej\u0002`\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00100\r0\u0099\u00028&X¦\u0004¢\u0006\b\u001a\u0006\b\u009a\u0002\u0010\u009b\u0002R9\u0010 \u0002\u001a$\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009e\u00020\u0087\u00010\u009d\u00020\r0²\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u009f\u0002\u0010¶\u0001R(\u0010¥\u0002\u001a\u0013\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010¢\u00020\u009d\u00020¡\u00028&X¦\u0004¢\u0006\b\u001a\u0006\b£\u0002\u0010¤\u0002R?\u0010ª\u0002\u001a*\u0012%\u0012#\u0012\u001e\u0012\u001c\u0012\b\u0012\u00060\u000ej\u0002`\u000f\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010§\u00020\u009d\u00020\r0¦\u00020À\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¨\u0002\u0010©\u0002R\u001e\u0010¬\u0002\u001a\t\u0012\u0004\u0012\u00020\t0¡\u00028&X¦\u0004¢\u0006\b\u001a\u0006\b«\u0002\u0010¤\u0002R\"\u0010°\u0002\u001a\r\u0012\b\u0012\u00060\u000ej\u0002`\u000f0\u00ad\u00028$X¤\u0004¢\u0006\b\u001a\u0006\b®\u0002\u0010¯\u0002R\"\u0010+\u001a\u0004\u0018\u00010*8&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b±\u0002\u0010²\u0002\"\u0006\b³\u0002\u0010\u009b\u0001R\"\u0010·\u0002\u001a\r\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010´\u00028&X¦\u0004¢\u0006\b\u001a\u0006\bµ\u0002\u0010¶\u0002R*\u0010¹\u0002\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\r0²\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¸\u0002\u0010¶\u0001R\u001f\u0010¼\u0002\u001a\n\u0012\u0005\u0012\u00030º\u00020²\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b»\u0002\u0010¶\u0001R\u0018\u0010¾\u0002\u001a\u00030ù\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b½\u0002\u0010û\u0001R\u0018\u0010Â\u0002\u001a\u00030¿\u00028&X¦\u0004¢\u0006\b\u001a\u0006\bÀ\u0002\u0010Á\u0002R\u0018\u0010Æ\u0002\u001a\u00030Ã\u00028&X¦\u0004¢\u0006\b\u001a\u0006\bÄ\u0002\u0010Å\u0002R\u0018\u0010Ê\u0002\u001a\u00030Ç\u00028&X¦\u0004¢\u0006\b\u001a\u0006\bÈ\u0002\u0010É\u0002R\u001e\u0010Ì\u0002\u001a\t\u0012\u0004\u0012\u00020\t0¡\u00028&X¦\u0004¢\u0006\b\u001a\u0006\bË\u0002\u0010¤\u0002R\u001e\u0010Î\u0002\u001a\t\u0012\u0004\u0012\u0002070¡\u00028&X¦\u0004¢\u0006\b\u001a\u0006\bÍ\u0002\u0010¤\u0002R\u0016\u0010Ð\u0002\u001a\u00020\t8&X¦\u0004¢\u0006\u0007\u001a\u0005\bÏ\u0002\u0010SR$\u0010Ö\u0002\u001a\u0005\u0018\u00010Ñ\u00028&@&X¦\u000e¢\u0006\u0010\u001a\u0006\bÒ\u0002\u0010Ó\u0002\"\u0006\bÔ\u0002\u0010Õ\u0002R(\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b×\u0002\u0010Ø\u0002\"\u0006\bÙ\u0002\u0010±\u0001R)\u0010Ý\u0002\u001a\u0014\u0012\b\u0012\u00060\u000ej\u0002`\u000f\u0012\u0005\u0012\u00030·\u00010Ú\u00028&X¦\u0004¢\u0006\b\u001a\u0006\bÛ\u0002\u0010Ü\u0002R\u0018\u0010á\u0002\u001a\u00030Þ\u00028&X¦\u0004¢\u0006\b\u001a\u0006\bß\u0002\u0010à\u0002R\u0018\u0010å\u0002\u001a\u00030â\u00028&X¦\u0004¢\u0006\b\u001a\u0006\bã\u0002\u0010ä\u0002R\u0018\u0010é\u0002\u001a\u00030æ\u00028&X¦\u0004¢\u0006\b\u001a\u0006\bç\u0002\u0010è\u0002R\u0018\u0010í\u0002\u001a\u00030ê\u00028&X¦\u0004¢\u0006\b\u001a\u0006\bë\u0002\u0010ì\u0002R\u0018\u0010ñ\u0002\u001a\u00030î\u00028&X¦\u0004¢\u0006\b\u001a\u0006\bï\u0002\u0010ð\u0002R\u001c\u0010ó\u0002\u001a\n\u0012\u0005\u0012\u00030Á\u00010´\u00028F¢\u0006\b\u001a\u0006\bò\u0002\u0010¶\u0002¨\u0006ô\u0002"}, m122960d2 = {"Lcom/expedia/flights/search/FlightsSearchHandler;", "", "<init>", "()V", "Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "flightSearchQueryParams", "", "makeCustomerNotificationCall", "(Lcom/expedia/flights/search/params/FlightSearchQueryParams;)V", "", "isSilentLoadingSearchCacheHydrationRequired", "makeLoadingCall", "(Lcom/expedia/flights/search/params/FlightSearchQueryParams;Z)V", "Lkotlin/Pair;", "", "Lcom/expedia/flights/results/LegNumber;", "Lcom/expedia/bookings/androidcommon/repository/Result;", "Lcom/expedia/flights/results/FlightSearchLoadingResult;", "pair", "handleLoadingCallResponse", "(Lkotlin/Pair;)V", "", "Lcom/expedia/flights/results/PaginationConfig;", "paginationConfigs", "pendingLoadingSearchCacheHydration", "makeLoadedCalls", "(Lcom/expedia/flights/search/params/FlightSearchQueryParams;Ljava/util/List;Z)V", FlightsConstants.LEG_NUMBER, "Lcom/expedia/flights/search/params/FlightSearchResponse;", "flightSearchResponse", "Lcom/expedia/flights/search/params/SlicesHolder;", "slicesHolder", "Lkotlin/Function0;", "onUpdateDispatched", "dispatchSliceUpdates", "(ILcom/expedia/flights/search/params/FlightSearchResponse;Lcom/expedia/flights/search/params/SlicesHolder;Lkotlin/jvm/functions/Function0;)V", "shouldRemoveFiltersAndRetry", "(I)Z", "Lxq/a;", "getPackagesNearbyAirportsQuery", "()Lxq/a;", "searchPackagesNearbyAirportsQuery", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "searchParams", "Lro/d;", "getFlightSearchLoadingQuery", "(ILcom/expedia/bookings/data/flights/FlightSearchParams;)Lro/d;", "Lmd0/u40;", "getFlightSearchLoadingContextInput", "()Lmd0/u40;", "searchWithFilters", "makePriceAlertsStatusRequest", "(Z)V", "Lcom/expedia/flights/data/JourneySearchCriteria;", "journeySearchCriteria", "", "lowestPrice", "optInStatus", Navigation.CAR_SEARCH_PARAMS, "Lrf/d;", "getPriceAlertsMutation", "(Lcom/expedia/flights/data/JourneySearchCriteria;Ljava/lang/String;ZLcom/expedia/bookings/data/flights/FlightSearchParams;)Lrf/d;", "getSearchQueryContextInput", "dispose", "Lmd0/db3;", "getShoppingContextInput", "(I)Lmd0/db3;", "getSessionId", "(I)Ljava/lang/String;", "sessionId", "Lmd0/ak2;", "packageType", "setNearByAirportSessionId", "(Ljava/lang/String;Lmd0/ak2;)V", "getNearByAirportSessionId", "()Ljava/lang/String;", "Lcom/expedia/flights/search/NearbyAirportSuggestionAction;", "action", "data", "handleNearbyAirportSuggestionsAction", "(Lcom/expedia/flights/search/NearbyAirportSuggestionAction;Ljava/lang/Object;)V", "shouldMakeStepIndicatorCall", "isPackagesPath", "()Z", "Lzj/cb;", "getUniversalSortAndFilterData", "(I)Lzj/cb;", "Lmd0/ge3;", "getSortAndFilterSearchCriteria", "(I)Lmd0/ge3;", "input", "setSortAndFilterSearchCriteria", "(ILmd0/ge3;)V", "areFiltersApplied", "journeyContinuationId", "stepIndicatorJourneyContinuationId", "Llq/aa$d;", "previousFlightSelections", "Lcom/expedia/flights/search/params/FlightSearchTriggerSource;", "flightSearchTriggerSource", "multiItemPriceToken", "Lmd0/hq1;", "insuranceCriteria", UrlParamsAndKeys.obidParam, "doFlightSearch", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/flights/search/params/FlightSearchTriggerSource;Ljava/lang/String;Lmd0/hq1;Ljava/lang/String;)V", "resetStates", "Lcom/expedia/flights/search/params/FlightsMetaParams;", "metaSearchParams", "shouldMaintainCurrentFilters", "(ILcom/expedia/bookings/data/flights/FlightSearchParams;Lcom/expedia/flights/search/params/FlightSearchTriggerSource;ZLcom/expedia/flights/search/params/FlightsMetaParams;Lmd0/hq1;Ljava/lang/String;Z)V", "shouldClearFilters", "retryFlightSearch", "(IZ)V", "Llq/aa;", "flightsJourneySearchCriteria", "(ILlq/aa;)V", "getStepIndicatorJourneyContinuationId", "stepIndicatorJCID", "setStepIndicatorJCID", "(ILjava/lang/String;)V", "Lwr/ld;", "sortOption", "Lwr/nc;", "filterOptions", "universalSortAndFilters", "doFlightSearchWithFilters", "(ILwr/ld;Ljava/util/List;Lmd0/ge3;Lcom/expedia/flights/search/params/FlightSearchTriggerSource;Ljava/lang/String;)V", "updatePriceAlertsPreference", "(ILjava/lang/String;Lcom/expedia/flights/data/JourneySearchCriteria;Z)V", "makeCalls", "(Lcom/expedia/flights/search/params/FlightSearchQueryParams;Lcom/expedia/flights/search/params/FlightSearchTriggerSource;Z)V", "Lcom/expedia/flights/search/params/SliceDetail;", "sliceDetail", "Lio/reactivex/rxjava3/observers/c;", "Lma/e;", "Lro/c$f;", "observer", "Lxs3/c;", "makeLoadedCall", "(Lcom/expedia/flights/search/params/FlightSearchQueryParams;Lcom/expedia/flights/search/params/SliceDetail;Lio/reactivex/rxjava3/observers/c;)Lxs3/c;", "getLoadedCallObserver", "(Lcom/expedia/flights/search/params/SliceDetail;Lcom/expedia/flights/search/params/SlicesHolder;IZLkotlin/jvm/functions/Function0;)Lio/reactivex/rxjava3/observers/c;", "errorCode", "", "error", "handleSliceError", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "handleSliceSuccess", "(ILcom/expedia/flights/search/params/FlightSearchResponse;)V", "handleSearchFinishedWithSliceErrors", "makeStepIndicatorCall", "(I)V", "getMultiItemPriceToken", "setParsedSearchParams", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;)V", "Lmd0/o91;", "getFlightSearchContextInput", "(I)Lmd0/o91;", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "tripType", "getPageHeaderValueForSearch", "(ILcom/expedia/bookings/data/flights/FlightSearchParams$TripType;)Ljava/lang/String;", "markSearchComplete", "isSearchComplete", "clearSearchesForLegsAfterAndIncluding", "isUniversalSortAndFilterDataPresentForLeg", "responseCount", "isSilentLoadingCallRequired", "(IZ)Z", "shouldFaresOnSearchResultsEnabled", "isPackagesFlow", "isPerceivedLatencyFlowEnabled", "getObid", "Lmd0/t93;", "extras", "removeSelectionExtras", "(Ljava/util/List;)V", "Lvt3/a;", "loadingStateResponseSubject", "Lvt3/a;", "getLoadingStateResponseSubject", "()Lvt3/a;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "getFlightSearchQueryParams", "()Lcom/expedia/flights/search/params/FlightSearchQueryParams;", "setFlightSearchQueryParams", "Law3/e0;", "Lcom/expedia/flights/search/FlightsSearchHandlerState;", "_searchHandlerStateFlow", "Law3/e0;", "isFSRLoadingCachingEnabled", "Z", "setFSRLoadingCachingEnabled", "areLegZeroResultsLoaded", "getAreLegZeroResultsLoaded$flights_release", "setAreLegZeroResultsLoaded$flights_release", "Lcom/expedia/flights/search/utils/DurationRecorder;", "durationRecorder$delegate", "Lkotlin/Lazy;", "getDurationRecorder", "()Lcom/expedia/flights/search/utils/DurationRecorder;", "durationRecorder", "paginationConfigHash$delegate", "getPaginationConfigHash", "paginationConfigHash", "faresOnFSRExperimentBucketValue$delegate", "getFaresOnFSRExperimentBucketValue", "()I", "faresOnFSRExperimentBucketValue", "flightSliceOrderingEnabled$delegate", "getFlightSliceOrderingEnabled", "flightSliceOrderingEnabled", "cachedShouldMaintainCurrentFilters", "isPersistentFiltersEnabled$delegate", "isPersistentFiltersEnabled", "searchFinishedWithError", "getSearchFinishedWithError", "setSearchFinishedWithError", "Lxv3/o0;", "coroutineScope", "Lxv3/o0;", "getCoroutineScope", "()Lxv3/o0;", "Lcom/expedia/flights/network/search/FlightSearchRepository;", "getSearchRepository", "()Lcom/expedia/flights/network/search/FlightSearchRepository;", "searchRepository", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "getStepIndicatorRepository", "()Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "stepIndicatorRepository", "Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsRepository;", "getFlightsCustomerNotificationsRepository", "()Lcom/expedia/flights/network/customerNotifications/FlightsCustomerNotificationsRepository;", "flightsCustomerNotificationsRepository", "Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "getJourneySearchCriteriaConverter", "()Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "journeySearchCriteriaConverter", "Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "getContextInputProviderOld", "()Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "contextInputProviderOld", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "getContextInputProvider", "()Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/flights/shared/tracking/PageNameProvider;", "getPageNameProvider", "()Lcom/expedia/flights/shared/tracking/PageNameProvider;", "pageNameProvider", "Lcom/expedia/flights/sortAndFilter/LegSearchParams;", "getLegSearchParams", "()Lcom/expedia/flights/sortAndFilter/LegSearchParams;", "legSearchParams", "Lcom/expedia/flights/results/trackPricesWidget/FlightTrackPricesServiceManager;", "getFlightTrackPricesServiceManager", "()Lcom/expedia/flights/results/trackPricesWidget/FlightTrackPricesServiceManager;", "flightTrackPricesServiceManager", "Lcom/expedia/flights/results/trackPricesWidget/TrackPricesUtil;", "getTrackPricesUtil", "()Lcom/expedia/flights/results/trackPricesWidget/TrackPricesUtil;", "trackPricesUtil", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/flights/search/FlightSearchParamsGraphQLParser;", "getFlightSearchParamsGraphQLParser", "()Lcom/expedia/flights/search/FlightSearchParamsGraphQLParser;", "flightSearchParamsGraphQLParser", "Lvt3/e;", "getSearchResponseSubject", "()Lvt3/e;", "searchResponseSubject", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Le30/a$e;", "getStepIndicatorResponseSubject", "stepIndicatorResponseSubject", "Lvt3/b;", "Lxq/a$c;", "getPackagesNearbyAirportsQueryResponseSubject", "()Lvt3/b;", "packagesNearbyAirportsQueryResponseSubject", "Lcom/expedia/util/Optional;", "Lcom/expedia/flights/shared/customerNotifications/CustomerNotificationsData;", "getCustomerNotificationsResponseSubject", "()Law3/e0;", "customerNotificationsResponseSubject", "getSearchSuccessful", "searchSuccessful", "Ljava/util/concurrent/ConcurrentSkipListSet;", "getSearchCompletedPerLeg", "()Ljava/util/concurrent/ConcurrentSkipListSet;", "searchCompletedPerLeg", "getSearchParams", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "setSearchParams", "Law3/s0;", "getSearchParamsStateFlow", "()Law3/s0;", "searchParamsStateFlow", "getTrackPriceStatusSubject", "trackPriceStatusSubject", "Lmd0/ef2;", "getNotificationOptionalContextSubject", "notificationOptionalContextSubject", "getBexApiContextInputProvider", "bexApiContextInputProvider", "Lws3/y;", "getSingleScheduler", "()Lws3/y;", "singleScheduler", "Lxv3/k0;", "getDispatcher", "()Lxv3/k0;", "dispatcher", "Lcom/google/gson/e;", "getGson", "()Lcom/google/gson/e;", "gson", "getPriceAlertsStatusSubject", "priceAlertsStatusSubject", "getPriceAlertsToastString", "priceAlertsToastString", "getCanShowPriceAlertsWidget", "canShowPriceAlertsWidget", "Lcom/expedia/flights/results/Pagination;", "getDetailConfig", "()Lcom/expedia/flights/results/Pagination;", "setDetailConfig", "(Lcom/expedia/flights/results/Pagination;)V", "detailConfig", "getPaginationConfigs", "()Ljava/util/List;", "setPaginationConfigs", "", "getLoadedCallCompositeDisposable", "()Ljava/util/Map;", "loadedCallCompositeDisposable", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/legacy/data/FlightResultsMapper;", "getFlightResultsMapper", "()Lcom/expedia/legacy/data/FlightResultsMapper;", "flightResultsMapper", "Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "getSearchQueryParamsBuilder", "()Lcom/expedia/flights/network/search/builder/SearchQueryParamsBuilder;", "searchQueryParamsBuilder", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "getPosInfoProvider", "()Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/services/NonFatalLogger;", "getLoggingProvider", "()Lcom/expedia/bookings/services/NonFatalLogger;", "loggingProvider", "getSearchHandlerStateFlow", "searchHandlerStateFlow", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public abstract class FlightsSearchHandler {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<FlightsSearchHandlerState> _searchHandlerStateFlow;
    private boolean areLegZeroResultsLoaded;
    private boolean cachedShouldMaintainCurrentFilters;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final InterfaceC84103o0 coroutineScope;

    /* renamed from: durationRecorder$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy durationRecorder;

    /* renamed from: faresOnFSRExperimentBucketValue$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy faresOnFSRExperimentBucketValue;
    public FlightSearchQueryParams flightSearchQueryParams;

    /* renamed from: flightSliceOrderingEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightSliceOrderingEnabled;
    private boolean isFSRLoadingCachingEnabled;

    /* renamed from: isPersistentFiltersEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isPersistentFiltersEnabled;

    @NotNull
    private final C78331a<Pair<Integer, Result<FlightSearchLoadingResult>>> loadingStateResponseSubject;

    /* renamed from: paginationConfigHash$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy paginationConfigHash;
    private boolean searchFinishedWithError;

    public FlightsSearchHandler() {
        C78331a<Pair<Integer, Result<FlightSearchLoadingResult>>> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.loadingStateResponseSubject = c78331aM246046c;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        this._searchHandlerStateFlow = C5629u0.m25784a(new Idle());
        this.durationRecorder = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.search.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsSearchHandler.durationRecorder_delegate$lambda$0();
            }
        });
        this.paginationConfigHash = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.search.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsSearchHandler.paginationConfigHash_delegate$lambda$2(this.f52378d);
            }
        });
        this.faresOnFSRExperimentBucketValue = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.search.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(FlightsSearchHandler.faresOnFSRExperimentBucketValue_delegate$lambda$3(this.f52379d));
            }
        });
        this.flightSliceOrderingEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.search.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsSearchHandler.flightSliceOrderingEnabled_delegate$lambda$4(this.f52380d));
            }
        });
        this.isPersistentFiltersEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.search.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightsSearchHandler.isPersistentFiltersEnabled_delegate$lambda$5(this.f52381d));
            }
        });
        InterfaceC83962c interfaceC83962cSubscribe = c78331aM246046c.subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.search.FlightsSearchHandler.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Integer, ? extends Result<FlightSearchLoadingResult>> pair) throws Throwable {
                FlightsSearchHandler flightsSearchHandler = FlightsSearchHandler.this;
                Intrinsics.m123812g(pair);
                flightsSearchHandler.handleLoadingCallResponse(pair);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        this.coroutineScope = C84107p0.m264714a(C84060e1.m264496c().plus(C84137w2.m264752b(null, 1, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean clearSearchesForLegsAfterAndIncluding$lambda$29(int i14, Integer num) {
        return num.intValue() >= i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean clearSearchesForLegsAfterAndIncluding$lambda$30(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispatchSliceUpdates(int legNumber, FlightSearchResponse flightSearchResponse, SlicesHolder slicesHolder, Function0<Unit> onUpdateDispatched) throws Throwable {
        AndroidFlightsResultsFlightsSearchQuery.NoListingMessaging noListingMessaging;
        if (slicesHolder.isAllSlicesHandled() && slicesHolder.isAllSlicesFailed()) {
            List<Error> errors = flightSearchResponse.getErrors();
            handleSliceError(legNumber, "", new AllSlicesFailedException(0, errors != null ? CollectionsKt.m123302E0(errors, ",", null, null, 0, null, new Function1() { // from class: com.expedia.flights.search.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FlightsSearchHandler.dispatchSliceUpdates$lambda$27((Error) obj);
                }
            }, 30, null) : null, flightSearchResponse.getData(), 1, null));
        } else if (slicesHolder.isAllSlicesHandled() && slicesHolder.getSliceErrorCount() > 0) {
            getLoggingProvider().log("Flight Search OneOrMoreSlicesFailedException | Failed Slices:" + slicesHolder.getSliceErrorCount());
            handleSearchFinishedWithSliceErrors(legNumber, "", new SearchFinishedWithErrorException(null, 1, null));
            this.searchFinishedWithError = true;
        } else if (slicesHolder.getSliceNFFCount() > 0) {
            if (slicesHolder.getSliceResponseCount() == 1) {
                FlightsSearch data = flightSearchResponse.getData();
                if (Intrinsics.m123810e((data == null || (noListingMessaging = data.getNoListingMessaging()) == null) ? null : noListingMessaging.get__typename(), s71.INSTANCE.m157164a().getName()) && shouldRemoveFiltersAndRetry(legNumber)) {
                    retryFlightSearch(legNumber, true);
                    return;
                }
            }
            handleSliceError(legNumber, "", new NoFlightsFoundException(null, flightSearchResponse, 1, null));
        } else if (flightSearchResponse.getData() != null) {
            handleSliceSuccess(legNumber, flightSearchResponse);
        } else {
            getLoggingProvider().log("Flight Search OneOrMoreSlicesFailedException | Skipping Slice due to null data");
        }
        if (slicesHolder.getOrderedResultsReady()) {
            InterfaceC5597e0<FlightsSearchHandlerState> interfaceC5597e0 = this._searchHandlerStateFlow;
            while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), new LoadedComplete(slicesHolder))) {
            }
            onUpdateDispatched.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence dispatchSliceUpdates$lambda$27(Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getMessage();
    }

    public static /* synthetic */ void doFlightSearch$default(FlightsSearchHandler flightsSearchHandler, int i14, String str, String str2, List list, FlightSearchTriggerSource flightSearchTriggerSource, String str3, InsuranceCriteriaInput insuranceCriteriaInput, String str4, int i15, Object obj) throws Throwable {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doFlightSearch");
        }
        if ((i15 & 32) != 0) {
            str3 = null;
        }
        if ((i15 & 64) != 0) {
            insuranceCriteriaInput = null;
        }
        if ((i15 & 128) != 0) {
            str4 = null;
        }
        flightsSearchHandler.doFlightSearch(i14, str, str2, (List<FlightsJourneySearchCriteria.PreviousFlightSelection>) list, flightSearchTriggerSource, str3, insuranceCriteriaInput, str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void doFlightSearchWithFilters$default(FlightsSearchHandler flightsSearchHandler, int i14, C80500ld c80500ld, List list, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, FlightSearchTriggerSource flightSearchTriggerSource, String str, int i15, Object obj) throws Throwable {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doFlightSearchWithFilters");
        }
        if ((i15 & 2) != 0) {
            c80500ld = null;
        }
        if ((i15 & 4) != 0) {
            list = C41063f.m123527n();
        }
        if ((i15 & 8) != 0) {
            shoppingSearchCriteriaInput = null;
        }
        if ((i15 & 16) != 0) {
            flightSearchTriggerSource = FlightSearchTriggerSource.SORT_OR_FILTER;
        }
        if ((i15 & 32) != 0) {
            str = null;
        }
        flightsSearchHandler.doFlightSearchWithFilters(i14, c80500ld, list, shoppingSearchCriteriaInput, flightSearchTriggerSource, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DurationRecorder durationRecorder_delegate$lambda$0() {
        return new DurationRecorder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int faresOnFSRExperimentBucketValue_delegate$lambda$3(FlightsSearchHandler flightsSearchHandler) {
        return TnLEvaluator.DefaultImpls.getEvaluationData$default(flightsSearchHandler.getTnLEvaluator(), TnLMVTValue.FLIGHTS_FARES_ON_FSR, false, 2, null).getBucketValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean flightSliceOrderingEnabled_delegate$lambda$4(FlightsSearchHandler flightsSearchHandler) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightsSearchHandler.getTnLEvaluator(), TnLMVTValue.FLIGHTS_SLICE_ORDERING_FEATURE_GATE, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DurationRecorder getDurationRecorder() {
        return (DurationRecorder) this.durationRecorder.getValue();
    }

    private final ContextInput getFlightSearchLoadingContextInput() {
        if (isPackagesFlow(getFlightSearchQueryParams().getLegNumber())) {
            return getContextInputProvider().createContextInput(null);
        }
        BexApiContextInputProvider contextInputProvider = getContextInputProvider();
        TnLEvaluator tnLEvaluator = getTnLEvaluator();
        TnLMVTValue tnLMVTValue = TnLMVTValue.FLIGHTS_FSR_NEW_FLIGHT_DETAILS_CARD_TEST;
        return contextInputProvider.createContextInput(C41062e.m123518e(new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator, tnLMVTValue, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(getTnLEvaluator(), tnLMVTValue, false, 2, null).getExperimentId()))));
    }

    private final AndroidFlightsSearchResultsLoadingQuery getFlightSearchLoadingQuery(int legNumber, FlightSearchParams searchParams) {
        ShoppingContextInput shoppingContextInput = getShoppingContextInput(legNumber);
        ContextInput flightSearchLoadingContextInput = getFlightSearchLoadingContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(getFlightSearchContextInput(legNumber));
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(searchParams.getTravelerDetails());
        AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(searchParams.getSearchPreferences());
        return new AndroidFlightsSearchResultsLoadingQuery(flightSearchLoadingContextInput, null, searchParams.getJourneyCriteria(), null, null, abstractC46506w0M146519c2, abstractC46506w0M146519c, companion.m146519c(i91.f192829h), abstractC46506w0M146519c3, null, companion.m146519c(shoppingContextInput), null, null, null, null, 31258, null);
    }

    private final boolean getFlightSliceOrderingEnabled() {
        return ((Boolean) this.flightSliceOrderingEnabled.getValue()).booleanValue();
    }

    public static /* synthetic */ AbstractC35179c getLoadedCallObserver$default(FlightsSearchHandler flightsSearchHandler, SliceDetail sliceDetail, SlicesHolder slicesHolder, int i14, boolean z14, Function0 function0, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLoadedCallObserver");
        }
        if ((i15 & 8) != 0) {
            z14 = false;
        }
        boolean z15 = z14;
        if ((i15 & 16) != 0) {
            function0 = new Function0() { // from class: com.expedia.flights.search.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
        }
        return flightsSearchHandler.getLoadedCallObserver(sliceDetail, slicesHolder, i14, z15, function0);
    }

    private final PackagesNearbyAirportsQuery getPackagesNearbyAirportsQuery() {
        ContextInput contextInputCreateContextInput = getContextInputProvider().createContextInput(null);
        String nearByAirportSessionId = getNearByAirportSessionId();
        if (nearByAirportSessionId == null) {
            nearByAirportSessionId = "";
        }
        return new PackagesNearbyAirportsQuery(contextInputCreateContextInput, nearByAirportSessionId);
    }

    private final AndroidPriceAlertsOptInMutation getPriceAlertsMutation(JourneySearchCriteria journeySearchCriteria, String lowestPrice, boolean optInStatus, FlightSearchParams params) {
        List<FlightsJourneyCriteriaInput> bexJourneyCriteria;
        List<FlightsTravelerDetailsInput> bexTravelerDetails;
        FlightsSearchPreferencesInput bexSearchPreferences;
        ContextInput searchQueryContextInput = getSearchQueryContextInput();
        if (journeySearchCriteria == null || (bexJourneyCriteria = JourneySearchCriteriaExtensionsKt.getJourneyCriteria(journeySearchCriteria)) == null) {
            bexJourneyCriteria = FlightSearchParamsBexExtensionsKt.toBexJourneyCriteria(params);
        }
        List<FlightsJourneyCriteriaInput> list = bexJourneyCriteria;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        if (journeySearchCriteria == null || (bexTravelerDetails = JourneySearchCriteriaExtensionsKt.getTravelerDetails(journeySearchCriteria)) == null) {
            bexTravelerDetails = FlightSearchParamsBexExtensionsKt.getBexTravelerDetails(params);
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(bexTravelerDetails);
        if (journeySearchCriteria == null || (bexSearchPreferences = JourneySearchCriteriaExtensionsKt.getSearchPreferences(journeySearchCriteria)) == null) {
            bexSearchPreferences = FlightSearchParamsBexExtensionsKt.getBexSearchPreferences(params);
        }
        return new AndroidPriceAlertsOptInMutation(searchQueryContextInput, list, abstractC46506w0M146519c, companion.m146519c(bexSearchPreferences), lowestPrice, optInStatus);
    }

    private final ContextInput getSearchQueryContextInput() {
        return getBexApiContextInputProvider().createContextInput(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLoadingCallResponse(Pair<Integer, ? extends Result<FlightSearchLoadingResult>> pair) throws Throwable {
        FlightsSearchHandler flightsSearchHandler;
        if (pair.m122971f() instanceof Result.Success) {
            Result<FlightSearchLoadingResult> resultM122971f = pair.m122971f();
            Intrinsics.m123813h(resultM122971f, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.repository.Result.Success<com.expedia.flights.results.FlightSearchLoadingResult>");
            FlightSearchLoadingResult flightSearchLoadingResult = (FlightSearchLoadingResult) ((Result.Success) resultM122971f).getData();
            setDetailConfig(flightSearchLoadingResult.getDetailConfig());
            setPaginationConfigs(flightSearchLoadingResult.getPaginationConfig());
            makeLoadedCalls(getFlightSearchQueryParams(), getPaginationConfigs(), flightSearchLoadingResult.getPendingLoadingSearchCacheHydration());
        }
        if (pair.m122971f() instanceof Result.Error) {
            flightsSearchHandler = this;
            makeLoadedCalls$default(flightsSearchHandler, getFlightSearchQueryParams(), null, false, 6, null);
        } else {
            flightsSearchHandler = this;
        }
        InterfaceC5597e0<FlightsSearchHandlerState> interfaceC5597e0 = flightsSearchHandler._searchHandlerStateFlow;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), new LoadingComplete())) {
        }
    }

    public static /* synthetic */ void handleNearbyAirportSuggestionsAction$default(FlightsSearchHandler flightsSearchHandler, NearbyAirportSuggestionAction nearbyAirportSuggestionAction, Object obj, int i14, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleNearbyAirportSuggestionsAction");
        }
        if ((i14 & 2) != 0) {
            obj = null;
        }
        flightsSearchHandler.handleNearbyAirportSuggestionsAction(nearbyAirportSuggestionAction, obj);
    }

    private final boolean isPersistentFiltersEnabled() {
        return ((Boolean) this.isPersistentFiltersEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPersistentFiltersEnabled_delegate$lambda$5(FlightsSearchHandler flightsSearchHandler) {
        return flightsSearchHandler.getTnLEvaluator().isVariant(TnLMVTValue.FLIGHTS_FSR_PERSISTENT_FILTERS, true);
    }

    public static /* synthetic */ void makeCalls$default(FlightsSearchHandler flightsSearchHandler, FlightSearchQueryParams flightSearchQueryParams, FlightSearchTriggerSource flightSearchTriggerSource, boolean z14, int i14, Object obj) throws Throwable {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeCalls");
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        flightsSearchHandler.makeCalls(flightSearchQueryParams, flightSearchTriggerSource, z14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void makeCustomerNotificationCall(FlightSearchQueryParams flightSearchQueryParams) {
        NotificationOptionalContextInput notificationOptionalContextInput = new NotificationOptionalContextInput(null, null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(C41062e.m123518e(getFlightSearchParamsGraphQLParser().getJourneyCriteriaForFlightSearch(flightSearchQueryParams.getSearchParams(), flightSearchQueryParams.getLegNumber()))), null, null, null, null, null, null, null, 8159, null);
        getNotificationOptionalContextSubject().onNext(notificationOptionalContextInput);
        InlineNotificationQuery inlineNotificationQuery = new InlineNotificationQuery(getContextInputProvider().getContextInput(), zl2.f207722r, xx1.f206406j, af2.f187794g, notificationOptionalContextInput, null, 32, 0 == true ? 1 : 0);
        FlightsCustomerNotificationsRepository flightsCustomerNotificationsRepository = getFlightsCustomerNotificationsRepository();
        int legNumber = flightSearchQueryParams.getLegNumber();
        int legNumber2 = flightSearchQueryParams.getLegNumber();
        FlightSearchParams.TripType tripType = flightSearchQueryParams.getSearchParams().getTripType();
        Intrinsics.m123812g(tripType);
        flightsCustomerNotificationsRepository.customerNotifications(legNumber, inlineNotificationQuery, getPageHeaderValueForSearch(legNumber2, tripType)).subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.search.FlightsSearchHandler.makeCustomerNotificationCall.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Integer, ? extends EGResult<CustomerNotificationsData>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FlightsSearchHandler.this.getCustomerNotificationsResponseSubject().setValue(new Optional<>(it));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final NotificationOptionalContextInput makeCustomerNotificationCall$notificationOptionalContextInput(FlightSearchParams flightSearchParams, int i14) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0 = null;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(new NotificationOptionalContextJourneyCriteriaLocationInput(companion.m146519c(flightSearchParams.getRegionIdForCustomerNotification(i14)), null, null, 6, null));
        AbstractC46506w0 abstractC46506w02 = null;
        AbstractC46506w0 abstractC46506w03 = null;
        AbstractC46506w0 abstractC46506w04 = null;
        AbstractC46506w0 abstractC46506w05 = null;
        AbstractC46506w0 abstractC46506w06 = null;
        AbstractC46506w0 abstractC46506w07 = null;
        return new NotificationOptionalContextInput(null, null, abstractC46506w02, abstractC46506w03, null, companion.m146519c(C41063f.m123533t(new NotificationOptionalContextJourneyCriteriaInput(abstractC46506w02, abstractC46506w03, abstractC46506w0M146519c, null, abstractC46506w04, abstractC46506w0, abstractC46506w05, abstractC46506w06, abstractC46506w07, 507, null))), abstractC46506w04, abstractC46506w0, abstractC46506w05, abstractC46506w06, abstractC46506w07, null, 0 == true ? 1 : 0, 8159, null);
    }

    private final void makeLoadedCalls(final FlightSearchQueryParams flightSearchQueryParams, List<PaginationConfig> paginationConfigs, final boolean pendingLoadingSearchCacheHydration) throws Throwable {
        final SlicesHolder slicesHolder = new SlicesHolder(paginationConfigs, getFlightSliceOrderingEnabled());
        InterfaceC88517g interfaceC88517g = new InterfaceC88517g() { // from class: com.expedia.flights.search.d
            @Override // zs3.InterfaceC88517g
            public final void accept(Object obj) {
                FlightsSearchHandler.makeLoadedCalls$lambda$24(this.f52374d, slicesHolder, flightSearchQueryParams, pendingLoadingSearchCacheHydration, (SliceDetail) obj);
            }
        };
        List<PaginationConfig> list = paginationConfigs;
        if (list == null || list.isEmpty()) {
            interfaceC88517g.accept(new SliceDetail(null, null, 0, 7, null));
        } else {
            Intrinsics.m123812g(AbstractC80849q.fromIterable(CollectionsKt.m123297A1(paginationConfigs)).flatMap(new InterfaceC88525o() { // from class: com.expedia.flights.search.FlightsSearchHandler.makeLoadedCalls.1
                @Override // zs3.InterfaceC88525o
                public final InterfaceC80854v<? extends SliceDetail> apply(IndexedValue<PaginationConfig> indexedValue) {
                    Intrinsics.checkNotNullParameter(indexedValue, "indexedValue");
                    PaginationConfig paginationConfigM123385d = indexedValue.m123385d();
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    return AbstractC80849q.just(new SliceDetail(companion.m146519c(new PaginationInput(companion.m146519c(paginationConfigM123385d.getPagination().getSize()), companion.m146519c(paginationConfigM123385d.getPagination().getStartingIndex()))), companion.m146519c(paginationConfigM123385d.getFaresSeparationType()), indexedValue.m123384c()));
                }
            }).subscribeOn(getSingleScheduler()).subscribe(interfaceC88517g));
        }
        InterfaceC5597e0<FlightsSearchHandlerState> interfaceC5597e0 = this._searchHandlerStateFlow;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), new LoadedStarted())) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void makeLoadedCalls$default(FlightsSearchHandler flightsSearchHandler, FlightSearchQueryParams flightSearchQueryParams, List list, boolean z14, int i14, Object obj) throws Throwable {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeLoadedCalls");
        }
        if ((i14 & 2) != 0) {
            list = null;
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        flightsSearchHandler.makeLoadedCalls(flightSearchQueryParams, list, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void makeLoadedCalls$lambda$24(FlightsSearchHandler flightsSearchHandler, SlicesHolder slicesHolder, FlightSearchQueryParams flightSearchQueryParams, boolean z14, SliceDetail sliceDetail) {
        Intrinsics.checkNotNullParameter(sliceDetail, "sliceDetail");
        InterfaceC83962c interfaceC83962cMakeLoadedCall = flightsSearchHandler.makeLoadedCall(flightSearchQueryParams, sliceDetail, getLoadedCallObserver$default(flightsSearchHandler, sliceDetail, slicesHolder, flightSearchQueryParams.getLegNumber(), z14, null, 16, null));
        Map<Integer, C83961b> loadedCallCompositeDisposable = flightsSearchHandler.getLoadedCallCompositeDisposable();
        Integer numValueOf = Integer.valueOf(flightSearchQueryParams.getLegNumber());
        C83961b c83961b = loadedCallCompositeDisposable.get(numValueOf);
        if (c83961b == null) {
            c83961b = new C83961b();
            loadedCallCompositeDisposable.put(numValueOf, c83961b);
        }
        c83961b.mo25118a(interfaceC83962cMakeLoadedCall);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makeLoadingCall(FlightSearchQueryParams flightSearchQueryParams, boolean isSilentLoadingSearchCacheHydrationRequired) {
        if (this.isFSRLoadingCachingEnabled) {
            FlightSearchRepository searchRepository = getSearchRepository();
            AndroidFlightsSearchResultsLoadingQuery flightSearchLoadingQuery = getFlightSearchLoadingQuery(flightSearchQueryParams.getLegNumber(), flightSearchQueryParams.getSearchParams());
            C78331a<Pair<Integer, Result<FlightSearchLoadingResult>>> c78331a = this.loadingStateResponseSubject;
            int legNumber = flightSearchQueryParams.getLegNumber();
            FlightSearchParams.TripType tripType = flightSearchQueryParams.getSearchParams().getTripType();
            Intrinsics.m123812g(tripType);
            searchRepository.flightsLoadingSearchWithCaching(flightSearchLoadingQuery, c78331a, getPageHeaderValueForSearch(legNumber, tripType), flightSearchQueryParams, isSilentLoadingSearchCacheHydrationRequired);
        } else {
            FlightSearchRepository searchRepository2 = getSearchRepository();
            AndroidFlightsSearchResultsLoadingQuery flightSearchLoadingQuery2 = getFlightSearchLoadingQuery(flightSearchQueryParams.getLegNumber(), flightSearchQueryParams.getSearchParams());
            C78331a<Pair<Integer, Result<FlightSearchLoadingResult>>> c78331a2 = this.loadingStateResponseSubject;
            int legNumber2 = flightSearchQueryParams.getLegNumber();
            FlightSearchParams.TripType tripType2 = flightSearchQueryParams.getSearchParams().getTripType();
            Intrinsics.m123812g(tripType2);
            searchRepository2.flightsLoadingSearch(flightSearchLoadingQuery2, c78331a2, getPageHeaderValueForSearch(legNumber2, tripType2), flightSearchQueryParams.getLegNumber());
        }
        InterfaceC5597e0<FlightsSearchHandlerState> interfaceC5597e0 = this._searchHandlerStateFlow;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), new LoadingStarted())) {
        }
    }

    public static /* synthetic */ void makeLoadingCall$default(FlightsSearchHandler flightsSearchHandler, FlightSearchQueryParams flightSearchQueryParams, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeLoadingCall");
        }
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        flightsSearchHandler.makeLoadingCall(flightSearchQueryParams, z14);
    }

    private final void makePriceAlertsStatusRequest(boolean searchWithFilters) {
        if (searchWithFilters) {
            C78331a<Pair<Boolean, Boolean>> trackPriceStatusSubject = getTrackPriceStatusSubject();
            Boolean bool = Boolean.FALSE;
            trackPriceStatusSubject.onNext(new Pair<>(bool, bool));
        }
    }

    public static /* synthetic */ void makePriceAlertsStatusRequest$default(FlightsSearchHandler flightsSearchHandler, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makePriceAlertsStatusRequest");
        }
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        flightsSearchHandler.makePriceAlertsStatusRequest(z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String paginationConfigHash_delegate$lambda$2(FlightsSearchHandler flightsSearchHandler) {
        List<PaginationConfig> paginationConfigs = flightsSearchHandler.getPaginationConfigs();
        if (paginationConfigs == null) {
            return null;
        }
        try {
            String strM53917x = flightsSearchHandler.getGson().m53917x(paginationConfigs);
            if (strM53917x != null) {
                return C86409z.m271146b(strM53917x);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ void retryFlightSearch$default(FlightsSearchHandler flightsSearchHandler, int i14, boolean z14, int i15, Object obj) throws Throwable {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: retryFlightSearch");
        }
        if ((i15 & 2) != 0) {
            z14 = false;
        }
        flightsSearchHandler.retryFlightSearch(i14, z14);
    }

    private final void searchPackagesNearbyAirportsQuery() {
        InterfaceC83962c interfaceC83962cSubscribe = getSearchRepository().flightsPackagesNearbyAirportsSearch(getPackagesNearbyAirportsQuery()).subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.search.FlightsSearchHandler.searchPackagesNearbyAirportsQuery.1
            @Override // zs3.InterfaceC88517g
            public final void accept(EGResult<PackagesNearbyAirportsQuery.Data> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                FlightsSearchHandler.this.getPackagesNearbyAirportsQueryResponseSubject().onNext(data);
            }
        }, new InterfaceC88517g() { // from class: com.expedia.flights.search.FlightsSearchHandler.searchPackagesNearbyAirportsQuery.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Log.m40570w("FlightSearchHandler", "Error", error);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    private final boolean shouldRemoveFiltersAndRetry(int legNumber) {
        if (!isPersistentFiltersEnabled() || !this.cachedShouldMaintainCurrentFilters) {
            return false;
        }
        ShoppingSearchCriteriaInput sortAndFilterSearchCriteria = getSortAndFilterSearchCriteria(legNumber);
        return sortAndFilterSearchCriteria == null || ShoppingSearchCriteriaInputExtensionsKt.isAnyFieldPresent(sortAndFilterSearchCriteria);
    }

    public final boolean areFiltersApplied() {
        getLoggingProvider().log("Instance ID: areFiltersApplied(): FlightSearchHandler - " + getClass().hashCode());
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = getFlightSearchQueryParams().getShoppingSearchCriteriaInput();
        if (shoppingSearchCriteriaInput != null) {
            List listM123530q = C41063f.m123530q(shoppingSearchCriteriaInput.m150482g(), shoppingSearchCriteriaInput.m150481f(), shoppingSearchCriteriaInput.m150478c(), shoppingSearchCriteriaInput.m150479d(), shoppingSearchCriteriaInput.m150480e());
            if ((listM123530q instanceof Collection) && listM123530q.isEmpty()) {
                return false;
            }
            Iterator it = listM123530q.iterator();
            while (it.hasNext()) {
                if (((AbstractC46506w0) it.next()).m146515a() != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void clearSearchesForLegsAfterAndIncluding(final int legNumber) {
        ConcurrentSkipListSet<Integer> searchCompletedPerLeg = getSearchCompletedPerLeg();
        final Function1 function1 = new Function1() { // from class: com.expedia.flights.search.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FlightsSearchHandler.clearSearchesForLegsAfterAndIncluding$lambda$29(legNumber, (Integer) obj));
            }
        };
        searchCompletedPerLeg.removeIf(new Predicate() { // from class: com.expedia.flights.search.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return FlightsSearchHandler.clearSearchesForLegsAfterAndIncluding$lambda$30(function1, obj);
            }
        });
    }

    public abstract void dispose();

    public final void doFlightSearch(int legNumber, String journeyContinuationId, String stepIndicatorJourneyContinuationId, List<FlightsJourneySearchCriteria.PreviousFlightSelection> previousFlightSelections, @NotNull FlightSearchTriggerSource flightSearchTriggerSource, String multiItemPriceToken, InsuranceCriteriaInput insuranceCriteria, String originalBookingId) throws Throwable {
        Intrinsics.checkNotNullParameter(flightSearchTriggerSource, "flightSearchTriggerSource");
        getLegSearchParams().setBYOTCallParams(legNumber, journeyContinuationId, stepIndicatorJourneyContinuationId, previousFlightSelections);
        getLegSearchParams().setMultiItemPriceToken(legNumber, multiItemPriceToken);
        FlightSearchParams searchParams = getSearchParams();
        if (searchParams != null) {
            doFlightSearch$default(this, legNumber, searchParams, flightSearchTriggerSource, false, (FlightsMetaParams) null, insuranceCriteria, originalBookingId, false, 144, (Object) null);
        }
    }

    public final void doFlightSearchWithFilters(int legNumber, C80500ld sortOption, @NotNull List<FlightsSearchFilterValues> filterOptions, ShoppingSearchCriteriaInput universalSortAndFilters, @NotNull FlightSearchTriggerSource flightSearchTriggerSource, String originalBookingId) throws Throwable {
        Intrinsics.checkNotNullParameter(filterOptions, "filterOptions");
        Intrinsics.checkNotNullParameter(flightSearchTriggerSource, "flightSearchTriggerSource");
        List<FlightsSearchFilterValues> list = filterOptions;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(SortAndFilterInputTypeConverterKt.getInputType((FlightsSearchFilterValues) it.next()));
        }
        FlightSearchParams searchParams = getSearchParams();
        if (searchParams == null) {
            throw new RuntimeException("Flights Search params were null after applying filter");
        }
        makePriceAlertsStatusRequest(true);
        i91 i91Var = i91.f192828g;
        String obid = getObid();
        makeCalls$default(this, new FlightSearchQueryParams(legNumber, searchParams, i91Var, null, null, universalSortAndFilters, null, arrayList, null, obid == null ? originalBookingId : obid, 280, null), flightSearchTriggerSource, false, 4, null);
    }

    @NotNull
    public abstract ABTestEvaluator getAbTestEvaluator();

    /* renamed from: getAreLegZeroResultsLoaded$flights_release, reason: from getter */
    public final boolean getAreLegZeroResultsLoaded() {
        return this.areLegZeroResultsLoaded;
    }

    @NotNull
    public abstract BexApiContextInputProvider getBexApiContextInputProvider();

    public abstract boolean getCanShowPriceAlertsWidget();

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public abstract BexApiContextInputProvider getContextInputProvider();

    @NotNull
    public abstract IContextInputProvider getContextInputProviderOld();

    @NotNull
    public final InterfaceC84103o0 getCoroutineScope() {
        return this.coroutineScope;
    }

    @NotNull
    public abstract InterfaceC5597e0<Optional<Pair<Integer, EGResult<CustomerNotificationsData>>>> getCustomerNotificationsResponseSubject();

    public abstract Pagination getDetailConfig();

    @NotNull
    public abstract AbstractC84087k0 getDispatcher();

    public final int getFaresOnFSRExperimentBucketValue() {
        return ((Number) this.faresOnFSRExperimentBucketValue.getValue()).intValue();
    }

    @NotNull
    public abstract FlightResultsMapper getFlightResultsMapper();

    @NotNull
    public final FlightsSearchContextInput getFlightSearchContextInput(int legNumber) {
        ud1 tripType;
        FlightSearchParams.TripType tripType2;
        List<FlightsJourneySearchCriteria.PreviousFlightSelection> previousFlightSelection;
        BYOTCallParams bYOTCallParams = getLegSearchParams().getBYOTCallParams(legNumber);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        List<FlightsJourneySearchCriteria.PreviousFlightSelection> listQ1 = null;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(bYOTCallParams != null ? bYOTCallParams.getSearchJCID() : null);
        JourneySearchCriteriaConverter journeySearchCriteriaConverter = getJourneySearchCriteriaConverter();
        if (bYOTCallParams != null && (previousFlightSelection = bYOTCallParams.getPreviousFlightSelection()) != null) {
            listQ1 = CollectionsKt.m123352q1(previousFlightSelection);
        }
        AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(journeySearchCriteriaConverter.toPreviousFlightSelections(listQ1));
        FlightSearchParams searchParams = getSearchParams();
        if (searchParams == null || (tripType2 = searchParams.getTripType()) == null || (tripType = tripType2.getTripType()) == null) {
            tripType = ud1.f202150h;
        }
        return new FlightsSearchContextInput(null, abstractC46506w0M146519c, companion.m146519c(getObid()), abstractC46506w0M146519c2, null, null, tripType, 49, null);
    }

    @NotNull
    public abstract FlightSearchParamsGraphQLParser getFlightSearchParamsGraphQLParser();

    @NotNull
    public final FlightSearchQueryParams getFlightSearchQueryParams() {
        FlightSearchQueryParams flightSearchQueryParams = this.flightSearchQueryParams;
        if (flightSearchQueryParams != null) {
            return flightSearchQueryParams;
        }
        Intrinsics.m123828w("flightSearchQueryParams");
        return null;
    }

    @NotNull
    public abstract FlightTrackPricesServiceManager getFlightTrackPricesServiceManager();

    @NotNull
    public abstract FlightsCustomerNotificationsRepository getFlightsCustomerNotificationsRepository();

    @NotNull
    public abstract C19427e getGson();

    @NotNull
    public abstract JourneySearchCriteriaConverter getJourneySearchCriteriaConverter();

    @NotNull
    public abstract LegSearchParams getLegSearchParams();

    @NotNull
    public abstract Map<Integer, C83961b> getLoadedCallCompositeDisposable();

    @NotNull
    public final AbstractC35179c<C46469e<AndroidFlightsResultsFlightsSearchQuery.Data>> getLoadedCallObserver(@NotNull final SliceDetail sliceDetail, @NotNull final SlicesHolder slicesHolder, final int legNumber, final boolean pendingLoadingSearchCacheHydration, @NotNull final Function0<Unit> onUpdateDispatched) {
        Intrinsics.checkNotNullParameter(sliceDetail, "sliceDetail");
        Intrinsics.checkNotNullParameter(slicesHolder, "slicesHolder");
        Intrinsics.checkNotNullParameter(onUpdateDispatched, "onUpdateDispatched");
        return new AbstractC35179c<C46469e<AndroidFlightsResultsFlightsSearchQuery.Data>>() { // from class: com.expedia.flights.search.FlightsSearchHandler.getLoadedCallObserver.2
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable error) {
                Object value;
                Intrinsics.checkNotNullParameter(error, "error");
                slicesHolder.markSliceFailed(sliceDetail);
                if (slicesHolder.isAllSlicesFailed()) {
                    FlightsSearchHandler flightsSearchHandler = this;
                    int i14 = legNumber;
                    String simpleName = error.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    flightsSearchHandler.handleSliceError(i14, simpleName, error);
                }
                if (slicesHolder.getOrderedResultsReady()) {
                    InterfaceC5597e0 interfaceC5597e0 = this._searchHandlerStateFlow;
                    SlicesHolder slicesHolder2 = slicesHolder;
                    do {
                        value = interfaceC5597e0.getValue();
                    } while (!interfaceC5597e0.compareAndSet(value, new LoadedComplete(slicesHolder2)));
                    onUpdateDispatched.invoke();
                }
                if (this.isSilentLoadingCallRequired(slicesHolder.getSliceResponseCount(), pendingLoadingSearchCacheHydration)) {
                    FlightsSearchHandler flightsSearchHandler2 = this;
                    flightsSearchHandler2.makeLoadingCall(flightsSearchHandler2.getFlightSearchQueryParams(), true);
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(C46469e<AndroidFlightsResultsFlightsSearchQuery.Data> response) throws Throwable {
                AndroidFlightsResultsFlightsSearchQuery.FlightsSearch flightsSearch;
                AndroidFlightsResultsFlightsSearchQuery.FlightsSearch flightsSearch2;
                AndroidFlightsResultsFlightsSearchQuery.ListingResult listingResult;
                AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult onFlightsLoadedListingResult;
                AndroidFlightsResultsFlightsSearchQuery.FlightsSearch flightsSearch3;
                AndroidFlightsResultsFlightsSearchQuery.StepIndicator stepIndicator;
                AndroidFlightsResultsFlightsSearchQuery.FlightsSearch flightsSearch4;
                AndroidFlightsResultsFlightsSearchQuery.FlightsSearch flightsSearch5;
                AndroidFlightsResultsFlightsSearchQuery.ClientMetadata clientMetadata;
                AndroidFlightsResultsFlightsSearchQuery.FlightsSearch flightsSearch6;
                AndroidFlightsResultsFlightsSearchQuery.FlightsSearch flightsSearch7;
                AndroidFlightsResultsFlightsSearchQuery.ListingResult listingResult2;
                AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult onFlightsLoadedListingResult2;
                AndroidFlightsResultsFlightsSearchQuery.Toast toast;
                AbstractC46506w0<Integer> abstractC46506w0M150057b;
                Integer numM146515a;
                AndroidFlightsResultsFlightsSearchQuery.FlightsSearch flightsSearch8;
                AndroidFlightsResultsFlightsSearchQuery.ListingResult listingResult3;
                AndroidFlightsResultsFlightsSearchQuery.OnFlightsLoadedListingResult onFlightsLoadedListingResult3;
                AndroidFlightsResultsFlightsSearchQuery.FlightsSearch flightsSearch9;
                Intrinsics.checkNotNullParameter(response, "response");
                int iIntValue = 0;
                String journeyContinuationId = null;
                if (sliceDetail.getPaginationInput().m146515a() != null) {
                    D d14 = response.data;
                    if (d14 == 0) {
                        slicesHolder.markSliceFailed(sliceDetail);
                    } else {
                        AndroidFlightsResultsFlightsSearchQuery.Data data = (AndroidFlightsResultsFlightsSearchQuery.Data) d14;
                        if (((data == null || (flightsSearch9 = data.getFlightsSearch()) == null) ? null : flightsSearch9.getNoListingMessaging()) != null) {
                            slicesHolder.markSliceNFF(sliceDetail);
                        } else {
                            AndroidFlightsResultsFlightsSearchQuery.Data data2 = (AndroidFlightsResultsFlightsSearchQuery.Data) response.data;
                            List<AndroidFlightsResultsFlightsSearchQuery.Listing> listM206222e = (data2 == null || (flightsSearch8 = data2.getFlightsSearch()) == null || (listingResult3 = flightsSearch8.getListingResult()) == null || (onFlightsLoadedListingResult3 = listingResult3.getOnFlightsLoadedListingResult()) == null) ? null : onFlightsLoadedListingResult3.m206222e();
                            if (listM206222e == null) {
                                listM206222e = C41063f.m123527n();
                            }
                            PaginationInput paginationInputM146515a = sliceDetail.getPaginationInput().m146515a();
                            if (paginationInputM146515a != null && (abstractC46506w0M150057b = paginationInputM146515a.m150057b()) != null && (numM146515a = abstractC46506w0M150057b.m146515a()) != null) {
                                iIntValue = numM146515a.intValue();
                            }
                            slicesHolder.addNewSlice(listM206222e, iIntValue, sliceDetail.getFaresSeparationType().m146515a());
                            AndroidFlightsResultsFlightsSearchQuery.Data data3 = (AndroidFlightsResultsFlightsSearchQuery.Data) response.data;
                            if (data3 != null && (flightsSearch7 = data3.getFlightsSearch()) != null && (listingResult2 = flightsSearch7.getListingResult()) != null && (onFlightsLoadedListingResult2 = listingResult2.getOnFlightsLoadedListingResult()) != null) {
                                SlicesHolder slicesHolder2 = slicesHolder;
                                List<AndroidFlightsResultsFlightsSearchQuery.Toast> listM206224g = onFlightsLoadedListingResult2.m206224g();
                                if (listM206224g != null) {
                                    if (listM206224g.isEmpty()) {
                                        listM206224g = null;
                                    }
                                    if (listM206224g != null && (toast = (AndroidFlightsResultsFlightsSearchQuery.Toast) CollectionsKt.m123361v0(listM206224g)) != null) {
                                        slicesHolder2.setToast(toast);
                                    }
                                }
                            }
                            if (slicesHolder.getSliceSuccessCount() == 1) {
                                DurationRecorder.markEnd$default(this.getDurationRecorder(), 0L, null, 3, null);
                            }
                        }
                    }
                } else {
                    AndroidFlightsResultsFlightsSearchQuery.Data data4 = (AndroidFlightsResultsFlightsSearchQuery.Data) response.data;
                    List<AndroidFlightsResultsFlightsSearchQuery.Listing> listM206222e2 = (data4 == null || (flightsSearch2 = data4.getFlightsSearch()) == null || (listingResult = flightsSearch2.getListingResult()) == null || (onFlightsLoadedListingResult = listingResult.getOnFlightsLoadedListingResult()) == null) ? null : onFlightsLoadedListingResult.m206222e();
                    if (listM206222e2 == null) {
                        listM206222e2 = C41063f.m123527n();
                    }
                    AndroidFlightsResultsFlightsSearchQuery.Data data5 = (AndroidFlightsResultsFlightsSearchQuery.Data) response.data;
                    if (((data5 == null || (flightsSearch = data5.getFlightsSearch()) == null) ? null : flightsSearch.getNoListingMessaging()) != null) {
                        slicesHolder.markSliceNFF(sliceDetail);
                    } else {
                        slicesHolder.addNewSlice(listM206222e2, 0, b41.f188333g);
                    }
                }
                if (slicesHolder.isAllSlicesHandled()) {
                    this.markSearchComplete(legNumber);
                }
                Long lValueOf = DurationRecorder.isRecordingReady$default(this.getDurationRecorder(), null, 1, null) ? Long.valueOf(DurationRecorder.getDuration$default(this.getDurationRecorder(), null, 1, null)) : null;
                slicesHolder.addExtension(sliceDetail.getFaresSeparationType().m146515a(), response.extensions);
                SlicesHolder slicesHolder3 = slicesHolder;
                AndroidFlightsResultsFlightsSearchQuery.Data data6 = (AndroidFlightsResultsFlightsSearchQuery.Data) response.data;
                slicesHolder3.setPageTitle((data6 == null || (flightsSearch6 = data6.getFlightsSearch()) == null) ? null : flightsSearch6.getPageTitle());
                if (this.isPackagesFlow(legNumber)) {
                    SlicesHolder slicesHolder4 = slicesHolder;
                    AndroidFlightsResultsFlightsSearchQuery.Data data7 = (AndroidFlightsResultsFlightsSearchQuery.Data) response.data;
                    slicesHolder4.setToolbarTitle((data7 == null || (flightsSearch5 = data7.getFlightsSearch()) == null || (clientMetadata = flightsSearch5.getClientMetadata()) == null) ? null : clientMetadata.getOnFlightsPWAMetadata());
                }
                SlicesHolder slicesHolder5 = slicesHolder;
                AndroidFlightsResultsFlightsSearchQuery.Data data8 = (AndroidFlightsResultsFlightsSearchQuery.Data) response.data;
                slicesHolder5.setFlightsSheetList((data8 == null || (flightsSearch4 = data8.getFlightsSearch()) == null) ? null : flightsSearch4.m206190f());
                FlightsSearch.Companion companion = FlightsSearch.INSTANCE;
                AndroidFlightsResultsFlightsSearchQuery.Data data9 = (AndroidFlightsResultsFlightsSearchQuery.Data) response.data;
                SlicesHolder slicesHolder6 = slicesHolder;
                b41 b41VarM146515a = sliceDetail.getFaresSeparationType().m146515a();
                if (b41VarM146515a == null) {
                    b41VarM146515a = b41.f188333g;
                }
                FlightSearchResponse flightSearchResponse = new FlightSearchResponse(companion.convertResultsQueryToFlightsSearch(data9, slicesHolder6, b41VarM146515a), new FlightSearchMetrics(lValueOf), this.getPaginationConfigHash(), pendingLoadingSearchCacheHydration, response.errors);
                FlightsSearchHandler flightsSearchHandler = this;
                int i14 = legNumber;
                AndroidFlightsResultsFlightsSearchQuery.Data data10 = (AndroidFlightsResultsFlightsSearchQuery.Data) response.data;
                if (data10 != null && (flightsSearch3 = data10.getFlightsSearch()) != null && (stepIndicator = flightsSearch3.getStepIndicator()) != null) {
                    journeyContinuationId = stepIndicator.getJourneyContinuationId();
                }
                flightsSearchHandler.setStepIndicatorJCID(i14, journeyContinuationId);
                this.dispatchSliceUpdates(legNumber, flightSearchResponse, slicesHolder, onUpdateDispatched);
                if (this.isSilentLoadingCallRequired(slicesHolder.getSliceResponseCount(), pendingLoadingSearchCacheHydration)) {
                    FlightsSearchHandler flightsSearchHandler2 = this;
                    flightsSearchHandler2.makeLoadingCall(flightsSearchHandler2.getFlightSearchQueryParams(), true);
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }

    @NotNull
    public final C78331a<Pair<Integer, Result<FlightSearchLoadingResult>>> getLoadingStateResponseSubject() {
        return this.loadingStateResponseSubject;
    }

    @NotNull
    public abstract NonFatalLogger getLoggingProvider();

    public final String getMultiItemPriceToken(int legNumber) {
        return getLegSearchParams().getMultiItemPriceToken(legNumber);
    }

    public abstract String getNearByAirportSessionId();

    @NotNull
    public abstract C78331a<NotificationOptionalContextInput> getNotificationOptionalContextSubject();

    public final String getObid() {
        if (this.flightSearchQueryParams != null) {
            return getFlightSearchQueryParams().getOriginalBookingId();
        }
        return null;
    }

    @NotNull
    public abstract C78332b<EGResult<PackagesNearbyAirportsQuery.Data>> getPackagesNearbyAirportsQueryResponseSubject();

    @NotNull
    public final String getPageHeaderValueForSearch(int legNumber, @NotNull FlightSearchParams.TripType tripType) {
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        return PageNameProvider.DefaultImpls.getFlightResultsPageName$default(getPageNameProvider(), legNumber, tripType, false, 4, null);
    }

    @NotNull
    public abstract PageNameProvider getPageNameProvider();

    public final String getPaginationConfigHash() {
        return (String) this.paginationConfigHash.getValue();
    }

    public abstract List<PaginationConfig> getPaginationConfigs();

    @NotNull
    public abstract IPOSInfoProvider getPosInfoProvider();

    @NotNull
    public abstract C78332b<Boolean> getPriceAlertsStatusSubject();

    @NotNull
    public abstract C78332b<String> getPriceAlertsToastString();

    @NotNull
    public abstract ConcurrentSkipListSet<Integer> getSearchCompletedPerLeg();

    public final boolean getSearchFinishedWithError() {
        return this.searchFinishedWithError;
    }

    @NotNull
    public final InterfaceC5625s0<FlightsSearchHandlerState> getSearchHandlerStateFlow() {
        return C5608k.m25678b(this._searchHandlerStateFlow);
    }

    public abstract FlightSearchParams getSearchParams();

    public abstract InterfaceC5625s0<FlightSearchParams> getSearchParamsStateFlow();

    @NotNull
    public abstract SearchQueryParamsBuilder getSearchQueryParamsBuilder();

    @NotNull
    public abstract FlightSearchRepository getSearchRepository();

    @NotNull
    public abstract AbstractC78335e<Pair<Integer, Result<FlightSearchResponse>>> getSearchResponseSubject();

    @NotNull
    public abstract C78332b<Boolean> getSearchSuccessful();

    public abstract String getSessionId(int legNumber);

    public abstract ShoppingContextInput getShoppingContextInput(int legNumber);

    @NotNull
    public abstract AbstractC80857y getSingleScheduler();

    public final ShoppingSearchCriteriaInput getSortAndFilterSearchCriteria(int legNumber) {
        return getLegSearchParams().getSortAndFilterSearchCriteria(legNumber);
    }

    public final String getStepIndicatorJourneyContinuationId(int legNumber) {
        BYOTCallParams bYOTCallParams = getLegSearchParams().getBYOTCallParams(legNumber);
        if (bYOTCallParams != null) {
            return bYOTCallParams.getStepIndicatorJCID();
        }
        return null;
    }

    @NotNull
    public abstract StepIndicatorRepository getStepIndicatorRepository();

    @NotNull
    public abstract C78331a<Pair<Integer, EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>>> getStepIndicatorResponseSubject();

    @NotNull
    public abstract TnLEvaluator getTnLEvaluator();

    @NotNull
    public abstract C78331a<Pair<Boolean, Boolean>> getTrackPriceStatusSubject();

    @NotNull
    public abstract TrackPricesUtil getTrackPricesUtil();

    public final ShoppingSortAndFilters getUniversalSortAndFilterData(int legNumber) {
        return getLegSearchParams().getUniversalSortAndFilterResult(legNumber);
    }

    @NotNull
    public abstract UserState getUserState();

    public abstract void handleNearbyAirportSuggestionsAction(@NotNull NearbyAirportSuggestionAction action, Object data);

    public final void handleSearchFinishedWithSliceErrors(int legNumber, @NotNull String errorCode, @NotNull Throwable error) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(error, "error");
        markSearchComplete(legNumber);
        getSearchResponseSubject().onNext(TuplesKt.m122991a(Integer.valueOf(legNumber), new Result.Error(errorCode, error, null, 4, null)));
    }

    public final void handleSliceError(int legNumber, @NotNull String errorCode, @NotNull Throwable error) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(error, "error");
        markSearchComplete(legNumber);
        if (isPackagesFlow(legNumber)) {
            handleNearbyAirportSuggestionsAction$default(this, NearbyAirportSuggestionAction.RESET_PARAMS_TO_PREVIOUS, null, 2, null);
        }
        getSearchResponseSubject().onNext(TuplesKt.m122991a(Integer.valueOf(legNumber), new Result.Error(errorCode, error, null, 4, null)));
    }

    public final void handleSliceSuccess(int legNumber, @NotNull FlightSearchResponse flightSearchResponse) {
        Intrinsics.checkNotNullParameter(flightSearchResponse, "flightSearchResponse");
        if (isPackagesFlow(legNumber)) {
            handleNearbyAirportSuggestionsAction$default(this, NearbyAirportSuggestionAction.CACHE_PARAMS, null, 2, null);
        }
        getSearchResponseSubject().onNext(TuplesKt.m122991a(Integer.valueOf(legNumber), new Result.Success(flightSearchResponse)));
    }

    /* renamed from: isFSRLoadingCachingEnabled, reason: from getter */
    public final boolean getIsFSRLoadingCachingEnabled() {
        return this.isFSRLoadingCachingEnabled;
    }

    public final boolean isPackagesFlow(int legNumber) {
        AbstractC46506w0<MultiItemContextInput> abstractC46506w0M148775a;
        ShoppingContextInput shoppingContextInput = getShoppingContextInput(legNumber);
        return ((shoppingContextInput == null || (abstractC46506w0M148775a = shoppingContextInput.m148775a()) == null) ? null : abstractC46506w0M148775a.m146515a()) != null;
    }

    public abstract boolean isPackagesPath();

    public final boolean isPerceivedLatencyFlowEnabled(int legNumber) {
        return !isPackagesFlow(legNumber) && TnLEvaluator.DefaultImpls.isVariant$default(getTnLEvaluator(), TnLMVTValue.FLIGHTS_FIS_PERCEIVED_LATENCY, false, 2, null);
    }

    public final boolean isSearchComplete(int legNumber) {
        return getSearchCompletedPerLeg().contains(Integer.valueOf(legNumber));
    }

    public final boolean isSilentLoadingCallRequired(int responseCount, boolean pendingLoadingSearchCacheHydration) {
        return this.isFSRLoadingCachingEnabled && LegNumberKt.isFirstLeg(getFlightSearchQueryParams().getLegNumber()) && responseCount == 1 && pendingLoadingSearchCacheHydration;
    }

    public final boolean isUniversalSortAndFilterDataPresentForLeg(int legNumber) {
        return getLegSearchParams().getUniversalSortAndFilterResult(legNumber) != null;
    }

    public final void makeCalls(@NotNull FlightSearchQueryParams flightSearchQueryParams, @NotNull FlightSearchTriggerSource flightSearchTriggerSource, boolean shouldMaintainCurrentFilters) throws Throwable {
        FlightsSearchHandler flightsSearchHandler;
        FlightSearchQueryParams flightSearchQueryParams2;
        Intrinsics.checkNotNullParameter(flightSearchQueryParams, "flightSearchQueryParams");
        Intrinsics.checkNotNullParameter(flightSearchTriggerSource, "flightSearchTriggerSource");
        this.cachedShouldMaintainCurrentFilters = shouldMaintainCurrentFilters;
        C83961b c83961b = getLoadedCallCompositeDisposable().get(Integer.valueOf(flightSearchQueryParams.getLegNumber()));
        if (c83961b != null) {
            c83961b.m264282e();
        }
        clearSearchesForLegsAfterAndIncluding(flightSearchQueryParams.getLegNumber());
        getSearchResponseSubject().onNext(TuplesKt.m122991a(Integer.valueOf(flightSearchQueryParams.getLegNumber()), Result.Loading.INSTANCE));
        getLoggingProvider().log("Instance ID: Make Calls: FlightSearchHandler - " + getClass().hashCode());
        setFlightSearchQueryParams(flightSearchQueryParams);
        DurationRecorder.resetRecording$default(getDurationRecorder(), null, 1, null);
        DurationRecorder.markStart$default(getDurationRecorder(), 0L, null, 3, null);
        if (LegNumberKt.isFirstLeg(flightSearchQueryParams.getLegNumber())) {
            flightsSearchHandler = this;
            flightSearchQueryParams2 = flightSearchQueryParams;
        } else {
            flightsSearchHandler = this;
            flightSearchQueryParams2 = flightSearchQueryParams;
            makeLoadedCalls$default(flightsSearchHandler, flightSearchQueryParams2, getPaginationConfigs(), false, 4, null);
        }
        flightsSearchHandler.setSortAndFilterSearchCriteria(flightSearchQueryParams2.getLegNumber(), flightSearchQueryParams2.getShoppingSearchCriteriaInput());
        if (LegNumberKt.isFirstLeg(flightSearchQueryParams2.getLegNumber())) {
            flightsSearchHandler.setStepIndicatorJCID(flightSearchQueryParams2.getLegNumber(), null);
            makeLoadingCall$default(flightsSearchHandler, flightSearchQueryParams2, false, 2, null);
        }
        flightsSearchHandler.makeCustomerNotificationCall(flightSearchQueryParams2);
        if (flightsSearchHandler.isPackagesFlow(flightSearchQueryParams2.getLegNumber()) && flightSearchQueryParams2.getLegNumber() == 0) {
            flightsSearchHandler.searchPackagesNearbyAirportsQuery();
        }
    }

    @NotNull
    public final InterfaceC83962c makeLoadedCall(@NotNull FlightSearchQueryParams flightSearchQueryParams, @NotNull SliceDetail sliceDetail, @NotNull AbstractC35179c<C46469e<AndroidFlightsResultsFlightsSearchQuery.Data>> observer) {
        Intrinsics.checkNotNullParameter(flightSearchQueryParams, "flightSearchQueryParams");
        Intrinsics.checkNotNullParameter(sliceDetail, "sliceDetail");
        Intrinsics.checkNotNullParameter(observer, "observer");
        FlightsSearchQueryParams flightsSearchQueryParamsBuild$default = SearchQueryParamsBuilder.build$default(getSearchQueryParamsBuilder(), flightSearchQueryParams, getShoppingContextInput(flightSearchQueryParams.getLegNumber()), sliceDetail.getPaginationInput(), sliceDetail.getFaresSeparationType(), null, null, new AbstractC46506w0.Present(getFlightSearchContextInput(flightSearchQueryParams.getLegNumber())), 48, null);
        FlightSearchRepository searchRepository = getSearchRepository();
        int legNumber = flightSearchQueryParams.getLegNumber();
        FlightSearchParams.TripType tripType = flightSearchQueryParams.getSearchParams().getTripType();
        Intrinsics.m123812g(tripType);
        return searchRepository.flightSearch(flightsSearchQueryParamsBuild$default, observer, getPageHeaderValueForSearch(legNumber, tripType), flightSearchQueryParams.getLegNumber(), FlightSearchRepository.DefaultImpls.getLogMetadataFromQuery$default(getSearchRepository(), flightsSearchQueryParamsBuild$default, Integer.valueOf(sliceDetail.getSliceIndex()), false, 4, null));
    }

    public final void makeStepIndicatorCall(int legNumber) {
        if (!shouldMakeStepIndicatorCall(legNumber)) {
            getStepIndicatorResponseSubject().onNext(new Pair<>(Integer.valueOf(legNumber), new EGResult.Error(null, new Throwable("Null JCID"))));
            return;
        }
        StepIndicatorRepository stepIndicatorRepository = getStepIndicatorRepository();
        FlightSearchParams searchParams = getSearchParams();
        FlightSearchParams.TripType tripType = searchParams != null ? searchParams.getTripType() : null;
        Intrinsics.m123812g(tripType);
        String pageHeaderValueForSearch = getPageHeaderValueForSearch(legNumber, tripType);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        stepIndicatorRepository.stepIndicator(legNumber, pageHeaderValueForSearch, companion.m146519c(getStepIndicatorJourneyContinuationId(legNumber)), companion.m146519c(getSessionId(legNumber)), companion.m146519c(getMultiItemPriceToken(legNumber)), companion.m146519c(getObid())).subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.search.FlightsSearchHandler.makeStepIndicatorCall.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Integer, ? extends EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FlightsSearchHandler.this.getStepIndicatorResponseSubject().onNext(it);
            }
        });
    }

    public final boolean markSearchComplete(int legNumber) {
        return getSearchCompletedPerLeg().add(Integer.valueOf(legNumber));
    }

    public final void removeSelectionExtras(@NotNull List<SelectedValueInput> extras) {
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        Intrinsics.checkNotNullParameter(extras, "extras");
        FlightSearchQueryParams flightSearchQueryParams = getFlightSearchQueryParams();
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = getFlightSearchQueryParams().getShoppingSearchCriteriaInput();
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM150476b = null;
        arrayList = null;
        arrayList = null;
        ArrayList arrayList = null;
        if (shoppingSearchCriteriaInput != null) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2 = getFlightSearchQueryParams().getShoppingSearchCriteriaInput();
            if (shoppingSearchCriteriaInput2 != null && (abstractC46506w0M150482g = shoppingSearchCriteriaInput2.m150482g()) != null && (listM146515a = abstractC46506w0M150482g.m146515a()) != null) {
                arrayList = new ArrayList();
                for (Object obj : listM146515a) {
                    if (!extras.contains((SelectedValueInput) obj)) {
                        arrayList.add(obj);
                    }
                }
            }
            shoppingSearchCriteriaInputM150476b = ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInput, null, null, null, null, companion.m146519c(arrayList), 15, null);
        }
        setFlightSearchQueryParams(FlightSearchQueryParams.copy$default(flightSearchQueryParams, 0, null, null, null, null, shoppingSearchCriteriaInputM150476b, null, null, null, null, 991, null));
        setSortAndFilterSearchCriteria(getFlightSearchQueryParams().getLegNumber(), getFlightSearchQueryParams().getShoppingSearchCriteriaInput());
    }

    public final void retryFlightSearch(int legNumber, boolean shouldClearFilters) throws Throwable {
        if (shouldClearFilters) {
            getLegSearchParams().setBYOTCallParams(0, null, null, null);
        }
        String obid = getObid();
        FlightSearchParams searchParams = getSearchParams();
        if (searchParams != null) {
            makeCalls$default(this, new FlightSearchQueryParams(legNumber, searchParams, i91.f192828g, null, null, null, null, null, null, obid, 504, null), FlightSearchTriggerSource.INITIAL_SEARCH, false, 4, null);
        }
    }

    public final void setAreLegZeroResultsLoaded$flights_release(boolean z14) {
        this.areLegZeroResultsLoaded = z14;
    }

    public abstract void setDetailConfig(Pagination pagination);

    public final void setFSRLoadingCachingEnabled(boolean z14) {
        this.isFSRLoadingCachingEnabled = z14;
    }

    public final void setFlightSearchQueryParams(@NotNull FlightSearchQueryParams flightSearchQueryParams) {
        Intrinsics.checkNotNullParameter(flightSearchQueryParams, "<set-?>");
        this.flightSearchQueryParams = flightSearchQueryParams;
    }

    public abstract void setNearByAirportSessionId(@NotNull String sessionId, @NotNull ak2 packageType);

    public abstract void setPaginationConfigs(List<PaginationConfig> list);

    public final void setParsedSearchParams(@NotNull FlightSearchParams searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        setSearchParams(searchParams);
    }

    public final void setSearchFinishedWithError(boolean z14) {
        this.searchFinishedWithError = z14;
    }

    public abstract void setSearchParams(FlightSearchParams flightSearchParams);

    public final void setSortAndFilterSearchCriteria(int legNumber, ShoppingSearchCriteriaInput input) {
        getLegSearchParams().setSortAndFilterSearchCriteria(legNumber, AbstractC46506w0.INSTANCE.m146519c(input));
    }

    public final void setStepIndicatorJCID(int legNumber, String stepIndicatorJCID) {
        BYOTCallParams bYOTCallParams = getLegSearchParams().getBYOTCallParams(legNumber);
        getLegSearchParams().setBYOTCallParams(legNumber, bYOTCallParams != null ? bYOTCallParams.getSearchJCID() : null, stepIndicatorJCID, bYOTCallParams != null ? bYOTCallParams.getPreviousFlightSelection() : null);
    }

    public final boolean shouldFaresOnSearchResultsEnabled(int legNumber) {
        return (isPackagesFlow(legNumber) || getFaresOnFSRExperimentBucketValue() == 0) ? false : true;
    }

    public abstract boolean shouldMakeStepIndicatorCall(int legNumber);

    public final void updatePriceAlertsPreference(int legNumber, @NotNull String lowestPrice, JourneySearchCriteria journeySearchCriteria, boolean optInStatus) {
        Intrinsics.checkNotNullParameter(lowestPrice, "lowestPrice");
        FlightSearchParams searchParams = getSearchParams();
        if (searchParams != null) {
            FlightSearchRepository searchRepository = getSearchRepository();
            AndroidPriceAlertsOptInMutation priceAlertsMutation = getPriceAlertsMutation(journeySearchCriteria, lowestPrice, optInStatus, searchParams);
            FlightSearchParams.TripType tripType = searchParams.getTripType();
            Intrinsics.m123813h(tripType, "null cannot be cast to non-null type com.expedia.bookings.data.flights.FlightSearchParams.TripType");
            searchRepository.updatePriceAlert(priceAlertsMutation, getPageHeaderValueForSearch(legNumber, tripType)).subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.search.FlightsSearchHandler$updatePriceAlertsPreference$1$1
                @Override // zs3.InterfaceC88517g
                public final void accept(EGResult<AndroidPriceAlertsOptInMutation.Data> result) {
                    AndroidPriceAlertsOptInMutation.SetFlightPriceAlertOptIn setFlightPriceAlertOptIn;
                    AndroidPriceAlertsOptInMutation.SetFlightPriceAlertOptIn setFlightPriceAlertOptIn2;
                    AndroidPriceAlertsOptInMutation.Toast toast;
                    EgdsToast egdsToast;
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (result instanceof EGResult.Success) {
                        C78332b<String> priceAlertsToastString = this.this$0.getPriceAlertsToastString();
                        EGResult.Success success = (EGResult.Success) result;
                        AndroidPriceAlertsOptInMutation.Data data = (AndroidPriceAlertsOptInMutation.Data) success.getData();
                        Boolean boolValueOf = null;
                        ObserverExtensionsKt.safeOnNext(priceAlertsToastString, (data == null || (setFlightPriceAlertOptIn2 = data.getSetFlightPriceAlertOptIn()) == null || (toast = setFlightPriceAlertOptIn2.getToast()) == null || (egdsToast = toast.getEgdsToast()) == null) ? null : egdsToast.getText());
                        C78332b<Boolean> priceAlertsStatusSubject = this.this$0.getPriceAlertsStatusSubject();
                        AndroidPriceAlertsOptInMutation.Data data2 = (AndroidPriceAlertsOptInMutation.Data) success.getData();
                        if (data2 != null && (setFlightPriceAlertOptIn = data2.getSetFlightPriceAlertOptIn()) != null) {
                            boolValueOf = Boolean.valueOf(setFlightPriceAlertOptIn.getOptInStatus());
                        }
                        ObserverExtensionsKt.safeOnNext(priceAlertsStatusSubject, boolValueOf);
                    }
                }
            });
        }
    }

    public static /* synthetic */ void doFlightSearch$default(FlightsSearchHandler flightsSearchHandler, int i14, FlightSearchParams flightSearchParams, FlightSearchTriggerSource flightSearchTriggerSource, boolean z14, FlightsMetaParams flightsMetaParams, InsuranceCriteriaInput insuranceCriteriaInput, String str, boolean z15, int i15, Object obj) throws Throwable {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doFlightSearch");
        }
        if ((i15 & 8) != 0) {
            z14 = true;
        }
        flightsSearchHandler.doFlightSearch(i14, flightSearchParams, flightSearchTriggerSource, z14, (i15 & 16) != 0 ? null : flightsMetaParams, (i15 & 32) != 0 ? null : insuranceCriteriaInput, (i15 & 64) != 0 ? null : str, (i15 & 128) != 0 ? false : z15);
    }

    public final void doFlightSearch(int legNumber, @NotNull FlightSearchParams searchParams, @NotNull FlightSearchTriggerSource flightSearchTriggerSource, boolean resetStates, FlightsMetaParams metaSearchParams, InsuranceCriteriaInput insuranceCriteria, String originalBookingId, boolean shouldMaintainCurrentFilters) throws Throwable {
        ArrayList arrayList;
        ArrayList arrayList2;
        List<Pair<String, String>> queryParams;
        List<Pair<String, String>> queryParams2;
        List<Pair<String, String>> queryParams3;
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(flightSearchTriggerSource, "flightSearchTriggerSource");
        ArrayList arrayList3 = null;
        if (resetStates) {
            getLegSearchParams().setBYOTCallParams(0, null, null, null);
        }
        if (getCanShowPriceAlertsWidget()) {
            makePriceAlertsStatusRequest$default(this, false, 1, null);
        }
        setSearchParams(searchParams);
        getFlightResultsMapper().getFlightSearchMapper().getClientSearchParams().onNext(searchParams);
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        if (metaSearchParams == null || (queryParams3 = metaSearchParams.getQueryParams()) == null) {
            arrayList = null;
        } else {
            ArrayList<Pair> arrayList4 = new ArrayList();
            for (Object obj : queryParams3) {
                if (!StringsKt.m130301U((CharSequence) ((Pair) obj).m122971f(), ",", false, 2, null)) {
                    arrayList4.add(obj);
                }
            }
            arrayList = new ArrayList(C41064g.m123540y(arrayList4, 10));
            for (Pair pair : arrayList4) {
                arrayList.add(new GraphQLPairInput((String) pair.m122970e(), (String) pair.m122971f()));
            }
        }
        FlightsSearchComponentCriteriaInput flightsSearchComponentCriteriaInput = new FlightsSearchComponentCriteriaInput(null, null, companion.m146519c(arrayList), 3, null);
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        if (metaSearchParams == null || (queryParams2 = metaSearchParams.getQueryParams()) == null) {
            arrayList2 = null;
        } else {
            ArrayList<Pair> arrayList5 = new ArrayList();
            for (Object obj2 : queryParams2) {
                if (!StringsKt.m130301U((CharSequence) ((Pair) obj2).m122971f(), ",", false, 2, null)) {
                    arrayList5.add(obj2);
                }
            }
            arrayList2 = new ArrayList(C41064g.m123540y(arrayList5, 10));
            for (Pair pair2 : arrayList5) {
                arrayList2.add(new SelectedValueInput((String) pair2.m122970e(), (String) pair2.m122971f()));
            }
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion2.m146519c(arrayList2);
        AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
        if (metaSearchParams != null && (queryParams = metaSearchParams.getQueryParams()) != null) {
            ArrayList<Pair> arrayList6 = new ArrayList();
            for (Object obj3 : queryParams) {
                List listSplit$default = StringsKt.split$default((CharSequence) ((Pair) obj3).m122971f(), new String[]{","}, false, 0, 6, null);
                if (listSplit$default.size() == 2) {
                    List list = listSplit$default;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (StringsKt.toIntOrNull((String) it.next()) != null) {
                            }
                        }
                    }
                    arrayList6.add(obj3);
                }
            }
            ArrayList arrayList7 = new ArrayList(C41064g.m123540y(arrayList6, 10));
            for (Pair pair3 : arrayList6) {
                List listSplit$default2 = StringsKt.split$default((CharSequence) pair3.m122971f(), new String[]{","}, false, 0, 6, null);
                arrayList7.add(new RangeValueInput((String) pair3.m122970e(), Integer.parseInt((String) listSplit$default2.get(1)), Integer.parseInt((String) CollectionsKt.m123361v0(listSplit$default2))));
            }
            arrayList3 = arrayList7;
        }
        AbstractC46506w0 abstractC46506w0M146519c2 = companion3.m146519c(arrayList3);
        ShoppingSearchCriteriaInput sortAndFilterSearchCriteria = getSortAndFilterSearchCriteria(legNumber);
        makeCalls(new FlightSearchQueryParams(legNumber, searchParams, i91.f192828g, flightsSearchComponentCriteriaInput, null, (shouldMaintainCurrentFilters && sortAndFilterSearchCriteria != null && ShoppingSearchCriteriaInputExtensionsKt.isAnyFieldPresent(sortAndFilterSearchCriteria) && isPersistentFiltersEnabled()) ? sortAndFilterSearchCriteria : new ShoppingSearchCriteriaInput(null, null, null, abstractC46506w0M146519c2, abstractC46506w0M146519c, 7, null), null, null, insuranceCriteria, originalBookingId, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY, null), flightSearchTriggerSource, shouldMaintainCurrentFilters);
    }

    public final void retryFlightSearch(int legNumber, FlightsJourneySearchCriteria flightsJourneySearchCriteria) throws Throwable {
        FlightsJourneySearchCriteria.FlightsSearchContext flightsSearchContext;
        getLegSearchParams().setBYOTCallParams(legNumber, (flightsJourneySearchCriteria == null || (flightsSearchContext = flightsJourneySearchCriteria.getFlightsSearchContext()) == null) ? null : flightsSearchContext.getJourneysContinuationId(), null, flightsJourneySearchCriteria != null ? flightsJourneySearchCriteria.m140243c() : null);
        String obid = getObid();
        if (flightsJourneySearchCriteria != null) {
            FlightSearchParams searchParams = getSearchParams();
            Intrinsics.m123812g(searchParams);
            makeCalls$default(this, new FlightSearchQueryParams(legNumber, searchParams, i91.f192828g, null, flightsJourneySearchCriteria, null, null, null, null, obid, 488, null), FlightSearchTriggerSource.INITIAL_SEARCH, false, 4, null);
        }
    }
}
