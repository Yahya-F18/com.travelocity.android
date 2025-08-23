package com.expedia.p125lx.searchresults.viewmodel;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.itin.ItinFiltersSource;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.trips.SaveTripItemKt;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.data.p075lx.LXDistanceInfo;
import com.expedia.bookings.data.p075lx.LocationType;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.data.p075lx.SearchType;
import com.expedia.bookings.data.sdui.trips.SDUITripsSaveItem;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.LXGraphQLExtensionsKt;
import com.expedia.bookings.extensions.SaveTripItemGraphQLExtensionsKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.cars.utils.Navigation;
import com.expedia.p125lx.common.DestinationData;
import com.expedia.p125lx.common.HotelItin;
import com.expedia.p125lx.common.LXHelperProvider;
import com.expedia.p125lx.common.LXHelperSource;
import com.expedia.p125lx.common.LXOneKeyLoyaltyDataSource;
import com.expedia.p125lx.common.LXSearchResultCard;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.common.PageUsableDataConstants;
import com.expedia.p125lx.common.ResultsInfo;
import com.expedia.p125lx.common.SearchParamsInfo;
import com.expedia.p125lx.common.SuggestionLocation;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import com.expedia.p125lx.search.LXSearchData;
import com.expedia.p125lx.search.LXSearchDataSource;
import com.expedia.p125lx.search.suggestion.LXSearchDataProvider;
import com.expedia.p125lx.searchresults.LXAdapterItem;
import com.expedia.p125lx.searchresults.header.SortDisclaimer;
import com.expedia.p125lx.searchresults.header.SortDisclaimerKt;
import com.expedia.p125lx.searchresults.performance.LXResultsKeyComponentsKt;
import com.expedia.p125lx.tracking.LXResultsTrackingSource;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.util.Optional;
import com.google.android.gms.maps.model.LatLng;
import ge.EgdsHeading;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ActivityDestinationInput;
import md0.CoordinatesInput;
import md0.EnumC48730k0;
import md0.mt0;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import p475of.Activity;
import p475of.ActivityAssortedComponentsTile;
import p475of.ActivityMessagingCard;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import p707wk.ActivityAnalytics;
import p707wk.ActivityMessageTile;
import s30.TripsSaveItem;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;
import ut3.C76443a;
import uz2.AbstractC76863d;
import vs3.C78305b;
import vt3.C78332b;
import ws3.AbstractC80849q;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88520j;
import zs3.InterfaceC88525o;

