package com.expedia.cars.search;

import android.content.Context;
import android.view.View;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4135s0;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.appsflyer.AdRevenueScheme;
import com.expedia.analytics.legacy.uisprime.UISConstants;
import com.expedia.bookings.androidcommon.calendar.CalendarViewModel;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.sponsoredcontent.MeSoRumUtilsKt;
import com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.cars.RecentSearchInfo;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.InvokeStatus;
import com.expedia.cars.C13193R;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.analytics.LinkName;
import com.expedia.cars.analytics.RefererId;
import com.expedia.cars.common.BaseComponentsKt;
import com.expedia.cars.common.CarsInteraction;
import com.expedia.cars.components.CarMapView;
import com.expedia.cars.components.oneKey.OneKeyEvents;
import com.expedia.cars.components.oneKey.OneKeyEventsKt;
import com.expedia.cars.data.CarSearchParamsData;
import com.expedia.cars.data.CarSearchParamsDataKt;
import com.expedia.cars.data.search.CarSearchResultsMapperKt;
import com.expedia.cars.data.search.SalesUnlocked;
import com.expedia.cars.domain.CarBRLDataResultsUseCase;
import com.expedia.cars.domain.CarSearchResultsQueryUseCase;
import com.expedia.cars.map.CarMapData;
import com.expedia.cars.map.CarMapSharedViewModel;
import com.expedia.cars.map.SingleTonMapView;
import com.expedia.cars.navigation.ViewType;
import com.expedia.cars.performance.CarSrpKeyComponentsKt;
import com.expedia.cars.search.CarSearchResultsEffect;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.search.CarSearchResultsViewModelImpl;
import com.expedia.cars.search.calendar.CarsCalendarViewModel;
import com.expedia.cars.search.recentSearch.RecentCarSearchRepository;
import com.expedia.cars.search.sponsoredcontent.SponsoredContentLazyFetchData;
import com.expedia.cars.shared.CarResultsActivity;
import com.expedia.cars.shared.CarSearchResultsSharedState;
import com.expedia.cars.shared.CarSearchResultsSharedViewModel;
import com.expedia.cars.telemetry.CarsPageUsableTimeEvent;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import com.expedia.cars.utils.GsonExtensionsKt;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.PageUsableDataConstants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.cars.utils.ShoppingSearchCriteria;
import com.expedia.cars.utils.TimeFormattersKt;
import com.expedia.cars.utils.UserInactivityTracker;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.util.SystemTimeSource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabElement;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kb2.TripsSaveItemVM;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.CustomerNotificationOptionalContextInput;
import md0.CustomerNotificationOptionalContextJourneyCriteriaInput;
import md0.CustomerNotificationOptionalContextJourneyCriteriaLocationInput;
import md0.DateInput;
import md0.DateRangeInput;
import md0.EnumC47048bv;
import md0.PrimaryCarCriteriaInput;
import md0.PrimaryProductShoppingCriteriaInput;
import md0.ProductShoppingCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.SponsoredContentContextInput;
import nq2.EnumC55896a;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p401l7.C43156c;
import p401l7.C43175l0;
import p579rl.C65668f;
import p579rl.CarsSearchResultsQuery;
import p760y0.SnapshotStateMap;
import p813zj.ShoppingMultiSelectionField;
import p813zj.ShoppingSortAndFilterSection;
import p813zj.ShoppingSortAndFilters;
import qr2.C62978d;
import s30.TripsSaveItem;
import s72.UISPrimePageIdentity;
import tj0.ComponentStart;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUnload;
import tj0.ViewUsable;
import tl.CarAction;
import tl.CarAnalytics;
import tl.CarDisclaimerDialog;
import tl.CarSearchLocation;
import tl.CarsDialog;
import tz2.AbstractC74583o;
import uz2.AbstractC76863d;
import w12.EnumC78671a;
import x20.BrandResultsListingCarsAdQuery;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import z20.BrandResultsListingCarsAdFragment;
import z20.SponsoredContentPlacement;
import zs3.InterfaceC88517g;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: CarSearchResultsViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000Ä\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010%\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BË\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J!\u00108\u001a\u0002072\u0006\u00105\u001a\u0002042\b\u00106\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u000204H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u0002072\u0006\u0010<\u001a\u000204H\u0002¢\u0006\u0004\b=\u0010>J0\u0010E\u001a\u0002072\b\u0010@\u001a\u0004\u0018\u00010?2\b\u0010B\u001a\u0004\u0018\u00010A2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010CH\u0082@¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u000207H\u0002¢\u0006\u0004\bG\u0010HJ\u001d\u0010L\u001a\u0002072\f\u0010K\u001a\b\u0012\u0004\u0012\u00020J0IH\u0002¢\u0006\u0004\bL\u0010MJ\u001b\u0010Q\u001a\u000207*\u00020N2\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bQ\u0010RJ(\u0010V\u001a\u0002072\u0017\u0010U\u001a\u0013\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020N0S¢\u0006\u0002\bTH\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u000207H\u0002¢\u0006\u0004\bX\u0010HJ\u000f\u0010Y\u001a\u000207H\u0002¢\u0006\u0004\bY\u0010HJ\u000f\u0010Z\u001a\u000207H\u0002¢\u0006\u0004\bZ\u0010HJ!\u0010_\u001a\u0002072\u0006\u0010\\\u001a\u00020[2\b\u0010^\u001a\u0004\u0018\u00010]H\u0002¢\u0006\u0004\b_\u0010`J\u001f\u0010e\u001a\u0002072\u0006\u0010b\u001a\u00020a2\u0006\u0010d\u001a\u00020cH\u0002¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u000207H\u0002¢\u0006\u0004\bg\u0010HJ\u000f\u0010h\u001a\u000207H\u0002¢\u0006\u0004\bh\u0010HJ\u000f\u0010i\u001a\u000207H\u0002¢\u0006\u0004\bi\u0010HJ\u0017\u0010l\u001a\u0002072\u0006\u0010k\u001a\u00020jH\u0002¢\u0006\u0004\bl\u0010mJ+\u0010t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020n0s0r2\u0006\u0010o\u001a\u00020n2\u0006\u0010q\u001a\u00020pH\u0002¢\u0006\u0004\bt\u0010uJ\u001f\u0010z\u001a\u0002072\u0006\u0010w\u001a\u00020v2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\bz\u0010{J\u0017\u0010}\u001a\u0002072\u0006\u0010k\u001a\u00020|H\u0002¢\u0006\u0004\b}\u0010~J\u001b\u0010\u0081\u0001\u001a\u0002072\u0007\u0010\u0080\u0001\u001a\u00020\u007fH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0011\u0010\u0083\u0001\u001a\u000207H\u0002¢\u0006\u0005\b\u0083\u0001\u0010HJ\u001b\u0010\u0085\u0001\u001a\u0002072\u0007\u0010\u0084\u0001\u001a\u00020AH\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001c\u0010\u0089\u0001\u001a\u0002072\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J'\u0010\u008e\u0001\u001a\u0002072\u0007\u0010\u008b\u0001\u001a\u00020]2\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0012\u0010\u0090\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001d\u0010\u0095\u0001\u001a\u00030\u0094\u00012\b\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u000f\u0010\u0097\u0001\u001a\u000207¢\u0006\u0005\b\u0097\u0001\u0010HJ\u001b\u0010\u0099\u0001\u001a\u00020\u000f2\u0007\u0010\u0098\u0001\u001a\u00020CH\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0012\u0010\u009b\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J#\u0010\u009e\u0001\u001a\u0002072\t\u0010@\u001a\u0005\u0018\u00010\u009d\u00012\u0006\u0010B\u001a\u00020A¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001d\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00012\u0006\u0010y\u001a\u00020xH\u0007¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001b\u0010¤\u0001\u001a\u0002072\u0007\u0010k\u001a\u00030£\u0001H\u0007¢\u0006\u0006\b¤\u0001\u0010¥\u0001J$\u0010ª\u0001\u001a\u0002072\b\u0010§\u0001\u001a\u00030¦\u00012\b\u0010©\u0001\u001a\u00030¨\u0001¢\u0006\u0006\bª\u0001\u0010«\u0001J8\u0010°\u0001\u001a\u0002072\b\u0010<\u001a\u0004\u0018\u0001042\t\u0010¬\u0001\u001a\u0004\u0018\u0001042\b\u0010®\u0001\u001a\u00030\u00ad\u00012\u0007\u0010¯\u0001\u001a\u00020C¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001c\u0010´\u0001\u001a\u0002072\n\u0010³\u0001\u001a\u0005\u0018\u00010²\u0001¢\u0006\u0006\b´\u0001\u0010µ\u0001JZ\u0010¾\u0001\u001a\u0002072\f\b\u0002\u0010·\u0001\u001a\u0005\u0018\u00010¶\u00012\t\u0010¸\u0001\u001a\u0004\u0018\u00010C2\n\u0010¹\u0001\u001a\u0005\u0018\u00010\u008c\u00012\n\u0010º\u0001\u001a\u0005\u0018\u00010\u008c\u00012\f\b\u0002\u0010¼\u0001\u001a\u0005\u0018\u00010»\u00012\t\b\u0002\u0010½\u0001\u001a\u00020C¢\u0006\u0006\b¾\u0001\u0010¿\u0001J\u001b\u0010Á\u0001\u001a\u0002072\t\u0010P\u001a\u0005\u0018\u00010À\u0001¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u0012\u0010Ã\u0001\u001a\u00020AH\u0007¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u0011\u0010Å\u0001\u001a\u000207H\u0014¢\u0006\u0005\bÅ\u0001\u0010HJ\u0013\u0010Ç\u0001\u001a\u00030Æ\u0001H\u0016¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u0013\u0010Ê\u0001\u001a\u00030É\u0001H\u0007¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010Ì\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010Í\u0001R\u001a\u0010\n\u001a\u00020\t8\u0006¢\u0006\u000f\n\u0005\b\n\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010Ñ\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010Ò\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010Ó\u0001R\u0015\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010Ó\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010Ô\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010Õ\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010Ö\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010×\u0001R\u001a\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\u000f\n\u0005\b\u001b\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010\u0091\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010Ú\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010Û\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010Ü\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010Ý\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010Þ\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010ß\u0001R\u0015\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b)\u0010à\u0001R\u0015\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b+\u0010á\u0001R\u001a\u0010-\u001a\u00020,8\u0006¢\u0006\u000f\n\u0005\b-\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001R\u001a\u0010/\u001a\u00020.8\u0006¢\u0006\u000f\n\u0005\b/\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001R\u0015\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b1\u0010è\u0001R'\u0010ê\u0001\u001a\u00030é\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bê\u0001\u0010ë\u0001\u0012\u0005\bî\u0001\u0010H\u001a\u0006\bì\u0001\u0010í\u0001R\u001e\u0010ð\u0001\u001a\t\u0012\u0004\u0012\u00020|0ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R-\u0010ó\u0001\u001a\t\u0012\u0004\u0012\u00020|0ò\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bó\u0001\u0010ô\u0001\u0012\u0005\b÷\u0001\u0010H\u001a\u0006\bõ\u0001\u0010ö\u0001R'\u0010ú\u0001\u001a\n\u0012\u0005\u0012\u00030ù\u00010ø\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bú\u0001\u0010û\u0001\u001a\u0006\bü\u0001\u0010ý\u0001R\u001a\u0010ÿ\u0001\u001a\u0005\u0018\u00010þ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0080\u0002R!\u0010\u0086\u0002\u001a\u00030\u0081\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0082\u0002\u0010\u0083\u0002\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002R=\u0010\u0089\u0002\u001a\u0016\u0012\u0005\u0012\u00030\u008c\u00010\u0087\u0002j\n\u0012\u0005\u0012\u00030\u008c\u0001`\u0088\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0089\u0002\u0010\u008a\u0002\u001a\u0006\b\u008b\u0002\u0010\u008c\u0002\"\u0006\b\u008d\u0002\u0010\u008e\u0002R0\u0010\u008f\u0002\u001a\u0016\u0012\u0005\u0012\u00030\u008c\u00010\u0087\u0002j\n\u0012\u0005\u0012\u00030\u008c\u0001`\u0088\u00028\u0006¢\u0006\u0010\n\u0006\b\u008f\u0002\u0010\u008a\u0002\u001a\u0006\b\u0090\u0002\u0010\u008c\u0002R!\u0010\u0094\u0002\u001a\u00030\u008c\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0091\u0002\u0010\u0083\u0002\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002R\u001e\u0010\u0096\u0002\u001a\t\u0012\u0004\u0012\u00020N0\u0095\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0097\u0002R&\u0010\u0099\u0002\u001a\t\u0012\u0004\u0012\u00020N0\u0098\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0099\u0002\u0010\u009a\u0002\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002R.\u0010\u009f\u0002\u001a\n\u0012\u0005\u0012\u00030\u009e\u00020\u009d\u00028\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u009f\u0002\u0010 \u0002\u0012\u0005\b£\u0002\u0010H\u001a\u0006\b¡\u0002\u0010¢\u0002R,\u0010¦\u0002\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020A\u0012\u0005\u0012\u00030¥\u00020¤\u00020\u0095\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0002\u0010\u0097\u0002R4\u0010§\u0002\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020A\u0012\u0005\u0012\u00030¥\u00020¤\u00020\u0098\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b§\u0002\u0010\u009a\u0002\u001a\u0006\b¨\u0002\u0010\u009c\u0002R\u001e\u0010ª\u0002\u001a\t\u0012\u0004\u0012\u00020\u007f0©\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0002\u0010«\u0002R&\u0010\u0080\u0001\u001a\t\u0012\u0004\u0012\u00020\u007f0¬\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u00ad\u0002\u001a\u0006\b®\u0002\u0010¯\u0002R.\u0010²\u0002\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030±\u00020°\u00020¬\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b²\u0002\u0010\u00ad\u0002\u001a\u0006\b³\u0002\u0010¯\u0002R \u0010·\u0002\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b´\u0002\u0010\u0083\u0002\u001a\u0006\bµ\u0002\u0010¶\u0002R \u0010º\u0002\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¸\u0002\u0010\u0083\u0002\u001a\u0006\b¹\u0002\u0010¶\u0002R)\u0010»\u0002\u001a\u00020C8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b»\u0002\u0010¼\u0002\u001a\u0006\b½\u0002\u0010¾\u0002\"\u0006\b¿\u0002\u0010À\u0002R\"\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020|\u0012\u0004\u0012\u0002070S8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÁ\u0002\u0010Â\u0002R'\u0010Æ\u0002\u001a\u0012\u0012\u0004\u0012\u00020]\u0012\u0007\u0012\u0005\u0018\u00010\u008c\u00010Ã\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÄ\u0002\u0010Å\u0002¨\u0006Ç\u0002"}, m122960d2 = {"Lcom/expedia/cars/search/CarSearchResultsViewModelImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/cars/search/CarSearchResultsViewModel;", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase;", "carResultsUseCase", "Lcom/expedia/cars/domain/CarBRLDataResultsUseCase;", "carBRLDataResultsUseCase", "Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;", "sharedViewModel", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/cars/search/calendar/CarsCalendarViewModel;", "pickupCalendarViewModel", "dropCalendarViewModel", "Lcom/expedia/cars/utils/UserInactivityTracker;", "userInactivityTracker", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/cars/analytics/CarsTracking;", "carsTracking", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/cars/map/CarMapSharedViewModel;", "carsMapSharedViewModel", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/util/SystemTimeSource;", "systemTimeProvider", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "carsTelemetryLogger", "Lcom/expedia/cars/search/recentSearch/RecentCarSearchRepository;", "recentCarSearchRepository", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "mesoEventCollectorDataSource", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "tripsNavUtils", "Lcom/expedia/cars/data/search/SalesUnlocked;", "salesUnlocked", "Ltz2/o;", "experimentProvider", "<init>", "(Landroidx/lifecycle/s0;Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase;Lcom/expedia/cars/domain/CarBRLDataResultsUseCase;Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/cars/search/calendar/CarsCalendarViewModel;Lcom/expedia/cars/search/calendar/CarsCalendarViewModel;Lcom/expedia/cars/utils/UserInactivityTracker;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/cars/analytics/CarsTracking;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/cars/map/CarMapSharedViewModel;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/util/SystemTimeSource;Lcom/expedia/cars/telemetry/CarsTelemetryLogger;Lcom/expedia/cars/search/recentSearch/RecentCarSearchRepository;Lcom/expedia/search/utils/SearchFormHelper;Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Ltj0/c0;Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;Lcom/expedia/cars/data/search/SalesUnlocked;Ltz2/o;)V", "Lorg/joda/time/LocalDate;", "pickUpDate", "dropOffDate", "", "updateDropOffDateBasedOnPickUpDate", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "getEndDateForDropOffCalendar", "()Lorg/joda/time/LocalDate;", "startDate", "updateDatesForDropOffCalendar", "(Lorg/joda/time/LocalDate;)V", "Lx20/b$c;", "data", "", AdRevenueScheme.PLACEMENT, "", "isBRLLoading", "updateBRLState", "(Lx20/b$c;Ljava/lang/Integer;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logPageUsableDataAndPerformanceTracker", "()V", "Lcom/expedia/bookings/utils/InvokeStatus;", "Lrl/f$m;", "status", "updateStateOnNetworkCall", "(Lcom/expedia/bookings/utils/InvokeStatus;)V", "Lcom/expedia/cars/search/CarSearchResultViewState;", "Lrl/f$i;", "carSearchResults", "updateDataOnSuccess", "(Lcom/expedia/cars/search/CarSearchResultViewState;Lrl/f$i;)V", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "reducer", "setState", "(Lkotlin/jvm/functions/Function1;)V", "observeUserInactivity", "handleSignInSignOut", "handleEvents", "Ltl/a;", "action", "", "args", "handleActions", "(Ltl/a;Ljava/lang/Object;)V", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/androidcommon/signin/AccountTab;", "accountTab", "navigateUserToSignInSignUp", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/signin/AccountTab;)V", "refreshResults", "resetFilters", "initObserver", "Lcom/expedia/cars/search/CarSearchResultsEvent$UpdateSelection;", "event", "updateSecondaryCriteria", "(Lcom/expedia/cars/search/CarSearchResultsEvent$UpdateSelection;)V", "Lmd0/t93;", "selectedValueInput", "Lcom/expedia/cars/search/ShoppingCriteriaUpdateType;", "criteriaType", "Lma/w0;", "", "getUpdatedSelections", "(Lmd0/t93;Lcom/expedia/cars/search/ShoppingCriteriaUpdateType;)Lma/w0;", "Lmd0/wv2;", "primaryCarCriteriaInput", "Lmd0/ge3;", "shoppingSearchCriteriaInput", "fetchSearchResults", "(Lmd0/wv2;Lmd0/ge3;)V", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "sendEvent", "(Lcom/expedia/cars/search/CarSearchResultsEvent;)V", "Lcom/expedia/cars/search/CarSearchResultsEffect;", "effect", "showEffect", "(Lcom/expedia/cars/search/CarSearchResultsEffect;)V", "setCustomerNotificationContextInput", "lastVisibleIndex", "onLastVisibleItemChanged", "(I)V", "Lzj/c5$b;", "option", "addBrandToSet", "(Lzj/c5$b;)V", ReqResponseLog.KEY_RESPONSE, "", ReqResponseLog.KEY_TRACE_ID, "updateTraceIdsMap", "(Ljava/lang/Object;Ljava/lang/String;)V", "getCarMapSharedViewModel", "()Lcom/expedia/cars/map/CarMapSharedViewModel;", "Ls30/zj;", "tripsSaveItem", "Lkb2/s1;", "getTripsSaveItemVM", "(Ls30/zj;)Lkb2/s1;", "updateViewStateToSrp", "isDropOff", "getCalendarViewModel", "(Z)Lcom/expedia/cars/search/calendar/CarsCalendarViewModel;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lz20/w2$c;", "fetchCarsBRLData", "(Lz20/w2$c;I)V", "Lmd0/ty2;", "convertToProductShoppingCriteriaInput", "(Lmd0/ge3;)Lmd0/ty2;", "Lcom/expedia/cars/search/CarSearchResultsEvent$SponsoredAdClick;", "onSponsoredAdClick", "(Lcom/expedia/cars/search/CarSearchResultsEvent$SponsoredAdClick;)V", "Landroid/view/View;", "view", "Lcom/expedia/cars/common/CarsInteraction;", "carsInteraction", "initiateSaveOnCarsEffect", "(Landroid/view/View;Lcom/expedia/cars/common/CarsInteraction;)V", "endDate", "Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;", "calendarViewModel", "isPickup", "datesUpdated", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;Z)V", "Lcom/expedia/bookings/data/cars/RecentSearchInfo;", "recentSearchInfo", "updateLocationFromRecentSearch", "(Lcom/expedia/bookings/data/cars/RecentSearchInfo;)V", "Lcom/expedia/bookings/data/SuggestionV4;", "suggestionV4", Navigation.NAV_IS_DEST_KEY, TabElement.JSON_PROPERTY_DISPLAY_NAME, "giaid", "Lcom/expedia/bookings/data/SuggestionV4$LatLng;", "coordinates", "doUpdatePrimaryCarCriteriaInput", "updateLocation", "(Lcom/expedia/bookings/data/SuggestionV4;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/SuggestionV4$LatLng;Z)V", "Lrl/g$l;", "buildSetForAvailableBrandsOnSrp", "(Lrl/g$l;)V", "getCarBRLPreFetchIndex", "()I", "onCleared", "Ls72/s;", "getPageIdentity", "()Ls72/s;", "Lnq2/a;", "getSearchEditClickType", "()Lnq2/a;", "Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase;", "Lcom/expedia/cars/domain/CarBRLDataResultsUseCase;", "Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;", "getSharedViewModel", "()Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lcom/expedia/cars/search/calendar/CarsCalendarViewModel;", "Lcom/expedia/cars/utils/UserInactivityTracker;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/cars/analytics/CarsTracking;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/cars/map/CarMapSharedViewModel;", "getCarsMapSharedViewModel", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/util/SystemTimeSource;", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "Lcom/expedia/cars/search/recentSearch/RecentCarSearchRepository;", "Lcom/expedia/search/utils/SearchFormHelper;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Ltj0/c0;", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "getTripsNavUtils", "()Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "Lcom/expedia/cars/data/search/SalesUnlocked;", "getSalesUnlocked", "()Lcom/expedia/cars/data/search/SalesUnlocked;", "Ltz2/o;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "getCompositeDisposable$annotations", "Law3/d0;", "_oneShotEvents", "Law3/d0;", "Law3/i0;", "oneShotEvents", "Law3/i0;", "getOneShotEvents", "()Law3/i0;", "getOneShotEvents$annotations", "Ln0/i1;", "Lcom/expedia/cars/navigation/ViewType;", "currentScreen", "Ln0/i1;", "getCurrentScreen", "()Ln0/i1;", "Lcom/expedia/cars/data/CarSearchParamsData;", "queryParams", "Lcom/expedia/cars/data/CarSearchParamsData;", "Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "evaluateSCLazyFetchEnabled$delegate", "Lkotlin/Lazy;", "getEvaluateSCLazyFetchEnabled", "()Lcom/expedia/mobile/egtnl/bucket/EvaluationData;", "evaluateSCLazyFetchEnabled", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "availableBrandsFromSearchResults", "Ljava/util/HashSet;", "getAvailableBrandsFromSearchResults", "()Ljava/util/HashSet;", "setAvailableBrandsFromSearchResults", "(Ljava/util/HashSet;)V", "impressions", "getImpressions", "viewId$delegate", "getViewId", "()Ljava/lang/String;", "viewId", "Law3/e0;", "_viewState", "Law3/e0;", "Law3/s0;", "viewState", "Law3/s0;", "getViewState", "()Law3/s0;", "", "Lcom/expedia/cars/search/sponsoredcontent/SponsoredContentLazyFetchData;", "sponsoredContentLazyFetchData", "Ljava/util/List;", "getSponsoredContentLazyFetchData", "()Ljava/util/List;", "getSponsoredContentLazyFetchData$annotations", "Ly0/x;", "Lcom/expedia/cars/search/CarBRLResultsState;", "_brlStateMap", "carsBRLStateMap", "getCarsBRLStateMap", "Lzv3/g;", "_effect", "Lzv3/g;", "Law3/i;", "Law3/i;", "getEffect", "()Law3/i;", "Ll7/l0;", "Lrl/g$j;", "searchResults", "getSearchResults", "pickUpCalendarViewModel$delegate", "getPickUpCalendarViewModel", "()Lcom/expedia/cars/search/calendar/CarsCalendarViewModel;", "pickUpCalendarViewModel", "dropOffCalendarViewModel$delegate", "getDropOffCalendarViewModel", "dropOffCalendarViewModel", "apiInProgress", "Z", "getApiInProgress", "()Z", "setApiInProgress", "(Z)V", "getAction", "()Lkotlin/jvm/functions/Function1;", "", "getTraceIdsMap", "()Ljava/util/Map;", "traceIdsMap", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarSearchResultsViewModelImpl extends AbstractC4086d1 implements CarSearchResultsViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<SnapshotStateMap<Integer, CarBRLResultsState>> _brlStateMap;

    @NotNull
    private final InterfaceC88748g<CarSearchResultsEffect> _effect;

    @NotNull
    private final InterfaceC5595d0<CarSearchResultsEvent> _oneShotEvents;

    @NotNull
    private final InterfaceC5597e0<CarSearchResultViewState> _viewState;
    private boolean apiInProgress;

    @NotNull
    private HashSet<String> availableBrandsFromSearchResults;

    @NotNull
    private final CarBRLDataResultsUseCase carBRLDataResultsUseCase;

    @NotNull
    private final CarSearchResultsQueryUseCase carResultsUseCase;

    @NotNull
    private final InterfaceC5625s0<SnapshotStateMap<Integer, CarBRLResultsState>> carsBRLStateMap;

    @NotNull
    private final CarMapSharedViewModel carsMapSharedViewModel;

    @NotNull
    private final CarsTelemetryLogger carsTelemetryLogger;

    @NotNull
    private final CarsTracking carsTracking;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final InterfaceC53449i1<ViewType> currentScreen;

    @NotNull
    private final CarsCalendarViewModel dropCalendarViewModel;

    /* renamed from: dropOffCalendarViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dropOffCalendarViewModel;

    @NotNull
    private final InterfaceC5604i<CarSearchResultsEffect> effect;

    /* renamed from: evaluateSCLazyFetchEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy evaluateSCLazyFetchEnabled;

    @NotNull
    private final AbstractC74583o experimentProvider;

    @NotNull
    private final HashSet<String> impressions;

    @NotNull
    private final MesoEventCollectorDataSource mesoEventCollectorDataSource;

    @NotNull
    private final InterfaceC5605i0<CarSearchResultsEvent> oneShotEvents;

    @NotNull
    private final PageUsableData pageUsableData;

    /* renamed from: pickUpCalendarViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy pickUpCalendarViewModel;

    @NotNull
    private final CarsCalendarViewModel pickupCalendarViewModel;
    private final CarSearchParamsData queryParams;

    @NotNull
    private final RecentCarSearchRepository recentCarSearchRepository;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final SalesUnlocked salesUnlocked;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    @NotNull
    private final InterfaceC5604i<C43175l0<CarsSearchResultsQuery.CarSearchListing>> searchResults;

    @NotNull
    private final CarSearchResultsSharedViewModel sharedViewModel;

    @NotNull
    private final SignInLauncher signInLauncher;

    @NotNull
    private final List<SponsoredContentLazyFetchData> sponsoredContentLazyFetchData;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final SystemTimeSource systemTimeProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final TripsNavUtils tripsNavUtils;

    @NotNull
    private final TripsViewDataHandler tripsViewDataHandler;

    @NotNull
    private final UserInactivityTracker userInactivityTracker;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    /* renamed from: viewId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewId;

    @NotNull
    private final InterfaceC5625s0<CarSearchResultViewState> viewState;

    /* compiled from: CarSearchResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$1", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {316}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$1 */
    public static final class C139291 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C139291(Continuation<? super C139291> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarSearchResultsViewModelImpl.this.new C139291(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<InvokeStatus<CarsSearchResultsQuery.Data>> responseFlow = CarSearchResultsViewModelImpl.this.carResultsUseCase.getResponseFlow();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CarSearchResultsViewModelImpl.this);
                this.label = 1;
                if (responseFlow.collect(anonymousClass1, this) == objM68194g) {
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
            return ((C139291) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* compiled from: CarSearchResultsViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ CarSearchResultsViewModelImpl this$0;

            /* compiled from: CarSearchResultsViewModelImpl.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$1$1$1", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C894331 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                final /* synthetic */ InvokeStatus<C65668f.Data> $legacyData;
                int label;
                final /* synthetic */ CarSearchResultsViewModelImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C894331(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl, InvokeStatus<C65668f.Data> invokeStatus, Continuation<? super C894331> continuation) {
                    super(2, continuation);
                    this.this$0 = carSearchResultsViewModelImpl;
                    this.$legacyData = invokeStatus;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C894331(this.this$0, this.$legacyData, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    this.this$0.updateStateOnNetworkCall(this.$legacyData);
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C894331) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            public AnonymousClass1(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl) {
                this.this$0 = carSearchResultsViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final C65668f.Data emit$lambda$0(CarsSearchResultsQuery.Data it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return CarSearchResultsMapperKt.toLegacyData(it);
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.expedia.bookings.utils.InvokeStatus<p579rl.CarsSearchResultsQuery.Data> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof com.expedia.cars.search.CarSearchResultsViewModelImpl$1$1$emit$1
                    if (r0 == 0) goto L13
                    r0 = r9
                    com.expedia.cars.search.CarSearchResultsViewModelImpl$1$1$emit$1 r0 = (com.expedia.cars.search.CarSearchResultsViewModelImpl$1$1$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.expedia.cars.search.CarSearchResultsViewModelImpl$1$1$emit$1 r0 = new com.expedia.cars.search.CarSearchResultsViewModelImpl$1$1$emit$1
                    r0.<init>(r7, r9)
                L18:
                    java.lang.Object r9 = r0.result
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.label
                    r3 = 0
                    r4 = 1
                    if (r2 == 0) goto L3b
                    if (r2 != r4) goto L33
                    java.lang.Object r7 = r0.L$1
                    r8 = r7
                    com.expedia.bookings.utils.InvokeStatus r8 = (com.expedia.bookings.utils.InvokeStatus) r8
                    java.lang.Object r7 = r0.L$0
                    com.expedia.cars.search.CarSearchResultsViewModelImpl$1$1 r7 = (com.expedia.cars.search.CarSearchResultsViewModelImpl.C139291.AnonymousClass1) r7
                    kotlin.ResultKt.m122984b(r9)
                    goto L5f
                L33:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L3b:
                    kotlin.ResultKt.m122984b(r9)
                    com.expedia.cars.search.m r9 = new com.expedia.cars.search.m
                    r9.<init>()
                    com.expedia.bookings.utils.InvokeStatus r9 = r8.mapping(r9)
                    xv3.k2 r2 = xv3.C84060e1.m264496c()
                    com.expedia.cars.search.CarSearchResultsViewModelImpl$1$1$1 r5 = new com.expedia.cars.search.CarSearchResultsViewModelImpl$1$1$1
                    com.expedia.cars.search.CarSearchResultsViewModelImpl r6 = r7.this$0
                    r5.<init>(r6, r9, r3)
                    r0.L$0 = r7
                    r0.L$1 = r8
                    r0.label = r4
                    java.lang.Object r9 = xv3.C84078i.m264606g(r2, r5, r0)
                    if (r9 != r1) goto L5f
                    return r1
                L5f:
                    boolean r9 = r8 instanceof com.expedia.bookings.utils.InvokeSuccess
                    if (r9 == 0) goto Le4
                    com.expedia.bookings.utils.InvokeSuccess r8 = (com.expedia.bookings.utils.InvokeSuccess) r8
                    java.lang.Object r8 = r8.getData()
                    rl.g$q r8 = (p579rl.CarsSearchResultsQuery.Data) r8
                    rl.g$k r8 = r8.getCarSearchOrRecommendations()
                    rl.g$l r8 = r8.getCarSearchResults()
                    if (r8 == 0) goto L79
                    java.util.List r3 = r8.m205801c()
                L79:
                    com.expedia.cars.search.CarSearchResultsViewModelImpl r9 = r7.this$0
                    r9.buildSetForAvailableBrandsOnSrp(r8)
                    r9 = 0
                    if (r8 == 0) goto L94
                    rl.g$t r8 = r8.getLoadMoreAction()
                    if (r8 == 0) goto L94
                    rl.g$c0 r8 = r8.getSearchPagination()
                    if (r8 == 0) goto L94
                    int r8 = r8.getStartingIndex()
                    if (r8 != 0) goto L94
                    goto L95
                L94:
                    r4 = r9
                L95:
                    if (r3 == 0) goto Le4
                    java.lang.Iterable r3 = (java.lang.Iterable) r3
                    com.expedia.cars.search.CarSearchResultsViewModelImpl r7 = r7.this$0
                    java.util.Iterator r8 = r3.iterator()
                L9f:
                    boolean r0 = r8.hasNext()
                    if (r0 == 0) goto Le4
                    java.lang.Object r0 = r8.next()
                    int r1 = r9 + 1
                    if (r9 >= 0) goto Lb0
                    kotlin.collections.C41063f.m123537x()
                Lb0:
                    rl.g$j r0 = (p579rl.CarsSearchResultsQuery.CarSearchListing) r0
                    z20.w2 r0 = r0.getSponsoredContentPlacement()
                    if (r0 == 0) goto Le2
                    com.expedia.mobile.egtnl.bucket.EvaluationData r2 = r7.getEvaluateSCLazyFetchEnabled()
                    boolean r2 = com.expedia.bookings.tnl.EvaluationDataExtensionsKt.isVariant(r2)
                    if (r2 == 0) goto Ldb
                    if (r4 == 0) goto Le2
                    java.util.List r2 = r7.getSponsoredContentLazyFetchData()
                    com.expedia.cars.search.sponsoredcontent.SponsoredContentLazyFetchData r3 = new com.expedia.cars.search.sponsoredcontent.SponsoredContentLazyFetchData
                    int r5 = r7.getCarBRLPreFetchIndex()
                    int r5 = r9 - r5
                    md0.cm3 r6 = r0.getProductType()
                    r3.<init>(r9, r5, r6, r0)
                    r2.add(r3)
                    goto Le2
                Ldb:
                    z20.w2$c r0 = r0.getSponsoredContentContext()
                    r7.fetchCarsBRLData(r0, r9)
                Le2:
                    r9 = r1
                    goto L9f
                Le4:
                    kotlin.Unit r7 = kotlin.Unit.f159932a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.search.CarSearchResultsViewModelImpl.C139291.AnonymousClass1.emit(com.expedia.bookings.utils.InvokeStatus, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((InvokeStatus<CarsSearchResultsQuery.Data>) obj, (Continuation<? super Unit>) continuation);
            }
        }
    }

    /* compiled from: CarSearchResultsViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EnumC47048bv.values().length];
            try {
                iArr[EnumC47048bv.f188818g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC47048bv.f188807L.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC47048bv.f188806K.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC47048bv.f188796A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC47048bv.f188800E.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC47048bv.f188799D.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC47048bv.f188832u.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC47048bv.f188833v.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC47048bv.f188829r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC47048bv.f188831t.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC47048bv.f188809N.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC47048bv.f188811P.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC47048bv.f188819h.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC47048bv.f188820i.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC47048bv.f188812Q.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC47048bv.f188822k.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ShoppingCriteriaUpdateType.values().length];
            try {
                iArr2[ShoppingCriteriaUpdateType.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[ShoppingCriteriaUpdateType.ADDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[ShoppingCriteriaUpdateType.UPDATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[ShoppingCriteriaUpdateType.ADD_WITH_UPDATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* compiled from: CarSearchResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$buildSetForAvailableBrandsOnSrp$1", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$buildSetForAvailableBrandsOnSrp$1 */
    public static final class C139301 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CarsSearchResultsQuery.CarSearchResults $carSearchResults;
        int label;
        final /* synthetic */ CarSearchResultsViewModelImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C139301(CarsSearchResultsQuery.CarSearchResults lVar, CarSearchResultsViewModelImpl carSearchResultsViewModelImpl, Continuation<? super C139301> continuation) {
            super(2, continuation);
            this.$carSearchResults = lVar;
            this.this$0 = carSearchResultsViewModelImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C139301(this.$carSearchResults, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayList;
            List<ShoppingMultiSelectionField.MultiSelectionOption> listM275005d;
            CarsSearchResultsQuery.SortAndFilter f0VarM205813o;
            ShoppingSortAndFilters c87538cbM205780a;
            List<ShoppingSortAndFilters.FilterSection> listM275028e;
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CarsSearchResultsQuery.CarSearchResults lVar = this.$carSearchResults;
            if (lVar == null || (f0VarM205813o = lVar.getSortAndFilter()) == null || (c87538cbM205780a = f0VarM205813o.getShoppingSortAndFilters()) == null || (listM275028e = c87538cbM205780a.m275028e()) == null) {
                arrayList = null;
            } else {
                List<ShoppingSortAndFilters.FilterSection> list = listM275028e;
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((ShoppingSortAndFilters.FilterSection) it.next()).getShoppingSortAndFilterSection());
                }
                arrayList = new ArrayList();
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    C41068k.m123544E(arrayList, ((ShoppingSortAndFilterSection) it4.next()).m275883c());
                }
            }
            if (arrayList != null) {
                CarSearchResultsViewModelImpl carSearchResultsViewModelImpl = this.this$0;
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    ShoppingMultiSelectionField c87532c5M275091d = ((ShoppingSortAndFilterSection.Field) it5.next()).getShoppingSortAndFilterField().getShoppingMultiSelectionField();
                    if (c87532c5M275091d != null && (listM275005d = c87532c5M275091d.m275005d()) != null) {
                        Iterator<T> it6 = listM275005d.iterator();
                        while (it6.hasNext()) {
                            carSearchResultsViewModelImpl.addBrandToSet((ShoppingMultiSelectionField.MultiSelectionOption) it6.next());
                        }
                    }
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C139301) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarSearchResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$fetchCarsBRLData$1", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {368}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$fetchCarsBRLData$1 */
    public static final class C139311 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $placement;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C139311(int i14, Continuation<? super C139311> continuation) {
            super(2, continuation);
            this.$placement = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarSearchResultsViewModelImpl.this.new C139311(this.$placement, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                CarSearchResultsViewModelImpl carSearchResultsViewModelImpl = CarSearchResultsViewModelImpl.this;
                Integer numM123672d = Boxing.m123672d(this.$placement);
                this.label = 1;
                if (CarSearchResultsViewModelImpl.updateBRLState$default(carSearchResultsViewModelImpl, null, numM123672d, null, this, 4, null) == objM68194g) {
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
            return ((C139311) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarSearchResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$fetchCarsBRLData$2", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {387}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$fetchCarsBRLData$2 */
    public static final class C139322 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC5604i<AbstractC76863d<BrandResultsListingCarsAdQuery.Data>> $carsBRLFlow;
        final /* synthetic */ String $componentId;
        final /* synthetic */ int $placement;
        int label;
        final /* synthetic */ CarSearchResultsViewModelImpl this$0;

        /* compiled from: CarSearchResultsViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$fetchCarsBRLData$2$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ String $componentId;
            final /* synthetic */ int $placement;
            final /* synthetic */ CarSearchResultsViewModelImpl this$0;

            public AnonymousClass1(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl, int i14, String str) {
                this.this$0 = carSearchResultsViewModelImpl;
                this.$placement = i14;
                this.$componentId = str;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((AbstractC76863d<BrandResultsListingCarsAdQuery.Data>) obj, (Continuation<? super Unit>) continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:38:0x0115, code lost:
            
                if (r12.updateBRLState(null, r3, r2, r0) == r1) goto L45;
             */
            /* JADX WARN: Code restructure failed: missing block: B:44:0x0150, code lost:
            
                if (r11.updateBRLState(null, r10, r12, r0) == r1) goto L45;
             */
            /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(uz2.AbstractC76863d<x20.BrandResultsListingCarsAdQuery.Data> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
                /*
                    Method dump skipped, instructions count: 345
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.search.CarSearchResultsViewModelImpl.C139322.AnonymousClass1.emit(uz2.d, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C139322(InterfaceC5604i<? extends AbstractC76863d<BrandResultsListingCarsAdQuery.Data>> interfaceC5604i, CarSearchResultsViewModelImpl carSearchResultsViewModelImpl, int i14, String str, Continuation<? super C139322> continuation) {
            super(2, continuation);
            this.$carsBRLFlow = interfaceC5604i;
            this.this$0 = carSearchResultsViewModelImpl;
            this.$placement = i14;
            this.$componentId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C139322(this.$carsBRLFlow, this.this$0, this.$placement, this.$componentId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<AbstractC76863d<BrandResultsListingCarsAdQuery.Data>> interfaceC5604i = this.$carsBRLFlow;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$placement, this.$componentId);
                this.label = 1;
                if (interfaceC5604i.collect(anonymousClass1, this) == objM68194g) {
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
            return ((C139322) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarSearchResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$fetchSearchResults$1", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$fetchSearchResults$1 */
    public static final class C139331 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PrimaryCarCriteriaInput $primaryCarCriteriaInput;
        final /* synthetic */ ShoppingSearchCriteriaInput $shoppingSearchCriteriaInput;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C139331(PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, Continuation<? super C139331> continuation) {
            super(2, continuation);
            this.$primaryCarCriteriaInput = primaryCarCriteriaInput;
            this.$shoppingSearchCriteriaInput = shoppingSearchCriteriaInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarSearchResultsViewModelImpl.this.new C139331(this.$primaryCarCriteriaInput, this.$shoppingSearchCriteriaInput, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CarSearchResultsViewModelImpl.this.carResultsUseCase.invoke(new CarSearchResultsQueryUseCase.Parameters(this.$primaryCarCriteriaInput, this.$shoppingSearchCriteriaInput, null, 4, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C139331) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarSearchResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$handleEvents$1", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {601}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$handleEvents$1 */
    public static final class C139341 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: CarSearchResultsViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$handleEvents$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ CarSearchResultsViewModelImpl this$0;

            public AnonymousClass1(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl) {
                this.this$0 = carSearchResultsViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final CarSearchResultViewState emit$lambda$10(CarSearchResultsEvent carSearchResultsEvent, CarSearchResultViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                CarSearchResultsEvent.MoreCarsDialog moreCarsDialog = (CarSearchResultsEvent.MoreCarsDialog) carSearchResultsEvent;
                return CarSearchResultViewState.copy$default(setState, false, null, null, null, null, false, false, false, false, false, false, setState.getMoreCarsDialog().copy(moreCarsDialog.getShouldShowDialog(), moreCarsDialog.getDialogContent()), null, null, null, null, false, false, false, false, false, false, false, null, false, false, null, null, 268433407, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit emit$lambda$11(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl, Context context, AccountTab accountTab) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(accountTab, "accountTab");
                carSearchResultsViewModelImpl.navigateUserToSignInSignUp(context, accountTab);
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit emit$lambda$13(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl, final boolean z14) {
                carSearchResultsViewModelImpl.setState(new Function1() { // from class: com.expedia.cars.search.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarSearchResultsViewModelImpl.C139341.AnonymousClass1.emit$lambda$13$lambda$12(z14, (CarSearchResultViewState) obj);
                    }
                });
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final CarSearchResultViewState emit$lambda$13$lambda$12(boolean z14, CarSearchResultViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return CarSearchResultViewState.copy$default(setState, false, null, null, null, null, false, false, z14, false, false, false, null, null, null, null, null, false, false, false, false, false, false, false, null, false, false, null, null, 268435327, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public static final CarSearchResultViewState emit$lambda$14(CarSearchResultsEvent carSearchResultsEvent, CarSearchResultViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                CarSearchResultsEvent.UpdateFieldErrors updateFieldErrors = (CarSearchResultsEvent.UpdateFieldErrors) carSearchResultsEvent;
                String message = updateFieldErrors.getMessage();
                Map mapM123584f = C41076s.m123584f(TuplesKt.m122991a(updateFieldErrors.getEvent(), updateFieldErrors.getMessage()));
                return CarSearchResultViewState.copy$default(setState, false, new CarsErrorContent(message, null, null, null, new FieldErrors(null, null, null, null, null, updateFieldErrors.getMessage(), 31, null), mapM123584f, null, 0 == true ? 1 : 0, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF, 0 == true ? 1 : 0), null, null, null, false, false, false, false, false, false, null, null, null, null, null, false, false, false, false, false, false, false, null, false, false, null, null, 268435453, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final CarSearchResultViewState emit$lambda$15(CarSearchResultViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                CarSearchParamsData primaryParams = setState.getPrimaryParams();
                CarsErrorContent carsErrorContentCopy$default = null;
                CarSearchParamsData carSearchParamsDataCopy$default = primaryParams != null ? CarSearchParamsData.copy$default(primaryParams, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131059, null) : null;
                RecentSearchInfo recentSearchInfo = setState.getRecentSearchInfo();
                RecentSearchInfo recentSearchInfoCopy$default = recentSearchInfo != null ? RecentSearchInfo.copy$default(recentSearchInfo, null, null, null, null, null, null, false, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, null) : null;
                CarsErrorContent error = setState.getError();
                if (error != null) {
                    FieldErrors fieldError = setState.getError().getFieldError();
                    carsErrorContentCopy$default = CarsErrorContent.copy$default(error, null, null, null, null, fieldError != null ? FieldErrors.copy$default(fieldError, null, null, null, null, null, null, 31, null) : null, null, null, null, 239, null);
                }
                return CarSearchResultViewState.copy$default(setState, false, carsErrorContentCopy$default, null, null, carSearchParamsDataCopy$default, false, false, false, false, false, false, null, null, null, null, recentSearchInfoCopy$default, false, false, false, false, false, false, false, null, false, false, null, null, 268402669, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final CarSearchResultViewState emit$lambda$16(CarSearchResultsEvent carSearchResultsEvent, CarSearchResultViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return CarSearchResultViewState.copy$default(setState, false, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, false, ((CarSearchResultsEvent.UpdateDropOffCheckBox) carSearchResultsEvent).isChecked(), false, false, false, false, false, null, false, false, null, null, 268304383, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final CarSearchResultViewState emit$lambda$3$lambda$2(PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, CarSearchResultViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return CarSearchResultViewState.copy$default(setState, false, null, null, primaryCarCriteriaInput, null, false, false, false, false, false, false, null, shoppingSearchCriteriaInput, null, null, null, false, false, false, false, false, false, false, null, false, false, null, null, 268431351, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final CarSearchResultViewState emit$lambda$6(CarSearchResultsEvent carSearchResultsEvent, CarSearchResultViewState setState) {
                CarSearchParamsData carSearchParamsDataCopy$default;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                CarSearchParamsData primaryParams = setState.getPrimaryParams();
                if (primaryParams != null) {
                    CarSearchResultsEvent.UpdateSearchTime updateSearchTime = (CarSearchResultsEvent.UpdateSearchTime) carSearchResultsEvent;
                    String pickUpTime = updateSearchTime.getPickUpTime();
                    if (pickUpTime == null) {
                        pickUpTime = setState.getPrimaryParams().getPickUpTime();
                    }
                    String str = pickUpTime;
                    String dropOffTime = updateSearchTime.getDropOffTime();
                    if (dropOffTime == null) {
                        dropOffTime = setState.getPrimaryParams().getDropOffTime();
                    }
                    carSearchParamsDataCopy$default = CarSearchParamsData.copy$default(primaryParams, null, null, null, null, null, null, str, dropOffTime, null, null, null, null, null, null, null, null, null, null, 261951, null);
                } else {
                    carSearchParamsDataCopy$default = null;
                }
                return CarSearchResultViewState.copy$default(setState, false, null, null, null, carSearchParamsDataCopy$default, false, false, false, false, false, false, null, null, null, null, null, false, false, false, false, false, false, false, null, false, false, null, null, 268435439, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0127  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static final com.expedia.cars.search.CarSearchResultViewState emit$lambda$8(com.expedia.cars.search.CarSearchResultsEvent r32, com.expedia.cars.search.CarSearchResultViewState r33) {
                /*
                    Method dump skipped, instructions count: 351
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.search.CarSearchResultsViewModelImpl.C139341.AnonymousClass1.emit$lambda$8(com.expedia.cars.search.CarSearchResultsEvent, com.expedia.cars.search.CarSearchResultViewState):com.expedia.cars.search.CarSearchResultViewState");
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((CarSearchResultsEvent) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(final CarSearchResultsEvent carSearchResultsEvent, Continuation<? super Unit> continuation) {
                final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput;
                CarSearchParamsData primaryParams;
                RecentSearchInfo recentSearchInfo;
                if (carSearchResultsEvent instanceof CarSearchResultsEvent.FetchResults) {
                    SearchFormHelper searchFormHelper = this.this$0.searchFormHelper;
                    CarSearchParamsData primaryParams2 = this.this$0.getViewState().getValue().getPrimaryParams();
                    SuggestionV4 dropOffLocation = null;
                    searchFormHelper.setCarSearchParams(primaryParams2 != null ? CarSearchParamsDataKt.toCarSearchParams(primaryParams2) : null);
                    if (this.this$0.getViewState().getValue().getEnableSaveRecentSearch() && (primaryParams = this.this$0.getViewState().getValue().getPrimaryParams()) != null) {
                        CarSearchResultsViewModelImpl carSearchResultsViewModelImpl = this.this$0;
                        RecentSearchInfo recentSearchInfo2 = carSearchResultsViewModelImpl.getViewState().getValue().getRecentSearchInfo();
                        if (recentSearchInfo2 != null) {
                            String pickUpTime = primaryParams.getPickUpTime();
                            String str = pickUpTime == null ? "" : pickUpTime;
                            String dropOffTime = primaryParams.getDropOffTime();
                            String str2 = dropOffTime == null ? "" : dropOffTime;
                            LocalDate pickUpDate = primaryParams.getPickUpDate();
                            LocalDate dropOffDate = primaryParams.getDropOffDate();
                            boolean zIsDropOffLocationSame = primaryParams.isDropOffLocationSame();
                            if (!primaryParams.isDropOffLocationSame() && (recentSearchInfo = carSearchResultsViewModelImpl.getViewState().getValue().getRecentSearchInfo()) != null) {
                                dropOffLocation = recentSearchInfo.getDropOffLocation();
                            }
                            RecentSearchInfo recentSearchInfoCopy$default = RecentSearchInfo.copy$default(recentSearchInfo2, null, dropOffLocation, str, str2, pickUpDate, dropOffDate, zIsDropOffLocationSame, 1, null);
                            if (recentSearchInfoCopy$default != null) {
                                carSearchResultsViewModelImpl.recentCarSearchRepository.saveRecentSearch(recentSearchInfoCopy$default);
                            }
                        }
                    }
                    this.this$0.pageUsableData.markPageLoadStarted(this.this$0.systemTimeProvider.currentTimeMillis());
                    InterfaceC72640c0 interfaceC72640c0 = this.this$0.rumTrackerProvider;
                    ScreenId screenId = ScreenId.CARS_SRP;
                    interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), CarSrpKeyComponentsKt.carSrpKeyComponentIds(), null, 8, null));
                    this.this$0.setApiInProgress(true);
                    CarSearchResultsEvent.FetchResults fetchResults = (CarSearchResultsEvent.FetchResults) carSearchResultsEvent;
                    final PrimaryCarCriteriaInput primaryCarCriteriaInput = fetchResults.getPrimaryCarCriteriaInput();
                    if (fetchResults.getShouldResetFilter()) {
                        shoppingSearchCriteriaInput = CarSearchInputParamsKt.getSecondarySearchCriteria(this.this$0.queryParams, Boxing.m123669a(this.this$0.getSharedViewModel().getViewState().getValue().isPointsApplied()), this.this$0.getSalesUnlocked().isSalesUnlocked());
                    } else {
                        shoppingSearchCriteriaInput = fetchResults.getShoppingSearchCriteriaInput();
                        if (shoppingSearchCriteriaInput == null) {
                            shoppingSearchCriteriaInput = this.this$0.getViewState().getValue().getShoppingSearchCriteriaInput();
                        }
                    }
                    this.this$0.fetchSearchResults(primaryCarCriteriaInput, shoppingSearchCriteriaInput);
                    Unit unit = Unit.f159932a;
                    this.this$0.setState(new Function1() { // from class: com.expedia.cars.search.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarSearchResultsViewModelImpl.C139341.AnonymousClass1.emit$lambda$3$lambda$2(primaryCarCriteriaInput, shoppingSearchCriteriaInput, (CarSearchResultViewState) obj);
                        }
                    });
                    this.this$0.getCarsMapSharedViewModel().updateProgressBarState(true);
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.UpdateSelection) {
                    CarSearchResultsEvent.UpdateSelection updateSelection = (CarSearchResultsEvent.UpdateSelection) carSearchResultsEvent;
                    this.this$0.updateSecondaryCriteria(updateSelection);
                    CarAnalytics carAnalytics = updateSelection.getCarAnalytics();
                    if (carAnalytics != null) {
                        this.this$0.getAction().invoke(new CarSearchResultsEvent.SendAnalytics(carAnalytics));
                    }
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.HandleAction) {
                    CarSearchResultsEvent.HandleAction handleAction = (CarSearchResultsEvent.HandleAction) carSearchResultsEvent;
                    this.this$0.handleActions(handleAction.getAction(), handleAction.getArgs());
                    CarAction.Analytics aVarM229586c = handleAction.getAction().getAnalytics();
                    if (aVarM229586c != null) {
                        this.this$0.getAction().invoke(new CarSearchResultsEvent.SendAnalytics(aVarM229586c.getCarAnalytics()));
                    }
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.UpdateSearchTime) {
                    this.this$0.setState(new Function1() { // from class: com.expedia.cars.search.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarSearchResultsViewModelImpl.C139341.AnonymousClass1.emit$lambda$6(carSearchResultsEvent, (CarSearchResultViewState) obj);
                        }
                    });
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.UpdateFareFinderState) {
                    this.this$0.setState(new Function1() { // from class: com.expedia.cars.search.q
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarSearchResultsViewModelImpl.C139341.AnonymousClass1.emit$lambda$8(carSearchResultsEvent, (CarSearchResultViewState) obj);
                        }
                    });
                } else if (Intrinsics.m123810e(carSearchResultsEvent, CarSearchResultsEvent.Refresh.INSTANCE)) {
                    this.this$0.refreshResults();
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.ResetFilters) {
                    this.this$0.resetFilters();
                    CarAnalytics carAnalytics2 = ((CarSearchResultsEvent.ResetFilters) carSearchResultsEvent).getCarAnalytics();
                    if (carAnalytics2 != null) {
                        this.this$0.getAction().invoke(new CarSearchResultsEvent.SendAnalytics(carAnalytics2));
                    }
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.MoreCarsDialog) {
                    this.this$0.setState(new Function1() { // from class: com.expedia.cars.search.r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarSearchResultsViewModelImpl.C139341.AnonymousClass1.emit$lambda$10(carSearchResultsEvent, (CarSearchResultViewState) obj);
                        }
                    });
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.SendAnalytics) {
                    this.this$0.carsTracking.trackClick(((CarSearchResultsEvent.SendAnalytics) carSearchResultsEvent).getCarAnalytics());
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.OneKey) {
                    OneKeyEvents events = ((CarSearchResultsEvent.OneKey) carSearchResultsEvent).getEvents();
                    final CarSearchResultsViewModelImpl carSearchResultsViewModelImpl2 = this.this$0;
                    Function2 function2 = new Function2() { // from class: com.expedia.cars.search.s
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CarSearchResultsViewModelImpl.C139341.AnonymousClass1.emit$lambda$11(carSearchResultsViewModelImpl2, (Context) obj, (AccountTab) obj2);
                        }
                    };
                    final CarSearchResultsViewModelImpl carSearchResultsViewModelImpl3 = this.this$0;
                    OneKeyEventsKt.handleAction(events, function2, new Function1() { // from class: com.expedia.cars.search.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarSearchResultsViewModelImpl.C139341.AnonymousClass1.emit$lambda$13(carSearchResultsViewModelImpl3, ((Boolean) obj).booleanValue());
                        }
                    });
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.UpdateLocation) {
                    CarSearchResultsEvent.UpdateLocation updateLocation = (CarSearchResultsEvent.UpdateLocation) carSearchResultsEvent;
                    String strM229764b = updateLocation.getCarSearchLocation().getRegionId();
                    if ((strM229764b != null && !StringsKt.m130339n0(strM229764b)) || !StringsKt.m130339n0(updateLocation.getCarSearchLocation().getShortName())) {
                        CarSearchResultsViewModelImpl.updateLocation$default(this.this$0, null, Boxing.m123669a(false), updateLocation.getCarSearchLocation().getShortName(), updateLocation.getCarSearchLocation().getRegionId(), null, true, 17, null);
                        this.this$0.refreshResults();
                    }
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.UpdateFieldErrors) {
                    this.this$0.setState(new Function1() { // from class: com.expedia.cars.search.u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarSearchResultsViewModelImpl.C139341.AnonymousClass1.emit$lambda$14(carSearchResultsEvent, (CarSearchResultViewState) obj);
                        }
                    });
                } else if (Intrinsics.m123810e(carSearchResultsEvent, CarSearchResultsEvent.ResetDropOffLocation.INSTANCE)) {
                    this.this$0.setState(new Function1() { // from class: com.expedia.cars.search.v
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarSearchResultsViewModelImpl.C139341.AnonymousClass1.emit$lambda$15((CarSearchResultViewState) obj);
                        }
                    });
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.UpdateDropOffCheckBox) {
                    this.this$0.setState(new Function1() { // from class: com.expedia.cars.search.w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarSearchResultsViewModelImpl.C139341.AnonymousClass1.emit$lambda$16(carSearchResultsEvent, (CarSearchResultViewState) obj);
                        }
                    });
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.FireImpressions) {
                    List<String> urls = ((CarSearchResultsEvent.FireImpressions) carSearchResultsEvent).getUrls();
                    CarSearchResultsViewModelImpl carSearchResultsViewModelImpl4 = this.this$0;
                    for (String str3 : urls) {
                        if (carSearchResultsViewModelImpl4.getImpressions().isEmpty() || !carSearchResultsViewModelImpl4.getImpressions().contains(str3)) {
                            carSearchResultsViewModelImpl4.mesoEventCollectorDataSource.fireBeacon(str3);
                            carSearchResultsViewModelImpl4.getImpressions().add(str3);
                        }
                    }
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.OnLastVisibleItemChange) {
                    this.this$0.onLastVisibleItemChanged(((CarSearchResultsEvent.OnLastVisibleItemChange) carSearchResultsEvent).getLastVisibleIndex());
                } else if (!(carSearchResultsEvent instanceof CarSearchResultsEvent.PackageInitializeSession) && !(carSearchResultsEvent instanceof CarSearchResultsEvent.PackageCheckout) && !(carSearchResultsEvent instanceof CarSearchResultsEvent.PackageReturnToSearch)) {
                    if (!(carSearchResultsEvent instanceof CarSearchResultsEvent.SponsoredAdClick)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.this$0.onSponsoredAdClick((CarSearchResultsEvent.SponsoredAdClick) carSearchResultsEvent);
                }
                return Unit.f159932a;
            }
        }

        public C139341(Continuation<? super C139341> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarSearchResultsViewModelImpl.this.new C139341(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<CarSearchResultsEvent> oneShotEvents = CarSearchResultsViewModelImpl.this.getOneShotEvents();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CarSearchResultsViewModelImpl.this);
                this.label = 1;
                if (oneShotEvents.collect(anonymousClass1, this) == objM68194g) {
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
            return ((C139341) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarSearchResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/expedia/cars/shared/CarSearchResultsSharedState;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$initObserver$1", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$initObserver$1 */
    public static final class C139361 extends SuspendLambda implements Function2<CarSearchResultsSharedState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C139361(Continuation<? super C139361> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C139361 c139361 = CarSearchResultsViewModelImpl.this.new C139361(continuation);
            c139361.L$0 = obj;
            return c139361;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CarSearchResultsSharedState carSearchResultsSharedState, Continuation<? super Unit> continuation) {
            return ((C139361) create(carSearchResultsSharedState, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 304
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.search.CarSearchResultsViewModelImpl.C139361.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: CarSearchResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$observeUserInactivity$1", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {586}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$observeUserInactivity$1 */
    public static final class C139371 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C139371(Continuation<? super C139371> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarSearchResultsViewModelImpl.this.new C139371(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<Unit> userInactivityFlow = CarSearchResultsViewModelImpl.this.userInactivityTracker.getUserInactivityFlow();
                final CarSearchResultsViewModelImpl carSearchResultsViewModelImpl = CarSearchResultsViewModelImpl.this;
                InterfaceC5606j<? super Unit> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.cars.search.CarSearchResultsViewModelImpl.observeUserInactivity.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Unit) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        carSearchResultsViewModelImpl.showEffect(new CarSearchResultsEffect.UserInactivityToast(carSearchResultsViewModelImpl.stringSource.fetch(C13193R.string.car_search_results_refresh_dialog_text)));
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (userInactivityFlow.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C139371) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarSearchResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$onLastVisibleItemChanged$1", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$onLastVisibleItemChanged$1 */
    public static final class C139381 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $lastVisibleIndex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C139381(int i14, Continuation<? super C139381> continuation) {
            super(2, continuation);
            this.$lastVisibleIndex = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarSearchResultsViewModelImpl.this.new C139381(this.$lastVisibleIndex, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<SponsoredContentLazyFetchData> sponsoredContentLazyFetchData = CarSearchResultsViewModelImpl.this.getSponsoredContentLazyFetchData();
            int i14 = this.$lastVisibleIndex;
            ArrayList<SponsoredContentLazyFetchData> arrayList = new ArrayList();
            for (Object obj2 : sponsoredContentLazyFetchData) {
                if (i14 >= ((SponsoredContentLazyFetchData) obj2).getSponsoredContentPrefetchIndex()) {
                    arrayList.add(obj2);
                }
            }
            CarSearchResultsViewModelImpl carSearchResultsViewModelImpl = CarSearchResultsViewModelImpl.this;
            for (SponsoredContentLazyFetchData sponsoredContentLazyFetchData2 : arrayList) {
                SponsoredContentPlacement sponsoredContentPlacement = sponsoredContentLazyFetchData2.getSponsoredContentPlacement();
                carSearchResultsViewModelImpl.fetchCarsBRLData(sponsoredContentPlacement != null ? sponsoredContentPlacement.getSponsoredContentContext() : null, sponsoredContentLazyFetchData2.getSponsoredContentIndex());
            }
            CarSearchResultsViewModelImpl.this.getSponsoredContentLazyFetchData().removeAll(arrayList);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C139381) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarSearchResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$sendEvent$1", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$sendEvent$1 */
    public static final class C139391 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CarSearchResultsEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C139391(CarSearchResultsEvent carSearchResultsEvent, Continuation<? super C139391> continuation) {
            super(2, continuation);
            this.$event = carSearchResultsEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarSearchResultsViewModelImpl.this.new C139391(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CarSearchResultsViewModelImpl.this._oneShotEvents.mo25601h(this.$event);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C139391) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarSearchResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$showEffect$1", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {1099}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$showEffect$1 */
    public static final class C139401 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CarSearchResultsEffect $effect;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C139401(CarSearchResultsEffect carSearchResultsEffect, Continuation<? super C139401> continuation) {
            super(2, continuation);
            this.$effect = carSearchResultsEffect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarSearchResultsViewModelImpl.this.new C139401(this.$effect, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g interfaceC88748g = CarSearchResultsViewModelImpl.this._effect;
                CarSearchResultsEffect carSearchResultsEffect = this.$effect;
                this.label = 1;
                if (interfaceC88748g.mo136340t(carSearchResultsEffect, this) == objM68194g) {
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
            return ((C139401) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarSearchResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$updateBRLState$2", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.search.CarSearchResultsViewModelImpl$updateBRLState$2 */
    public static final class C139412 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ BrandResultsListingCarsAdQuery.Data $data;
        final /* synthetic */ Boolean $isBRLLoading;
        final /* synthetic */ Integer $placement;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C139412(BrandResultsListingCarsAdQuery.Data cVar, Integer num, Boolean bool, Continuation<? super C139412> continuation) {
            super(2, continuation);
            this.$data = cVar;
            this.$placement = num;
            this.$isBRLLoading = bool;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SnapshotStateMap invokeSuspend$lambda$1(BrandResultsListingCarsAdQuery.Data cVar, Integer num, Boolean bool, CarSearchResultsViewModelImpl carSearchResultsViewModelImpl, SnapshotStateMap c84469x) {
            BrandResultsListingCarsAdQuery.BrandResultListingCars aVarM257957a;
            BrandResultsListingCarsAdFragment c86628xM257953a = null;
            if (cVar != null && (aVarM257957a = cVar.getSponsoredContent().getBrandResultListingCars()) != null) {
                c86628xM257953a = aVarM257957a.getBrandResultsListingCarsAdFragment();
            }
            CarBRLResultsState carBRLResultsState = new CarBRLResultsState(c86628xM257953a, num != null ? num.intValue() : -1, bool);
            SnapshotStateMap<Integer, CarBRLResultsState> value = carSearchResultsViewModelImpl.getCarsBRLStateMap().getValue();
            value.put(Integer.valueOf(num != null ? num.intValue() : -1), carBRLResultsState);
            return value;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarSearchResultsViewModelImpl.this.new C139412(this.$data, this.$placement, this.$isBRLLoading, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5597e0 interfaceC5597e0 = CarSearchResultsViewModelImpl.this._brlStateMap;
            final BrandResultsListingCarsAdQuery.Data cVar = this.$data;
            final Integer num = this.$placement;
            final Boolean bool = this.$isBRLLoading;
            final CarSearchResultsViewModelImpl carSearchResultsViewModelImpl = CarSearchResultsViewModelImpl.this;
            BaseComponentsKt.setState(interfaceC5597e0, new Function1() { // from class: com.expedia.cars.search.x
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CarSearchResultsViewModelImpl.C139412.invokeSuspend$lambda$1(cVar, num, bool, carSearchResultsViewModelImpl, (SnapshotStateMap) obj2);
                }
            });
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C139412) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CarSearchResultsViewModelImpl(@NotNull C4135s0 savedStateHandle, @NotNull CarSearchResultsQueryUseCase carResultsUseCase, @NotNull CarBRLDataResultsUseCase carBRLDataResultsUseCase, @NotNull CarSearchResultsSharedViewModel sharedViewModel, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull SignInLauncher signInLauncher, @NotNull CarsCalendarViewModel pickupCalendarViewModel, @NotNull CarsCalendarViewModel dropCalendarViewModel, @NotNull UserInactivityTracker userInactivityTracker, @NotNull StringSource stringSource, @NotNull CarsTracking carsTracking, @NotNull TnLEvaluator tnLEvaluator, @NotNull CarMapSharedViewModel carsMapSharedViewModel, @NotNull PageUsableData pageUsableData, @NotNull SystemTimeSource systemTimeProvider, @NotNull CarsTelemetryLogger carsTelemetryLogger, @NotNull RecentCarSearchRepository recentCarSearchRepository, @NotNull SearchFormHelper searchFormHelper, @NotNull MesoEventCollectorDataSource mesoEventCollectorDataSource, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull TripsNavUtils tripsNavUtils, @NotNull SalesUnlocked salesUnlocked, @NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(carResultsUseCase, "carResultsUseCase");
        Intrinsics.checkNotNullParameter(carBRLDataResultsUseCase, "carBRLDataResultsUseCase");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(pickupCalendarViewModel, "pickupCalendarViewModel");
        Intrinsics.checkNotNullParameter(dropCalendarViewModel, "dropCalendarViewModel");
        Intrinsics.checkNotNullParameter(userInactivityTracker, "userInactivityTracker");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(carsTracking, "carsTracking");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(carsMapSharedViewModel, "carsMapSharedViewModel");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(systemTimeProvider, "systemTimeProvider");
        Intrinsics.checkNotNullParameter(carsTelemetryLogger, "carsTelemetryLogger");
        Intrinsics.checkNotNullParameter(recentCarSearchRepository, "recentCarSearchRepository");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        Intrinsics.checkNotNullParameter(mesoEventCollectorDataSource, "mesoEventCollectorDataSource");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(tripsNavUtils, "tripsNavUtils");
        Intrinsics.checkNotNullParameter(salesUnlocked, "salesUnlocked");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        this.carResultsUseCase = carResultsUseCase;
        this.carBRLDataResultsUseCase = carBRLDataResultsUseCase;
        this.sharedViewModel = sharedViewModel;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.signInLauncher = signInLauncher;
        this.pickupCalendarViewModel = pickupCalendarViewModel;
        this.dropCalendarViewModel = dropCalendarViewModel;
        this.userInactivityTracker = userInactivityTracker;
        this.stringSource = stringSource;
        this.carsTracking = carsTracking;
        this.tnLEvaluator = tnLEvaluator;
        this.carsMapSharedViewModel = carsMapSharedViewModel;
        this.pageUsableData = pageUsableData;
        this.systemTimeProvider = systemTimeProvider;
        this.carsTelemetryLogger = carsTelemetryLogger;
        this.recentCarSearchRepository = recentCarSearchRepository;
        this.searchFormHelper = searchFormHelper;
        this.mesoEventCollectorDataSource = mesoEventCollectorDataSource;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.rumTrackerProvider = rumTrackerProvider;
        this.tripsNavUtils = tripsNavUtils;
        this.salesUnlocked = salesUnlocked;
        this.experimentProvider = experimentProvider;
        this.compositeDisposable = new C83961b();
        InterfaceC5595d0<CarSearchResultsEvent> interfaceC5595d0M25715b = C5609k0.m25715b(1, 8, null, 4, null);
        this._oneShotEvents = interfaceC5595d0M25715b;
        this.oneShotEvents = interfaceC5595d0M25715b;
        this.currentScreen = C53513x2.m167685f(ViewType.SRP, null, 2, null);
        CarSearchParamsData carSearchParamsData = (CarSearchParamsData) savedStateHandle.m18773g(Navigation.CAR_SEARCH_PARAMS);
        this.queryParams = carSearchParamsData;
        this.evaluateSCLazyFetchEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.search.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarSearchResultsViewModelImpl.evaluateSCLazyFetchEnabled_delegate$lambda$0(this.f51230d);
            }
        });
        this.availableBrandsFromSearchResults = new HashSet<>();
        this.impressions = new HashSet<>();
        this.viewId = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.search.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarSearchResultsViewModelImpl.viewId_delegate$lambda$1(this.f51238d);
            }
        });
        Intrinsics.m123812g(carSearchParamsData);
        PrimaryCarCriteriaInput primarySearchCriteria = CarSearchInputParamsKt.getPrimarySearchCriteria(carSearchParamsData);
        ShoppingSearchCriteriaInput secondarySearchCriteria$default = CarSearchInputParamsKt.getSecondarySearchCriteria$default(carSearchParamsData, null, salesUnlocked.isSalesUnlocked(), 2, null);
        boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null);
        boolean zIsVariant$default2 = TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.CAR_CSR_ENABLE_RECOMMENDATION_CONTENT, false, 2, null);
        boolean zIsVariant$default3 = TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.CAR_CSR_SHIFT_SORT_FILTER_BUTTON_TO_TOP, false, 2, null);
        boolean zIsVariant = tnLEvaluator.isVariant(TnLMVTValue.CAR_CSR_ENABLE_SINGLE_API, true);
        boolean zIsVariant$default4 = TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.CARS_NATIVE_ENABLE_SAVE_RECENT_SEARCHES_ANDROID, false, 2, null);
        boolean zIsVariant$default5 = TnLEvaluator.DefaultImpls.isVariant$default(tnLEvaluator, TnLMVTValue.CARS_CSR_CIS_COLOR50_GREY_TO_WHITE_CANVAS, false, 2, null);
        boolean zIsVariant2 = tnLEvaluator.isVariant(TnLMVTValue.CAR_CSR_CALIFORNIA_PRICE_DISPLAY, true);
        Boolean bool = (Boolean) savedStateHandle.m18773g(CarResultsActivity.CAR_SERP_CLOSE_BUTTON);
        InterfaceC5597e0<CarSearchResultViewState> interfaceC5597e0M25784a = C5629u0.m25784a(new CarSearchResultViewState(false, null, null, primarySearchCriteria, carSearchParamsData, false, false, zIsVariant$default, zIsVariant$default3, zIsVariant$default2, zIsVariant, null, secondarySearchCriteria$default, null, null, null, zIsVariant$default4, false, false, zIsVariant$default5, zIsVariant2, bool != null ? bool.booleanValue() : false, EvaluationDataExtensionsKt.isVariant(getEvaluateSCLazyFetchEnabled()), this.availableBrandsFromSearchResults, tnLEvaluator.isVariant(TnLMVTValue.CAR_BRL_FILTER_TOGGLE, true), false, null, getSearchEditClickType(), 101116007, null));
        this._viewState = interfaceC5597e0M25784a;
        this.viewState = interfaceC5597e0M25784a;
        this.sponsoredContentLazyFetchData = new ArrayList();
        InterfaceC5597e0<SnapshotStateMap<Integer, CarBRLResultsState>> interfaceC5597e0M25784a2 = C5629u0.m25784a(C53493s2.m167621h());
        this._brlStateMap = interfaceC5597e0M25784a2;
        this.carsBRLStateMap = interfaceC5597e0M25784a2;
        InterfaceC88748g<CarSearchResultsEffect> interfaceC88748gM278926b = C88751j.m278926b(0, null, null, 7, null);
        this._effect = interfaceC88748gM278926b;
        this.effect = C5608k.m25674Y(interfaceC88748gM278926b);
        this.searchResults = C43156c.m136081a(carResultsUseCase.getPagingFlow(), C4089e1.m18680a(this));
        this.pickUpCalendarViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.search.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarSearchResultsViewModelImpl.pickUpCalendarViewModel_delegate$lambda$4(this.f51246d);
            }
        });
        this.dropOffCalendarViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.search.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarSearchResultsViewModelImpl.dropOffCalendarViewModel_delegate$lambda$6(this.f51252d);
            }
        });
        this.apiInProgress = true;
        C84086k.m264625d(C4089e1.m18680a(this), C84060e1.m264495b(), null, new C139291(null), 2, null);
        CarSearchResultsSharedViewModel.DefaultImpls.setSearchCriteria$default(sharedViewModel, getViewState().getValue().getPrimaryCarCriteriaInput(), getViewState().getValue().getShoppingSearchCriteriaInput(), null, true, 4, null);
        setCustomerNotificationContextInput();
        handleEvents();
        initObserver();
        handleSignInSignOut();
        observeUserInactivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_action_$lambda$2(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl, CarSearchResultsEvent act) {
        Intrinsics.checkNotNullParameter(act, "act");
        carSearchResultsViewModelImpl.sendEvent(act);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addBrandToSet(ShoppingMultiSelectionField.MultiSelectionOption option) {
        String strM275373m;
        if (!Intrinsics.m123810e(option.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields().getId(), Constants.SELVEN) || (strM275373m = option.getShoppingSelectableFilterOption().getValue()) == null) {
            return;
        }
        this.availableBrandsFromSearchResults.add(strM275373m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarSearchResultViewState datesUpdated$lambda$29$lambda$27(LocalDate localDate, CarSearchResultViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        CarSearchParamsData primaryParams = setState.getPrimaryParams();
        return CarSearchResultViewState.copy$default(setState, false, null, null, null, primaryParams != null ? CarSearchParamsData.copy$default(primaryParams, null, null, null, null, localDate, null, null, null, null, null, null, null, null, null, null, null, null, null, 262127, null) : null, false, false, false, false, false, false, null, null, null, null, null, false, false, false, false, false, false, false, null, false, false, null, null, 268435439, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarSearchResultViewState datesUpdated$lambda$29$lambda$28(LocalDate localDate, CarSearchResultViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        CarSearchParamsData primaryParams = setState.getPrimaryParams();
        return CarSearchResultViewState.copy$default(setState, false, null, null, null, primaryParams != null ? CarSearchParamsData.copy$default(primaryParams, null, null, null, null, null, localDate, null, null, null, null, null, null, null, null, null, null, null, null, 262111, null) : null, false, false, false, false, false, false, null, null, null, null, null, false, false, false, false, false, false, false, null, false, false, null, null, 268435439, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarsCalendarViewModel dropOffCalendarViewModel_delegate$lambda$6(final CarSearchResultsViewModelImpl carSearchResultsViewModelImpl) {
        final CarsCalendarViewModel carsCalendarViewModel = carSearchResultsViewModelImpl.dropCalendarViewModel;
        CarSearchParamsData primaryParams = carSearchResultsViewModelImpl.getViewState().getValue().getPrimaryParams();
        LocalDate dropOffDate = primaryParams != null ? primaryParams.getDropOffDate() : null;
        CarSearchParamsData primaryParams2 = carSearchResultsViewModelImpl.getViewState().getValue().getPrimaryParams();
        carsCalendarViewModel.setTripDates(new CalendarViewModel.TripDates(dropOffDate, primaryParams2 != null ? primaryParams2.getPickUpDate() : null));
        carSearchResultsViewModelImpl.compositeDisposable.mo25118a(carsCalendarViewModel.getDatesUpdated().subscribe(new InterfaceC88517g() { // from class: com.expedia.cars.search.CarSearchResultsViewModelImpl$dropOffCalendarViewModel$2$1$1
            @Override // zs3.InterfaceC88517g
            public final void accept(CalendarViewModel.TripDates tripDates) {
                this.this$0.datesUpdated(tripDates.getStartDate(), tripDates.getEndDate(), carsCalendarViewModel, false);
            }
        }));
        return carsCalendarViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluationData evaluateSCLazyFetchEnabled_delegate$lambda$0(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl) {
        return carSearchResultsViewModelImpl.tnLEvaluator.evaluateAndLog(TnLMVTValue.MESO_CAR_BRL_REMOVE_EAGER_FETCH.getExperimentId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchSearchResults(PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C139331(primaryCarCriteriaInput, shoppingSearchCriteriaInput, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CarsCalendarViewModel getDropOffCalendarViewModel() {
        return (CarsCalendarViewModel) this.dropOffCalendarViewModel.getValue();
    }

    private final LocalDate getEndDateForDropOffCalendar() {
        LocalDate localDatePlusDays = TimeFormattersKt.today().plusDays(getPickUpCalendarViewModel().getCalendarRules().getMaxRangeFromToday());
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return localDatePlusDays;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CarsCalendarViewModel getPickUpCalendarViewModel() {
        return (CarsCalendarViewModel) this.pickUpCalendarViewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final ma.AbstractC46506w0<java.util.List<md0.SelectedValueInput>> getUpdatedSelections(md0.SelectedValueInput r6, com.expedia.cars.search.ShoppingCriteriaUpdateType r7) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.search.CarSearchResultsViewModelImpl.getUpdatedSelections(md0.t93, com.expedia.cars.search.ShoppingCriteriaUpdateType):ma.w0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleActions(CarAction action, Object args) {
        C65668f.RecommendedSortExplanation uVarM205725f;
        CarDisclaimerDialog c73015j1M205744a;
        switch (WhenMappings.$EnumSwitchMapping$0[action.getActionType().ordinal()]) {
            case 1:
                sendEvent(new CarSearchResultsEvent.UpdateSelection(new SelectedValueInput("useRewards", ShoppingSearchCriteria.APPLY_REWARD_VALUE), null, null, null, 14, null));
                this.sharedViewModel.togglePoints(true);
                break;
            case 2:
                sendEvent(new CarSearchResultsEvent.UpdateSelection(new SelectedValueInput("useRewards", ShoppingSearchCriteria.NOT_APPLY_REWARD_VALUE), null, null, null, 14, null));
                this.sharedViewModel.togglePoints(false);
                break;
            case 3:
                refreshResults();
                break;
            case 4:
                if (!(args instanceof CarsDialog)) {
                    C65668f.CarSearchResults data = getViewState().getValue().getData();
                    showEffect(new CarSearchResultsEffect.Navigate(action, (data == null || (uVarM205725f = data.getRecommendedSortExplanation()) == null || (c73015j1M205744a = uVarM205725f.getCarDisclaimerDialog()) == null) ? null : GsonExtensionsKt.toJsonString(c73015j1M205744a)));
                    break;
                } else {
                    sendEvent(new CarSearchResultsEvent.MoreCarsDialog(true, (CarsDialog) args));
                    break;
                }
                break;
            case 5:
            case 6:
                sendEvent(new CarSearchResultsEvent.UpdateFareFinderState(true, false, false, 6, null));
                break;
            case 7:
            case 8:
                Intrinsics.m123813h(args, "null cannot be cast to non-null type android.content.Context");
                navigateUserToSignInSignUp((Context) args, action.getActionType() == EnumC47048bv.f188832u ? AccountTab.SIGN_IN : AccountTab.CREATE_ACCOUNT);
                break;
            case 9:
            case 10:
            case 11:
                showEffect(new CarSearchResultsEffect.Navigate(action, args));
                break;
            case 12:
                sendEvent(new CarSearchResultsEvent.UpdateSelection(new SelectedValueInput(ShoppingSearchCriteria.KEY_SELECT_CANCELLATION, ShoppingSearchCriteria.VALUE_FREE_CANCELLATION), null, ShoppingCriteriaUpdateType.ADDED, null, 10, null));
                break;
            case 13:
                if (args != null) {
                    sendEvent(new CarSearchResultsEvent.UpdateSelection(new SelectedValueInput(ShoppingSearchCriteria.KEY_SELECT_VENDOR, (String) args), null, ShoppingCriteriaUpdateType.ADD_WITH_UPDATE, null, 10, null));
                    break;
                }
                break;
            case 14:
                if (!(args instanceof CarSearchLocation)) {
                    getAction().invoke(new CarSearchResultsEvent.UpdateFareFinderState(true, false, false, 6, null));
                    break;
                } else {
                    getAction().invoke(new CarSearchResultsEvent.UpdateLocation((CarSearchLocation) args));
                    getAction().invoke(new CarSearchResultsEvent.UpdateFareFinderState(false, false, false, 6, null));
                    break;
                }
            case 15:
                sendEvent(new CarSearchResultsEvent.UpdateSelection(null, new BooleanValueInput(ShoppingSearchCriteria.SALES_UNLOCKED_KEY, true), ShoppingCriteriaUpdateType.ADD_WITH_UPDATE, null, 9, null));
                this.salesUnlocked.setSalesUnlocked(true);
                break;
            case 16:
                sendEvent(new CarSearchResultsEvent.UpdateSelection(new SelectedValueInput(ShoppingSearchCriteria.KEY_SELECT_OFFER, ShoppingSearchCriteria.VALUE_OFFER), null, ShoppingCriteriaUpdateType.ADDED, null, 10, null));
                break;
        }
    }

    private final void handleEvents() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C139341(null), 3, null);
    }

    private final void handleSignInSignOut() {
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginStateChangeListener.getUserLoginStateChanged().distinct().subscribe(new InterfaceC88517g() { // from class: com.expedia.cars.search.CarSearchResultsViewModelImpl.handleSignInSignOut.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                CarSearchResultsViewModelImpl.this.refreshResults();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    private final void initObserver() {
        C5608k.m25664O(C5608k.m25669T(this.sharedViewModel.getViewState(), new C139361(null)), C4089e1.m18680a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarSearchResultViewState initiateSaveOnCarsEffect$lambda$24(CarsInteraction carsInteraction, CarSearchResultViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return CarSearchResultViewState.copy$default(setState, false, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, false, false, ((CarsInteraction.SaveTripItemLoadingState) carsInteraction).getIsLoading(), false, false, false, false, null, false, false, null, null, 268173311, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void logPageUsableDataAndPerformanceTracker() {
        this.pageUsableData.markAllViewsLoaded(this.systemTimeProvider.currentTimeMillis());
        Long loadTimeInMillis = this.pageUsableData.getLoadTimeInMillis();
        if (loadTimeInMillis != null) {
            this.carsTracking.trackPageUsableTime(loadTimeInMillis.longValue());
            this.carsTelemetryLogger.log(new CarsPageUsableTimeEvent(), C41077t.m123594n(new Pair("PUT", loadTimeInMillis.toString()), new Pair("pageName", this.carsTracking.getPageName() + PageUsableDataConstants.PAGE_NAME_APPEND_KEY)));
        }
        this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.CARS_SRP.getId(), null, 2, 0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateUserToSignInSignUp(Context context, AccountTab accountTab) {
        this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, accountTab, false, null, null, 48, null));
    }

    private final void observeUserInactivity() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C139371(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLastVisibleItemChanged(int lastVisibleIndex) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C139381(lastVisibleIndex, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarsCalendarViewModel pickUpCalendarViewModel_delegate$lambda$4(final CarSearchResultsViewModelImpl carSearchResultsViewModelImpl) {
        final CarsCalendarViewModel carsCalendarViewModel = carSearchResultsViewModelImpl.pickupCalendarViewModel;
        CarSearchParamsData primaryParams = carSearchResultsViewModelImpl.getViewState().getValue().getPrimaryParams();
        LocalDate pickUpDate = primaryParams != null ? primaryParams.getPickUpDate() : null;
        CarSearchParamsData primaryParams2 = carSearchResultsViewModelImpl.getViewState().getValue().getPrimaryParams();
        carsCalendarViewModel.setTripDates(new CalendarViewModel.TripDates(pickUpDate, primaryParams2 != null ? primaryParams2.getDropOffDate() : null));
        carSearchResultsViewModelImpl.compositeDisposable.mo25118a(carsCalendarViewModel.getDatesUpdated().subscribe(new InterfaceC88517g() { // from class: com.expedia.cars.search.CarSearchResultsViewModelImpl$pickUpCalendarViewModel$2$1$1
            @Override // zs3.InterfaceC88517g
            public final void accept(CalendarViewModel.TripDates tripDates) {
                this.this$0.datesUpdated(tripDates.getStartDate(), tripDates.getEndDate(), carsCalendarViewModel, true);
            }
        }));
        carSearchResultsViewModelImpl.compositeDisposable.mo25118a(carsCalendarViewModel.getDateSetObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.cars.search.CarSearchResultsViewModelImpl$pickUpCalendarViewModel$2$1$2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                CalendarViewModel.TripDates tripDates = this.this$0.getPickUpCalendarViewModel().getTripDates();
                LocalDate startDate = tripDates != null ? tripDates.getStartDate() : null;
                CalendarViewModel.TripDates tripDates2 = this.this$0.getDropOffCalendarViewModel().getTripDates();
                LocalDate startDate2 = tripDates2 != null ? tripDates2.getStartDate() : null;
                if (startDate != null) {
                    this.this$0.updateDropOffDateBasedOnPickUpDate(startDate, startDate2);
                }
            }
        }));
        return carsCalendarViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshResults() {
        PrimaryCarCriteriaInput primaryCarCriteriaInput = getViewState().getValue().getPrimaryCarCriteriaInput();
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = getViewState().getValue().getShoppingSearchCriteriaInput();
        if (primaryCarCriteriaInput == null || shoppingSearchCriteriaInput == null) {
            return;
        }
        sendEvent(new CarSearchResultsEvent.FetchResults(primaryCarCriteriaInput, shoppingSearchCriteriaInput, null, false, 12, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetFilters() {
        PrimaryCarCriteriaInput primaryCarCriteriaInput = getViewState().getValue().getPrimaryCarCriteriaInput();
        if (primaryCarCriteriaInput != null) {
            sendEvent(new CarSearchResultsEvent.FetchResults(primaryCarCriteriaInput, null, null, true, 6, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendEvent(CarSearchResultsEvent event) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C139391(event, null), 3, null);
    }

    private final void setCustomerNotificationContextInput() {
        setState(new Function1() { // from class: com.expedia.cars.search.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarSearchResultsViewModelImpl.setCustomerNotificationContextInput$lambda$26(this.f51291d, (CarSearchResultViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarSearchResultViewState setCustomerNotificationContextInput$lambda$26(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl, CarSearchResultViewState setState) {
        AbstractC46506w0 abstractC46506w0M146517a;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        PrimaryCarCriteriaInput primaryCarCriteriaInput = carSearchResultsViewModelImpl.getViewState().getValue().getPrimaryCarCriteriaInput();
        if (primaryCarCriteriaInput != null) {
            AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
            AbstractC46506w0 abstractC46506w0 = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            AbstractC46506w0 abstractC46506w02 = null;
            AbstractC46506w0 abstractC46506w03 = null;
            AbstractC46506w0 abstractC46506w04 = null;
            AbstractC46506w0 abstractC46506w05 = null;
            abstractC46506w0M146517a = new AbstractC46506w0.Present(new CustomerNotificationOptionalContextInput(abstractC46506w02, new AbstractC46506w0.Present(C41062e.m123518e(new CustomerNotificationOptionalContextJourneyCriteriaInput(bVar.m146519c(new DateRangeInput(new DateInput(primaryCarCriteriaInput.getDropOffDateTime().getDay(), primaryCarCriteriaInput.getDropOffDateTime().getMonth(), primaryCarCriteriaInput.getDropOffDateTime().getYear()), new DateInput(primaryCarCriteriaInput.getPickUpDateTime().getDay(), primaryCarCriteriaInput.getPickUpDateTime().getMonth(), primaryCarCriteriaInput.getPickUpDateTime().getYear()))), bVar.m146519c(new CustomerNotificationOptionalContextJourneyCriteriaLocationInput(abstractC46506w0, null, primaryCarCriteriaInput.getPickUpLocation().m161440f(), 3, null)), abstractC46506w0, 4, defaultConstructorMarker))), abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w0, 61, defaultConstructorMarker));
        } else {
            abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
        }
        return CarSearchResultViewState.copy$default(setState, false, null, null, null, null, false, false, false, false, false, false, null, null, abstractC46506w0M146517a, null, null, false, false, false, false, false, false, false, null, false, false, null, null, 268427263, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(Function1<? super CarSearchResultViewState, CarSearchResultViewState> reducer) {
        this._viewState.setValue(reducer.invoke(getViewState().getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(CarSearchResultsEffect effect) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C139401(effect, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateBRLState(BrandResultsListingCarsAdQuery.Data cVar, Integer num, Boolean bool, Continuation<? super Unit> continuation) {
        Object objM264606g = C84078i.m264606g(C84060e1.m264496c(), new C139412(cVar, num, bool, null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }

    public static /* synthetic */ Object updateBRLState$default(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl, BrandResultsListingCarsAdQuery.Data cVar, Integer num, Boolean bool, Continuation continuation, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            bool = null;
        }
        return carSearchResultsViewModelImpl.updateBRLState(cVar, num, bool, continuation);
    }

    private final void updateDataOnSuccess(CarSearchResultViewState carSearchResultViewState, C65668f.CarSearchResults iVar) {
        logPageUsableDataAndPerformanceTracker();
        CarSearchResultsSharedViewModel carSearchResultsSharedViewModel = this.sharedViewModel;
        PrimaryCarCriteriaInput primaryCarCriteriaInput = getViewState().getValue().getPrimaryCarCriteriaInput();
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = carSearchResultViewState.getShoppingSearchCriteriaInput();
        ShoppingCriteriaUpdateType shoppingCriteriaUpdateType = ShoppingCriteriaUpdateType.ADD_WITH_UPDATE;
        String strM205737a = iVar.getCarsShoppingContext().getSearchId();
        if (strM205737a == null) {
            strM205737a = "";
        }
        CarSearchResultsSharedViewModel.DefaultImpls.setSearchCriteria$default(carSearchResultsSharedViewModel, primaryCarCriteriaInput, ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInput, null, null, null, null, getUpdatedSelections(new SelectedValueInput("searchId", strM205737a), shoppingCriteriaUpdateType), 15, null), iVar.getSortAndFilter().getShoppingSortAndFilters(), false, 8, null);
        this.carsMapSharedViewModel.updateProgressBarState(false);
        C65668f.Map mapData = this.carsMapSharedViewModel.getMapData().getValue().getMapData();
        if (mapData != null) {
            int iHashCode = mapData.hashCode();
            C65668f.Map rVarM205724e = iVar.getMap();
            if (iHashCode != (rVarM205724e != null ? rVarM205724e.hashCode() : 0)) {
                this.carsMapSharedViewModel.updateFloatingButtonPositionState(CarMapView.CardState.CLOSED);
                CarMapView carMapView = SingleTonMapView.INSTANCE.getCarMapView();
                if (carMapView != null) {
                    carMapView.hideFooterIfVisible();
                }
            }
        }
        this.carsMapSharedViewModel.updateMapData(new CarMapData(iVar.getMap()));
        if (getCurrentScreen().getValue() == ViewType.MAP) {
            logPageUsableDataAndPerformanceTracker();
        }
    }

    private final void updateDatesForDropOffCalendar(LocalDate startDate) {
        LocalDate localDatePlusDays = startDate.plusDays(1);
        LocalDate endDateForDropOffCalendar = getEndDateForDropOffCalendar();
        Intrinsics.m123812g(localDatePlusDays);
        getDropOffCalendarViewModel().getDatesUpdated().onNext(new CalendarViewModel.TripDates(TimeFormattersKt.earliestDate(localDatePlusDays, endDateForDropOffCalendar), null));
        getDropOffCalendarViewModel().getDateSetObservable().onNext(Unit.f159932a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDropOffDateBasedOnPickUpDate(LocalDate pickUpDate, LocalDate dropOffDate) {
        getDropOffCalendarViewModel().getCalendarRules().setDateRangeForSelection(pickUpDate, getEndDateForDropOffCalendar());
        if (dropOffDate == null || dropOffDate.isBefore(pickUpDate)) {
            updateDatesForDropOffCalendar(pickUpDate);
        }
    }

    public static /* synthetic */ void updateLocation$default(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl, SuggestionV4 suggestionV4, Boolean bool, String str, String str2, SuggestionV4.LatLng latLng, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            suggestionV4 = null;
        }
        if ((i14 & 16) != 0) {
            latLng = null;
        }
        if ((i14 & 32) != 0) {
            z14 = false;
        }
        carSearchResultsViewModelImpl.updateLocation(suggestionV4, bool, str, str2, latLng, z14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.expedia.cars.search.CarSearchResultViewState updateLocation$lambda$34(java.lang.Boolean r32, com.expedia.bookings.data.SuggestionV4.LatLng r33, java.lang.String r34, java.lang.String r35, boolean r36, com.expedia.bookings.data.SuggestionV4 r37, com.expedia.cars.search.CarSearchResultsViewModelImpl r38, com.expedia.cars.search.CarSearchResultViewState r39) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.search.CarSearchResultsViewModelImpl.updateLocation$lambda$34(java.lang.Boolean, com.expedia.bookings.data.SuggestionV4$LatLng, java.lang.String, java.lang.String, boolean, com.expedia.bookings.data.SuggestionV4, com.expedia.cars.search.CarSearchResultsViewModelImpl, com.expedia.cars.search.CarSearchResultViewState):com.expedia.cars.search.CarSearchResultViewState");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.expedia.cars.search.CarSearchResultViewState updateLocationFromRecentSearch$lambda$32$lambda$31(com.expedia.bookings.data.cars.RecentSearchInfo r41, com.expedia.bookings.data.cars.RecentSearchInfo r42, com.expedia.cars.search.CarSearchResultsViewModelImpl r43, com.expedia.cars.search.CarSearchResultViewState r44) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.search.CarSearchResultsViewModelImpl.updateLocationFromRecentSearch$lambda$32$lambda$31(com.expedia.bookings.data.cars.RecentSearchInfo, com.expedia.bookings.data.cars.RecentSearchInfo, com.expedia.cars.search.CarSearchResultsViewModelImpl, com.expedia.cars.search.CarSearchResultViewState):com.expedia.cars.search.CarSearchResultViewState");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSecondaryCriteria(CarSearchResultsEvent.UpdateSelection event) {
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = getViewState().getValue().getShoppingSearchCriteriaInput();
        List<BooleanValueInput> listM146515a = shoppingSearchCriteriaInput.m150478c().m146515a();
        if (event.getSelection() == null || (abstractC46506w0M150482g = getUpdatedSelections(event.getSelection(), event.getCriteriaType())) == null) {
            abstractC46506w0M150482g = shoppingSearchCriteriaInput.m150482g();
        }
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0 = abstractC46506w0M150482g;
        AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
        ArrayList arrayList = null;
        if (listM146515a != null) {
            List<BooleanValueInput> list = listM146515a;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (BooleanValueInput c47865fu : list) {
                String strM150161a = c47865fu.getId();
                BooleanValueInput c47865fu2 = event.getBoolean();
                if (Intrinsics.m123810e(strM150161a, c47865fu2 != null ? c47865fu2.getId() : null)) {
                    c47865fu = event.getBoolean();
                }
                arrayList2.add(c47865fu);
            }
            arrayList = arrayList2;
        }
        CarSearchResultsSharedViewModel.DefaultImpls.setSearchCriteria$default(this.sharedViewModel, null, ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInput, bVar.m146519c(arrayList), null, null, null, abstractC46506w0, 14, null), null, true, 5, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateStateOnNetworkCall(final InvokeStatus<C65668f.Data> status) {
        setState(new Function1() { // from class: com.expedia.cars.search.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarSearchResultsViewModelImpl.updateStateOnNetworkCall$lambda$11(status, this, (CarSearchResultViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.expedia.cars.search.CarSearchResultViewState updateStateOnNetworkCall$lambda$11(com.expedia.bookings.utils.InvokeStatus r32, com.expedia.cars.search.CarSearchResultsViewModelImpl r33, com.expedia.cars.search.CarSearchResultViewState r34) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.search.CarSearchResultsViewModelImpl.updateStateOnNetworkCall$lambda$11(com.expedia.bookings.utils.InvokeStatus, com.expedia.cars.search.CarSearchResultsViewModelImpl, com.expedia.cars.search.CarSearchResultViewState):com.expedia.cars.search.CarSearchResultViewState");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTraceIdsMap(Object response, String traceId) {
        getTraceIdsMap().put(response, traceId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String viewId_delegate$lambda$1(CarSearchResultsViewModelImpl carSearchResultsViewModelImpl) {
        return carSearchResultsViewModelImpl.experimentProvider.resolveExperiment(EnumC78671a.f322494a4.getId()).isControl() ? ScreenId.CARS_SRP.getId() : "";
    }

    public final void buildSetForAvailableBrandsOnSrp(CarsSearchResultsQuery.CarSearchResults carSearchResults) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C139301(carSearchResults, this, null), 3, null);
    }

    public final ProductShoppingCriteriaInput convertToProductShoppingCriteriaInput(@NotNull ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        Intrinsics.checkNotNullParameter(shoppingSearchCriteriaInput, "shoppingSearchCriteriaInput");
        PrimaryCarCriteriaInput primaryCarCriteriaInput = getViewState().getValue().getPrimaryCarCriteriaInput();
        if (primaryCarCriteriaInput == null) {
            return null;
        }
        return new ProductShoppingCriteriaInput(new PrimaryProductShoppingCriteriaInput(new AbstractC46506w0.Present(primaryCarCriteriaInput), null, null, null, null, 30, null), new AbstractC46506w0.Present(shoppingSearchCriteriaInput));
    }

    public final void datesUpdated(final LocalDate startDate, LocalDate endDate, @NotNull CalendarViewModel calendarViewModel, boolean isPickup) {
        Intrinsics.checkNotNullParameter(calendarViewModel, "calendarViewModel");
        calendarViewModel.setTripDates(new CalendarViewModel.TripDates(startDate, endDate));
        if (startDate != null) {
            if (isPickup) {
                setState(new Function1() { // from class: com.expedia.cars.search.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarSearchResultsViewModelImpl.datesUpdated$lambda$29$lambda$27(startDate, (CarSearchResultViewState) obj);
                    }
                });
            } else {
                setState(new Function1() { // from class: com.expedia.cars.search.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarSearchResultsViewModelImpl.datesUpdated$lambda$29$lambda$28(startDate, (CarSearchResultViewState) obj);
                    }
                });
            }
        }
    }

    public final void fetchCarsBRLData(SponsoredContentPlacement.SponsoredContentContext data, int placement) {
        InterfaceC84103o0 interfaceC84103o0M18680a = C4089e1.m18680a(this);
        if (data == null || placement == -1) {
            C84086k.m264625d(interfaceC84103o0M18680a, null, null, new C139311(placement, null), 3, null);
            return;
        }
        String strM196004a = C62978d.m196004a(placement);
        this.rumTrackerProvider.trackEvent(new ComponentStart(getViewId(), strM196004a, null, 4, null));
        CarBRLDataResultsUseCase carBRLDataResultsUseCase = this.carBRLDataResultsUseCase;
        String strM271939a = data.getPageName();
        AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
        String strM271942d = data.getVariant();
        if (strM271942d == null) {
            strM271942d = "";
        }
        SponsoredContentContextInput sl3Var = new SponsoredContentContextInput(strM271939a, data.getSponsoredContentId(), null, bVar.m146518b(strM271942d), 4, null);
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.sharedViewModel.getViewState().getValue().getShoppingSearchCriteriaInput();
        C84086k.m264625d(interfaceC84103o0M18680a, C84060e1.m264495b(), null, new C139322(carBRLDataResultsUseCase.doWork(new CarBRLDataResultsUseCase.CarBRLRequest(sl3Var, shoppingSearchCriteriaInput != null ? convertToProductShoppingCriteriaInput(shoppingSearchCriteriaInput) : null)), this, placement, strM196004a, null), 2, null);
    }

    @Override // com.expedia.cars.search.CarSearchResultsViewModel
    @NotNull
    public Function1<CarSearchResultsEvent, Unit> getAction() {
        return new Function1() { // from class: com.expedia.cars.search.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarSearchResultsViewModelImpl._get_action_$lambda$2(this.f51265d, (CarSearchResultsEvent) obj);
            }
        };
    }

    public final boolean getApiInProgress() {
        return this.apiInProgress;
    }

    @NotNull
    public final HashSet<String> getAvailableBrandsFromSearchResults() {
        return this.availableBrandsFromSearchResults;
    }

    @Override // com.expedia.cars.search.CarSearchResultsViewModel
    @NotNull
    public CarsCalendarViewModel getCalendarViewModel(boolean isDropOff) {
        return isDropOff ? getDropOffCalendarViewModel() : getPickUpCalendarViewModel();
    }

    public final int getCarBRLPreFetchIndex() {
        return EvaluationDataExtensionsKt.isVariantOne(getEvaluateSCLazyFetchEnabled()) ? 3 : 2;
    }

    @Override // com.expedia.cars.search.CarSearchResultsViewModel
    @NotNull
    /* renamed from: getCarMapSharedViewModel, reason: from getter */
    public CarMapSharedViewModel getCarsMapSharedViewModel() {
        return this.carsMapSharedViewModel;
    }

    @Override // com.expedia.cars.search.CarSearchResultsViewModel
    @NotNull
    public InterfaceC5625s0<SnapshotStateMap<Integer, CarBRLResultsState>> getCarsBRLStateMap() {
        return this.carsBRLStateMap;
    }

    @NotNull
    public final CarMapSharedViewModel getCarsMapSharedViewModel() {
        return this.carsMapSharedViewModel;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.cars.search.CarSearchResultsViewModel
    @NotNull
    public InterfaceC53449i1<ViewType> getCurrentScreen() {
        return this.currentScreen;
    }

    @Override // com.expedia.cars.search.CarSearchResultsViewModel
    @NotNull
    public InterfaceC5604i<CarSearchResultsEffect> getEffect() {
        return this.effect;
    }

    @NotNull
    public final EvaluationData getEvaluateSCLazyFetchEnabled() {
        return (EvaluationData) this.evaluateSCLazyFetchEnabled.getValue();
    }

    @NotNull
    public final HashSet<String> getImpressions() {
        return this.impressions;
    }

    @NotNull
    public final InterfaceC5605i0<CarSearchResultsEvent> getOneShotEvents() {
        return this.oneShotEvents;
    }

    @Override // com.expedia.cars.search.CarSearchResultsViewModel
    @NotNull
    public UISPrimePageIdentity getPageIdentity() {
        return new UISPrimePageIdentity(UISConstants.UISPrimeFunnelLocationType.SEARCH.getValue(), UISConstants.UISPrimeProductType.CARS.getValue(), "App.Car-Search.native");
    }

    @NotNull
    public final SalesUnlocked getSalesUnlocked() {
        return this.salesUnlocked;
    }

    @NotNull
    public final EnumC55896a getSearchEditClickType() {
        return EvaluationDataExtensionsKt.isVariant(this.tnLEvaluator.evaluateAndLog(TnLMVTValue.CARS_APP_HYGIENE_ISSUES.getExperimentId())) ? EnumC55896a.f221788d : EnumC55896a.f221789e;
    }

    @Override // com.expedia.cars.search.CarSearchResultsViewModel
    @NotNull
    public InterfaceC5604i<C43175l0<CarsSearchResultsQuery.CarSearchListing>> getSearchResults() {
        return this.searchResults;
    }

    @NotNull
    public final CarSearchResultsSharedViewModel getSharedViewModel() {
        return this.sharedViewModel;
    }

    @NotNull
    public final List<SponsoredContentLazyFetchData> getSponsoredContentLazyFetchData() {
        return this.sponsoredContentLazyFetchData;
    }

    @Override // com.expedia.cars.search.CarSearchResultsViewModel
    @NotNull
    public StringSource getStringSource() {
        return this.stringSource;
    }

    @Override // com.expedia.cars.search.CarSearchResultsViewModel
    @NotNull
    public Map<Object, String> getTraceIdsMap() {
        return new LinkedHashMap();
    }

    @NotNull
    public final TripsNavUtils getTripsNavUtils() {
        return this.tripsNavUtils;
    }

    @Override // com.expedia.cars.search.CarSearchResultsViewModel
    @NotNull
    public TripsSaveItemVM getTripsSaveItemVM(@NotNull TripsSaveItem tripsSaveItem) {
        Intrinsics.checkNotNullParameter(tripsSaveItem, "tripsSaveItem");
        return this.sharedViewModel.getTripsSaveItemVM(tripsSaveItem);
    }

    @NotNull
    public final String getViewId() {
        return (String) this.viewId.getValue();
    }

    @Override // com.expedia.cars.search.CarSearchResultsViewModel
    @NotNull
    public InterfaceC5625s0<CarSearchResultViewState> getViewState() {
        return this.viewState;
    }

    public final void initiateSaveOnCarsEffect(@NotNull View view, @NotNull final CarsInteraction carsInteraction) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(carsInteraction, "carsInteraction");
        if (carsInteraction instanceof CarsInteraction.SaveTripItemLoadingState) {
            setState(new Function1() { // from class: com.expedia.cars.search.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CarSearchResultsViewModelImpl.initiateSaveOnCarsEffect$lambda$24(carsInteraction, (CarSearchResultViewState) obj);
                }
            });
        } else {
            if (!(carsInteraction instanceof CarsInteraction.SaveTripItemResponse)) {
                throw new NoWhenBranchMatchedException();
            }
            this.tripsViewDataHandler.handle(view, null, ((CarsInteraction.SaveTripItemResponse) carsInteraction).getTripsViewData());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        this.compositeDisposable.dispose();
        super.onCleared();
        this.rumTrackerProvider.trackEvent(new ViewUnload(ScreenId.CARS_SRP.getId(), null, 2, 0 == true ? 1 : 0));
    }

    public final void onSponsoredAdClick(@NotNull CarSearchResultsEvent.SponsoredAdClick event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String id4 = ScreenId.CARS_SRP.getId();
        MeSoRumUtilsKt.getAdUrlWithSourceInfoForTracking$default(id4, "BRL", event.getBrlCarsAdFragment().getHeading(), null, null, event.getActionUrl(), getTraceIdsMap().get(event.getBrlCarsAdFragment()), MeSoRumUtilsKt.sendCustomActionToRum(this.rumTrackerProvider, id4), MeSoRumUtilsKt.sendErrorToRum(this.rumTrackerProvider, id4), 24, null);
    }

    public final void setApiInProgress(boolean z14) {
        this.apiInProgress = z14;
    }

    public final void setAvailableBrandsFromSearchResults(@NotNull HashSet<String> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "<set-?>");
        this.availableBrandsFromSearchResults = hashSet;
    }

    public final void updateLocation(final SuggestionV4 suggestionV4, final Boolean isDest, final String displayName, final String giaid, final SuggestionV4.LatLng coordinates, final boolean doUpdatePrimaryCarCriteriaInput) {
        if (((giaid == null || StringsKt.m130339n0(giaid)) && (displayName == null || StringsKt.m130339n0(displayName))) || isDest == null) {
            return;
        }
        setState(new Function1() { // from class: com.expedia.cars.search.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarSearchResultsViewModelImpl.updateLocation$lambda$34(isDest, coordinates, giaid, displayName, doUpdatePrimaryCarCriteriaInput, suggestionV4, this, (CarSearchResultViewState) obj);
            }
        });
    }

    public final void updateLocationFromRecentSearch(final RecentSearchInfo recentSearchInfo) {
        if (recentSearchInfo != null) {
            getAction().invoke(new CarSearchResultsEvent.SendAnalytics(new CarAnalytics("", LinkName.RECENT_SEARCH_CLICKED, RefererId.RECENT_SEARCH_CLICKED)));
            setState(new Function1() { // from class: com.expedia.cars.search.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CarSearchResultsViewModelImpl.updateLocationFromRecentSearch$lambda$32$lambda$31(recentSearchInfo, recentSearchInfo, this, (CarSearchResultViewState) obj);
                }
            });
            this.pickupCalendarViewModel.setTripDates(new CalendarViewModel.TripDates(recentSearchInfo.getPickupDate(), recentSearchInfo.getDropOffDate()));
            this.dropCalendarViewModel.setTripDates(new CalendarViewModel.TripDates(recentSearchInfo.getPickupDate(), recentSearchInfo.getDropOffDate()));
        }
    }

    public final void updateViewStateToSrp() {
        getCurrentScreen().setValue(ViewType.SRP);
        this.carsMapSharedViewModel.updateFloatingButtonPositionState(CarMapView.CardState.CLOSED);
        this.carsMapSharedViewModel.updateProgressBarState(false);
    }

    public static /* synthetic */ void getCompositeDisposable$annotations() {
    }

    public static /* synthetic */ void getOneShotEvents$annotations() {
    }

    public static /* synthetic */ void getSponsoredContentLazyFetchData$annotations() {
    }
}
