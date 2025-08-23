package com.expedia.shopping.flights.search.p146vm;

import android.os.Bundle;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.KeyValuePropertiesKt;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.calendar.CalendarViewModel;
import com.expedia.bookings.androidcommon.error.CoroutineNetworkErrorHandler;
import com.expedia.bookings.androidcommon.search.BaseSearchViewModel;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightRecentSearch;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.flights.FlightSearchParamsBexExtensionsKt;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.packages.deeplink.PackageExtras;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.RxKt;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.search.FlightsSearchHandler;
import com.expedia.flights.search.params.FlightSearchTriggerSource;
import com.expedia.flights.search.params.FlightsMetaParams;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.legacy.data.FlightResultsScreenData;
import com.expedia.legacy.data.FlightSearchMapper;
import com.expedia.legacy.utils.FlightsDataUtil;
import com.expedia.legacy.utils.PackagesDataUtil;
import com.expedia.search.utils.PackagesSearchUtilsKt;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.expedia.shopping.flights.data.TripTypeExtensionsKt;
import com.expedia.shopping.flights.search.FlightSearchFragmentDependencySource;
import com.expedia.shopping.flights.search.calendar.FlightCalendarViewModel;
import com.expedia.shopping.flights.search.flightSuggestion.p143vm.FlightSuggestionAdapterViewModel;
import com.expedia.shopping.flights.search.p146vm.FlightSearchEffect;
import com.expedia.shopping.flights.search.recentSearch.p144vm.FlightRecentSearchViewModel;
import com.expedia.shopping.flights.search.tracking.FlightsSearchClickStreamTracking;
import com.expedia.shopping.flights.search.tracking.FlightsSearchTracking;
import com.expedia.shopping.flights.utils.FlightUtils;
import com.expedia.util.Optional;
import com.google.gson.JsonSyntaxException;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import du3.C23268a;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import ma.AbstractC46506w0;
import md0.FlightSearchCriteriaInput;
import md0.FlightsJourneyCriteriaInput;
import md0.InsuranceCriteriaInput;
import md0.PrimaryFlightCriteriaInput;
import md0.TravelerDetailsInput;
import md0.ak2;
import md0.ud1;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import qo2.AbstractC62778b;
import ro2.FlightSRPParams;
import vt3.C78331a;
import vt3.C78332b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88527q;