/* compiled from: LXSearchResultsViewModel.kt */
@Metadata(m122959d1 = {"\u0000´\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00170$H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010+\u001a\u00020\u00122\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020-2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0012¢\u0006\u0004\b0\u00101J\u001f\u00106\u001a\u0002052\u0006\u00102\u001a\u00020)2\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b8\u0010\u0014J\u0015\u0010;\u001a\u00020\u00122\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020-¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020-¢\u0006\u0004\b?\u0010>J\r\u0010@\u001a\u00020-¢\u0006\u0004\b@\u0010>J\r\u0010A\u001a\u00020\u0012¢\u0006\u0004\bA\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010ER\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010FR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010M\u001a\u0004\bN\u0010OR1\u0010R\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0017 Q*\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010$0$0P8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR%\u0010V\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010)0)0P8\u0006¢\u0006\f\n\u0004\bV\u0010S\u001a\u0004\bW\u0010UR%\u0010Y\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010X0X0P8\u0006¢\u0006\f\n\u0004\bY\u0010S\u001a\u0004\bZ\u0010UR%\u0010[\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010X0X0P8\u0006¢\u0006\f\n\u0004\b[\u0010S\u001a\u0004\b\\\u0010UR%\u0010^\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010]0]0P8\u0006¢\u0006\f\n\u0004\b^\u0010S\u001a\u0004\b_\u0010UR%\u0010a\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010`0`0P8\u0006¢\u0006\f\n\u0004\ba\u0010S\u001a\u0004\bb\u0010UR%\u0010c\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010\u00120\u00120P8\u0006¢\u0006\f\n\u0004\bc\u0010S\u001a\u0004\bd\u0010UR%\u0010e\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010\u001f0\u001f0P8\u0006¢\u0006\f\n\u0004\be\u0010S\u001a\u0004\bf\u0010UR%\u0010h\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010g0g0P8\u0006¢\u0006\f\n\u0004\bh\u0010S\u001a\u0004\bi\u0010UR%\u0010j\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010g0g0P8\u0006¢\u0006\f\n\u0004\bj\u0010S\u001a\u0004\bk\u0010UR%\u0010l\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010-0-0P8\u0006¢\u0006\f\n\u0004\bl\u0010S\u001a\u0004\bm\u0010UR%\u0010o\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010n0n0P8\u0006¢\u0006\f\n\u0004\bo\u0010S\u001a\u0004\bp\u0010UR%\u0010q\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010\u00120\u00120P8\u0006¢\u0006\f\n\u0004\bq\u0010S\u001a\u0004\br\u0010UR%\u0010s\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010\u00100\u00100P8\u0006¢\u0006\f\n\u0004\bs\u0010S\u001a\u0004\bt\u0010UR%\u0010u\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010\u00120\u00120P8\u0006¢\u0006\f\n\u0004\bu\u0010S\u001a\u0004\bv\u0010UR1\u0010y\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020x Q*\n\u0012\u0004\u0012\u00020x\u0018\u00010w0w0P8\u0006¢\u0006\f\n\u0004\by\u0010S\u001a\u0004\bz\u0010UR1\u0010{\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020x Q*\n\u0012\u0004\u0012\u00020x\u0018\u00010w0w0P8\u0006¢\u0006\f\n\u0004\b{\u0010S\u001a\u0004\b|\u0010UR%\u0010}\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010\u00120\u00120P8\u0006¢\u0006\f\n\u0004\b}\u0010S\u001a\u0004\b~\u0010UR3\u0010\u007f\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010g0g0P8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b\u007f\u0010S\u001a\u0005\b\u0080\u0001\u0010U\"\u0006\b\u0081\u0001\u0010\u0082\u0001R(\u0010\u0083\u0001\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010n0n0P8\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010S\u001a\u0005\b\u0084\u0001\u0010UR)\u0010\u0085\u0001\u001a\u00020n8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R(\u0010\u008b\u0001\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010'0'0P8\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010S\u001a\u0005\b\u008c\u0001\u0010UR!\u0010\u0092\u0001\u001a\u00030\u008d\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0019\u0010\u0093\u0001\u001a\u00020n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0086\u0001R2\u0010\u0095\u0001\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0005\u0012\u00030\u0094\u0001 Q*\u000b\u0012\u0005\u0012\u00030\u0094\u0001\u0018\u00010$0$0P8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010SR2\u0010\u0097\u0001\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0005\u0012\u00030\u0096\u0001 Q*\u000b\u0012\u0005\u0012\u00030\u0096\u0001\u0018\u00010$0$0P8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010SR$\u0010\u0098\u0001\u001a\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010'0'0P8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010SR\u0018\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R#\u0010£\u0001\u001a\u0005\u0018\u00010\u009f\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b \u0001\u0010\u008f\u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R\u0018\u0010¥\u0001\u001a\u00030¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010¨\u0001\u001a\u00030§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001b\u0010ª\u0001\u001a\u00020-8\u0006¢\u0006\u000f\n\u0006\bª\u0001\u0010«\u0001\u001a\u0005\bª\u0001\u0010>R&\u0010¯\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030®\u00010\u00ad\u00010¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R+\u0010²\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030®\u00010\u00ad\u00010±\u00018\u0006¢\u0006\u0010\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001R!\u0010º\u0001\u001a\u00030¶\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b·\u0001\u0010\u008f\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R\u0014\u0010¼\u0001\u001a\u00020n8F¢\u0006\b\u001a\u0006\b»\u0001\u0010\u0088\u0001¨\u0006½\u0001"}, m122960d2 = {"Lcom/expedia/lx/searchresults/viewmodel/LXSearchResultsViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lcom/expedia/lx/search/LXSearchDataSource;", "lxSearchDataManager", "Lcom/expedia/lx/common/LXHelperSource;", "lxHelper", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "tripsNavUtils", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;Lcom/expedia/lx/search/LXSearchDataSource;Lcom/expedia/lx/common/LXHelperSource;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;)V", "Lcom/expedia/lx/common/ResultsInfo;", "resultsInfo", "", "createLXResultsList", "(Lcom/expedia/lx/common/ResultsInfo;)V", "Lcom/expedia/lx/searchresults/header/SortDisclaimer;", "sortDisclaimer", "Lcom/expedia/lx/searchresults/LXAdapterItem;", "getHeader", "(Lcom/expedia/lx/common/ResultsInfo;Lcom/expedia/lx/searchresults/header/SortDisclaimer;)Lcom/expedia/lx/searchresults/LXAdapterItem;", "Lof/f0;", GrowthMobileProviderImpl.MESSAGE, "Lcom/expedia/lx/searchresults/LXAdapterItem$MessagingCard;", "getMessagingCard", "(Lof/f0;)Lcom/expedia/lx/searchresults/LXAdapterItem$MessagingCard;", "", "heading", "Lcom/expedia/lx/searchresults/LXAdapterItem$NoResultHeadingCard;", "getNoResultHeadingCard", "(Ljava/lang/String;)Lcom/expedia/lx/searchresults/LXAdapterItem$NoResultHeadingCard;", "", "createDummyListForAnimation", "()Ljava/util/List;", "Lmf/d$l;", "searchSummary", "Lcom/expedia/bookings/data/lx/LxSearchParams;", Navigation.CAR_SEARCH_PARAMS, "saveSearchData", "(Lmf/d$l;Lcom/expedia/bookings/data/lx/LxSearchParams;)V", "", "isMessagingCard", "(Lof/f0;)Z", "updateOneKeyState", "()V", "searchParams", "Lmf/d$k;", "resolvedRegion", "Lcom/expedia/lx/common/SearchParamsInfo;", "prepareSearchParamsInfo", "(Lcom/expedia/bookings/data/lx/LxSearchParams;Lmf/d$k;)Lcom/expedia/lx/common/SearchParamsInfo;", "trackAppLXSearch", "Lwk/s4$c;", "action", "compactCardClearFilter", "(Lwk/s4$c;)V", "shouldShowMapAndFiltersInSRP", "()Z", "shouldShowLXSRPSlimCard", "shouldShowPDPSharedUIMigrationVariantEGTnL", "onDestroy", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lcom/expedia/lx/search/LXSearchDataSource;", "Lcom/expedia/lx/common/LXHelperSource;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "getTripsViewDataHandler", "()Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "getTripsNavigationEventProducer", "()Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "getTripsNavUtils", "()Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "Lvt3/b;", "kotlin.jvm.PlatformType", "lxResultsAdapterStream", "Lvt3/b;", "getLxResultsAdapterStream", "()Lvt3/b;", "lxSearchParamsStream", "getLxSearchParamsStream", "Lmf/d$d;", "searchResponseStream", "getSearchResponseStream", "mapResponseStream", "getMapResponseStream", "Lof/a;", "activityLocationStream", "getActivityLocationStream", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "showInfositeStream", "getShowInfositeStream", "pageUsableTimeStartedStream", "getPageUsableTimeStartedStream", "selectedActivityIdStream", "getSelectedActivityIdStream", "Lof/f0$d;", "quickFilterClicked", "getQuickFilterClicked", "primaryButtonClicked", "getPrimaryButtonClicked", "areResultAvailableStream", "getAreResultAvailableStream", "", "announceNumberFilteredResultsStream", "getAnnounceNumberFilteredResultsStream", "resetAdapterItems", "getResetAdapterItems", "resultsInfoStream", "getResultsInfoStream", "showLoadingStream", "getShowLoadingStream", "Lcom/expedia/util/Optional;", "Lcom/expedia/lx/common/SuggestionLocation;", "currentLocationSuggestionStream", "getCurrentLocationSuggestionStream", "selectedLocationSuggestionStream", "getSelectedLocationSuggestionStream", "showModifySearchVisibilityStream", "getShowModifySearchVisibilityStream", "handlePopupAction", "getHandlePopupAction", "setHandlePopupAction", "(Lvt3/b;)V", "handlePaginationError", "getHandlePaginationError", "pageNumber", "I", "getPageNumber", "()I", "setPageNumber", "(I)V", "currentRegionStream", "getCurrentRegionStream", "Lcom/expedia/lx/searchresults/viewmodel/LXResultsRecyclerAdapterViewModel;", "lxResultsRecyclerAdapterViewModel$delegate", "Lkotlin/Lazy;", "getLxResultsRecyclerAdapterViewModel", "()Lcom/expedia/lx/searchresults/viewmodel/LXResultsRecyclerAdapterViewModel;", "lxResultsRecyclerAdapterViewModel", "activitySize", "Lmf/d$e;", "activityTiles", "Lmf/d$c;", "activityGroup", "searchSummaryStream", "Lcom/expedia/bookings/androidcommon/itin/ItinFiltersSource;", "itinFilters", "Lcom/expedia/bookings/androidcommon/itin/ItinFiltersSource;", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/expedia/lx/common/HotelItin;", "hotelItin$delegate", "getHotelItin", "()Lcom/expedia/lx/common/HotelItin;", "hotelItin", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "isOneKeySRPEnabled", "Z", "Law3/e0;", "Luz2/d;", "Lsw/a$b;", "_oneKeyState", "Law3/e0;", "Law3/s0;", "oneKeyState", "Law3/s0;", "getOneKeyState", "()Law3/s0;", "Lcom/expedia/lx/searchresults/viewmodel/LXCompactCardViewModel;", "lxCompactCardViewModel$delegate", "getLxCompactCardViewModel", "()Lcom/expedia/lx/searchresults/viewmodel/LXCompactCardViewModel;", "lxCompactCardViewModel", "getNumberOfPages", "numberOfPages", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LXSearchResultsViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> _oneKeyState;

    @NotNull
    private final C78332b<List<AndroidActivityResultsActivitySearchQuery.ActivityGroup>> activityGroup;

    @NotNull
    private final C78332b<Activity> activityLocationStream;
    private int activitySize;

    @NotNull
    private final C78332b<List<AndroidActivityResultsActivitySearchQuery.ActivityTile>> activityTiles;

    @NotNull
    private final C78332b<Integer> announceNumberFilteredResultsStream;

    @NotNull
    private final C78332b<Boolean> areResultAvailableStream;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<Optional<SuggestionLocation>> currentLocationSuggestionStream;

    @NotNull
    private final C78332b<AndroidActivityResultsActivitySearchQuery.SearchSummary> currentRegionStream;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final C78332b<Integer> handlePaginationError;

    @NotNull
    private C78332b<ActivityMessagingCard.ClickAction> handlePopupAction;

    /* renamed from: hotelItin$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy hotelItin;
    private final boolean isOneKeySRPEnabled;

    @NotNull
    private final ItinFiltersSource itinFilters;

    /* renamed from: lxCompactCardViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lxCompactCardViewModel;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final LXHelperSource lxHelper;

    @NotNull
    private final C78332b<List<LXAdapterItem>> lxResultsAdapterStream;

    /* renamed from: lxResultsRecyclerAdapterViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lxResultsRecyclerAdapterViewModel;

    @NotNull
    private final LXSearchDataSource lxSearchDataManager;

    @NotNull
    private final C78332b<LxSearchParams> lxSearchParamsStream;

    @NotNull
    private final C78332b<AndroidActivityResultsActivitySearchQuery.ActivitySearch> mapResponseStream;

    @NotNull
    private final InterfaceC5625s0<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> oneKeyState;
    private int pageNumber;

    @NotNull
    private final PageUsableData pageUsableData;

    @NotNull
    private final C78332b<Unit> pageUsableTimeStartedStream;

    @NotNull
    private final C78332b<ActivityMessagingCard.ClickAction> primaryButtonClicked;

    @NotNull
    private final C78332b<ActivityMessagingCard.ClickAction> quickFilterClicked;

    @NotNull
    private final C78332b<Unit> resetAdapterItems;

    @NotNull
    private final C78332b<ResultsInfo> resultsInfoStream;

    @NotNull
    private final C78332b<AndroidActivityResultsActivitySearchQuery.ActivitySearch> searchResponseStream;

    @NotNull
    private final C78332b<AndroidActivityResultsActivitySearchQuery.SearchSummary> searchSummaryStream;

    @NotNull
    private final C78332b<String> selectedActivityIdStream;

    @NotNull
    private final C78332b<Optional<SuggestionLocation>> selectedLocationSuggestionStream;

    @NotNull
    private final C78332b<LXInfositeParcelableParams> showInfositeStream;

    @NotNull
    private final C78332b<Unit> showLoadingStream;

    @NotNull
    private final C78332b<Unit> showModifySearchVisibilityStream;

    @NotNull
    private final TripsNavUtils tripsNavUtils;

    @NotNull
    private final TripsNavigationEventProducer tripsNavigationEventProducer;

    @NotNull
    private final TripsViewDataHandler tripsViewDataHandler;

    /* JADX WARN: Type inference failed for: r5v5, types: [T, kotlin.Pair] */
    public LXSearchResultsViewModel(@NotNull LXDependencySource lxDependencySource, @NotNull LXSearchDataSource lxSearchDataManager, @NotNull LXHelperSource lxHelper, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull TripsNavigationEventProducer tripsNavigationEventProducer, @NotNull TripsNavUtils tripsNavUtils) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        Intrinsics.checkNotNullParameter(lxSearchDataManager, "lxSearchDataManager");
        Intrinsics.checkNotNullParameter(lxHelper, "lxHelper");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(tripsNavigationEventProducer, "tripsNavigationEventProducer");
        Intrinsics.checkNotNullParameter(tripsNavUtils, "tripsNavUtils");
        this.lxDependencySource = lxDependencySource;
        this.lxSearchDataManager = lxSearchDataManager;
        this.lxHelper = lxHelper;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.tripsNavigationEventProducer = tripsNavigationEventProducer;
        this.tripsNavUtils = tripsNavUtils;
        C78332b<List<LXAdapterItem>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.lxResultsAdapterStream = c78332bM246056c;
        C78332b<LxSearchParams> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.lxSearchParamsStream = c78332bM246056c2;
        C78332b<AndroidActivityResultsActivitySearchQuery.ActivitySearch> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.searchResponseStream = c78332bM246056c3;
        C78332b<AndroidActivityResultsActivitySearchQuery.ActivitySearch> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.mapResponseStream = c78332bM246056c4;
        C78332b<Activity> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.activityLocationStream = c78332bM246056c5;
        C78332b<LXInfositeParcelableParams> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.showInfositeStream = c78332bM246056c6;
        C78332b<Unit> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.pageUsableTimeStartedStream = c78332bM246056c7;
        C78332b<String> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.selectedActivityIdStream = c78332bM246056c8;
        C78332b<ActivityMessagingCard.ClickAction> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.quickFilterClicked = c78332bM246056c9;
        C78332b<ActivityMessagingCard.ClickAction> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.primaryButtonClicked = c78332bM246056c10;
        C78332b<Boolean> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.areResultAvailableStream = c78332bM246056c11;
        C78332b<Integer> c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.announceNumberFilteredResultsStream = c78332bM246056c12;
        C78332b<Unit> c78332bM246056c13 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c13, "create(...)");
        this.resetAdapterItems = c78332bM246056c13;
        C78332b<ResultsInfo> c78332bM246056c14 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c14, "create(...)");
        this.resultsInfoStream = c78332bM246056c14;
        C78332b<Unit> c78332bM246056c15 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c15, "create(...)");
        this.showLoadingStream = c78332bM246056c15;
        C78332b<Optional<SuggestionLocation>> c78332bM246056c16 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c16, "create(...)");
        this.currentLocationSuggestionStream = c78332bM246056c16;
        C78332b<Optional<SuggestionLocation>> c78332bM246056c17 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c17, "create(...)");
        this.selectedLocationSuggestionStream = c78332bM246056c17;
        C78332b<Unit> c78332bM246056c18 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c18, "create(...)");
        this.showModifySearchVisibilityStream = c78332bM246056c18;
        C78332b<ActivityMessagingCard.ClickAction> c78332bM246056c19 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c19, "create(...)");
        this.handlePopupAction = c78332bM246056c19;
        C78332b<Integer> c78332bM246056c20 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c20, "create(...)");
        this.handlePaginationError = c78332bM246056c20;
        C78332b<AndroidActivityResultsActivitySearchQuery.SearchSummary> c78332bM246056c21 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c21, "create(...)");
        this.currentRegionStream = c78332bM246056c21;
        this.lxResultsRecyclerAdapterViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.searchresults.viewmodel.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXSearchResultsViewModel.lxResultsRecyclerAdapterViewModel_delegate$lambda$0(this.f53374d);
            }
        });
        C78332b<List<AndroidActivityResultsActivitySearchQuery.ActivityTile>> c78332bM246056c22 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c22, "create(...)");
        this.activityTiles = c78332bM246056c22;
        C78332b<List<AndroidActivityResultsActivitySearchQuery.ActivityGroup>> c78332bM246056c23 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c23, "create(...)");
        this.activityGroup = c78332bM246056c23;
        C78332b<AndroidActivityResultsActivitySearchQuery.SearchSummary> c78332bM246056c24 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c24, "create(...)");
        this.searchSummaryStream = c78332bM246056c24;
        this.itinFilters = lxDependencySource.getItinFilters();
        this.dateTimeSource = lxDependencySource.getDateTimeSource();
        this.hotelItin = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.searchresults.viewmodel.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXSearchResultsViewModel.hotelItin_delegate$lambda$2(this.f53375d);
            }
        });
        this.pageUsableData = new PageUsableData();
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        this.isOneKeySRPEnabled = TnLEvaluator.DefaultImpls.isVariant$default(lxDependencySource.getTnLEvaluator(), TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null);
        InterfaceC5597e0<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._oneKeyState = interfaceC5597e0M25784a;
        this.oneKeyState = interfaceC5597e0M25784a;
        this.lxCompactCardViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.searchresults.viewmodel.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXSearchResultsViewModel.lxCompactCardViewModel_delegate$lambda$3();
            }
        });
        c78332bM246056c7.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXSearchResultsViewModel.this.pageUsableData.markPageLoadStarted(System.currentTimeMillis());
                InterfaceC72640c0 rumTrackerProvider = LXSearchResultsViewModel.this.getLxDependencySource().getRumTrackerProvider();
                ScreenId screenId = ScreenId.ACTIVITIES_SRP;
                rumTrackerProvider.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), LXResultsKeyComponentsKt.lxResultsComponentIds(), null, 8, null));
            }
        });
        c78332bM246056c15.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXSearchResultsViewModel.this.getAreResultAvailableStream().onNext(Boolean.FALSE);
                LXSearchResultsViewModel.this.getResetAdapterItems().onNext(Unit.f159932a);
                LXSearchResultsViewModel.this.getLxResultsAdapterStream().onNext(LXSearchResultsViewModel.this.createDummyListForAnimation());
            }
        });
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = new Pair(null, null);
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c21.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary) {
                AndroidActivityResultsActivitySearchQuery.ResolvedRegion resolvedRegion;
                AndroidActivityResultsActivitySearchQuery.ResolvedRegion resolvedRegion2;
                Ref.ObjectRef<Pair<String, String>> objectRef2 = objectRef;
                String fullRegionName = null;
                String regionId = (searchSummary == null || (resolvedRegion2 = searchSummary.getResolvedRegion()) == null) ? null : resolvedRegion2.getRegionId();
                if (searchSummary != null && (resolvedRegion = searchSummary.getResolvedRegion()) != null) {
                    fullRegionName = resolvedRegion.getFullRegionName();
                }
                objectRef2.f160328d = (T) new Pair(regionId, fullRegionName);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe2 = c78332bM246056c8.withLatestFrom(c78332bM246056c2, (InterfaceC88513c<? super String, ? super U, ? extends R>) new InterfaceC88513c() { // from class: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel.4

            /* compiled from: LXSearchResultsViewModel.kt */
            @Metadata(m122959d1 = {"\u0000\u001b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001b\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\b\u001a\n \u0004*\u0004\u0018\u00010\t0\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"com/expedia/lx/searchresults/viewmodel/LXSearchResultsViewModel$4$1", "", "searchParams", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "kotlin.jvm.PlatformType", "getSearchParams", "()Lcom/expedia/bookings/data/lx/LxSearchParams;", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "activity", "", "getActivity", "()Ljava/lang/String;", "Ljava/lang/String;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel$4$1, reason: invalid class name */
            public static final class AnonymousClass1 {
                private final String activity;
                private final LxSearchParams searchParams;

                public AnonymousClass1(LxSearchParams lxSearchParams, String str) {
                    this.searchParams = lxSearchParams;
                    this.activity = str;
                }

                public final String getActivity() {
                    return this.activity;
                }

                public final LxSearchParams getSearchParams() {
                    return this.searchParams;
                }
            }

            @Override // zs3.InterfaceC88513c
            public final AnonymousClass1 apply(String str, LxSearchParams lxSearchParams) {
                return new AnonymousClass1(lxSearchParams, str);
            }
        }).subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel.5
            @Override // zs3.InterfaceC88517g
            public final void accept(C163414.AnonymousClass1 it) {
                AbstractC46506w0<CoordinatesInput> abstractC46506w0M149172a;
                CoordinatesInput coordinatesInputM146515a;
                AbstractC46506w0<CoordinatesInput> abstractC46506w0M149172a2;
                CoordinatesInput coordinatesInputM146515a2;
                AbstractC46506w0<String> abstractC46506w0M149176e;
                AbstractC46506w0<String> abstractC46506w0M149175d;
                Intrinsics.checkNotNullParameter(it, "it");
                ActivityDestinationInput activityDestinationInput = it.getSearchParams().getActivityDestinationInput();
                Double dValueOf = null;
                if (!TnLEvaluator.DefaultImpls.isVariant$default(LXSearchResultsViewModel.this.getLxDependencySource().getTnLEvaluator(), TnLMVTValue.LX_RECOMMENDATION_CAROUSAL_IN_PDP, false, 2, null)) {
                    objectRef.f160328d = (T) new Pair((activityDestinationInput == null || (abstractC46506w0M149175d = activityDestinationInput.m149175d()) == null) ? null : abstractC46506w0M149175d.m146515a(), (activityDestinationInput == null || (abstractC46506w0M149176e = activityDestinationInput.m149176e()) == null) ? null : abstractC46506w0M149176e.m146515a());
                }
                String activity = it.getActivity();
                Intrinsics.checkNotNullExpressionValue(activity, "<get-activity>(...)");
                boolean shopWithPoints = it.getSearchParams().getShopWithPoints();
                String strM122970e = objectRef.f160328d.m122970e();
                String strM122971f = objectRef.f160328d.m122971f();
                ActivityDestinationInput activityDestinationInput2 = it.getSearchParams().getActivityDestinationInput();
                Double dValueOf2 = (activityDestinationInput2 == null || (abstractC46506w0M149172a2 = activityDestinationInput2.m149172a()) == null || (coordinatesInputM146515a2 = abstractC46506w0M149172a2.m146515a()) == null) ? null : Double.valueOf(coordinatesInputM146515a2.getLatitude());
                ActivityDestinationInput activityDestinationInput3 = it.getSearchParams().getActivityDestinationInput();
                if (activityDestinationInput3 != null && (abstractC46506w0M149172a = activityDestinationInput3.m149172a()) != null && (coordinatesInputM146515a = abstractC46506w0M149172a.m146515a()) != null) {
                    dValueOf = Double.valueOf(coordinatesInputM146515a.getLongitude());
                }
                LXSearchResultsViewModel.this.getShowInfositeStream().onNext(new LXInfositeParcelableParams(activity, shopWithPoints, strM122970e, strM122971f, dValueOf2, dValueOf, it.getSearchParams().getActivityStartDate(), it.getSearchParams().getActivityEndDate()));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, c83961b);
        c83961b.mo25118a(c78332bM246056c10.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel.6
            @Override // zs3.InterfaceC88517g
            public final void accept(ActivityMessagingCard.ClickAction clickAction) {
                if (clickAction.getActivitySelectionClickAction() == null) {
                    if (clickAction.getActivityPopupClickAction() != null) {
                        LXSearchResultsViewModel.this.getHandlePopupAction().onNext(clickAction);
                    }
                } else {
                    ActivityMessagingCard.Analytics analytics = clickAction.getAnalytics();
                    ActivityAnalytics activityAnalytics = analytics != null ? analytics.getActivityAnalytics() : null;
                    LXSearchResultsViewModel.this.getQuickFilterClicked().onNext(clickAction);
                    if (activityAnalytics != null) {
                        LXSearchResultsViewModel.this.getLxDependencySource().getLxResultsTracking().trackLinkQuickFilter(new FilterAnalytics(activityAnalytics.getLinkName(), activityAnalytics.getReferrerId()));
                    }
                }
            }
        }));
        c78332bM246056c3.withLatestFrom(c78332bM246056c2, new InterfaceC88513c() { // from class: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel.7
            @Override // zs3.InterfaceC88513c
            public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) {
                apply((AndroidActivityResultsActivitySearchQuery.ActivitySearch) obj, (LxSearchParams) obj2);
                return Unit.f159932a;
            }

            public final void apply(AndroidActivityResultsActivitySearchQuery.ActivitySearch activitySearch, LxSearchParams lxSearchParams) {
                AndroidActivityResultsActivitySearchQuery.Pagination pagination;
                Integer startingIndex;
                AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary = activitySearch.getSearchSummary();
                if (searchSummary != null) {
                    List<AndroidActivityResultsActivitySearchQuery.ActivityGroup> listM164097a = activitySearch.m164097a();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listM164097a) {
                        if (((AndroidActivityResultsActivitySearchQuery.ActivityGroup) obj).getAction() != null) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        LXSearchResultsViewModel.this.setPageNumber(-1);
                    } else {
                        AndroidActivityResultsActivitySearchQuery.Action action = ((AndroidActivityResultsActivitySearchQuery.ActivityGroup) arrayList.get(0)).getAction();
                        if (action != null && (pagination = action.getPagination()) != null && (startingIndex = pagination.getStartingIndex()) != null) {
                            LXSearchResultsViewModel.this.setPageNumber(startingIndex.intValue());
                        }
                    }
                    LXSearchResultsViewModel.this.activitySize = searchSummary.getActivitySize();
                    LXSearchResultsViewModel.this.searchSummaryStream.onNext(searchSummary);
                    C78332b c78332b = LXSearchResultsViewModel.this.activityTiles;
                    Intrinsics.m123812g(activitySearch);
                    c78332b.onNext(LXGraphQLExtensionsKt.toActivityTiles(activitySearch));
                    LXSearchResultsViewModel.this.activityGroup.onNext(activitySearch.m164097a());
                    LXSearchResultsViewModel.this.getLxDependencySource().getLxResultsMapper().searchResponse(activitySearch);
                    LXSearchResultsViewModel.this.getCurrentRegionStream().onNext(searchSummary);
                    LXSearchResultsViewModel lXSearchResultsViewModel = LXSearchResultsViewModel.this;
                    Intrinsics.m123812g(lxSearchParams);
                    lXSearchResultsViewModel.saveSearchData(searchSummary, lxSearchParams);
                }
            }
        }).subscribe();
        InterfaceC83962c interfaceC83962cSubscribe3 = c78332bM246056c23.withLatestFrom(c78332bM246056c2, c78332bM246056c24, c78332bM246056c16, c78332bM246056c17, new InterfaceC88520j() { // from class: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel.8

            /* compiled from: LXSearchResultsViewModel.kt */
            @Metadata(m122959d1 = {"\u0000-\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001f\u0010\t\u001a\n \u0003*\u0004\u0018\u00010\b0\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR+\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u000e \u0003*\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"com/expedia/lx/searchresults/viewmodel/LXSearchResultsViewModel$8$1", "", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "kotlin.jvm.PlatformType", "searchParams", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "getSearchParams", "()Lcom/expedia/bookings/data/lx/LxSearchParams;", "Lmf/d$l;", "searchSummary", "Lmf/d$l;", "getSearchSummary", "()Lmf/d$l;", "", "Lmf/d$c;", "resultCards", "Ljava/util/List;", "getResultCards", "()Ljava/util/List;", "Lcom/expedia/lx/common/SuggestionLocation;", "currentLocationSuggestion", "Lcom/expedia/lx/common/SuggestionLocation;", "getCurrentLocationSuggestion", "()Lcom/expedia/lx/common/SuggestionLocation;", "selectedLocationSuggestion", "getSelectedLocationSuggestion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel$8$1, reason: invalid class name */
            public static final class AnonymousClass1 {
                private final SuggestionLocation currentLocationSuggestion;
                private final List<AndroidActivityResultsActivitySearchQuery.ActivityGroup> resultCards;
                private final LxSearchParams searchParams;
                private final AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary;
                private final SuggestionLocation selectedLocationSuggestion;

                public AnonymousClass1(LxSearchParams lxSearchParams, AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary, List<AndroidActivityResultsActivitySearchQuery.ActivityGroup> list, Optional<SuggestionLocation> optional, Optional<SuggestionLocation> optional2) {
                    this.searchParams = lxSearchParams;
                    this.searchSummary = searchSummary;
                    this.resultCards = list;
                    this.currentLocationSuggestion = optional.getValue();
                    this.selectedLocationSuggestion = optional2.getValue();
                }

                public final SuggestionLocation getCurrentLocationSuggestion() {
                    return this.currentLocationSuggestion;
                }

                public final List<AndroidActivityResultsActivitySearchQuery.ActivityGroup> getResultCards() {
                    return this.resultCards;
                }

                public final LxSearchParams getSearchParams() {
                    return this.searchParams;
                }

                public final AndroidActivityResultsActivitySearchQuery.SearchSummary getSearchSummary() {
                    return this.searchSummary;
                }

                public final SuggestionLocation getSelectedLocationSuggestion() {
                    return this.selectedLocationSuggestion;
                }
            }

            @Override // zs3.InterfaceC88520j
            public final AnonymousClass1 apply(List<AndroidActivityResultsActivitySearchQuery.ActivityGroup> list, LxSearchParams lxSearchParams, AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary, Optional<SuggestionLocation> optional, Optional<SuggestionLocation> optional2) {
                return new AnonymousClass1(lxSearchParams, searchSummary, list, optional, optional2);
            }
        }).observeOn(C76443a.m239497a()).map(new InterfaceC88525o() { // from class: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel.9
            @Override // zs3.InterfaceC88525o
            public final ResultsInfo apply(C163458.AnonymousClass1 it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LXSearchResultsViewModel lXSearchResultsViewModel = LXSearchResultsViewModel.this;
                LxSearchParams searchParams = it.getSearchParams();
                Intrinsics.checkNotNullExpressionValue(searchParams, "<get-searchParams>(...)");
                SearchParamsInfo searchParamsInfoPrepareSearchParamsInfo = lXSearchResultsViewModel.prepareSearchParamsInfo(searchParams, it.getSearchSummary().getResolvedRegion());
                Pair<LocationType, LatLng> sourceLocation = LXUtils.INSTANCE.getSourceLocation(it.getCurrentLocationSuggestion(), it.getSelectedLocationSuggestion(), searchParamsInfoPrepareSearchParamsInfo.getGaiaId(), searchParamsInfoPrepareSearchParamsInfo.getActivityStartDate(), searchParamsInfoPrepareSearchParamsInfo.getActivityEndDate(), LXSearchResultsViewModel.this.getHotelItin());
                LXHelperSource lXHelperSource = LXSearchResultsViewModel.this.lxHelper;
                List<AndroidActivityResultsActivitySearchQuery.ActivityGroup> resultCards = it.getResultCards();
                Intrinsics.checkNotNullExpressionValue(resultCards, "<get-resultCards>(...)");
                List<LXSearchResultCard> distanceToNearestRedemptionPoint = lXHelperSource.setDistanceToNearestRedemptionPoint(resultCards, sourceLocation);
                LxSearchParams searchParams2 = it.getSearchParams();
                Intrinsics.checkNotNullExpressionValue(searchParams2, "<get-searchParams>(...)");
                AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary = it.getSearchSummary();
                Intrinsics.checkNotNullExpressionValue(searchSummary, "<get-searchSummary>(...)");
                return new ResultsInfo(distanceToNearestRedemptionPoint, searchParams2, searchSummary);
            }
        }).observeOn(C78305b.m245982b()).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel.10
            @Override // zs3.InterfaceC88517g
            public final void accept(ResultsInfo resultsInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(resultsInfo, "resultsInfo");
                if (LXSearchResultsViewModel.this.getLxDependencySource().getLxState().searchParams.isFirstPage() && !LXSearchResultsViewModel.this.getLxResultsRecyclerAdapterViewModel().getAdapterItems().isEmpty()) {
                    LXSearchResultsViewModel.this.getResetAdapterItems().onNext(Unit.f159932a);
                }
                LXSearchResultsViewModel.this.getResultsInfoStream().onNext(resultsInfo);
                LXSearchResultsViewModel.this.createLXResultsList(resultsInfo);
                List<LXSearchResultCard> resultCards = resultsInfo.getResultCards();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = resultCards.iterator();
                while (it.hasNext()) {
                    C41068k.m123544E(arrayList, ((LXSearchResultCard) it.next()).getCard().m164094b());
                }
                LXSearchResultsViewModel.this.getAreResultAvailableStream().onNext(Boolean.valueOf((arrayList.isEmpty() && resultsInfo.getLxSearchParams().isFirstPage()) ? false : true));
                LXSearchResultsViewModel.this.getShowModifySearchVisibilityStream().onNext(Unit.f159932a);
                LXSearchResultsViewModel.this.pageUsableData.markAllViewsLoaded(System.currentTimeMillis());
                Long loadTimeInMillis = LXSearchResultsViewModel.this.pageUsableData.getLoadTimeInMillis();
                if (loadTimeInMillis != null) {
                    LXSearchResultsViewModel lXSearchResultsViewModel = LXSearchResultsViewModel.this;
                    long jLongValue = loadTimeInMillis.longValue();
                    RemoteLogger remoteLogger = lXSearchResultsViewModel.getLxDependencySource().getRemoteLogger();
                    Log.Level level = Log.Level.INFO;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("PUT", String.valueOf(jLongValue));
                    jSONObject.put("pageName", PageUsableDataConstants.LX_SEARCH);
                    remoteLogger.log(level, PageUsableDataConstants.LX_SEARCH, jSONObject);
                }
                LXSearchResultsViewModel.this.getLxDependencySource().getRumTrackerProvider().trackEvent(new ViewUsable(ScreenId.ACTIVITIES_SRP.getId(), null, 2, null));
                LXSearchResultsViewModel.this.trackAppLXSearch(resultsInfo);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, c83961b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<LXAdapterItem> createDummyListForAnimation() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LXAdapterItem.Header(null, null, null, null, false, null, 16, null));
        for (int i14 = 0; i14 < 5; i14++) {
            arrayList.add(new LXAdapterItem.Loading());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createLXResultsList(final ResultsInfo resultsInfo) {
        AbstractC80849q.just(resultsInfo.getResultCards()).subscribeOn(C76443a.m239497a()).map(new InterfaceC88525o() { // from class: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel.createLXResultsList.1
            @Override // zs3.InterfaceC88525o
            public final Pair<List<LXAdapterItem>, Integer> apply(List<LXSearchResultCard> resultCards) {
                ActivityAssortedComponentsTile.SortDisclaimer sortDisclaimer;
                TripsSaveItem tripsSaveItem;
                SDUITripsSaveItem sDUITripsSaveItem;
                EgdsHeading egdsHeading;
                Intrinsics.checkNotNullParameter(resultCards, "resultCards");
                ArrayList arrayList = new ArrayList();
                LXSearchResultsViewModel lXSearchResultsViewModel = this;
                Integer num = null;
                ActivityAssortedComponentsTile.SortDisclaimer sortDisclaimer2 = null;
                for (LXSearchResultCard lXSearchResultCard : resultCards) {
                    AndroidActivityResultsActivitySearchQuery.ActivityGroup card = lXSearchResultCard.getCard();
                    AndroidActivityResultsActivitySearchQuery.Heading heading = card.getHeading();
                    String text = (heading == null || (egdsHeading = heading.getEgdsHeading()) == null) ? null : egdsHeading.getText();
                    if (text != null && text.length() != 0 && text != null) {
                        arrayList.add(lXSearchResultsViewModel.getNoResultHeadingCard(text));
                    }
                    for (AndroidActivityResultsActivitySearchQuery.ActivityTile activityTile : card.m164094b()) {
                        Activity activity = activityTile.getActivity();
                        if (activity != null) {
                            LXDistanceInfo distanceInfo = lXSearchResultCard.getDistanceInfo();
                            Activity.SaveItem saveItem = activity.getSaveItem();
                            arrayList.add(new LXAdapterItem.ActivityItemBEX(activity, distanceInfo, (saveItem == null || (tripsSaveItem = saveItem.getTripsSaveItem()) == null || (sDUITripsSaveItem = SaveTripItemGraphQLExtensionsKt.toSDUITripsSaveItem(tripsSaveItem)) == null) ? null : SaveTripItemKt.toTripsSaveItemVM$default(sDUITripsSaveItem, mt0.f195965g, null, 2, null)));
                        }
                        ActivityMessagingCard activityMessagingCard = activityTile.getActivityMessagingCard();
                        if (activityMessagingCard != null && lXSearchResultsViewModel.isMessagingCard(activityMessagingCard)) {
                            arrayList.add(lXSearchResultsViewModel.getMessagingCard(activityMessagingCard));
                        }
                        ActivityAssortedComponentsTile activityAssortedComponentsTile = activityTile.getActivityAssortedComponentsTile();
                        if (activityAssortedComponentsTile != null && (sortDisclaimer = activityAssortedComponentsTile.getSortDisclaimer()) != null) {
                            sortDisclaimer2 = sortDisclaimer;
                        }
                    }
                }
                if (resultsInfo.getLxSearchParams().isFirstPage()) {
                    arrayList.add(0, this.getHeader(resultsInfo, sortDisclaimer2 != null ? SortDisclaimerKt.toSortDisclaimer(sortDisclaimer2) : null));
                    Integer numValueOf = resultsInfo.getLxSearchParams().isFilteredResponse() ? Integer.valueOf(resultsInfo.getSearchSummary().getActivitySize()) : null;
                    if (TnLEvaluator.DefaultImpls.isVariant$default(this.getLxDependencySource().getTnLEvaluator(), TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
                        arrayList.add(1, LXAdapterItem.OneKey.INSTANCE);
                    }
                    num = numValueOf;
                }
                return new Pair<>(arrayList, num);
            }
        }).observeOn(C78305b.m245982b()).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel.createLXResultsList.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<? extends List<LXAdapterItem>, Integer> pair) {
                Intrinsics.checkNotNullParameter(pair, "<destruct>");
                List<LXAdapterItem> listM122967a = pair.m122967a();
                Integer numM122968b = pair.m122968b();
                LXSearchResultsViewModel.this.getLxResultsAdapterStream().onNext(listM122967a);
                if (numM122968b != null) {
                    LXSearchResultsViewModel.this.getAnnounceNumberFilteredResultsStream().onNext(Integer.valueOf(numM122968b.intValue()));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LXAdapterItem getHeader(ResultsInfo resultsInfo, SortDisclaimer sortDisclaimer) {
        AndroidActivityResultsActivitySearchQuery.Banner banner;
        List<AndroidActivityResultsActivitySearchQuery.Banner> listM164091a;
        Object next;
        AndroidActivityResultsActivitySearchQuery.AboveTheFold aboveTheFold = resultsInfo.getSearchSummary().getAboveTheFold();
        if (aboveTheFold == null || (listM164091a = aboveTheFold.m164091a()) == null) {
            banner = null;
        } else {
            Iterator<T> it = listM164091a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((AndroidActivityResultsActivitySearchQuery.Banner) next).getType() == EnumC48730k0.f194039i) {
                    break;
                }
            }
            banner = (AndroidActivityResultsActivitySearchQuery.Banner) next;
        }
        return new LXAdapterItem.Header(resultsInfo.getLxSearchParams().getSearchType(), Integer.valueOf(this.activitySize), banner != null ? banner.getTitle() : null, banner != null ? banner.getSubtitle() : null, true, sortDisclaimer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HotelItin getHotelItin() {
        return (HotelItin) this.hotelItin.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LXAdapterItem.MessagingCard getMessagingCard(ActivityMessagingCard message) {
        ActivityMessagingCard.First first;
        ActivityMessagingCard.First first2;
        ActivityMessagingCard.Icon icon = message.getIcon();
        ActivityMessagingCard.ClickAction clickAction = null;
        String id4 = icon != null ? icon.getId() : null;
        ActivityMessagingCard.Title title = message.getTitle();
        String text = title != null ? title.getText() : null;
        ActivityMessagingCard.Subtitle subtitle = message.getSubtitle();
        String text2 = subtitle != null ? subtitle.getText() : null;
        ActivityMessagingCard.Action action = message.getAction();
        String text3 = (action == null || (first2 = action.getFirst()) == null) ? null : first2.getText();
        ActivityMessagingCard.Action action2 = message.getAction();
        if (action2 != null && (first = action2.getFirst()) != null) {
            clickAction = first.getClickAction();
        }
        return new LXAdapterItem.MessagingCard(id4, text, text2, text3, clickAction, message.getType(), message.getAnalytics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LXAdapterItem.NoResultHeadingCard getNoResultHeadingCard(String heading) {
        return new LXAdapterItem.NoResultHeadingCard(heading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HotelItin hotelItin_delegate$lambda$2(LXSearchResultsViewModel lXSearchResultsViewModel) {
        List<Itin> itinList = lXSearchResultsViewModel.lxDependencySource.getJsonUtilProvider().getItinList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : itinList) {
            if (lXSearchResultsViewModel.itinFilters.getUpcomingAndCurrent().invoke((Itin) obj, lXSearchResultsViewModel.dateTimeSource).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return LXUtils.INSTANCE.getHotelItin(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isMessagingCard(ActivityMessagingCard message) {
        ActivityMessagingCard.First first;
        if (message.getAction() == null) {
            return true;
        }
        ActivityMessagingCard.Action action = message.getAction();
        return ((action == null || (first = action.getFirst()) == null) ? null : first.getClickAction()) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXCompactCardViewModel lxCompactCardViewModel_delegate$lambda$3() {
        return new LXCompactCardViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXResultsRecyclerAdapterViewModel lxResultsRecyclerAdapterViewModel_delegate$lambda$0(LXSearchResultsViewModel lXSearchResultsViewModel) {
        return new LXResultsRecyclerAdapterViewModel(lXSearchResultsViewModel.lxDependencySource, lXSearchResultsViewModel.selectedActivityIdStream, lXSearchResultsViewModel.lxHelper, lXSearchResultsViewModel.primaryButtonClicked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveSearchData(AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary, LxSearchParams params) {
        AbstractC46506w0<String> abstractC46506w0M149176e;
        AbstractC46506w0<String> abstractC46506w0M149175d;
        if (params.getSearchType() != SearchType.EXPLICIT_SEARCH || params.getHasDefaultData()) {
            return;
        }
        AndroidActivityResultsActivitySearchQuery.ResolvedRegion resolvedRegion = searchSummary.getResolvedRegion();
        ActivityDestinationInput activityDestinationInput = params.getActivityDestinationInput();
        String strM146515a = (activityDestinationInput == null || (abstractC46506w0M149175d = activityDestinationInput.m149175d()) == null) ? null : abstractC46506w0M149175d.m146515a();
        String str = "";
        if (strM146515a == null || StringsKt.m130339n0(strM146515a)) {
            strM146515a = resolvedRegion != null ? resolvedRegion.getRegionId() : "";
        }
        AndroidActivityResultsActivitySearchQuery.ResolvedRegion resolvedRegion2 = searchSummary.getResolvedRegion();
        String regionName = resolvedRegion2 != null ? resolvedRegion2.getRegionName() : null;
        ActivityDestinationInput activityDestinationInput2 = params.getActivityDestinationInput();
        String strM146515a2 = (activityDestinationInput2 == null || (abstractC46506w0M149176e = activityDestinationInput2.m149176e()) == null) ? null : abstractC46506w0M149176e.m146515a();
        if (strM146515a2 != null && !StringsKt.m130339n0(strM146515a2)) {
            str = strM146515a2;
        } else if (regionName != null) {
            str = regionName;
        }
        LXSearchDataSource.DefaultImpls.saveSearchData$default(this.lxSearchDataManager, new LXSearchData(params.getActivityStartDate(), params.getActivityEndDate(), strM146515a, str), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateOneKeyState$lambda$4(LXSearchResultsViewModel lXSearchResultsViewModel) {
        if (lXSearchResultsViewModel.oneKeyState.getValue() instanceof AbstractC76863d.Loading) {
            lXSearchResultsViewModel._oneKeyState.mo25601h(new AbstractC76863d.Error(null, new Exception("Timeout"), null, null, C41077t.m123590j(), 12, null));
        }
    }

    public final void compactCardClearFilter(@NotNull ActivityMessageTile.ClickAction action) {
        String str;
        String linkName;
        ActivityAnalytics activityAnalytics;
        String referrerId;
        ActivityAnalytics activityAnalytics2;
        Intrinsics.checkNotNullParameter(action, "action");
        C78332b<ActivityMessagingCard.ClickAction> c78332b = this.primaryButtonClicked;
        String str2 = action.get__typename();
        ActivityMessageTile.Analytics analytics = action.getAnalytics();
        String str3 = "";
        if (analytics == null || (str = analytics.get__typename()) == null) {
            str = "";
        }
        ActivityMessageTile.Analytics analytics2 = action.getAnalytics();
        if (analytics2 == null || (activityAnalytics2 = analytics2.getActivityAnalytics()) == null || (linkName = activityAnalytics2.getLinkName()) == null) {
            linkName = "";
        }
        ActivityMessageTile.Analytics analytics3 = action.getAnalytics();
        if (analytics3 != null && (activityAnalytics = analytics3.getActivityAnalytics()) != null && (referrerId = activityAnalytics.getReferrerId()) != null) {
            str3 = referrerId;
        }
        c78332b.onNext(new ActivityMessagingCard.ClickAction(str2, new ActivityMessagingCard.Analytics(str, new ActivityAnalytics(linkName, str3)), null, action.getActivitySelectionClickAction()));
    }

    @NotNull
    public final C78332b<Activity> getActivityLocationStream() {
        return this.activityLocationStream;
    }

    @NotNull
    public final C78332b<Integer> getAnnounceNumberFilteredResultsStream() {
        return this.announceNumberFilteredResultsStream;
    }

    @NotNull
    public final C78332b<Boolean> getAreResultAvailableStream() {
        return this.areResultAvailableStream;
    }

    @NotNull
    public final C78332b<Optional<SuggestionLocation>> getCurrentLocationSuggestionStream() {
        return this.currentLocationSuggestionStream;
    }

    @NotNull
    public final C78332b<AndroidActivityResultsActivitySearchQuery.SearchSummary> getCurrentRegionStream() {
        return this.currentRegionStream;
    }

    @NotNull
    public final C78332b<Integer> getHandlePaginationError() {
        return this.handlePaginationError;
    }

    @NotNull
    public final C78332b<ActivityMessagingCard.ClickAction> getHandlePopupAction() {
        return this.handlePopupAction;
    }

    @NotNull
    public final LXCompactCardViewModel getLxCompactCardViewModel() {
        return (LXCompactCardViewModel) this.lxCompactCardViewModel.getValue();
    }

    @NotNull
    public final LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @NotNull
    public final C78332b<List<LXAdapterItem>> getLxResultsAdapterStream() {
        return this.lxResultsAdapterStream;
    }

    @NotNull
    public final LXResultsRecyclerAdapterViewModel getLxResultsRecyclerAdapterViewModel() {
        return (LXResultsRecyclerAdapterViewModel) this.lxResultsRecyclerAdapterViewModel.getValue();
    }

    @NotNull
    public final C78332b<LxSearchParams> getLxSearchParamsStream() {
        return this.lxSearchParamsStream;
    }

    @NotNull
    public final C78332b<AndroidActivityResultsActivitySearchQuery.ActivitySearch> getMapResponseStream() {
        return this.mapResponseStream;
    }

    public final int getNumberOfPages() {
        return (int) Math.ceil(this.activitySize / 50);
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> getOneKeyState() {
        return this.oneKeyState;
    }

    public final int getPageNumber() {
        return this.pageNumber;
    }

    @NotNull
    public final C78332b<Unit> getPageUsableTimeStartedStream() {
        return this.pageUsableTimeStartedStream;
    }

    @NotNull
    public final C78332b<ActivityMessagingCard.ClickAction> getPrimaryButtonClicked() {
        return this.primaryButtonClicked;
    }

    @NotNull
    public final C78332b<ActivityMessagingCard.ClickAction> getQuickFilterClicked() {
        return this.quickFilterClicked;
    }

    @NotNull
    public final C78332b<Unit> getResetAdapterItems() {
        return this.resetAdapterItems;
    }

    @NotNull
    public final C78332b<ResultsInfo> getResultsInfoStream() {
        return this.resultsInfoStream;
    }

    @NotNull
    public final C78332b<AndroidActivityResultsActivitySearchQuery.ActivitySearch> getSearchResponseStream() {
        return this.searchResponseStream;
    }

    @NotNull
    public final C78332b<String> getSelectedActivityIdStream() {
        return this.selectedActivityIdStream;
    }

    @NotNull
    public final C78332b<Optional<SuggestionLocation>> getSelectedLocationSuggestionStream() {
        return this.selectedLocationSuggestionStream;
    }

    @NotNull
    public final C78332b<LXInfositeParcelableParams> getShowInfositeStream() {
        return this.showInfositeStream;
    }

    @NotNull
    public final C78332b<Unit> getShowLoadingStream() {
        return this.showLoadingStream;
    }

    @NotNull
    public final C78332b<Unit> getShowModifySearchVisibilityStream() {
        return this.showModifySearchVisibilityStream;
    }

    @NotNull
    public final TripsNavUtils getTripsNavUtils() {
        return this.tripsNavUtils;
    }

    @NotNull
    public final TripsNavigationEventProducer getTripsNavigationEventProducer() {
        return this.tripsNavigationEventProducer;
    }

    @NotNull
    public final TripsViewDataHandler getTripsViewDataHandler() {
        return this.tripsViewDataHandler;
    }

    /* renamed from: isOneKeySRPEnabled, reason: from getter */
    public final boolean getIsOneKeySRPEnabled() {
        return this.isOneKeySRPEnabled;
    }

    public final void onDestroy() {
        this.compositeDisposable.dispose();
    }

    @NotNull
    public final SearchParamsInfo prepareSearchParamsInfo(@NotNull LxSearchParams searchParams, AndroidActivityResultsActivitySearchQuery.ResolvedRegion resolvedRegion) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        return LXUtils.INSTANCE.prepareSearchParamsInfo(searchParams, this.lxDependencySource.getFetchResources(), this.lxDependencySource.getDestinationInputHelper().buildDestinationInput(new DestinationData(null, null, resolvedRegion != null ? resolvedRegion.getFullRegionName() : null, resolvedRegion != null ? resolvedRegion.getRegionId() : null, 3, null)));
    }

    public final void setHandlePopupAction(@NotNull C78332b<ActivityMessagingCard.ClickAction> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.handlePopupAction = c78332b;
    }

    public final void setPageNumber(int i14) {
        this.pageNumber = i14;
    }

    public final boolean shouldShowLXSRPSlimCard() {
        return this.lxDependencySource.getTnLEvaluator().isVariant(TnLMVTValue.LX_SRP_SLIM_CARD, true);
    }

    public final boolean shouldShowMapAndFiltersInSRP() {
        return this.lxDependencySource.getTnLEvaluator().isVariant(TnLMVTValue.LX_ADD_MAP_IN_SRP, true);
    }

    public final boolean shouldShowPDPSharedUIMigrationVariantEGTnL() {
        return this.lxDependencySource.getTnLEvaluator().isVariant(TnLMVTValue.LX_PDP_SHARED_UI_MIGRATION, true);
    }

    public final void trackAppLXSearch(@NotNull ResultsInfo resultsInfo) {
        List<AndroidActivityResultsActivitySearchQuery.Banner> listM164091a;
        AndroidActivityResultsActivitySearchQuery.Banner banner;
        Intrinsics.checkNotNullParameter(resultsInfo, "resultsInfo");
        LXResultsTrackingSource lxResultsTracking = this.lxDependencySource.getLxResultsTracking();
        LXHelperSource lXHelperSource = this.lxHelper;
        LxSearchParams lxSearchParams = resultsInfo.getLxSearchParams();
        List<LXSearchResultCard> resultCards = resultsInfo.getResultCards();
        PageUsableData pageUsableData = this.pageUsableData;
        ABTestEvaluator abTestEvaluator = this.lxDependencySource.getAbTestEvaluator();
        AndroidActivityResultsActivitySearchQuery.AboveTheFold aboveTheFold = resultsInfo.getSearchSummary().getAboveTheFold();
        lxResultsTracking.trackLXSearch(lXHelperSource, lxSearchParams, resultCards, pageUsableData, abTestEvaluator, ((aboveTheFold == null || (listM164091a = aboveTheFold.m164091a()) == null || (banner = (AndroidActivityResultsActivitySearchQuery.Banner) CollectionsKt.firstOrNull(listM164091a)) == null) ? null : banner.getTitle()) != null);
    }

    public final void updateOneKeyState() {
        LXOneKeyLoyaltyDataSource oneKeyDataSource = this.lxDependencySource.getOneKeyDataSource();
        zl2 zl2Var = zl2.f207722r;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        LxSearchParams lxSearchParams = this.lxDependencySource.getLxState().searchParams;
        oneKeyDataSource.oneKeyBanner(zl2Var, companion.m146518b(Boolean.valueOf(lxSearchParams != null ? lxSearchParams.getShopWithPoints() : true))).doOnComplete(new InterfaceC88511a() { // from class: com.expedia.lx.searchresults.viewmodel.i
            @Override // zs3.InterfaceC88511a
            public final void run() {
                LXSearchResultsViewModel.updateOneKeyState$lambda$4(this.f53373d);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.viewmodel.LXSearchResultsViewModel.updateOneKeyState.2
            @Override // zs3.InterfaceC88517g
            public final void accept(AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LXSearchResultsViewModel.this._oneKeyState.mo25601h(it);
            }
        });
    }

    public /* synthetic */ LXSearchResultsViewModel(LXDependencySource lXDependencySource, LXSearchDataSource lXSearchDataSource, LXHelperSource lXHelperSource, TripsViewDataHandler tripsViewDataHandler, TripsNavigationEventProducer tripsNavigationEventProducer, TripsNavUtils tripsNavUtils, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(lXDependencySource, (i14 & 2) != 0 ? new LXSearchDataProvider(lXDependencySource.getFetchResources(), lXDependencySource.getJsonUtilProvider(), lXDependencySource.getStringSource(), lXDependencySource.getItinFilters(), lXDependencySource.getDateTimeSource(), null, 32, null) : lXSearchDataSource, (i14 & 4) != 0 ? new LXHelperProvider(lXDependencySource.getStringSource()) : lXHelperSource, tripsViewDataHandler, tripsNavigationEventProducer, tripsNavUtils);
    }
}