/* compiled from: FlightSearchViewModel.kt */
@Metadata(m122959d1 = {"\u0000¨\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u0019\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0010J\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010\u001eJ?\u0010%\u001a\u00020\u000e2\u0016\u0010#\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0006\u0012\u0004\u0018\u00010\"0!2\u0016\u0010$\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0006\u0012\u0004\u0018\u00010\"0!H\u0002¢\u0006\u0004\b%\u0010&J?\u0010'\u001a\u00020\u000e2\u0016\u0010#\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0006\u0012\u0004\u0018\u00010\"0!2\u0016\u0010$\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0006\u0012\u0004\u0018\u00010\"0!H\u0002¢\u0006\u0004\b'\u0010&J?\u0010(\u001a\u00020\u000e2\u0016\u0010#\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0006\u0012\u0004\u0018\u00010\"0!2\u0016\u0010$\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0006\u0012\u0004\u0018\u00010\"0!H\u0002¢\u0006\u0004\b(\u0010&J\u000f\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0011H\u0002¢\u0006\u0004\b,\u0010\u0013J\u000f\u0010-\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010\u0010J\u001f\u00101\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u00112\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000eH\u0016¢\u0006\u0004\b6\u0010\u0010J\u0017\u00108\u001a\u00020\u001b2\u0006\u00107\u001a\u00020\u0011H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u001b2\u0006\u00107\u001a\u00020\u0011H\u0016¢\u0006\u0004\b:\u00109J\r\u0010;\u001a\u00020\u000e¢\u0006\u0004\b;\u0010\u0010J\u0017\u0010=\u001a\u00020\u000e2\b\b\u0002\u0010<\u001a\u00020\u0011¢\u0006\u0004\b=\u0010\u0017J\r\u0010>\u001a\u00020\u000e¢\u0006\u0004\b>\u0010\u0010J\u001d\u0010B\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020\u0011¢\u0006\u0004\bB\u0010CJ'\u0010E\u001a\u00020\u000e2\u0016\u0010D\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0006\u0012\u0004\u0018\u00010\"0!H\u0014¢\u0006\u0004\bE\u0010FJ\u000f\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u001b2\b\u0010J\u001a\u0004\u0018\u00010\"¢\u0006\u0004\bK\u0010LJ\u0015\u0010O\u001a\u00020)2\u0006\u0010N\u001a\u00020M¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020\u000e¢\u0006\u0004\bQ\u0010\u0010J\u0015\u0010T\u001a\u00020?2\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UJ\u0015\u0010X\u001a\u00020W2\u0006\u0010V\u001a\u00020\u001b¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020?¢\u0006\u0004\bZ\u0010[J\r\u0010\\\u001a\u00020\u0011¢\u0006\u0004\b\\\u0010\u0013J\u000f\u0010]\u001a\u0004\u0018\u00010?¢\u0006\u0004\b]\u0010[J\r\u0010^\u001a\u00020\u000e¢\u0006\u0004\b^\u0010\u0010J\u0015\u0010a\u001a\u00020\u000e2\u0006\u0010`\u001a\u00020_¢\u0006\u0004\ba\u0010bJ\u000f\u0010d\u001a\u0004\u0018\u00010c¢\u0006\u0004\bd\u0010eJ\r\u0010f\u001a\u00020\u0011¢\u0006\u0004\bf\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010gR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010h\u001a\u0004\bi\u0010jR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010k\u001a\u0004\bl\u0010mR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010n\u001a\u0004\bo\u0010pR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010q\u001a\u0004\br\u0010sR\u0014\u0010u\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010x\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010{\u001a\u00020z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R6\u0010\u0080\u0001\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\" \u007f*\n\u0012\u0004\u0012\u00020\"\u0018\u00010~0~0}8\u0006¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R(\u0010\u0085\u0001\u001a\u000e\u0012\n\u0012\b0)¢\u0006\u0003\b\u0084\u00010}8\u0006¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0081\u0001\u001a\u0006\b\u0086\u0001\u0010\u0083\u0001R+\u0010\u0088\u0001\u001a\u0011\u0012\f\u0012\n \u007f*\u0004\u0018\u00010\u000e0\u000e0\u0087\u00018\u0006¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u0088\u0001\u0010\u008a\u0001R+\u0010\u008b\u0001\u001a\u0011\u0012\f\u0012\n \u007f*\u0004\u0018\u00010\u000e0\u000e0\u0087\u00018\u0006¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u0089\u0001\u001a\u0006\b\u008c\u0001\u0010\u008a\u0001R'\u0010\u008d\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0005\b\u008d\u0001\u0010\u0013\"\u0005\b\u008f\u0001\u0010\u0017R'\u0010\u0090\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0090\u0001\u0010\u008e\u0001\u001a\u0005\b\u0091\u0001\u0010\u0013\"\u0005\b\u0092\u0001\u0010\u0017R+\u0010\u0093\u0001\u001a\u0011\u0012\f\u0012\n \u007f*\u0004\u0018\u00010M0M0\u0087\u00018\u0006¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0089\u0001\u001a\u0006\b\u0094\u0001\u0010\u008a\u0001R+\u0010\u0095\u0001\u001a\u0011\u0012\f\u0012\n \u007f*\u0004\u0018\u00010\u001b0\u001b0\u0087\u00018\u0006¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0089\u0001\u001a\u0006\b\u0096\u0001\u0010\u008a\u0001R$\u0010\u0099\u0001\u001a\n\u0012\u0005\u0012\u00030\u0098\u00010\u0097\u00018\u0006¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R+\u0010\u009d\u0001\u001a\u0011\u0012\f\u0012\n \u007f*\u0004\u0018\u00010\u000e0\u000e0\u0087\u00018\u0006¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u0089\u0001\u001a\u0006\b\u009e\u0001\u0010\u008a\u0001R+\u0010\u009f\u0001\u001a\u0011\u0012\f\u0012\n \u007f*\u0004\u0018\u00010\u000e0\u000e0\u0087\u00018\u0006¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010\u0089\u0001\u001a\u0006\b \u0001\u0010\u008a\u0001R\u001a\u0010¢\u0001\u001a\u00030¡\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001a\u0010¤\u0001\u001a\u00030¡\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¤\u0001\u0010£\u0001R*\u0010¥\u0001\u001a\u00030¡\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¥\u0001\u0010£\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R*\u0010ª\u0001\u001a\u00030¡\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bª\u0001\u0010£\u0001\u001a\u0006\b«\u0001\u0010§\u0001\"\u0006\b¬\u0001\u0010©\u0001R'\u0010\u00ad\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u00ad\u0001\u0010\u008e\u0001\u001a\u0005\b®\u0001\u0010\u0013\"\u0005\b¯\u0001\u0010\u0017R'\u0010°\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b°\u0001\u0010\u008e\u0001\u001a\u0005\b±\u0001\u0010\u0013\"\u0005\b²\u0001\u0010\u0017R'\u0010³\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b³\u0001\u0010\u008e\u0001\u001a\u0005\b´\u0001\u0010\u0013\"\u0005\bµ\u0001\u0010\u0017R'\u0010¶\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¶\u0001\u0010\u008e\u0001\u001a\u0005\b·\u0001\u0010\u0013\"\u0005\b¸\u0001\u0010\u0017R'\u0010¹\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¹\u0001\u0010\u008e\u0001\u001a\u0005\bº\u0001\u0010\u0013\"\u0005\b»\u0001\u0010\u0017R0\u0010½\u0001\u001a\u00020\u00112\u0007\u0010¼\u0001\u001a\u00020\u00118\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\b½\u0001\u0010\u008e\u0001\u001a\u0005\b½\u0001\u0010\u0013\"\u0005\b¾\u0001\u0010\u0017R'\u0010¿\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¿\u0001\u0010\u008e\u0001\u001a\u0005\b¿\u0001\u0010\u0013\"\u0005\bÀ\u0001\u0010\u0017R'\u0010Á\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÁ\u0001\u0010\u008e\u0001\u001a\u0005\bÁ\u0001\u0010\u0013\"\u0005\bÂ\u0001\u0010\u0017R'\u0010Ã\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÃ\u0001\u0010\u008e\u0001\u001a\u0005\bÃ\u0001\u0010\u0013\"\u0005\bÄ\u0001\u0010\u0017R\u001d\u0010Æ\u0001\u001a\u00030Å\u00018\u0006¢\u0006\u0010\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001R\u001f\u0010Í\u0001\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0005\bÌ\u0001\u0010\u0013R!\u0010Ò\u0001\u001a\u00030Î\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÏ\u0001\u0010Ë\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001R)\u0010Ó\u0001\u001a\u00020M8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÓ\u0001\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010Ö\u0001\"\u0006\b×\u0001\u0010Ø\u0001R)\u0010Ù\u0001\u001a\u00020M8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÙ\u0001\u0010Ô\u0001\u001a\u0006\bÚ\u0001\u0010Ö\u0001\"\u0006\bÛ\u0001\u0010Ø\u0001R\u0018\u0010Ý\u0001\u001a\u00030Ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R*\u0010à\u0001\u001a\u00030ß\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bà\u0001\u0010á\u0001\u001a\u0006\bâ\u0001\u0010ã\u0001\"\u0006\bä\u0001\u0010å\u0001R*\u0010ç\u0001\u001a\u00030æ\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bç\u0001\u0010è\u0001\u001a\u0006\bé\u0001\u0010ê\u0001\"\u0006\bë\u0001\u0010ì\u0001R\u0019\u0010í\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010\u008e\u0001R\u001f\u0010ï\u0001\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bî\u0001\u0010Ë\u0001\u001a\u0005\bï\u0001\u0010\u0013R\u001f\u0010ò\u0001\u001a\n\u0012\u0005\u0012\u00030ñ\u00010ð\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u001b\u0010ô\u0001\u001a\u00020G8\u0006¢\u0006\u000f\n\u0006\bô\u0001\u0010õ\u0001\u001a\u0005\bö\u0001\u0010IR&\u0010ø\u0001\u001a\t\u0012\u0004\u0012\u00020W0÷\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bø\u0001\u0010ù\u0001\u001a\u0006\bú\u0001\u0010û\u0001R&\u0010ü\u0001\u001a\t\u0012\u0004\u0012\u00020W0÷\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bü\u0001\u0010ù\u0001\u001a\u0006\bý\u0001\u0010û\u0001R!\u0010\u0082\u0002\u001a\u00030þ\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÿ\u0001\u0010Ë\u0001\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002R!\u0010\u0085\u0002\u001a\u00030þ\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0083\u0002\u0010Ë\u0001\u001a\u0006\b\u0084\u0002\u0010\u0081\u0002¨\u0006\u0086\u0002"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/vm/FlightSearchViewModel;", "Lcom/expedia/bookings/androidcommon/search/BaseSearchViewModel;", "Lxv3/o0;", "coroutineScope", "Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "coroutineErrorHandler", "Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "flightSearchFragmentDependencySource", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lxv3/k0;", "mainDispatcher", "<init>", "(Lxv3/o0;Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;Lcom/expedia/bookings/tnl/TnLEvaluator;Lxv3/k0;)V", "", "searchGreedily", "()V", "", "isReadyToFireSearchCall", "()Z", "subscribeOnSearchObserver", "greedyCall", "makeSearchCall", "(Z)V", "prepareParamsForFlightSearch", "concurrentSearchFormValidation", "isOriginFilled", "", "fullName", "trackSearchFormOriginInteraction", "(ZLjava/lang/String;)V", "isDestinationFilled", "trackSearchFormDestinationInteraction", "Lkotlin/Pair;", "Lorg/joda/time/LocalDate;", "oldDates", "newDates", "trackSearchFormCalendarInteraction", "(Lkotlin/Pair;Lkotlin/Pair;)V", "trackInboundDateSelection", "trackOutboundDateSelection", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "getDefaultTripType", "()Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "areParamsInitialized", "logFlightSearch", "isFormValid", "Lro2/c;", Navigation.CAR_SEARCH_PARAMS, "onFlightSearchFormChangedAction", "(ZLro2/c;)V", "Lcom/expedia/shopping/flights/search/calendar/FlightCalendarViewModel;", "createCalendarViewModel", "()Lcom/expedia/shopping/flights/search/calendar/FlightCalendarViewModel;", "validateDateChangedAndShowError", "isOrigin", "getClearSearchButtonContentDescription", "(Z)Ljava/lang/String;", "getContentDescriptionOnClickOfClearSearchButton", "subscribeOnGreedyCallSearchObserver", "abortLegacyGreedyCall", "fireOrAbortGreedyCall", "trackSearchButtonClicked", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", "pastSearchParams", "shouldFireSearchCall", "setupViewModelFromPastSearch", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Z)V", "dates", "onDatesChanged", "(Lkotlin/Pair;)V", "Lcom/expedia/bookings/data/flights/FlightSearchParams$Builder;", "getParamsBuilder", "()Lcom/expedia/bookings/data/flights/FlightSearchParams$Builder;", "date", "getFormattedDate", "(Lorg/joda/time/LocalDate;)Ljava/lang/String;", "", "tabPosition", "getTripType", "(I)Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "onDestroy", "Lcom/expedia/bookings/data/flights/FlightRecentSearch;", Navigation.NAV_RECENT_SEARCH_KEY, "convertRecentSearchToSearchParams", "(Lcom/expedia/bookings/data/flights/FlightRecentSearch;)Lcom/expedia/bookings/data/flights/FlightSearchParams;", TypeaheadConstants.RESPONSE_FORMAT, "Lcom/expedia/bookings/data/SuggestionV4;", "getObjectFromJSON", "(Ljava/lang/String;)Lcom/expedia/bookings/data/SuggestionV4;", "getSearchParamsFromLegacy", "()Lcom/expedia/bookings/data/flights/FlightSearchParams;", "shouldUpdateSearchFormFromFlexOW", "getSearchParamsFromNewPath", "logSearchFormDismissed", "Lqo2/b;", "action", "flightSearchFormAction", "(Lqo2/b;)V", "Lmd0/uy0;", "generateFlightSearchCriteriaFromExistingParams", "()Lmd0/uy0;", "isFISDeeplinkDirectLaunchEnabled", "Lxv3/o0;", "Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "getCoroutineErrorHandler", "()Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "getFlightSearchFragmentDependencySource", "()Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lxv3/k0;", "getMainDispatcher", "()Lxv3/k0;", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "carnivalTracking", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "Lcom/expedia/shopping/flights/search/tracking/FlightsSearchTracking;", "flightsV2Tracking", "Lcom/expedia/shopping/flights/search/tracking/FlightsSearchTracking;", "Lcom/expedia/shopping/flights/search/tracking/FlightsSearchClickStreamTracking;", "flightsSearchClickStreamTracking", "Lcom/expedia/shopping/flights/search/tracking/FlightsSearchClickStreamTracking;", "Lvt3/a;", "Lcom/expedia/util/Optional;", "kotlin.jvm.PlatformType", "cachedEndDateObservable", "Lvt3/a;", "getCachedEndDateObservable", "()Lvt3/a;", "Lkotlin/jvm/internal/EnhancedNullability;", "tripTypeSearchObservable", "getTripTypeSearchObservable", "Lvt3/b;", "isReadyForInteractionTracking", "Lvt3/b;", "()Lvt3/b;", "validDateSetObservable", "getValidDateSetObservable", "isGreedyCallAborted", "Z", "setGreedyCallAborted", "triggerSearchCall", "getTriggerSearchCall", "setTriggerSearchCall", "highlightCalendarObservable", "getHighlightCalendarObservable", "showDebugToast", "getShowDebugToast", "Law3/d0;", "Lcom/expedia/shopping/flights/search/vm/FlightSearchEffect;", "effect", "Law3/d0;", "getEffect", "()Law3/d0;", "searchObserver", "getSearchObserver", "greedyCallSearchObserver", "getGreedyCallSearchObserver", "Lxs3/c;", "searchObserverDisposable", "Lxs3/c;", "greedyCallSearchObserverDisposable", "recentSearchResultListenerDisposable", "getRecentSearchResultListenerDisposable", "()Lxs3/c;", "setRecentSearchResultListenerDisposable", "(Lxs3/c;)V", "bexRecentSearchResultListenerDisposable", "getBexRecentSearchResultListenerDisposable", "setBexRecentSearchResultListenerDisposable", "shouldTrackEditSearchForm", "getShouldTrackEditSearchForm", "setShouldTrackEditSearchForm", "shouldFireOriginTracking", "getShouldFireOriginTracking", "setShouldFireOriginTracking", "shouldFireDestinationTracking", "getShouldFireDestinationTracking", "setShouldFireDestinationTracking", "shouldFireOutboundDateTracking", "getShouldFireOutboundDateTracking", "setShouldFireOutboundDateTracking", "shouldFireInboundDateTracking", "getShouldFireInboundDateTracking", "setShouldFireInboundDateTracking", "value", FlightsConstants.IS_ST_CHANGE_SEARCH_CLICK, "setSTChangeSearchClick", "isGreedyCallFired", "setGreedyCallFired", "isFieldChangeGreedyCallEnabled", "setFieldChangeGreedyCallEnabled", "isTabChangeGreedyCallEnabled", "setTabChangeGreedyCallEnabled", "Lxs3/b;", "searchViewModelCompositeDisposable", "Lxs3/b;", "getSearchViewModelCompositeDisposable", "()Lxs3/b;", "ebAndroidAppFlightSubpubChange$delegate", "Lkotlin/Lazy;", "getEbAndroidAppFlightSubpubChange", "ebAndroidAppFlightSubpubChange", "Lcom/expedia/shopping/flights/search/recentSearch/vm/FlightRecentSearchViewModel;", "recentSearchViewModel$delegate", "getRecentSearchViewModel", "()Lcom/expedia/shopping/flights/search/recentSearch/vm/FlightRecentSearchViewModel;", "recentSearchViewModel", "preEmptiveSearchCount", "I", "getPreEmptiveSearchCount", "()I", "setPreEmptiveSearchCount", "(I)V", "normalSearchCount", "getNormalSearchCount", "setNormalSearchCount", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "getSearchFormHelper", "()Lcom/expedia/search/utils/SearchFormHelper;", "setSearchFormHelper", "(Lcom/expedia/search/utils/SearchFormHelper;)V", "Lcom/expedia/search/utils/SearchFormLogHelper;", "searchFormLogHelper", "Lcom/expedia/search/utils/SearchFormLogHelper;", "getSearchFormLogHelper", "()Lcom/expedia/search/utils/SearchFormLogHelper;", "setSearchFormLogHelper", "(Lcom/expedia/search/utils/SearchFormLogHelper;)V", "isFirstGreedyCallSkipped", "isFISDeeplinkDirectLaunchTnlEnabled$delegate", "isFISDeeplinkDirectLaunchTnlEnabled", "", "Lmd0/ak2;", "softPackagesSupportedTypes", "Ljava/util/List;", "flightParamsBuilder", "Lcom/expedia/bookings/data/flights/FlightSearchParams$Builder;", "getFlightParamsBuilder", "Lws3/x;", "originLocationObserver", "Lws3/x;", "getOriginLocationObserver", "()Lws3/x;", "destinationLocationObserver", "getDestinationLocationObserver", "Lcom/expedia/shopping/flights/search/flightSuggestion/vm/FlightSuggestionAdapterViewModel;", "originSuggestionAdapterViewModel$delegate", "getOriginSuggestionAdapterViewModel", "()Lcom/expedia/shopping/flights/search/flightSuggestion/vm/FlightSuggestionAdapterViewModel;", "originSuggestionAdapterViewModel", "destinationSuggestionAdapterViewModel$delegate", "getDestinationSuggestionAdapterViewModel", "destinationSuggestionAdapterViewModel", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightSearchViewModel extends BaseSearchViewModel {
    public static final int $stable = 8;

    @NotNull
    private InterfaceC83962c bexRecentSearchResultListenerDisposable;

    @NotNull
    private final C78331a<Optional<LocalDate>> cachedEndDateObservable;

    @NotNull
    private final CarnivalTracking carnivalTracking;

    @NotNull
    private final CoroutineNetworkErrorHandler coroutineErrorHandler;

    @NotNull
    private final InterfaceC84103o0 coroutineScope;

    @NotNull
    private final InterfaceC80856x<SuggestionV4> destinationLocationObserver;

    /* renamed from: destinationSuggestionAdapterViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy destinationSuggestionAdapterViewModel;

    /* renamed from: ebAndroidAppFlightSubpubChange$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy ebAndroidAppFlightSubpubChange;

    @NotNull
    private final InterfaceC5595d0<FlightSearchEffect> effect;

    @NotNull
    private final FlightSearchParams.Builder flightParamsBuilder;

    @NotNull
    private final FlightSearchFragmentDependencySource flightSearchFragmentDependencySource;

    @NotNull
    private final FlightsSearchClickStreamTracking flightsSearchClickStreamTracking;

    @NotNull
    private final FlightsSearchTracking flightsV2Tracking;

    @NotNull
    private final C78332b<Unit> greedyCallSearchObserver;
    private InterfaceC83962c greedyCallSearchObserverDisposable;

    @NotNull
    private final C78332b<Integer> highlightCalendarObservable;

    /* renamed from: isFISDeeplinkDirectLaunchTnlEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isFISDeeplinkDirectLaunchTnlEnabled;
    private boolean isFieldChangeGreedyCallEnabled;
    private boolean isFirstGreedyCallSkipped;
    private boolean isGreedyCallAborted;
    private boolean isGreedyCallFired;

    @NotNull
    private final C78332b<Unit> isReadyForInteractionTracking;
    private boolean isSTChangeSearchClick;
    private boolean isTabChangeGreedyCallEnabled;

    @NotNull
    private final AbstractC84087k0 mainDispatcher;
    private int normalSearchCount;

    @NotNull
    private final InterfaceC80856x<SuggestionV4> originLocationObserver;

    /* renamed from: originSuggestionAdapterViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy originSuggestionAdapterViewModel;
    private int preEmptiveSearchCount;

    @NotNull
    private InterfaceC83962c recentSearchResultListenerDisposable;

    /* renamed from: recentSearchViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy recentSearchViewModel;

    @NotNull
    private final RemoteLogger remoteLogger;
    public SearchFormHelper searchFormHelper;
    public SearchFormLogHelper searchFormLogHelper;

    @NotNull
    private final C78332b<Unit> searchObserver;
    private InterfaceC83962c searchObserverDisposable;

    @NotNull
    private final C83961b searchViewModelCompositeDisposable;
    private boolean shouldFireDestinationTracking;
    private boolean shouldFireInboundDateTracking;
    private boolean shouldFireOriginTracking;
    private boolean shouldFireOutboundDateTracking;
    private boolean shouldTrackEditSearchForm;

    @NotNull
    private final C78332b<String> showDebugToast;

    @NotNull
    private final List<ak2> softPackagesSupportedTypes;

    @NotNull
    private final TnLEvaluator tnLEvaluator;
    private boolean triggerSearchCall;

    @NotNull
    private final C78331a<FlightSearchParams.TripType> tripTypeSearchObservable;

    @NotNull
    private final C78332b<Unit> validDateSetObservable;

    /* compiled from: FlightSearchViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.shopping.flights.search.vm.FlightSearchViewModel$flightSearchFormAction$1", m123675f = "FlightSearchViewModel.kt", m123676l = {669}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.shopping.flights.search.vm.FlightSearchViewModel$flightSearchFormAction$1 */
    public static final class C179581 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ AbstractC62778b $action;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C179581(AbstractC62778b abstractC62778b, Continuation<? super C179581> continuation) {
            super(2, continuation);
            this.$action = abstractC62778b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightSearchViewModel.this.new C179581(this.$action, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<FlightSearchEffect> effect = FlightSearchViewModel.this.getEffect();
                FlightSearchEffect.OpenDeepLink openDeepLink = new FlightSearchEffect.OpenDeepLink(((AbstractC62778b.g) this.$action).getSuggestionLink());
                this.label = 1;
                if (effect.emit(openDeepLink, this) == objM68194g) {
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
            return ((C179581) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightSearchViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.shopping.flights.search.vm.FlightSearchViewModel$flightSearchFormAction$2", m123675f = "FlightSearchViewModel.kt", m123676l = {685}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.shopping.flights.search.vm.FlightSearchViewModel$flightSearchFormAction$2 */
    public static final class C179592 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bundle $bundle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C179592(Bundle bundle, Continuation<? super C179592> continuation) {
            super(2, continuation);
            this.$bundle = bundle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightSearchViewModel.this.new C179592(this.$bundle, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<FlightSearchEffect> effect = FlightSearchViewModel.this.getEffect();
                FlightSearchEffect.NavigateToPackages navigateToPackages = new FlightSearchEffect.NavigateToPackages(this.$bundle);
                this.label = 1;
                if (effect.emit(navigateToPackages, this) == objM68194g) {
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
            return ((C179592) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightSearchViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.shopping.flights.search.vm.FlightSearchViewModel$flightSearchFormAction$3", m123675f = "FlightSearchViewModel.kt", m123676l = {705}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.shopping.flights.search.vm.FlightSearchViewModel$flightSearchFormAction$3 */
    public static final class C179603 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C179603(Continuation<? super C179603> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightSearchViewModel.this.new C179603(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<FlightSearchEffect> effect = FlightSearchViewModel.this.getEffect();
                FlightSearchEffect.BackPress backPress = FlightSearchEffect.BackPress.INSTANCE;
                this.label = 1;
                if (effect.emit(backPress, this) == objM68194g) {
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
            return ((C179603) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightSearchViewModel(@NotNull InterfaceC84103o0 coroutineScope, @NotNull CoroutineNetworkErrorHandler coroutineErrorHandler, @NotNull FlightSearchFragmentDependencySource flightSearchFragmentDependencySource, @NotNull TnLEvaluator tnLEvaluator, @NotNull AbstractC84087k0 mainDispatcher) {
        super(flightSearchFragmentDependencySource.getStringSource());
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(coroutineErrorHandler, "coroutineErrorHandler");
        Intrinsics.checkNotNullParameter(flightSearchFragmentDependencySource, "flightSearchFragmentDependencySource");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.coroutineScope = coroutineScope;
        this.coroutineErrorHandler = coroutineErrorHandler;
        this.flightSearchFragmentDependencySource = flightSearchFragmentDependencySource;
        this.tnLEvaluator = tnLEvaluator;
        this.mainDispatcher = mainDispatcher;
        this.carnivalTracking = flightSearchFragmentDependencySource.getCarnivalTracking();
        this.flightsV2Tracking = flightSearchFragmentDependencySource.getFlightsSearchTracking();
        this.flightsSearchClickStreamTracking = flightSearchFragmentDependencySource.getFlightsSearchClickStreamTracking();
        C78331a<Optional<LocalDate>> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.cachedEndDateObservable = c78331aM246046c;
        C78331a<FlightSearchParams.TripType> c78331aM246047d = C78331a.m246047d(getDefaultTripType());
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        this.tripTypeSearchObservable = c78331aM246047d;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.isReadyForInteractionTracking = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.validDateSetObservable = c78332bM246056c2;
        this.triggerSearchCall = true;
        C78332b<Integer> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.highlightCalendarObservable = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.showDebugToast = c78332bM246056c4;
        this.effect = C5609k0.m25715b(0, 0, null, 7, null);
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.searchObserver = c78332bM246056c5;
        C78332b<Unit> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.greedyCallSearchObserver = c78332bM246056c6;
        this.shouldFireOriginTracking = true;
        this.shouldFireDestinationTracking = true;
        this.shouldFireOutboundDateTracking = true;
        this.shouldFireInboundDateTracking = true;
        this.isFieldChangeGreedyCallEnabled = true;
        this.isTabChangeGreedyCallEnabled = true;
        C83961b c83961b = new C83961b();
        this.searchViewModelCompositeDisposable = c83961b;
        this.ebAndroidAppFlightSubpubChange = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.search.vm.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightSearchViewModel.ebAndroidAppFlightSubpubChange_delegate$lambda$0(this.f55038d));
            }
        });
        this.recentSearchViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.search.vm.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightSearchViewModel.recentSearchViewModel_delegate$lambda$1(this.f55039d);
            }
        });
        this.remoteLogger = flightSearchFragmentDependencySource.getRemoteLogger();
        this.isFISDeeplinkDirectLaunchTnlEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.search.vm.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(FlightSearchViewModel.isFISDeeplinkDirectLaunchTnlEnabled_delegate$lambda$2(this.f55040d));
            }
        });
        this.softPackagesSupportedTypes = C41062e.m123518e(ak2.f187879h);
        FlightSearchParams.Builder builder = new FlightSearchParams.Builder(getCalendarViewModel().getCalendarRules().getMaxDuration(), getCalendarViewModel().getCalendarRules().getMaxRangeFromToday());
        this.flightParamsBuilder = builder;
        this.originLocationObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.shopping.flights.search.vm.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightSearchViewModel.originLocationObserver$lambda$3(this.f55041d, (SuggestionV4) obj);
            }
        });
        this.destinationLocationObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.shopping.flights.search.vm.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightSearchViewModel.destinationLocationObserver$lambda$4(this.f55042d, (SuggestionV4) obj);
            }
        });
        this.originSuggestionAdapterViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.search.vm.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightSearchViewModel.originSuggestionAdapterViewModel_delegate$lambda$5(this.f55043d);
            }
        });
        this.destinationSuggestionAdapterViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.search.vm.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightSearchViewModel.destinationSuggestionAdapterViewModel_delegate$lambda$6(this.f55044d);
            }
        });
        subscribeOnSearchObserver();
        subscribeOnGreedyCallSearchObserver();
        c83961b.mo25118a(c78331aM246047d.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(FlightSearchParams.TripType tripType) {
                LocalDate localDateStartDate;
                LocalDate localDateStartDate2;
                FlightSearchParams.Builder paramsBuilder = FlightSearchViewModel.this.getParamsBuilder();
                Intrinsics.m123812g(tripType);
                paramsBuilder.tripType(tripType);
                FlightSearchViewModel.this.getParamsBuilder().setMaxStay(FlightSearchViewModel.this.getCalendarViewModel().getCalendarRules().getMaxDuration());
                FlightSearchViewModel.this.getParamsBuilder().legNo(TripTypeExtensionsKt.isRoundTrip(tripType) ? 0 : null);
                CalendarViewModel.TripDates tripDates = FlightSearchViewModel.this.getCalendarViewModel().getTripDates();
                if ((tripDates != null ? tripDates.getStartDate() : null) == null) {
                    FlightSearchViewModel.this.getCalendarViewModel().getLabelTextObservable().onNext(FlightSearchViewModel.this.getFlightSearchFragmentDependencySource().getStringSource().fetch(TripTypeExtensionsKt.isRoundTrip(tripType) ? C10001R.string.select_dates : C10001R.string.select_departure_date));
                    return;
                }
                Optional<LocalDate> optionalM246049e = FlightSearchViewModel.this.getCachedEndDateObservable().m246049e();
                LocalDate value = optionalM246049e != null ? optionalM246049e.getValue() : null;
                if (TripTypeExtensionsKt.isRoundTrip(tripType) && value != null && (((localDateStartDate = FlightSearchViewModel.this.startDate()) != null && localDateStartDate.isBefore(value)) || ((localDateStartDate2 = FlightSearchViewModel.this.startDate()) != null && localDateStartDate2.equals(value)))) {
                    FlightSearchViewModel flightSearchViewModel = FlightSearchViewModel.this;
                    flightSearchViewModel.datesUpdated(flightSearchViewModel.startDate(), value);
                } else {
                    FlightSearchViewModel.this.getCachedEndDateObservable().onNext(new Optional<>(FlightSearchViewModel.this.endDate()));
                    FlightSearchViewModel flightSearchViewModel2 = FlightSearchViewModel.this;
                    flightSearchViewModel2.datesUpdated(flightSearchViewModel2.startDate(), null);
                }
            }
        }));
        if (getEbAndroidAppFlightSubpubChange()) {
            builder.setFeatureOverride(Constants.FEATURE_SUBPUB);
        }
        builder.setFeatureOverride(Constants.FEATURE_EVOLABLE);
        AbstractC80849q.merge(getCalendarViewModel().getDateSetObservable(), c78331aM246047d).filter(new InterfaceC88527q() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchViewModel.2
            @Override // zs3.InterfaceC88527q
            public final boolean test(Object obj) {
                return FlightSearchViewModel.this.getParamsBuilder().hasValidDates();
            }
        }).map(new InterfaceC88525o() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchViewModel.3
            /* renamed from: apply, reason: collision with other method in class */
            public final void m280065apply(Object obj) {
            }

            @Override // zs3.InterfaceC88525o
            public /* bridge */ /* synthetic */ Object apply(Object obj) {
                m280065apply(obj);
                return Unit.f159932a;
            }
        }).subscribe(c78332bM246056c2);
        c83961b.mo25118a(c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                AbstractC80849q<T> abstractC80849qTake = AbstractC80849q.merge(FlightSearchViewModel.this.getFormattedOriginObservable(), FlightSearchViewModel.this.getFormattedDestinationObservable(), FlightSearchViewModel.this.getCalendarViewModel().getDateSetObservable()).take(1L);
                final FlightSearchViewModel flightSearchViewModel = FlightSearchViewModel.this;
                abstractC80849qTake.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchViewModel.4.1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Object obj) {
                        flightSearchViewModel.flightsV2Tracking.trackFlightSearchFormInteracted();
                    }
                });
            }
        }));
        c83961b.mo25118a(getCalendarViewModel().getOldDatesSelection().withLatestFrom(getCalendarViewModel().getNewDatesSelection(), (InterfaceC88513c<? super Pair<LocalDate, LocalDate>, ? super U, ? extends R>) new InterfaceC88513c() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchViewModel.5

            /* compiled from: FlightSearchViewModel.kt */
            @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R;\u0010\u0002\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R;\u0010\t\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b"}, m122960d2 = {"com/expedia/shopping/flights/search/vm/FlightSearchViewModel$5$1", "", "newDates", "Lkotlin/Pair;", "Lorg/joda/time/LocalDate;", "kotlin.jvm.PlatformType", "getNewDates", "()Lkotlin/Pair;", "Lkotlin/Pair;", "oldDates", "getOldDates", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.shopping.flights.search.vm.FlightSearchViewModel$5$1, reason: invalid class name */
            public static final class AnonymousClass1 {
                private final Pair<LocalDate, LocalDate> newDates;
                private final Pair<LocalDate, LocalDate> oldDates;

                public AnonymousClass1(Pair<LocalDate, LocalDate> pair, Pair<LocalDate, LocalDate> pair2) {
                    this.newDates = pair;
                    this.oldDates = pair2;
                }

                public final Pair<LocalDate, LocalDate> getNewDates() {
                    return this.newDates;
                }

                public final Pair<LocalDate, LocalDate> getOldDates() {
                    return this.oldDates;
                }
            }

            @Override // zs3.InterfaceC88513c
            public final AnonymousClass1 apply(Pair<LocalDate, LocalDate> pair, Pair<LocalDate, LocalDate> pair2) {
                return new AnonymousClass1(pair2, pair);
            }
        }).doOnNext(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchViewModel.6
            @Override // zs3.InterfaceC88517g
            public final void accept(C179535.AnonymousClass1 dateObject) {
                Intrinsics.checkNotNullParameter(dateObject, "dateObject");
                FlightSearchViewModel flightSearchViewModel = FlightSearchViewModel.this;
                Pair<LocalDate, LocalDate> oldDates = dateObject.getOldDates();
                Intrinsics.checkNotNullExpressionValue(oldDates, "<get-oldDates>(...)");
                Pair<LocalDate, LocalDate> newDates = dateObject.getNewDates();
                Intrinsics.checkNotNullExpressionValue(newDates, "<get-newDates>(...)");
                flightSearchViewModel.trackSearchFormCalendarInteraction(oldDates, newDates);
            }
        }).filter(new InterfaceC88527q() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchViewModel.7
            @Override // zs3.InterfaceC88527q
            public final boolean test(C179535.AnonymousClass1 dateObject) {
                Intrinsics.checkNotNullParameter(dateObject, "dateObject");
                if (Intrinsics.m123810e(dateObject.getOldDates().m122970e(), dateObject.getNewDates().m122970e())) {
                    return FlightSearchViewModel.this.getTripTypeSearchObservable().m246049e() == FlightSearchParams.TripType.RETURN && !Intrinsics.m123810e(dateObject.getOldDates().m122971f(), dateObject.getNewDates().m122971f());
                }
                return true;
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchViewModel.8
            @Override // zs3.InterfaceC88517g
            public final void accept(C179535.AnonymousClass1 it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FlightSearchViewModel.fireOrAbortGreedyCall$default(FlightSearchViewModel.this, false, 1, null);
            }
        }));
        this.recentSearchResultListenerDisposable = flightSearchFragmentDependencySource.getFlightMapper().getFlightResultsMapper().getResultsScreenDataSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchViewModel.9
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Integer, FlightResultsScreenData> pair) {
                if (FlightSearchViewModel.this.getTripTypeSearchObservable().m246049e() != FlightSearchParams.TripType.MULTI_DEST) {
                    FlightSearchViewModel.this.getRecentSearchViewModel().getSaveRecentSearchObservable().onNext(FlightSearchViewModel.this.getFlightSearchFragmentDependencySource().getFlightMapper().getFlightResultsMapper().getFlightSearchMapper().getFlightSearchParams());
                }
            }
        });
        this.bexRecentSearchResultListenerDisposable = flightSearchFragmentDependencySource.getSharedViewModel().getFlightSearchSuccessfulResultSubscription().filter(new InterfaceC88527q() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchViewModel.10
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.booleanValue();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchViewModel.11
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                FlightSearchParams searchParamsFromNewPath;
                Intrinsics.checkNotNullParameter(it, "it");
                if ((FlightSearchViewModel.this.getTripTypeSearchObservable().m246049e() == FlightSearchParams.TripType.ONE_WAY || FlightSearchViewModel.this.getTripTypeSearchObservable().m246049e() == FlightSearchParams.TripType.RETURN) && (searchParamsFromNewPath = FlightSearchViewModel.this.getSearchParamsFromNewPath()) != null) {
                    FlightSearchViewModel.this.getRecentSearchViewModel().getSaveRecentSearchObservable().onNext(searchParamsFromNewPath);
                }
            }
        });
    }

    private final boolean areParamsInitialized() {
        return getSearchParamsFromNewPath() != null || this.flightSearchFragmentDependencySource.getFlightMapper().getFlightResultsMapper().getFlightSearchMapper().isSearchParamsInitialized();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void concurrentSearchFormValidation() {
        if (getParamsBuilder().areRequiredParamsFilled()) {
            if (getParamsBuilder().isOriginSameAsDestination()) {
                getErrorOriginSameAsDestinationObservable().onNext(this.flightSearchFragmentDependencySource.getStringSource().fetch(C9869R.string.error_same_flight_departure_arrival));
                return;
            } else {
                if (getParamsBuilder().hasValidDateDuration()) {
                    return;
                }
                getErrorMaxDurationObservable().onNext(this.flightSearchFragmentDependencySource.getStringSource().fetchWithFormat(C10001R.string.hotel_search_range_error_TEMPLATE, Integer.valueOf(getCalendarViewModel().getCalendarRules().getMaxDuration())));
                return;
            }
        }
        if (!getParamsBuilder().hasOriginLocation()) {
            getErrorNoOriginObservable().onNext(Unit.f159932a);
        }
        if (!getParamsBuilder().hasDestinationLocation()) {
            getErrorNoDestinationObservable().onNext(Unit.f159932a);
        }
        if (getParamsBuilder().hasValidDates()) {
            return;
        }
        getErrorNoDatesObservable().onNext(Unit.f159932a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit destinationLocationObserver$lambda$4(FlightSearchViewModel flightSearchViewModel, SuggestionV4 suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        if (flightSearchViewModel.getParamsBuilder().hasDestinationChanged(suggestion)) {
            if (flightSearchViewModel.shouldFireDestinationTracking) {
                boolean zHasDestinationLocation = flightSearchViewModel.getParamsBuilder().hasDestinationLocation();
                String displayNameOrAnyAvailable = suggestion.regionNames.getDisplayNameOrAnyAvailable();
                Intrinsics.checkNotNullExpressionValue(displayNameOrAnyAvailable, "getDisplayNameOrAnyAvailable(...)");
                flightSearchViewModel.trackSearchFormDestinationInteraction(zHasDestinationLocation, displayNameOrAnyAvailable);
            }
            boolean zHasDestinationLocation2 = flightSearchViewModel.getParamsBuilder().hasDestinationLocation();
            flightSearchViewModel.getParamsBuilder().destination(suggestion);
            SuggestionV4.RegionNames regionNames = suggestion.regionNames;
            String displayNameOrAnyAvailable2 = regionNames.lastSearchName;
            if (displayNameOrAnyAvailable2 == null) {
                displayNameOrAnyAvailable2 = regionNames.getDisplayNameOrAnyAvailable();
                Intrinsics.checkNotNullExpressionValue(displayNameOrAnyAvailable2, "getDisplayNameOrAnyAvailable(...)");
            }
            flightSearchViewModel.getFormattedDestinationObservable().onNext(displayNameOrAnyAvailable2);
            flightSearchViewModel.getRequiredSearchParamsObserver().onNext(Unit.f159932a);
            flightSearchViewModel.fireOrAbortGreedyCall(zHasDestinationLocation2);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightSuggestionAdapterViewModel destinationSuggestionAdapterViewModel_delegate$lambda$6(FlightSearchViewModel flightSearchViewModel) {
        return new FlightSuggestionAdapterViewModel(flightSearchViewModel.flightSearchFragmentDependencySource, true, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ebAndroidAppFlightSubpubChange_delegate$lambda$0(FlightSearchViewModel flightSearchViewModel) {
        return flightSearchViewModel.flightSearchFragmentDependencySource.getFeatureSource().isFeatureEnabled(Features.INSTANCE.getAll().getFlightSubpubChange());
    }

    public static /* synthetic */ void fireOrAbortGreedyCall$default(FlightSearchViewModel flightSearchViewModel, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        flightSearchViewModel.fireOrAbortGreedyCall(z14);
    }

    private final FlightSearchParams.TripType getDefaultTripType() {
        return FlightSearchParams.TripType.RETURN;
    }

    private final boolean getEbAndroidAppFlightSubpubChange() {
        return ((Boolean) this.ebAndroidAppFlightSubpubChange.getValue()).booleanValue();
    }

    private final boolean isFISDeeplinkDirectLaunchTnlEnabled() {
        return ((Boolean) this.isFISDeeplinkDirectLaunchTnlEnabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isFISDeeplinkDirectLaunchTnlEnabled_delegate$lambda$2(FlightSearchViewModel flightSearchViewModel) {
        return TnLEvaluator.DefaultImpls.isVariant$default(flightSearchViewModel.tnLEvaluator, TnLMVTValue.FLIGHTS_FIS_DEEPLINK_DIRECT_LAUNCH_TEST, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isReadyToFireSearchCall() {
        return getParamsBuilder().areRequiredParamsFilled() && !getParamsBuilder().isOriginSameAsDestination() && getParamsBuilder().hasValidDateDuration();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logFlightSearch() {
        int i14;
        int i15 = this.preEmptiveSearchCount;
        this.remoteLogger.log(Log.Level.INFO, "flight_search", KeyValuePropertiesKt.m37427kv("preEmptiveSearchCount", Integer.valueOf(i15)), KeyValuePropertiesKt.m37427kv("normalSearchCount", Integer.valueOf(this.normalSearchCount)), KeyValuePropertiesKt.m37427kv("wastedSearchCount", Integer.valueOf((i15 <= 0 || this.normalSearchCount != 0) ? (i15 != 0 || (i14 = this.normalSearchCount) <= 0) ? i15 : i14 - 1 : i15 - 1)));
        this.preEmptiveSearchCount = 0;
        this.normalSearchCount = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makeSearchCall(boolean greedyCall) throws Throwable {
        FlightSearchParams flightSearchParamsBuild = getParamsBuilder().build();
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_SEARCH_FORM_LOGS_FEATURE_FLAG, false, 2, null)) {
            String strM53917x = FlightsDataUtil.INSTANCE.generateGson().m53917x(flightSearchParamsBuild);
            SearchFormLogHelper searchFormLogHelper = getSearchFormLogHelper();
            Intrinsics.m123812g(strM53917x);
            searchFormLogHelper.logFlightsSearchParams("makeFlightsSearch", strM53917x);
        }
        FlightsSearchHandler.doFlightSearch$default(this.flightSearchFragmentDependencySource.getSharedViewModel().getSearchHandler(), 0, flightSearchParamsBuild, FlightSearchTriggerSource.INITIAL_SEARCH, false, (FlightsMetaParams) null, (InsuranceCriteriaInput) null, (String) null, false, 248, (Object) null);
        this.isGreedyCallFired = true;
        if (greedyCall) {
            this.preEmptiveSearchCount++;
            this.showDebugToast.onNext("Greedy Search call is triggered");
        } else {
            this.normalSearchCount++;
            this.showDebugToast.onNext("Normal Search call is triggered");
        }
    }

    public static /* synthetic */ void makeSearchCall$default(FlightSearchViewModel flightSearchViewModel, boolean z14, int i14, Object obj) throws Throwable {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        flightSearchViewModel.makeSearchCall(z14);
    }

    private final void onFlightSearchFormChangedAction(boolean isFormValid, FlightSRPParams params) {
        if (!isFormValid || params.getFlightsTripType() == ud1.f202149g) {
            return;
        }
        getSearchFormHelper().convertSharedUIParams2FlightSearchParams(params, getParamsBuilder());
        if (this.isFirstGreedyCallSkipped) {
            this.isFieldChangeGreedyCallEnabled = true;
            fireOrAbortGreedyCall(true);
        }
        this.isFirstGreedyCallSkipped = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit originLocationObserver$lambda$3(FlightSearchViewModel flightSearchViewModel, SuggestionV4 suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        if (flightSearchViewModel.getParamsBuilder().hasOriginChanged(suggestion)) {
            if (flightSearchViewModel.shouldFireOriginTracking) {
                boolean zHasOriginLocation = flightSearchViewModel.getParamsBuilder().hasOriginLocation();
                String displayNameOrAnyAvailable = suggestion.regionNames.getDisplayNameOrAnyAvailable();
                Intrinsics.checkNotNullExpressionValue(displayNameOrAnyAvailable, "getDisplayNameOrAnyAvailable(...)");
                flightSearchViewModel.trackSearchFormOriginInteraction(zHasOriginLocation, displayNameOrAnyAvailable);
            }
            boolean zHasOriginLocation2 = flightSearchViewModel.getParamsBuilder().hasOriginLocation();
            flightSearchViewModel.getParamsBuilder().origin(suggestion);
            SuggestionV4.RegionNames regionNames = suggestion.regionNames;
            String displayNameOrAnyAvailable2 = regionNames.lastSearchName;
            if (displayNameOrAnyAvailable2 == null) {
                displayNameOrAnyAvailable2 = regionNames.getDisplayNameOrAnyAvailable();
                Intrinsics.checkNotNullExpressionValue(displayNameOrAnyAvailable2, "getDisplayNameOrAnyAvailable(...)");
            }
            flightSearchViewModel.getFormattedOriginObservable().onNext(displayNameOrAnyAvailable2);
            flightSearchViewModel.getRequiredSearchParamsObserver().onNext(Unit.f159932a);
            flightSearchViewModel.fireOrAbortGreedyCall(zHasOriginLocation2);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightSuggestionAdapterViewModel originSuggestionAdapterViewModel_delegate$lambda$5(FlightSearchViewModel flightSearchViewModel) {
        FlightSearchFragmentDependencySource flightSearchFragmentDependencySource = flightSearchViewModel.flightSearchFragmentDependencySource;
        return new FlightSuggestionAdapterViewModel(flightSearchFragmentDependencySource, false, flightSearchFragmentDependencySource.getLocationObservable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareParamsForFlightSearch() {
        getParamsBuilder().setMaxStay(getCalendarViewModel().getCalendarRules().getMaxDuration());
        this.flightSearchFragmentDependencySource.getFlightMapper().getFlightResultsMapper().getFlightSearchMapper().getClientSearchParams().onNext(getParamsBuilder().build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightRecentSearchViewModel recentSearchViewModel_delegate$lambda$1(FlightSearchViewModel flightSearchViewModel) {
        return new FlightRecentSearchViewModel(flightSearchViewModel.coroutineErrorHandler, flightSearchViewModel.flightSearchFragmentDependencySource.getAppDb().flightsRecentSearchDAO(), flightSearchViewModel.flightSearchFragmentDependencySource.getFlightsSearchTracking());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void searchGreedily() throws Throwable {
        prepareParamsForFlightSearch();
        makeSearchCall$default(this, false, 1, null);
    }

    private final void subscribeOnSearchObserver() {
        this.searchObserverDisposable = this.searchObserver.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchViewModel.subscribeOnSearchObserver.1

            /* compiled from: FlightSearchViewModel.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.shopping.flights.search.vm.FlightSearchViewModel$subscribeOnSearchObserver$1$1", m123675f = "FlightSearchViewModel.kt", m123676l = {LxSearchParams.lxMaxRange}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.shopping.flights.search.vm.FlightSearchViewModel$subscribeOnSearchObserver$1$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ FlightSearchViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(FlightSearchViewModel flightSearchViewModel, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = flightSearchViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.label;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC5595d0<FlightSearchEffect> effect = this.this$0.getEffect();
                        FlightSearchEffect.NavigateToResultsFragment navigateToResultsFragment = new FlightSearchEffect.NavigateToResultsFragment(false);
                        this.label = 1;
                        if (effect.emit(navigateToResultsFragment, this) == objM68194g) {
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
                    return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: FlightSearchViewModel.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.shopping.flights.search.vm.FlightSearchViewModel$subscribeOnSearchObserver$1$2", m123675f = "FlightSearchViewModel.kt", m123676l = {337}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.shopping.flights.search.vm.FlightSearchViewModel$subscribeOnSearchObserver$1$2, reason: invalid class name */
            public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ FlightSearchViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(FlightSearchViewModel flightSearchViewModel, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = flightSearchViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.label;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC5595d0<FlightSearchEffect> effect = this.this$0.getEffect();
                        FlightSearchEffect.NavigateToResultsFragment navigateToResultsFragment = new FlightSearchEffect.NavigateToResultsFragment(false);
                        this.label = 1;
                        if (effect.emit(navigateToResultsFragment, this) == objM68194g) {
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
                    return ((AnonymousClass2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) throws Throwable {
                FlightSearchViewModel.this.setShouldTrackEditSearchForm(false);
                if (!FlightSearchViewModel.this.isReadyToFireSearchCall()) {
                    FlightSearchViewModel.this.concurrentSearchFormValidation();
                    return;
                }
                FlightSearchViewModel.this.prepareParamsForFlightSearch();
                if (FlightSearchViewModel.this.getIsFieldChangeGreedyCallEnabled()) {
                    if (FlightSearchViewModel.this.getTriggerSearchCall()) {
                        FlightSearchViewModel.this.makeSearchCall(false);
                    }
                    C84086k.m264625d(FlightSearchViewModel.this.coroutineScope, FlightSearchViewModel.this.getMainDispatcher(), null, new AnonymousClass1(FlightSearchViewModel.this, null), 2, null);
                    FlightSearchViewModel.this.getFlightSearchFragmentDependencySource().getFlightMapper().getFlightResultsMapper().getFlightSearchMapper().setFirstVisit(false);
                    FlightSearchViewModel.this.logFlightSearch();
                    return;
                }
                if (FlightSearchViewModel.this.getIsGreedyCallAborted() || !FlightSearchViewModel.this.getFlightSearchFragmentDependencySource().getFlightMapper().getFlightResultsMapper().getFlightSearchMapper().getIsFirstVisit()) {
                    FlightSearchViewModel.this.makeSearchCall(false);
                }
                C84086k.m264625d(FlightSearchViewModel.this.coroutineScope, FlightSearchViewModel.this.getMainDispatcher(), null, new AnonymousClass2(FlightSearchViewModel.this, null), 2, null);
                FlightSearchViewModel.this.getFlightSearchFragmentDependencySource().getFlightMapper().getFlightResultsMapper().getFlightSearchMapper().setFirstVisit(false);
                FlightSearchViewModel.this.logFlightSearch();
            }
        });
    }

    private final void trackInboundDateSelection(Pair<LocalDate, LocalDate> oldDates, Pair<LocalDate, LocalDate> newDates) {
        if (oldDates.m122971f() == null && newDates.m122971f() == null) {
            return;
        }
        if (oldDates.m122971f() == null && newDates.m122971f() != null) {
            this.flightsV2Tracking.trackFlightSearchFormInteraction("Inbound.Date.Add");
            getSearchFormLogHelper().logFlightsEvent("Inbound.Date.Add");
        } else if (newDates.m122971f() != null) {
            LocalDate localDateM122971f = oldDates.m122971f();
            Intrinsics.m123812g(localDateM122971f);
            if (!localDateM122971f.isEqual(newDates.m122971f())) {
                this.flightsV2Tracking.trackFlightSearchFormInteraction("Inbound.Date.Edit");
                getSearchFormLogHelper().logFlightsEvent("Inbound.Date.Edit");
            }
        }
        this.shouldFireInboundDateTracking = false;
    }

    private final void trackOutboundDateSelection(Pair<LocalDate, LocalDate> oldDates, Pair<LocalDate, LocalDate> newDates) {
        if (oldDates.m122970e() == null && newDates.m122970e() == null) {
            return;
        }
        if (oldDates.m122970e() == null && newDates.m122970e() != null) {
            this.flightsV2Tracking.trackFlightSearchFormInteraction("Outbound.Date.Add");
            getSearchFormLogHelper().logFlightsEvent("Outbound.Date.Add");
        } else if (newDates.m122970e() != null) {
            LocalDate localDateM122970e = oldDates.m122970e();
            Intrinsics.m123812g(localDateM122970e);
            if (!localDateM122970e.isEqual(newDates.m122970e())) {
                this.flightsV2Tracking.trackFlightSearchFormInteraction("Outbound.Date.Edit");
                getSearchFormLogHelper().logFlightsEvent("Outbound.Date.Edit");
            }
        }
        this.shouldFireOutboundDateTracking = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackSearchFormCalendarInteraction(Pair<LocalDate, LocalDate> oldDates, Pair<LocalDate, LocalDate> newDates) {
        if (this.shouldFireOutboundDateTracking) {
            trackOutboundDateSelection(oldDates, newDates);
        }
        if (this.shouldFireInboundDateTracking) {
            trackInboundDateSelection(oldDates, newDates);
        }
    }

    private final void trackSearchFormDestinationInteraction(boolean isDestinationFilled, String fullName) {
        if (isDestinationFilled) {
            this.flightsV2Tracking.trackFlightSearchFormInteraction("Destination.Edit");
            getSearchFormLogHelper().logFlightsEvent("Destination.Edit");
        } else {
            this.flightsV2Tracking.trackFlightSearchFormInteraction("Destination.Add");
            this.flightsSearchClickStreamTracking.trackFlightSearchFormInteractionTypeahead("Destination", fullName);
            getSearchFormLogHelper().logFlightsEvent("Destination.Add");
        }
        this.shouldFireDestinationTracking = false;
    }

    private final void trackSearchFormOriginInteraction(boolean isOriginFilled, String fullName) {
        if (isOriginFilled) {
            this.flightsV2Tracking.trackFlightSearchFormInteraction("Origin.Edit");
            getSearchFormLogHelper().logFlightsEvent("Origin.Edit");
        } else {
            this.flightsV2Tracking.trackFlightSearchFormInteraction("Origin.Add");
            this.flightsSearchClickStreamTracking.trackFlightSearchFormInteractionTypeahead("Origin", fullName);
            getSearchFormLogHelper().logFlightsEvent("Origin.Add");
        }
        this.shouldFireOriginTracking = false;
    }

    @NotNull
    public final FlightSearchParams convertRecentSearchToSearchParams(@NotNull FlightRecentSearch recentSearch) {
        Intrinsics.checkNotNullParameter(recentSearch, "recentSearch");
        byte[] sourceSuggestion = recentSearch.getSourceSuggestion();
        Charset charset = Charsets.UTF_8;
        return new FlightSearchParams(getObjectFromJSON(new String(sourceSuggestion, charset)), getObjectFromJSON(new String(recentSearch.getDestinationSuggestion(), charset)), new LocalDate(recentSearch.getStartDate()), recentSearch.getIsRoundTrip() ? new LocalDate(recentSearch.getEndDate()) : null, recentSearch.getAdultTravelerCount(), FlightUtils.INSTANCE.convertStringToIntList(recentSearch.getChildTraveler()), recentSearch.getIsInfantInLap(), recentSearch.getFlightClass(), null, null, null, null, null, null);
    }

    public final void fireOrAbortGreedyCall(boolean abortLegacyGreedyCall) {
        this.greedyCallSearchObserver.onNext(Unit.f159932a);
        if (this.isFieldChangeGreedyCallEnabled) {
            this.triggerSearchCall = false;
        }
    }

    public final void flightSearchFormAction(@NotNull AbstractC62778b action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC62778b.d) {
            AbstractC62778b.d dVar = (AbstractC62778b.d) action;
            onFlightSearchFormChangedAction(dVar.getIsFormValid(), dVar.getFlightSRPParams());
            return;
        }
        if (action instanceof AbstractC62778b.c) {
            AbstractC62778b.c cVar = (AbstractC62778b.c) action;
            onFlightSearchFormChangedAction(cVar.getIsFormValid(), cVar.getFlightSRPParams());
            return;
        }
        if (action instanceof AbstractC62778b.i) {
            AbstractC62778b.i iVar = (AbstractC62778b.i) action;
            onFlightSearchFormChangedAction(iVar.getIsFormValid(), iVar.getFlightSRPParams());
            return;
        }
        if (action instanceof AbstractC62778b.h) {
            AbstractC62778b.h hVar = (AbstractC62778b.h) action;
            onFlightSearchFormChangedAction(hVar.getIsFormValid(), hVar.getFlightSRPParams());
            return;
        }
        if (action instanceof AbstractC62778b.g) {
            C84086k.m264625d(this.coroutineScope, this.mainDispatcher, null, new C179581(action, null), 2, null);
            return;
        }
        if (!(action instanceof AbstractC62778b.f)) {
            if (action instanceof AbstractC62778b.j) {
                AbstractC62778b.j jVar = (AbstractC62778b.j) action;
                onFlightSearchFormChangedAction(jVar.getIsFormValid(), jVar.getFlightSRPParams());
                return;
            } else {
                if (Intrinsics.m123810e(action, AbstractC62778b.a.f250425a) || !Intrinsics.m123810e(action, AbstractC62778b.e.f250432a)) {
                    return;
                }
                C84086k.m264625d(this.coroutineScope, this.mainDispatcher, null, new C179603(null), 2, null);
                return;
            }
        }
        this.flightSearchFragmentDependencySource.getFlightSearchTrackingDataBuilder().markSearchClicked();
        AbstractC62778b.f fVar = (AbstractC62778b.f) action;
        if (!CollectionsKt.m123339k0(this.softPackagesSupportedTypes, fVar.getFlightSRPParams().getPackageType())) {
            if (getSearchFormHelper().convertSharedUIParams2FlightSearchParams(fVar.getFlightSRPParams(), getParamsBuilder()).getTripType() == FlightSearchParams.TripType.MULTI_DEST || !this.isGreedyCallFired) {
                this.triggerSearchCall = true;
            }
            this.searchObserver.onNext(Unit.f159932a);
            trackSearchButtonClicked();
            return;
        }
        getSearchFormHelper().setFlightSoftPackagesSearch(true);
        PackageSearchParams packageSearchParamsConvertPackagesSearchParams = getSearchFormHelper().convertPackagesSearchParams(PackagesSearchUtilsKt.toPackagesSearchParams(fVar.getFlightSRPParams()));
        Bundle bundle = new Bundle();
        bundle.putString(PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, PackagesDataUtil.INSTANCE.generateGsonForDeepLink().m53917x(PackagesSearchUtilsKt.toPackageDeepLink(packageSearchParamsConvertPackagesSearchParams)));
        bundle.putBoolean(Codes.TAG_EXTERNAL_SEARCH_PARAMS, true);
        C84086k.m264625d(this.coroutineScope, this.mainDispatcher, null, new C179592(bundle, null), 2, null);
    }

    public final FlightSearchCriteriaInput generateFlightSearchCriteriaFromExistingParams() {
        ud1 tripType;
        FlightSearchMapper flightSearchMapper = this.flightSearchFragmentDependencySource.getFlightMapper().getFlightResultsMapper().getFlightSearchMapper();
        if (!flightSearchMapper.isSearchParamsInitialized()) {
            return null;
        }
        FlightSearchParams flightSearchParams = flightSearchMapper.getFlightSearchParams();
        List<FlightsJourneyCriteriaInput> bexJourneyCriteria = FlightSearchParamsBexExtensionsKt.toBexJourneyCriteria(flightSearchParams);
        List<TravelerDetailsInput> travelerDetailsInput = FlightSearchParamsBexExtensionsKt.getTravelerDetailsInput(flightSearchParams);
        FlightSearchParams.TripType tripType2 = flightSearchParams.getTripType();
        if (tripType2 == null || (tripType = tripType2.getTripType()) == null) {
            tripType = ud1.f202152j;
        }
        return new FlightSearchCriteriaInput(new PrimaryFlightCriteriaInput(bexJourneyCriteria, AbstractC46506w0.INSTANCE.m146519c(flightSearchParams.getSearchPreferences()), travelerDetailsInput, tripType), null, 2, null);
    }

    @NotNull
    public final InterfaceC83962c getBexRecentSearchResultListenerDisposable() {
        return this.bexRecentSearchResultListenerDisposable;
    }

    @NotNull
    public final C78331a<Optional<LocalDate>> getCachedEndDateObservable() {
        return this.cachedEndDateObservable;
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    @NotNull
    public String getClearSearchButtonContentDescription(boolean isOrigin) {
        return this.flightSearchFragmentDependencySource.getStringSource().fetch(isOrigin ? C9869R.string.clear_fly_from_content_description : C9869R.string.clear_fly_to_content_description);
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    @NotNull
    public String getContentDescriptionOnClickOfClearSearchButton(boolean isOrigin) {
        return this.flightSearchFragmentDependencySource.getStringSource().fetch(isOrigin ? C9869R.string.fly_from_cleared_content_description : C9869R.string.fly_to_cleared_content_description);
    }

    @NotNull
    public final CoroutineNetworkErrorHandler getCoroutineErrorHandler() {
        return this.coroutineErrorHandler;
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    @NotNull
    public InterfaceC80856x<SuggestionV4> getDestinationLocationObserver() {
        return this.destinationLocationObserver;
    }

    @NotNull
    public final FlightSuggestionAdapterViewModel getDestinationSuggestionAdapterViewModel() {
        return (FlightSuggestionAdapterViewModel) this.destinationSuggestionAdapterViewModel.getValue();
    }

    @NotNull
    public final InterfaceC5595d0<FlightSearchEffect> getEffect() {
        return this.effect;
    }

    @NotNull
    public final FlightSearchParams.Builder getFlightParamsBuilder() {
        return this.flightParamsBuilder;
    }

    @NotNull
    public final FlightSearchFragmentDependencySource getFlightSearchFragmentDependencySource() {
        return this.flightSearchFragmentDependencySource;
    }

    @NotNull
    public final String getFormattedDate(LocalDate date) {
        return date == null ? "" : LocaleBasedDateFormatUtils.localDateToEEEMMMd(date);
    }

    @NotNull
    public final C78332b<Unit> getGreedyCallSearchObserver() {
        return this.greedyCallSearchObserver;
    }

    @NotNull
    public final C78332b<Integer> getHighlightCalendarObservable() {
        return this.highlightCalendarObservable;
    }

    @NotNull
    public final AbstractC84087k0 getMainDispatcher() {
        return this.mainDispatcher;
    }

    public final int getNormalSearchCount() {
        return this.normalSearchCount;
    }

    @NotNull
    public final SuggestionV4 getObjectFromJSON(@NotNull String json) throws JsonSyntaxException {
        Intrinsics.checkNotNullParameter(json, "json");
        Object objM53906l = FlightsDataUtil.INSTANCE.generateGson().m53906l(json, SuggestionV4.class);
        Intrinsics.checkNotNullExpressionValue(objM53906l, "fromJson(...)");
        return (SuggestionV4) objM53906l;
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    @NotNull
    public InterfaceC80856x<SuggestionV4> getOriginLocationObserver() {
        return this.originLocationObserver;
    }

    @NotNull
    public final FlightSuggestionAdapterViewModel getOriginSuggestionAdapterViewModel() {
        return (FlightSuggestionAdapterViewModel) this.originSuggestionAdapterViewModel.getValue();
    }

    public final int getPreEmptiveSearchCount() {
        return this.preEmptiveSearchCount;
    }

    @NotNull
    public final InterfaceC83962c getRecentSearchResultListenerDisposable() {
        return this.recentSearchResultListenerDisposable;
    }

    @NotNull
    public final FlightRecentSearchViewModel getRecentSearchViewModel() {
        return (FlightRecentSearchViewModel) this.recentSearchViewModel.getValue();
    }

    @NotNull
    public final SearchFormHelper getSearchFormHelper() {
        SearchFormHelper searchFormHelper = this.searchFormHelper;
        if (searchFormHelper != null) {
            return searchFormHelper;
        }
        Intrinsics.m123828w("searchFormHelper");
        return null;
    }

    @NotNull
    public final SearchFormLogHelper getSearchFormLogHelper() {
        SearchFormLogHelper searchFormLogHelper = this.searchFormLogHelper;
        if (searchFormLogHelper != null) {
            return searchFormLogHelper;
        }
        Intrinsics.m123828w("searchFormLogHelper");
        return null;
    }

    @NotNull
    public final C78332b<Unit> getSearchObserver() {
        return this.searchObserver;
    }

    @NotNull
    public final FlightSearchParams getSearchParamsFromLegacy() {
        return this.flightSearchFragmentDependencySource.getFlightMapper().getFlightResultsMapper().getFlightSearchMapper().getFlightSearchParams();
    }

    public final FlightSearchParams getSearchParamsFromNewPath() {
        return this.flightSearchFragmentDependencySource.getSharedViewModel().getSearchHandler().getSearchParams();
    }

    @NotNull
    public final C83961b getSearchViewModelCompositeDisposable() {
        return this.searchViewModelCompositeDisposable;
    }

    public final boolean getShouldFireDestinationTracking() {
        return this.shouldFireDestinationTracking;
    }

    public final boolean getShouldFireInboundDateTracking() {
        return this.shouldFireInboundDateTracking;
    }

    public final boolean getShouldFireOriginTracking() {
        return this.shouldFireOriginTracking;
    }

    public final boolean getShouldFireOutboundDateTracking() {
        return this.shouldFireOutboundDateTracking;
    }

    public final boolean getShouldTrackEditSearchForm() {
        return this.shouldTrackEditSearchForm;
    }

    @NotNull
    public final C78332b<String> getShowDebugToast() {
        return this.showDebugToast;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    public final boolean getTriggerSearchCall() {
        return this.triggerSearchCall;
    }

    @NotNull
    public final FlightSearchParams.TripType getTripType(int tabPosition) {
        if (tabPosition == 0) {
            return FlightSearchParams.TripType.RETURN;
        }
        if (tabPosition == 1) {
            return FlightSearchParams.TripType.ONE_WAY;
        }
        if (tabPosition == 2) {
            return FlightSearchParams.TripType.MULTI_DEST;
        }
        throw new RuntimeException("Tab not supported");
    }

    @NotNull
    public final C78331a<FlightSearchParams.TripType> getTripTypeSearchObservable() {
        return this.tripTypeSearchObservable;
    }

    @NotNull
    public final C78332b<Unit> getValidDateSetObservable() {
        return this.validDateSetObservable;
    }

    public final boolean isFISDeeplinkDirectLaunchEnabled() {
        return isFISDeeplinkDirectLaunchTnlEnabled();
    }

    /* renamed from: isFieldChangeGreedyCallEnabled, reason: from getter */
    public final boolean getIsFieldChangeGreedyCallEnabled() {
        return this.isFieldChangeGreedyCallEnabled;
    }

    /* renamed from: isGreedyCallAborted, reason: from getter */
    public final boolean getIsGreedyCallAborted() {
        return this.isGreedyCallAborted;
    }

    /* renamed from: isGreedyCallFired, reason: from getter */
    public final boolean getIsGreedyCallFired() {
        return this.isGreedyCallFired;
    }

    @NotNull
    public final C78332b<Unit> isReadyForInteractionTracking() {
        return this.isReadyForInteractionTracking;
    }

    /* renamed from: isSTChangeSearchClick, reason: from getter */
    public final boolean getIsSTChangeSearchClick() {
        return this.isSTChangeSearchClick;
    }

    /* renamed from: isTabChangeGreedyCallEnabled, reason: from getter */
    public final boolean getIsTabChangeGreedyCallEnabled() {
        return this.isTabChangeGreedyCallEnabled;
    }

    public final void logSearchFormDismissed() {
        int i14 = this.preEmptiveSearchCount;
        if (i14 == 0) {
            return;
        }
        this.remoteLogger.log(Log.Level.INFO, "flight_search_form_dismissed", KeyValuePropertiesKt.m37427kv("preEmptiveSearchCount", Integer.valueOf(i14)), KeyValuePropertiesKt.m37427kv("normalSearchCount", Integer.valueOf(this.normalSearchCount)), KeyValuePropertiesKt.m37427kv("wastedSearchCount", Integer.valueOf(i14)));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c5  */
    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDatesChanged(@org.jetbrains.annotations.NotNull kotlin.Pair<org.joda.time.LocalDate, org.joda.time.LocalDate> r7) {
        /*
            r6 = this;
            java.lang.String r0 = "dates"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r0 = r7.m122967a()
            org.joda.time.LocalDate r0 = (org.joda.time.LocalDate) r0
            java.lang.Object r7 = r7.m122968b()
            org.joda.time.LocalDate r7 = (org.joda.time.LocalDate) r7
            r1 = 0
            if (r0 != 0) goto L29
            if (r7 != 0) goto L29
            com.expedia.bookings.androidcommon.calendar.CalendarViewModel r2 = r6.getCalendarViewModel()
            vt3.a r2 = r2.getLabelTextObservable()
            com.expedia.bookings.androidcommon.calendar.CalendarViewModel r3 = r6.getCalendarViewModel()
            java.lang.String r3 = r3.getCalendarCardDateText(r0, r7, r1)
            r2.onNext(r3)
        L29:
            com.expedia.bookings.androidcommon.calendar.CalendarViewModel r2 = r6.getCalendarViewModel()
            vt3.a r2 = r2.getDateTextObservable()
            com.expedia.bookings.androidcommon.calendar.CalendarViewModel r3 = r6.getCalendarViewModel()
            java.lang.String r3 = r3.getCalendarCardDateText(r0, r7, r1)
            r2.onNext(r3)
            com.expedia.bookings.androidcommon.calendar.CalendarViewModel r2 = r6.getCalendarViewModel()
            vt3.a r2 = r2.getDateAccessibilityObservable()
            com.expedia.bookings.androidcommon.calendar.CalendarViewModel r3 = r6.getCalendarViewModel()
            r4 = 1
            java.lang.String r3 = r3.getCalendarCardDateText(r0, r7, r4)
            r2.onNext(r3)
            com.expedia.bookings.androidcommon.calendar.CalendarViewModel r2 = r6.getCalendarViewModel()
            vt3.b r2 = r2.getDateInstructionObservable()
            com.expedia.bookings.androidcommon.calendar.CalendarViewModel r3 = r6.getCalendarViewModel()
            java.lang.CharSequence r3 = r3.getDateInstructionText(r0, r7)
            r2.onNext(r3)
            com.expedia.bookings.androidcommon.calendar.CalendarViewModel r2 = r6.getCalendarViewModel()
            vt3.b r2 = r2.getCalendarTooltipTextObservable()
            com.expedia.bookings.androidcommon.calendar.CalendarViewModel r3 = r6.getCalendarViewModel()
            kotlin.Pair r3 = r3.getToolTipText(r0, r7)
            r2.onNext(r3)
            com.expedia.bookings.androidcommon.calendar.CalendarViewModel r2 = r6.getCalendarViewModel()
            vt3.b r2 = r2.getCalendarTooltipContDescObservable()
            com.expedia.bookings.androidcommon.calendar.CalendarViewModel r3 = r6.getCalendarViewModel()
            vt3.a<com.expedia.bookings.data.flights.FlightSearchParams$TripType> r5 = r6.tripTypeSearchObservable
            java.lang.Object r5 = r5.m246049e()
            kotlin.jvm.internal.Intrinsics.m123812g(r5)
            com.expedia.bookings.data.flights.FlightSearchParams$TripType r5 = (com.expedia.bookings.data.flights.FlightSearchParams.TripType) r5
            boolean r5 = com.expedia.shopping.flights.data.TripTypeExtensionsKt.isRoundTrip(r5)
            java.lang.String r3 = r3.getToolTipContentDescription(r0, r7, r5)
            r2.onNext(r3)
            com.expedia.bookings.androidcommon.calendar.CalendarViewModel r2 = r6.getCalendarViewModel()
            com.expedia.bookings.androidcommon.calendar.CalendarRules r2 = r2.getCalendarRules()
            boolean r2 = r2.getStartDateOnlyAllowed()
            if (r2 != 0) goto Lae
            if (r0 == 0) goto Lae
            if (r7 != 0) goto Lae
            org.joda.time.LocalDate r7 = r0.plusDays(r4)
        Lae:
            vt3.a<com.expedia.bookings.data.flights.FlightSearchParams$TripType> r2 = r6.tripTypeSearchObservable
            java.lang.Object r2 = r2.m246049e()
            kotlin.jvm.internal.Intrinsics.m123812g(r2)
            com.expedia.bookings.data.flights.FlightSearchParams$TripType r2 = (com.expedia.bookings.data.flights.FlightSearchParams.TripType) r2
            boolean r2 = com.expedia.shopping.flights.data.TripTypeExtensionsKt.isRoundTrip(r2)
            if (r2 != r4) goto Lc7
            if (r0 == 0) goto Lc5
            if (r7 == 0) goto Lc5
        Lc3:
            r2 = r4
            goto Lcc
        Lc5:
            r2 = r1
            goto Lcc
        Lc7:
            if (r2 != 0) goto Lfd
            if (r0 == 0) goto Lc5
            goto Lc3
        Lcc:
            if (r2 == 0) goto Lda
            com.expedia.bookings.data.flights.FlightSearchParams$Builder r3 = r6.getParamsBuilder()
            boolean r3 = r3.hasDatesChanged(r0, r7)
            if (r3 == 0) goto Lda
            r3 = r4
            goto Ldb
        Lda:
            r3 = r1
        Ldb:
            vt3.b r5 = r6.getHasValidDatesObservable()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r5.onNext(r2)
            vt3.b<java.lang.Integer> r2 = r6.highlightCalendarObservable
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.onNext(r1)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r0, r7)
            super.onDatesChanged(r1)
            if (r3 == 0) goto Lfc
            r6.fireOrAbortGreedyCall(r4)
        Lfc:
            return
        Lfd:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.shopping.flights.search.p146vm.FlightSearchViewModel.onDatesChanged(kotlin.Pair):void");
    }

    public final void onDestroy() {
        InterfaceC83962c interfaceC83962c = this.searchObserverDisposable;
        InterfaceC83962c interfaceC83962c2 = null;
        if (interfaceC83962c == null) {
            Intrinsics.m123828w("searchObserverDisposable");
            interfaceC83962c = null;
        }
        interfaceC83962c.dispose();
        InterfaceC83962c interfaceC83962c3 = this.greedyCallSearchObserverDisposable;
        if (interfaceC83962c3 == null) {
            Intrinsics.m123828w("greedyCallSearchObserverDisposable");
        } else {
            interfaceC83962c2 = interfaceC83962c3;
        }
        interfaceC83962c2.dispose();
        this.recentSearchResultListenerDisposable.dispose();
        this.searchViewModelCompositeDisposable.dispose();
        this.bexRecentSearchResultListenerDisposable.dispose();
    }

    public final void setBexRecentSearchResultListenerDisposable(@NotNull InterfaceC83962c interfaceC83962c) {
        Intrinsics.checkNotNullParameter(interfaceC83962c, "<set-?>");
        this.bexRecentSearchResultListenerDisposable = interfaceC83962c;
    }

    public final void setFieldChangeGreedyCallEnabled(boolean z14) {
        this.isFieldChangeGreedyCallEnabled = z14;
    }

    public final void setGreedyCallAborted(boolean z14) {
        this.isGreedyCallAborted = z14;
    }

    public final void setGreedyCallFired(boolean z14) {
        this.isGreedyCallFired = z14;
    }

    public final void setNormalSearchCount(int i14) {
        this.normalSearchCount = i14;
    }

    public final void setPreEmptiveSearchCount(int i14) {
        this.preEmptiveSearchCount = i14;
    }

    public final void setRecentSearchResultListenerDisposable(@NotNull InterfaceC83962c interfaceC83962c) {
        Intrinsics.checkNotNullParameter(interfaceC83962c, "<set-?>");
        this.recentSearchResultListenerDisposable = interfaceC83962c;
    }

    public final void setSTChangeSearchClick(boolean z14) {
        this.isSTChangeSearchClick = z14;
        this.isFieldChangeGreedyCallEnabled = !z14;
    }

    public final void setSearchFormHelper(@NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(searchFormHelper, "<set-?>");
        this.searchFormHelper = searchFormHelper;
    }

    public final void setSearchFormLogHelper(@NotNull SearchFormLogHelper searchFormLogHelper) {
        Intrinsics.checkNotNullParameter(searchFormLogHelper, "<set-?>");
        this.searchFormLogHelper = searchFormLogHelper;
    }

    public final void setShouldFireDestinationTracking(boolean z14) {
        this.shouldFireDestinationTracking = z14;
    }

    public final void setShouldFireInboundDateTracking(boolean z14) {
        this.shouldFireInboundDateTracking = z14;
    }

    public final void setShouldFireOriginTracking(boolean z14) {
        this.shouldFireOriginTracking = z14;
    }

    public final void setShouldFireOutboundDateTracking(boolean z14) {
        this.shouldFireOutboundDateTracking = z14;
    }

    public final void setShouldTrackEditSearchForm(boolean z14) {
        this.shouldTrackEditSearchForm = z14;
    }

    public final void setTabChangeGreedyCallEnabled(boolean z14) {
        this.isTabChangeGreedyCallEnabled = z14;
    }

    public final void setTriggerSearchCall(boolean z14) {
        this.triggerSearchCall = z14;
    }

    public final void setupViewModelFromPastSearch(@NotNull FlightSearchParams pastSearchParams, boolean shouldFireSearchCall) {
        Intrinsics.checkNotNullParameter(pastSearchParams, "pastSearchParams");
        LocalDate localDateNow = LocalDate.now();
        boolean zIsBefore = pastSearchParams.getDepartureDate().isBefore(localDateNow);
        LocalDate returnDate = pastSearchParams.getReturnDate();
        boolean zIsBefore2 = returnDate != null ? returnDate.isBefore(localDateNow) : false;
        getOriginLocationObserver().onNext(pastSearchParams.getDepartureAirport());
        getDestinationLocationObserver().onNext(pastSearchParams.getArrivalAirport());
        if (zIsBefore && zIsBefore2) {
            datesUpdated(null, null);
            this.highlightCalendarObservable.onNext(Integer.valueOf(C9869R.drawable.calendar_border));
        } else if (!zIsBefore || zIsBefore2) {
            datesUpdated(pastSearchParams.getDepartureDate(), pastSearchParams.getReturnDate());
            this.highlightCalendarObservable.onNext(0);
        } else if (pastSearchParams.isRoundTrip()) {
            datesUpdated(localDateNow, pastSearchParams.getReturnDate());
            this.highlightCalendarObservable.onNext(0);
        } else {
            datesUpdated(null, null);
            this.highlightCalendarObservable.onNext(Integer.valueOf(C9869R.drawable.calendar_border));
        }
        C78332b<Unit> dateSetObservable = getCalendarViewModel().getDateSetObservable();
        Unit unit = Unit.f159932a;
        dateSetObservable.onNext(unit);
        this.cachedEndDateObservable.onNext(new Optional<>(pastSearchParams.getReturnDate()));
        boolean zIsRoundTrip = pastSearchParams.isRoundTrip();
        if (zIsRoundTrip) {
            this.tripTypeSearchObservable.onNext(FlightSearchParams.TripType.RETURN);
        } else {
            if (zIsRoundTrip) {
                throw new NoWhenBranchMatchedException();
            }
            this.tripTypeSearchObservable.onNext(FlightSearchParams.TripType.ONE_WAY);
        }
        this.isFieldChangeGreedyCallEnabled = !this.isSTChangeSearchClick;
        if (shouldFireSearchCall) {
            this.isTabChangeGreedyCallEnabled = true;
            this.triggerSearchCall = true;
            this.searchObserver.onNext(unit);
        }
    }

    public final boolean shouldUpdateSearchFormFromFlexOW() {
        FlightSearchParams.TripType tripType;
        if (areParamsInitialized()) {
            FlightSearchParams searchParamsFromNewPath = getSearchParamsFromNewPath();
            if (searchParamsFromNewPath == null || (tripType = searchParamsFromNewPath.getTripType()) == null) {
                tripType = getSearchParamsFromLegacy().getTripType();
            }
            if (tripType == FlightSearchParams.TripType.ONE_WAY) {
                return true;
            }
        }
        return false;
    }

    public final void subscribeOnGreedyCallSearchObserver() {
        this.greedyCallSearchObserverDisposable = this.greedyCallSearchObserver.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.vm.FlightSearchViewModel.subscribeOnGreedyCallSearchObserver.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) throws Throwable {
                if (FlightSearchViewModel.this.getIsFieldChangeGreedyCallEnabled() && !FlightSearchViewModel.this.getParamsBuilder().isMultiCity() && FlightSearchViewModel.this.isReadyToFireSearchCall()) {
                    FlightSearchViewModel.this.searchGreedily();
                }
            }
        });
    }

    public final void trackSearchButtonClicked() {
        if (isReadyToFireSearchCall()) {
            this.flightSearchFragmentDependencySource.getFlightsSearchTracking().trackSearchClick(this.flightSearchFragmentDependencySource.getFlightMapper().getFlightResultsMapper().getFlightSearchMapper().getFlightSearchParams(), this.isGreedyCallAborted, this.carnivalTracking);
            getSearchFormLogHelper().logFlightsEvent("SearchClick");
        }
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    public void validateDateChangedAndShowError() {
        if (getParamsBuilder().hasValidDates()) {
            return;
        }
        getErrorNoDatesObservable().onNext(Unit.f159932a);
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    @NotNull
    public FlightCalendarViewModel createCalendarViewModel() {
        return new FlightCalendarViewModel(this.flightSearchFragmentDependencySource.getFetchResources(), this.flightSearchFragmentDependencySource.getStringSource(), this.tripTypeSearchObservable, this.flightSearchFragmentDependencySource.getAbTestEvaluator(), this.flightSearchFragmentDependencySource.getUdsDatePickerFactory(), this.flightSearchFragmentDependencySource.getCalendarTracking());
    }

    @Override // com.expedia.bookings.androidcommon.search.BaseSearchViewModel
    @NotNull
    public FlightSearchParams.Builder getParamsBuilder() {
        return this.flightParamsBuilder;
    }
}
