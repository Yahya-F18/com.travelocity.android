package com.expedia.cars.detail;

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
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expedia.analytics.legacy.uisprime.UISConstants;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.InvokeError;
import com.expedia.bookings.utils.InvokeStatus;
import com.expedia.cars.C13193R;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.analytics.clickstream.CarsMapAnalyticsTracking;
import com.expedia.cars.common.BaseComponentsKt;
import com.expedia.cars.common.CarsInteraction;
import com.expedia.cars.components.oneKey.OneKeyEvents;
import com.expedia.cars.components.oneKey.OneKeyEventsKt;
import com.expedia.cars.data.CarSearchParamsDataKt;
import com.expedia.cars.data.details.Accessory;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.AvailableAccessories;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CarDetails;
import com.expedia.cars.data.details.CarDetailsMap;
import com.expedia.cars.data.details.CommonDialog;
import com.expedia.cars.data.details.DetailQuery;
import com.expedia.cars.data.details.DetailQueryKt;
import com.expedia.cars.detail.CarDetailEvents;
import com.expedia.cars.detail.CarDetailViewEffect;
import com.expedia.cars.detail.CarDetailViewModelImpl;
import com.expedia.cars.domain.CarDetailsUseCase;
import com.expedia.cars.performance.CarInfositeComponentsKt;
import com.expedia.cars.shared.CarResultsActivity;
import com.expedia.cars.shared.CarSearchResultsSharedViewModel;
import com.expedia.cars.shared.CarsDetailSharedState;
import com.expedia.cars.telemetry.CarsDetailAPIError;
import com.expedia.cars.telemetry.CarsPageUsableTimeEvent;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import com.expedia.cars.telemetry.NativeCarsAPIParseError;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarsKeyRentalPolicy;
import com.expedia.cars.utils.CarsMapOnPdp;
import com.expedia.cars.utils.Logger;
import com.expedia.cars.utils.NetworkExceptions;
import com.expedia.cars.utils.RewardsPointSelection;
import com.expedia.cars.utils.StringExtensionsKt;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.util.ApolloResponseExtensionsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import du3.C23268a;
import fw3.C28469j;
import java.util.List;
import java.util.Map;
import kb2.TripsSaveItemVM;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41407m;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.CustomerNotificationOptionalContextInput;
import md0.CustomerNotificationOptionalContextJourneyCriteriaInput;
import md0.CustomerNotificationOptionalContextJourneyCriteriaLocationInput;
import md0.DateInput;
import md0.DateRangeInput;
import md0.EnumC47048bv;
import md0.EnumC52003zu;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p348jg.AndroidPropertyCheckoutPrepareCheckoutMutation;
import s30.TripsSaveItem;
import s72.UISPrimePageIdentity;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUnload;
import tj0.ViewUsable;
import tl.CarAnalytics;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: CarDetailViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000î\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B¹\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012$\b\u0001\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\t0\u0007\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0017\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101J(\u00106\u001a\u00020/2\u0017\u00105\u001a\u0013\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020302¢\u0006\u0002\b4H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020/H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020/H\u0002¢\u0006\u0004\b:\u00109J\u0017\u0010=\u001a\u00020\n2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J'\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010@\u001a\u00020?2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0AH\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020/2\u0006\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020/H\u0002¢\u0006\u0004\bK\u00109J\u000f\u0010L\u001a\u00020/H\u0002¢\u0006\u0004\bL\u00109J\u000f\u0010M\u001a\u00020/H\u0002¢\u0006\u0004\bM\u00109J\u0017\u0010P\u001a\u00020/2\u0006\u0010O\u001a\u00020NH\u0002¢\u0006\u0004\bP\u0010QJ\u0019\u0010R\u001a\u00020?2\b\u0010<\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020/H\u0002¢\u0006\u0004\bT\u00109J9\u0010\\\u001a\u00020/2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\n0U2\u0006\u0010X\u001a\u00020W2\b\u0010Y\u001a\u0004\u0018\u00010\n2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0002¢\u0006\u0004\b\\\u0010]J!\u0010a\u001a\u00020/2\u0006\u0010_\u001a\u00020^2\b\u0010`\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\ba\u0010bJ\u001f\u0010g\u001a\u00020/2\u0006\u0010d\u001a\u00020c2\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010k\u001a\u00020\n2\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bk\u0010lJ!\u0010o\u001a\u00020\n2\u0006\u0010m\u001a\u00020\n2\b\u0010n\u001a\u0004\u0018\u00010iH\u0002¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020/H\u0002¢\u0006\u0004\bq\u00109J\u0017\u0010s\u001a\u00020r2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020?H\u0016¢\u0006\u0004\bu\u0010vJ\u001d\u0010{\u001a\u00020/2\u0006\u0010x\u001a\u00020w2\u0006\u0010z\u001a\u00020y¢\u0006\u0004\b{\u0010|J\u000f\u0010~\u001a\u00020}H\u0016¢\u0006\u0004\b~\u0010\u007fJ\u0013\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0011\u0010\u0083\u0001\u001a\u00020?H\u0016¢\u0006\u0005\b\u0083\u0001\u0010vJ\u0013\u0010\u0085\u0001\u001a\u00030\u0084\u0001H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0011\u0010\u0087\u0001\u001a\u00020/H\u0014¢\u0006\u0005\b\u0087\u0001\u00109R\u0015\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0004\u0010\u0088\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010\u0089\u0001R1\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\t0\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010\u008a\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010\u008b\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u008c\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u008d\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u008e\u0001R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u008f\u0001R\u0015\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010\u0090\u0001R\u0015\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010\u0091\u0001R\u0015\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010\u0092\u0001R\u0015\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010\u0093\u0001R\u0015\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010\u0094\u0001R\u0015\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b$\u0010\u0095\u0001R\u0015\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010\u0096\u0001R\u0015\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b(\u0010\u0097\u0001R\u0015\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b*\u0010\u0098\u0001R\u001f\u0010\u009c\u0001\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0005\b\u009b\u0001\u0010vR\u001e\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u0002030\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R&\u0010¡\u0001\u001a\t\u0012\u0004\u0012\u0002030 \u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001R\u001e\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020G0¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R$\u0010H\u001a\t\u0012\u0004\u0012\u00020G0¨\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bH\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001R\u001f\u0010®\u0001\u001a\n\u0012\u0005\u0012\u00030\u00ad\u00010¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R$\u0010±\u0001\u001a\n\u0012\u0005\u0012\u00030\u00ad\u00010°\u00018\u0006¢\u0006\u0010\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001R#\u0010_\u001a\u000f\u0012\u0005\u0012\u00030\u00ad\u0001\u0012\u0004\u0012\u00020/028VX\u0096\u0004¢\u0006\b\u001a\u0006\bµ\u0001\u0010¶\u0001¨\u0006·\u0001"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailViewModelImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/cars/detail/CarDetailViewModel;", "Lcom/expedia/cars/detail/CarsRepository;", "carsRepository", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/cars/domain/CarDetailsUseCase;", "carDetailsUseCase", "Lcom/expedia/cars/analytics/CarsTracking;", "tracking", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/cars/shared/CarsDetailSharedState;", "carsDetailSharedState", "Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;", "sharedViewModel", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "carsTelemetryLogger", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSale", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/cars/analytics/clickstream/CarsMapAnalyticsTracking;", "clickStreamTracking", "<init>", "(Lcom/expedia/cars/detail/CarsRepository;Lcom/expedia/bookings/server/EndpointProviderInterface;Ljava/util/Map;Lcom/expedia/cars/domain/CarDetailsUseCase;Lcom/expedia/cars/analytics/CarsTracking;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/cars/shared/CarsDetailSharedState;Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/cars/telemetry/CarsTelemetryLogger;Landroidx/lifecycle/s0;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Ltj0/c0;Lcom/expedia/cars/analytics/clickstream/CarsMapAnalyticsTracking;)V", "Ls30/zj;", "tripsSaveItem", "", "updateTripSaveItemVM", "(Ls30/zj;)V", "Lkotlin/Function1;", "Lcom/expedia/cars/detail/DetailViewState;", "Lkotlin/ExtensionFunctionType;", "reducer", "setState", "(Lkotlin/jvm/functions/Function1;)V", "initRequest", "()V", "logPageUsableTimePerformanceEvent", "", "throwable", "getErrorMessage", "(Ljava/lang/Throwable;)Ljava/lang/String;", "", "updatePrice", "Lcom/expedia/bookings/utils/InvokeStatus;", "Lcom/expedia/cars/data/details/CarDetails;", "status", "Lcom/expedia/cars/detail/DetailError;", "getDetailError", "(ZLcom/expedia/bookings/utils/InvokeStatus;)Lcom/expedia/cars/detail/DetailError;", "Lcom/expedia/cars/detail/CarDetailViewEffect;", "effect", "showEffect", "(Lcom/expedia/cars/detail/CarDetailViewEffect;)V", "handleEvents", "hideNoInternetDialogue", "hideErrorDialogue", "Lcom/expedia/cars/detail/CarDetailEvents$FirePrepareCheckoutMutation;", "event", "firePrepareCheckout", "(Lcom/expedia/cars/detail/CarDetailEvents$FirePrepareCheckoutMutation;)V", "isNetworkException", "(Ljava/lang/Throwable;)Z", "handleSignInSignOut", "", "selectedAccessory", "Lcom/expedia/cars/utils/RewardsPointSelection;", "rewardsPointSelection", "optionToken", "Lmd0/zu;", "optionAction", "fetchDetails", "(Ljava/util/List;Lcom/expedia/cars/utils/RewardsPointSelection;Ljava/lang/String;Lmd0/zu;)V", "Lcom/expedia/cars/data/details/Action;", "action", "args", "handleActions", "(Lcom/expedia/cars/data/details/Action;Ljava/lang/Object;)V", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/androidcommon/signin/AccountTab;", "accountTab", "navigateUserToSignInSignUp", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/signin/AccountTab;)V", "Lcom/expedia/cars/data/details/DetailQuery;", "detailQuery", "getContinuationContextualId", "(Lcom/expedia/cars/data/details/DetailQuery;)Ljava/lang/String;", "hostUrl", "data", "checkoutURL", "(Ljava/lang/String;Lcom/expedia/cars/data/details/DetailQuery;)Ljava/lang/String;", "setCustomerNotificationContextInput", "Lkb2/s1;", "getTripsSaveItemVM", "(Ls30/zj;)Lkb2/s1;", "shouldUsePrepareCheckoutMutation", "()Z", "Landroid/view/View;", "view", "Lcom/expedia/cars/common/CarsInteraction;", "carsInteraction", "initiateSaveOnCarsEffect", "(Landroid/view/View;Lcom/expedia/cars/common/CarsInteraction;)V", "Ls72/s;", "getPageIdentity", "()Ls72/s;", "Lcom/expedia/cars/utils/CarsKeyRentalPolicy;", "showKeyRentalPolicy", "()Lcom/expedia/cars/utils/CarsKeyRentalPolicy;", "showReassuranceMessage", "Lcom/expedia/cars/utils/CarsMapOnPdp;", "showMapsOnPDP", "()Lcom/expedia/cars/utils/CarsMapOnPdp;", "onCleared", "Lcom/expedia/cars/detail/CarsRepository;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Ljava/util/Map;", "Lcom/expedia/cars/domain/CarDetailsUseCase;", "Lcom/expedia/cars/analytics/CarsTracking;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/cars/shared/CarSearchResultsSharedViewModel;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "Landroidx/lifecycle/s0;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Ltj0/c0;", "Lcom/expedia/cars/analytics/clickstream/CarsMapAnalyticsTracking;", "oneKeyLoyaltyFeatureToggle$delegate", "Lkotlin/Lazy;", "getOneKeyLoyaltyFeatureToggle", "oneKeyLoyaltyFeatureToggle", "Law3/e0;", "_viewState", "Law3/e0;", "Law3/s0;", "viewState", "Law3/s0;", "getViewState", "()Law3/s0;", "Lzv3/g;", "_effect", "Lzv3/g;", "Law3/i;", "Law3/i;", "getEffect", "()Law3/i;", "Law3/d0;", "Lcom/expedia/cars/detail/CarDetailEvents;", "_oneShotEvents", "Law3/d0;", "Law3/i0;", "oneShotEvents", "Law3/i0;", "getOneShotEvents", "()Law3/i0;", "getAction", "()Lkotlin/jvm/functions/Function1;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarDetailViewModelImpl extends AbstractC4086d1 implements CarDetailViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC88748g<CarDetailViewEffect> _effect;

    @NotNull
    private final InterfaceC5595d0<CarDetailEvents> _oneShotEvents;

    @NotNull
    private final InterfaceC5597e0<DetailViewState> _viewState;

    @NotNull
    private final CarDetailsUseCase carDetailsUseCase;

    @NotNull
    private final CarsRepository carsRepository;

    @NotNull
    private final CarsTelemetryLogger carsTelemetryLogger;

    @NotNull
    private final CarsMapAnalyticsTracking clickStreamTracking;

    @NotNull
    private final InterfaceC5604i<CarDetailViewEffect> effect;

    @NotNull
    private final EndpointProviderInterface endPointProvider;

    @NotNull
    private final Map<Component, Map<String, Object>> extensions;

    /* renamed from: oneKeyLoyaltyFeatureToggle$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy oneKeyLoyaltyFeatureToggle;

    @NotNull
    private final InterfaceC5605i0<CarDetailEvents> oneShotEvents;

    @NotNull
    private final PageUsableData pageUsableData;

    @NotNull
    private final PointOfSaleSource pointOfSale;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final C4135s0 savedStateHandle;

    @NotNull
    private final CarSearchResultsSharedViewModel sharedViewModel;

    @NotNull
    private final SignInLauncher signInLauncher;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    @NotNull
    private final CarsTracking tracking;

    @NotNull
    private final TripsViewDataHandler tripsViewDataHandler;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final InterfaceC5625s0<DetailViewState> viewState;

    /* compiled from: CarDetailViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.detail.CarDetailViewModelImpl$1", m123675f = "CarDetailViewModelImpl.kt", m123676l = {161}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.detail.CarDetailViewModelImpl$1 */
    public static final class C137281 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: CarDetailViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expedia.cars.detail.CarDetailViewModelImpl$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ CarDetailViewModelImpl this$0;

            public AnonymousClass1(CarDetailViewModelImpl carDetailViewModelImpl) {
                this.this$0 = carDetailViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Removed duplicated region for block: B:22:0x00be  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static final com.expedia.cars.detail.DetailViewState emit$lambda$1(com.expedia.bookings.utils.InvokeStatus r47, com.expedia.cars.detail.CarDetailViewModelImpl r48, com.expedia.cars.detail.DetailViewState r49) {
                /*
                    Method dump skipped, instructions count: 436
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.detail.CarDetailViewModelImpl.C137281.AnonymousClass1.emit$lambda$1(com.expedia.bookings.utils.InvokeStatus, com.expedia.cars.detail.CarDetailViewModelImpl, com.expedia.cars.detail.DetailViewState):com.expedia.cars.detail.DetailViewState");
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((InvokeStatus<CarDetails>) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(final InvokeStatus<CarDetails> invokeStatus, Continuation<? super Unit> continuation) {
                InterfaceC5597e0 interfaceC5597e0 = this.this$0._viewState;
                final CarDetailViewModelImpl carDetailViewModelImpl = this.this$0;
                BaseComponentsKt.setState(interfaceC5597e0, new Function1() { // from class: com.expedia.cars.detail.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarDetailViewModelImpl.C137281.AnonymousClass1.emit$lambda$1(invokeStatus, carDetailViewModelImpl, (DetailViewState) obj);
                    }
                });
                return Unit.f159932a;
            }
        }

        public C137281(Continuation<? super C137281> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarDetailViewModelImpl.this.new C137281(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<InvokeStatus<? extends T>> flow = CarDetailViewModelImpl.this.carDetailsUseCase.getFlow();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CarDetailViewModelImpl.this);
                this.label = 1;
                if (flow.collect(anonymousClass1, this) == objM68194g) {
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
            return ((C137281) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarDetailViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC47048bv.values().length];
            try {
                iArr[EnumC47048bv.f188826o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC47048bv.f188802G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC47048bv.f188801F.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC47048bv.f188809N.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC47048bv.f188796A.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC47048bv.f188818g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC47048bv.f188807L.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: CarDetailViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.detail.CarDetailViewModelImpl$firePrepareCheckout$2", m123675f = "CarDetailViewModelImpl.kt", m123676l = {481}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.detail.CarDetailViewModelImpl$firePrepareCheckout$2 */
    public static final class C137292 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CarDetailEvents.FirePrepareCheckoutMutation $event;
        int label;

        /* compiled from: CarDetailViewModelImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/j;", "Lma/e;", "Ljg/a$b;", "", "exception", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.cars.detail.CarDetailViewModelImpl$firePrepareCheckout$2$1", m123675f = "CarDetailViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.cars.detail.CarDetailViewModelImpl$firePrepareCheckout$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<InterfaceC5606j<? super C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data>>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ CarDetailViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CarDetailViewModelImpl carDetailViewModelImpl, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.this$0 = carDetailViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final DetailViewState invokeSuspend$lambda$0(DetailViewState detailViewState) {
                return DetailViewState.copy$default(detailViewState, false, null, null, null, false, null, null, false, null, false, null, null, null, false, false, false, true, false, null, 450559, null);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(InterfaceC5606j<? super C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = th4;
                return anonymousClass1.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                if (this.this$0.isNetworkException((Throwable) this.L$0) && !((DetailViewState) this.this$0._viewState.getValue()).getShowNoInternetDialogue()) {
                    BaseComponentsKt.setState(this.this$0._viewState, new Function1() { // from class: com.expedia.cars.detail.x0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return CarDetailViewModelImpl.C137292.AnonymousClass1.invokeSuspend$lambda$0((DetailViewState) obj2);
                        }
                    });
                }
                return Unit.f159932a;
            }
        }

        /* compiled from: CarDetailViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.cars.detail.CarDetailViewModelImpl$firePrepareCheckout$2$2, reason: invalid class name */
        public static final class AnonymousClass2<T> implements InterfaceC5606j {
            final /* synthetic */ CarDetailViewModelImpl this$0;

            public AnonymousClass2(CarDetailViewModelImpl carDetailViewModelImpl) {
                this.this$0 = carDetailViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final DetailViewState emit$lambda$0(DetailViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, null, false, null, null, null, false, false, false, false, true, null, 385023, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final DetailViewState emit$lambda$1(DetailViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, null, false, null, null, null, false, false, false, false, false, null, 516095, null);
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data>) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data> c46469e, Continuation<? super Unit> continuation) {
                AndroidPropertyCheckoutPrepareCheckoutMutation.PrepareCheckout cVarM109289a;
                String strM109293d;
                this.this$0.hideNoInternetDialogue();
                if (c46469e.m146408a() || ApolloResponseExtensionsKt.hasApolloException(c46469e)) {
                    BaseComponentsKt.setState(this.this$0._viewState, new Function1() { // from class: com.expedia.cars.detail.y0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarDetailViewModelImpl.C137292.AnonymousClass2.emit$lambda$0((DetailViewState) obj);
                        }
                    });
                } else if (c46469e.data != 0) {
                    BaseComponentsKt.setState(this.this$0._viewState, new Function1() { // from class: com.expedia.cars.detail.z0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarDetailViewModelImpl.C137292.AnonymousClass2.emit$lambda$1((DetailViewState) obj);
                        }
                    });
                    AndroidPropertyCheckoutPrepareCheckoutMutation.Data bVar = (AndroidPropertyCheckoutPrepareCheckoutMutation.Data) c46469e.data;
                    if (bVar != null && (cVarM109289a = bVar.getPrepareCheckout()) != null && (strM109293d = cVarM109289a.getCheckoutUrl()) != null) {
                        this.this$0.showEffect(new CarDetailViewEffect.OpenWeb(strM109293d, false, false, 6, null));
                    }
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C137292(CarDetailEvents.FirePrepareCheckoutMutation firePrepareCheckoutMutation, Continuation<? super C137292> continuation) {
            super(2, continuation);
            this.$event = firePrepareCheckoutMutation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarDetailViewModelImpl.this.new C137292(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25688g = C5608k.m25688g(CarDetailViewModelImpl.this.carsRepository.fetchCheckoutUrl(this.$event.getOfferToken(), this.$event.getPriceSummary(), this.$event.getReserveAction()), new AnonymousClass1(CarDetailViewModelImpl.this, null));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(CarDetailViewModelImpl.this);
                this.label = 1;
                if (interfaceC5604iM25688g.collect(anonymousClass2, this) == objM68194g) {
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
            return ((C137292) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarDetailViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.detail.CarDetailViewModelImpl$handleEvents$1", m123675f = "CarDetailViewModelImpl.kt", m123676l = {339}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.detail.CarDetailViewModelImpl$handleEvents$1 */
    public static final class C137301 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: CarDetailViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.cars.detail.CarDetailViewModelImpl$handleEvents$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ CarDetailViewModelImpl this$0;

            public AnonymousClass1(CarDetailViewModelImpl carDetailViewModelImpl) {
                this.this$0 = carDetailViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public static final DetailViewState emit$lambda$0(CarDetailEvents carDetailEvents, DetailViewState setState) {
                CarDetails carDetailsCopy$default;
                AvailableAccessories availableAccessories;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                CarDetails carDetails = setState.getCarDetails();
                String str = null;
                Object[] objArr = 0;
                List<Accessory> accessories = (carDetails == null || (availableAccessories = carDetails.getAvailableAccessories()) == null) ? null : availableAccessories.getAccessories();
                CarDetails carDetails2 = setState.getCarDetails();
                if (carDetails2 != null) {
                    AvailableAccessories availableAccessories2 = setState.getCarDetails().getAvailableAccessories();
                    carDetailsCopy$default = CarDetails.copy$default(carDetails2, null, null, availableAccessories2 != null ? AvailableAccessories.copy$default(availableAccessories2, ((CarDetailEvents.AccessoryUpdated) carDetailEvents).getAccessories(), null, null, 6, null) : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -5, 3, null);
                } else {
                    carDetailsCopy$default = null;
                }
                return DetailViewState.copy$default(setState, false, null, null, carDetailsCopy$default, false, null, new ExtrasUpdate(true, str, 2, objArr == true ? 1 : 0), false, null, false, null, accessories, null, false, false, false, false, false, null, 522167, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final DetailViewState emit$lambda$2(CarDetailEvents carDetailEvents, DetailViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return DetailViewState.copy$default(setState, false, null, null, null, ((CarDetailEvents.ShowPriceDetails) carDetailEvents).getShowDetails(), null, null, false, null, false, null, null, null, false, false, false, false, false, null, 524271, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final DetailViewState emit$lambda$3(CarDetailEvents carDetailEvents, DetailViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                CarDetailEvents.CommonDialogEvent commonDialogEvent = (CarDetailEvents.CommonDialogEvent) carDetailEvents;
                return DetailViewState.copy$default(setState, false, null, null, null, false, new CommonDialogData(commonDialogEvent.getShowDialog(), commonDialogEvent.getCommonDialog()), null, false, null, false, null, null, null, false, false, false, false, false, null, 524255, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final DetailViewState emit$lambda$4(CarDetailEvents carDetailEvents, DetailViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                CarDetailEvents.ShowRentalProtectionInfo showRentalProtectionInfo = (CarDetailEvents.ShowRentalProtectionInfo) carDetailEvents;
                return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, null, showRentalProtectionInfo.getShouldShow(), showRentalProtectionInfo.getDialog(), null, null, false, false, false, false, false, null, 522751, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit emit$lambda$5(CarDetailViewModelImpl carDetailViewModelImpl, Context context, AccountTab accountTab) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(accountTab, "accountTab");
                carDetailViewModelImpl.navigateUserToSignInSignUp(context, accountTab);
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit emit$lambda$7(CarDetailViewModelImpl carDetailViewModelImpl, final boolean z14) {
                BaseComponentsKt.setState(carDetailViewModelImpl._viewState, new Function1() { // from class: com.expedia.cars.detail.g1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarDetailViewModelImpl.C137301.AnonymousClass1.emit$lambda$7$lambda$6(z14, (DetailViewState) obj);
                    }
                });
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final DetailViewState emit$lambda$7$lambda$6(boolean z14, DetailViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, z14, null, false, null, null, null, false, false, false, false, false, null, 524159, null);
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((CarDetailEvents) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(final CarDetailEvents carDetailEvents, Continuation<? super Unit> continuation) {
                Action action;
                if (carDetailEvents instanceof CarDetailEvents.HideNoInternetDialogue) {
                    this.this$0.hideNoInternetDialogue();
                } else if (carDetailEvents instanceof CarDetailEvents.HideErrorDialogue) {
                    this.this$0.hideErrorDialogue();
                } else if (carDetailEvents instanceof CarDetailEvents.FetchDetails) {
                    CarDetailEvents.FetchDetails fetchDetails = (CarDetailEvents.FetchDetails) carDetailEvents;
                    if (!fetchDetails.getTriggeredOnScreenLaunch()) {
                        PageUsableData.markPageLoadStarted$default(this.this$0.pageUsableData, 0L, 1, null);
                    }
                    RewardsPointSelection rewardsPointSelection = fetchDetails.getRewardsPointSelection();
                    if (rewardsPointSelection == null) {
                        rewardsPointSelection = RewardsPointSelection.valueOf(this.this$0.getViewState().getValue().getDetailRequest().getRewardPointSelection());
                    }
                    List<String> selectedAccessories = fetchDetails.getSelectedAccessories();
                    if (selectedAccessories == null) {
                        selectedAccessories = this.this$0.getViewState().getValue().getDetailRequest().getSelectedAccessories();
                    }
                    this.this$0.fetchDetails(selectedAccessories, rewardsPointSelection, fetchDetails.getOptionToken(), fetchDetails.getOptionAction());
                } else if (carDetailEvents instanceof CarDetailEvents.AccessoryUpdated) {
                    BaseComponentsKt.setState(this.this$0._viewState, new Function1() { // from class: com.expedia.cars.detail.a1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarDetailViewModelImpl.C137301.AnonymousClass1.emit$lambda$0(carDetailEvents, (DetailViewState) obj);
                        }
                    });
                    CarDetailEvents.AccessoryUpdated accessoryUpdated = (CarDetailEvents.AccessoryUpdated) carDetailEvents;
                    this.this$0.getAction().invoke(new CarDetailEvents.FetchDetails(false, null, accessoryUpdated.getSelectedAccessories(), accessoryUpdated.getOptionAction(), accessoryUpdated.getOptionToken(), 3, null));
                } else if (carDetailEvents instanceof CarDetailEvents.HandleAction) {
                    CarDetailEvents.HandleAction handleAction = (CarDetailEvents.HandleAction) carDetailEvents;
                    this.this$0.handleActions(handleAction.getAction(), handleAction.getArgs());
                    CarAnalytics analytics = handleAction.getAction().getAnalytics();
                    if (analytics != null) {
                        this.this$0.getAction().invoke(new CarDetailEvents.SendAnalytics(analytics));
                    }
                } else if (carDetailEvents instanceof CarDetailEvents.FirePrepareCheckoutMutation) {
                    this.this$0.firePrepareCheckout((CarDetailEvents.FirePrepareCheckoutMutation) carDetailEvents);
                } else if (carDetailEvents instanceof CarDetailEvents.ShowPriceDetails) {
                    BaseComponentsKt.setState(this.this$0._viewState, new Function1() { // from class: com.expedia.cars.detail.b1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarDetailViewModelImpl.C137301.AnonymousClass1.emit$lambda$2(carDetailEvents, (DetailViewState) obj);
                        }
                    });
                } else if (carDetailEvents instanceof CarDetailEvents.CommonDialogEvent) {
                    BaseComponentsKt.setState(this.this$0._viewState, new Function1() { // from class: com.expedia.cars.detail.c1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarDetailViewModelImpl.C137301.AnonymousClass1.emit$lambda$3(carDetailEvents, (DetailViewState) obj);
                        }
                    });
                } else if (carDetailEvents instanceof CarDetailEvents.ShowRentalProtectionInfo) {
                    BaseComponentsKt.setState(this.this$0._viewState, new Function1() { // from class: com.expedia.cars.detail.d1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarDetailViewModelImpl.C137301.AnonymousClass1.emit$lambda$4(carDetailEvents, (DetailViewState) obj);
                        }
                    });
                } else if (carDetailEvents instanceof CarDetailEvents.SendAnalytics) {
                    this.this$0.tracking.trackClick(((CarDetailEvents.SendAnalytics) carDetailEvents).getCarAnalytics());
                } else if (carDetailEvents instanceof CarDetailEvents.SendClickStreamAnalytics) {
                    this.this$0.clickStreamTracking.trackEvent(((CarDetailEvents.SendClickStreamAnalytics) carDetailEvents).getEvent());
                } else if (carDetailEvents instanceof CarDetailEvents.OneKey) {
                    OneKeyEvents event = ((CarDetailEvents.OneKey) carDetailEvents).getEvent();
                    final CarDetailViewModelImpl carDetailViewModelImpl = this.this$0;
                    Function2 function2 = new Function2() { // from class: com.expedia.cars.detail.e1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CarDetailViewModelImpl.C137301.AnonymousClass1.emit$lambda$5(carDetailViewModelImpl, (Context) obj, (AccountTab) obj2);
                        }
                    };
                    final CarDetailViewModelImpl carDetailViewModelImpl2 = this.this$0;
                    OneKeyEventsKt.handleAction(event, function2, new Function1() { // from class: com.expedia.cars.detail.f1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarDetailViewModelImpl.C137301.AnonymousClass1.emit$lambda$7(carDetailViewModelImpl2, ((Boolean) obj).booleanValue());
                        }
                    });
                } else {
                    if (!(carDetailEvents instanceof CarDetailEvents.MapLinkClick)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    CarDetailsMap mapDetails = ((CarDetailEvents.MapLinkClick) carDetailEvents).getMapDetails();
                    if (mapDetails != null) {
                        CarDetailViewModelImpl carDetailViewModelImpl3 = this.this$0;
                        CarActionableItem viewInMapButton = mapDetails.getViewInMapButton();
                        if (viewInMapButton != null && (action = viewInMapButton.getAction()) != null) {
                            CarAnalytics analytics2 = action.getAnalytics();
                            if (analytics2 != null) {
                                carDetailViewModelImpl3.getAction().invoke(new CarDetailEvents.SendAnalytics(analytics2));
                            }
                            carDetailViewModelImpl3.showEffect(new CarDetailViewEffect.Navigate(action, mapDetails));
                        }
                    }
                }
                return Unit.f159932a;
            }
        }

        public C137301(Continuation<? super C137301> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarDetailViewModelImpl.this.new C137301(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<CarDetailEvents> oneShotEvents = CarDetailViewModelImpl.this.getOneShotEvents();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(CarDetailViewModelImpl.this);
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
            return ((C137301) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarDetailViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.detail.CarDetailViewModelImpl$handleSignInSignOut$1", m123675f = "CarDetailViewModelImpl.kt", m123676l = {518}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.detail.CarDetailViewModelImpl$handleSignInSignOut$1 */
    public static final class C137311 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C137311(Continuation<? super C137311> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarDetailViewModelImpl.this.new C137311(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C28469j.m84800b(CarDetailViewModelImpl.this.userLoginStateChangeListener.getUserLoginStateChanged()));
                final CarDetailViewModelImpl carDetailViewModelImpl = CarDetailViewModelImpl.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.cars.detail.CarDetailViewModelImpl.handleSignInSignOut.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Boolean) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Boolean bool, Continuation<? super Unit> continuation) {
                        carDetailViewModelImpl.getAction().invoke(new CarDetailEvents.FetchDetails(false, null, null, null, null, 31, null));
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
            return ((C137311) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarDetailViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.detail.CarDetailViewModelImpl$showEffect$1", m123675f = "CarDetailViewModelImpl.kt", m123676l = {333}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.detail.CarDetailViewModelImpl$showEffect$1 */
    public static final class C137321 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CarDetailViewEffect $effect;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C137321(CarDetailViewEffect carDetailViewEffect, Continuation<? super C137321> continuation) {
            super(2, continuation);
            this.$effect = carDetailViewEffect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarDetailViewModelImpl.this.new C137321(this.$effect, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g interfaceC88748g = CarDetailViewModelImpl.this._effect;
                CarDetailViewEffect carDetailViewEffect = this.$effect;
                this.label = 1;
                if (interfaceC88748g.mo136340t(carDetailViewEffect, this) == objM68194g) {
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
            return ((C137321) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CarDetailViewModelImpl(@NotNull CarsRepository carsRepository, @NotNull EndpointProviderInterface endPointProvider, @NotNull Map<Component, Map<String, Object>> extensions, @NotNull CarDetailsUseCase carDetailsUseCase, @NotNull CarsTracking tracking, @NotNull StringSource stringSource, @NotNull SignInLauncher signInLauncher, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull CarsDetailSharedState carsDetailSharedState, @NotNull CarSearchResultsSharedViewModel sharedViewModel, @NotNull PageUsableData pageUsableData, @NotNull CarsTelemetryLogger carsTelemetryLogger, @NotNull C4135s0 savedStateHandle, @NotNull PointOfSaleSource pointOfSale, @NotNull TnLEvaluator tnlEvaluator, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull CarsMapAnalyticsTracking clickStreamTracking) {
        Intrinsics.checkNotNullParameter(carsRepository, "carsRepository");
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(carDetailsUseCase, "carDetailsUseCase");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(carsDetailSharedState, "carsDetailSharedState");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(carsTelemetryLogger, "carsTelemetryLogger");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(clickStreamTracking, "clickStreamTracking");
        this.carsRepository = carsRepository;
        this.endPointProvider = endPointProvider;
        this.extensions = extensions;
        this.carDetailsUseCase = carDetailsUseCase;
        this.tracking = tracking;
        this.stringSource = stringSource;
        this.signInLauncher = signInLauncher;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.sharedViewModel = sharedViewModel;
        this.pageUsableData = pageUsableData;
        this.carsTelemetryLogger = carsTelemetryLogger;
        this.savedStateHandle = savedStateHandle;
        this.pointOfSale = pointOfSale;
        this.tnlEvaluator = tnlEvaluator;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.rumTrackerProvider = rumTrackerProvider;
        this.clickStreamTracking = clickStreamTracking;
        this.oneKeyLoyaltyFeatureToggle = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.detail.r0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(CarDetailViewModelImpl.oneKeyLoyaltyFeatureToggle_delegate$lambda$0(this.f51028d));
            }
        });
        boolean oneKeyLoyaltyFeatureToggle = getOneKeyLoyaltyFeatureToggle();
        String str = (String) savedStateHandle.m18773g("context");
        boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(tnlEvaluator, TnLMVTValue.CARS_CSR_CIS_COLOR50_GREY_TO_WHITE_CANVAS, false, 2, null);
        Boolean bool = (Boolean) savedStateHandle.m18773g(CarResultsActivity.CAR_DETAILS_CLOSE_BUTTON);
        InterfaceC5597e0<DetailViewState> interfaceC5597e0M25784a = C5629u0.m25784a(new DetailViewState(false, null, str, null, false, null, null, oneKeyLoyaltyFeatureToggle, null, false, null, null, null, false, zIsVariant$default, bool != null ? bool.booleanValue() : false, false, false, null, 475003, null));
        this._viewState = interfaceC5597e0M25784a;
        this.viewState = interfaceC5597e0M25784a;
        InterfaceC88748g<CarDetailViewEffect> interfaceC88748gM278926b = C88751j.m278926b(0, null, null, 7, null);
        this._effect = interfaceC88748gM278926b;
        this.effect = C5608k.m25674Y(interfaceC88748gM278926b);
        InterfaceC5595d0<CarDetailEvents> interfaceC5595d0M25715b = C5609k0.m25715b(1, 32, null, 4, null);
        this._oneShotEvents = interfaceC5595d0M25715b;
        this.oneShotEvents = interfaceC5595d0M25715b;
        PageUsableData.markPageLoadStarted$default(pageUsableData, 0L, 1, null);
        ScreenId screenId = ScreenId.CARS_INFO_SITE;
        rumTrackerProvider.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), CarInfositeComponentsKt.infositeComponentIds(), null, 8, null));
        initRequest();
        handleEvents();
        handleSignInSignOut();
        setCustomerNotificationContextInput();
        carsDetailSharedState.resetViewState();
        getAction().invoke(new CarDetailEvents.FetchDetails(true, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 30, null));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C137281(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_action_$lambda$1(CarDetailViewModelImpl carDetailViewModelImpl, CarDetailEvents act) {
        Intrinsics.checkNotNullParameter(act, "act");
        BaseComponentsKt.sendEvent(act, carDetailViewModelImpl._oneShotEvents);
        return Unit.f159932a;
    }

    private final String checkoutURL(String hostUrl, DetailQuery data) {
        String searchUrl;
        String strEncode = null;
        String piid = data != null ? data.getPiid() : null;
        if (data != null && (searchUrl = data.getSearchUrl()) != null) {
            strEncode = StringExtensionsKt.encode(searchUrl);
        }
        return hostUrl + "carsearch/book?piid=" + piid + "&searchUrl=" + strEncode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchDetails(List<String> selectedAccessory, RewardsPointSelection rewardsPointSelection, String optionToken, EnumC52003zu optionAction) {
        DetailQuery dataFromUrl;
        String piid;
        String strE1;
        String url = getViewState().getValue().getUrl();
        if (url == null || (dataFromUrl = DetailQueryKt.getDataFromUrl(url)) == null) {
            return;
        }
        CarDetails carDetails = getViewState().getValue().getCarDetails();
        if ((carDetails == null || (piid = carDetails.getCarOfferToken()) == null) && (piid = dataFromUrl.getPiid()) == null) {
            piid = "";
        }
        String continuationContextualId = getContinuationContextualId(dataFromUrl);
        String strName = rewardsPointSelection.name();
        String url2 = getViewState().getValue().getUrl();
        final CarDetailsUseCase.CarDetailsRequest carDetailsRequest = new CarDetailsUseCase.CarDetailsRequest(piid, continuationContextualId, selectedAccessory, null, strName, optionToken, optionAction, (url2 == null || (strE1 = StringsKt.m130322e1(url2, "?", null, 2, null)) == null) ? "" : strE1, 8, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new CarDetailViewModelImpl$fetchDetails$1$1(this, carDetailsRequest, null), 3, null);
        BaseComponentsKt.setState(this._viewState, new Function1() { // from class: com.expedia.cars.detail.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarDetailViewModelImpl.fetchDetails$lambda$12$lambda$11$lambda$10(carDetailsRequest, (DetailViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailViewState fetchDetails$lambda$12$lambda$11$lambda$10(CarDetailsUseCase.CarDetailsRequest carDetailsRequest, DetailViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, carDetailsRequest, false, null, null, null, false, false, false, false, false, null, 524031, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void firePrepareCheckout(CarDetailEvents.FirePrepareCheckoutMutation event) {
        BaseComponentsKt.setState(this._viewState, new Function1() { // from class: com.expedia.cars.detail.n0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarDetailViewModelImpl.firePrepareCheckout$lambda$9((DetailViewState) obj);
            }
        });
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C137292(event, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailViewState firePrepareCheckout$lambda$9(DetailViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, null, false, null, null, null, true, false, false, false, false, null, 516095, null);
    }

    private final String getContinuationContextualId(DetailQuery detailQuery) {
        Float totalPriceShown = detailQuery.getTotalPriceShown();
        Float referenceTotalShown = detailQuery.getReferenceTotalShown();
        Float dailyPriceShown = detailQuery.getDailyPriceShown();
        String offerQualifiers = detailQuery.getOfferQualifiers();
        Float avgCatPR = detailQuery.getAvgCatPR();
        String searchKey = detailQuery.getSearchKey();
        String dpln = detailQuery.getDpln();
        String drid1 = detailQuery.getDrid1();
        String locn = detailQuery.getLocn();
        String loc2 = detailQuery.getLoc2();
        String time1 = detailQuery.getTime1();
        String time2 = detailQuery.getTime2();
        String date1 = detailQuery.getDate1();
        String date2 = detailQuery.getDate2();
        boolean needAncillaryBundles = detailQuery.getNeedAncillaryBundles();
        boolean zIsOffAirport = detailQuery.isOffAirport();
        String searchUrl = detailQuery.getSearchUrl();
        return "totalPriceShown=" + totalPriceShown + "&referenceTotalShown=" + referenceTotalShown + "&dailyPriceShown=" + dailyPriceShown + "&offerQualifiers=" + offerQualifiers + "&avgCatPR=" + avgCatPR + "&searchKey=" + searchKey + "&dpln=" + dpln + "&drid1=" + drid1 + "&locn=" + locn + "&loc2=" + loc2 + "&time1=" + time1 + "&time2=" + time2 + "&date1=" + date1 + "&date2=" + date2 + "&needAncillaryBundles=" + needAncillaryBundles + "&isOffAirport=" + zIsOffAirport + "&searchUrl=" + (searchUrl != null ? StringExtensionsKt.encode(searchUrl) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DetailError getDetailError(boolean updatePrice, InvokeStatus<CarDetails> status) {
        if (updatePrice) {
            return null;
        }
        boolean z14 = status instanceof InvokeError;
        if (z14 && (((InvokeError) status).getThrowable() instanceof ApolloNetworkException)) {
            getAction().invoke(new CarDetailEvents.SendAnalytics(new CarAnalytics("", "CAR.CIS.NoInternetError", "CAR.CIS.NoInternetError")));
            return DetailViewStateKt.detailsDefaultError(this.stringSource);
        }
        if (z14) {
            InvokeError invokeError = (InvokeError) status;
            this.extensions.put(Component.CarDetails.INSTANCE, invokeError.getExtensionsMap());
            this.tracking.trackOmnitureEvent();
            CarsTelemetryLogger carsTelemetryLogger = this.carsTelemetryLogger;
            CarsDetailAPIError carsDetailAPIError = new CarsDetailAPIError();
            String message = invokeError.getThrowable().getMessage();
            carsTelemetryLogger.log(carsDetailAPIError, C41076s.m123584f(new Pair("error", message != null ? message : "")));
            String e3EndpointUrl = this.endPointProvider.getE3EndpointUrl();
            String url = getViewState().getValue().getUrl();
            showEffect(new CarDetailViewEffect.OpenWeb(checkoutURL(e3EndpointUrl, url != null ? DetailQueryKt.getDataFromUrl(url) : null), true, true));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getErrorMessage(Throwable throwable) {
        return throwable instanceof ApolloNetworkException ? this.stringSource.fetch(C13193R.string.failure_network_error_message) : this.stringSource.fetch(C13193R.string.failure_generic_error_message);
    }

    private final boolean getOneKeyLoyaltyFeatureToggle() {
        return ((Boolean) this.oneKeyLoyaltyFeatureToggle.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleActions(Action action, Object args) {
        switch (WhenMappings.$EnumSwitchMapping$0[action.getActionType().ordinal()]) {
            case 1:
            case 2:
            case 3:
                String e3EndpointUrl = this.endPointProvider.getE3EndpointUrl();
                Intrinsics.m123813h(args, "null cannot be cast to non-null type kotlin.String");
                showEffect(new CarDetailViewEffect.OpenWeb(e3EndpointUrl + C41407m.m130422A1((String) args, 1), false, false, 6, null));
                break;
            case 4:
                Intrinsics.m123813h(args, "null cannot be cast to non-null type kotlin.String");
                showEffect(new CarDetailViewEffect.OpenWeb((String) args, false, false, 6, null));
                break;
            case 5:
                if (args instanceof CommonDialog) {
                    getAction().invoke(new CarDetailEvents.CommonDialogEvent(true, (CommonDialog) args));
                    break;
                }
                break;
            case 6:
                if (Intrinsics.m123810e(args instanceof Boolean ? (Boolean) args : null, Boolean.TRUE)) {
                    BaseComponentsKt.setState(this._viewState, new Function1() { // from class: com.expedia.cars.detail.t0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarDetailViewModelImpl.handleActions$lambda$13((DetailViewState) obj);
                        }
                    });
                }
                getAction().invoke(new CarDetailEvents.FetchDetails(false, RewardsPointSelection.APPLY_REWARD_POINTS, null, null, null, 29, null));
                this.sharedViewModel.togglePoints(true);
                break;
            case 7:
                if (Intrinsics.m123810e(args instanceof Boolean ? (Boolean) args : null, Boolean.TRUE)) {
                    BaseComponentsKt.setState(this._viewState, new Function1() { // from class: com.expedia.cars.detail.u0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CarDetailViewModelImpl.handleActions$lambda$14((DetailViewState) obj);
                        }
                    });
                }
                getAction().invoke(new CarDetailEvents.FetchDetails(false, RewardsPointSelection.DO_NOT_APPLY_REWARD_POINTS, null, null, null, 29, null));
                this.sharedViewModel.togglePoints(false);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final DetailViewState handleActions$lambda$13(DetailViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return DetailViewState.copy$default(setState, false, null, null, null, false, null, new ExtrasUpdate(true, null, 2, 0 == true ? 1 : 0), false, null, false, null, null, null, false, false, false, false, false, null, 524223, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final DetailViewState handleActions$lambda$14(DetailViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return DetailViewState.copy$default(setState, false, null, null, null, false, null, new ExtrasUpdate(true, null, 2, 0 == true ? 1 : 0), false, null, false, null, null, null, false, false, false, false, false, null, 524223, null);
    }

    private final void handleEvents() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C137301(null), 3, null);
    }

    private final void handleSignInSignOut() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C137311(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideErrorDialogue() {
        BaseComponentsKt.setState(this._viewState, new Function1() { // from class: com.expedia.cars.detail.s0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarDetailViewModelImpl.hideErrorDialogue$lambda$8((DetailViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailViewState hideErrorDialogue$lambda$8(DetailViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, null, false, null, null, null, false, false, false, false, false, null, 393215, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideNoInternetDialogue() {
        BaseComponentsKt.setState(this._viewState, new Function1() { // from class: com.expedia.cars.detail.p0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarDetailViewModelImpl.hideNoInternetDialogue$lambda$7((DetailViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailViewState hideNoInternetDialogue$lambda$7(DetailViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, null, false, null, null, null, false, false, false, false, false, null, 458751, null);
    }

    private final void initRequest() {
        String strQueryParameter;
        Boolean boolS1;
        String str = (String) this.savedStateHandle.m18773g("context");
        if (str != null) {
            try {
                HttpUrl httpUrl = HttpUrl.INSTANCE.get(str);
                if (httpUrl != null && (strQueryParameter = httpUrl.queryParameter("useRewards")) != null && (boolS1 = StringsKt.m130350s1(strQueryParameter)) != null) {
                    this.sharedViewModel.togglePoints(boolS1.booleanValue());
                }
            } catch (IllegalArgumentException unused) {
                this.carsTelemetryLogger.log(new NativeCarsAPIParseError(), C41076s.m123584f(new Pair(Logger.ERROR_INFO, str)));
            }
        }
        BaseComponentsKt.setState(this._viewState, new Function1() { // from class: com.expedia.cars.detail.o0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarDetailViewModelImpl.initRequest$lambda$5(this.f51021d, (DetailViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailViewState initRequest$lambda$5(CarDetailViewModelImpl carDetailViewModelImpl, DetailViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, CarDetailsUseCase.CarDetailsRequest.copy$default(setState.getDetailRequest(), null, null, null, null, carDetailViewModelImpl.sharedViewModel.getViewState().getValue().isPointsApplied() ? "APPLY_REWARD_POINTS" : "DO_NOT_APPLY_REWARD_POINTS", null, null, null, 239, null), false, null, null, null, false, false, false, false, false, null, 524031, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailViewState initiateSaveOnCarsEffect$lambda$2(CarsInteraction carsInteraction, DetailViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, null, false, null, null, null, ((CarsInteraction.SaveTripItemLoadingState) carsInteraction).getIsLoading(), false, false, false, false, null, 516095, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isNetworkException(Throwable throwable) {
        String simpleName = throwable != null ? throwable.getClass().getSimpleName() : null;
        if (simpleName == null) {
            return false;
        }
        int iHashCode = simpleName.hashCode();
        return iHashCode != -1994827907 ? iHashCode != -1193537328 ? iHashCode == -337703944 && simpleName.equals(NetworkExceptions.APOLLO_NO_NETWORK_HTTP_EXCEPTION) : simpleName.equals(NetworkExceptions.APOLLO_NO_NETWORK_EXCEPTION) : simpleName.equals(NetworkExceptions.UNKNOWN_HOST_EXCEPTION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void logPageUsableTimePerformanceEvent() {
        Map map = null;
        Object[] objArr = 0;
        PageUsableData.markAllViewsLoaded$default(this.pageUsableData, 0L, 1, null);
        Long loadTimeInMillis = this.pageUsableData.getLoadTimeInMillis();
        if (loadTimeInMillis != null) {
            this.tracking.trackPageUsableTime(loadTimeInMillis.longValue());
            this.carsTelemetryLogger.log(new CarsPageUsableTimeEvent(), C41077t.m123594n(new Pair("PUT", loadTimeInMillis.toString()), new Pair("pageName", this.tracking.getPageName())));
        }
        this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.CARS_INFO_SITE.getId(), map, 2, objArr == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateUserToSignInSignUp(Context context, AccountTab accountTab) {
        this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, accountTab, false, null, null, 48, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean oneKeyLoyaltyFeatureToggle_delegate$lambda$0(CarDetailViewModelImpl carDetailViewModelImpl) {
        return TnLEvaluator.DefaultImpls.isVariant$default(carDetailViewModelImpl.tnlEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null);
    }

    private final void setCustomerNotificationContextInput() {
        DetailQuery dataFromUrl;
        final LocalDate localDate$default;
        String url = getViewState().getValue().getUrl();
        if (url == null || (dataFromUrl = DetailQueryKt.getDataFromUrl(url)) == null) {
            return;
        }
        String date1 = dataFromUrl.getDate1();
        final LocalDate localDate$default2 = null;
        if (date1 != null) {
            String dateFormat = this.pointOfSale.getPointOfSale().getDateFormat();
            Intrinsics.checkNotNullExpressionValue(dateFormat, "getDateFormat(...)");
            localDate$default = CarSearchParamsDataKt.toLocalDate$default(date1, dateFormat, false, 2, null);
        } else {
            localDate$default = null;
        }
        String date2 = dataFromUrl.getDate2();
        if (date2 != null) {
            String dateFormat2 = this.pointOfSale.getPointOfSale().getDateFormat();
            Intrinsics.checkNotNullExpressionValue(dateFormat2, "getDateFormat(...)");
            localDate$default2 = CarSearchParamsDataKt.toLocalDate$default(date2, dateFormat2, false, 2, null);
        }
        final String dpln = dataFromUrl.getDpln();
        BaseComponentsKt.setState(this._viewState, new Function1() { // from class: com.expedia.cars.detail.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarDetailViewModelImpl.setCustomerNotificationContextInput$lambda$16$lambda$15(localDate$default, localDate$default2, dpln, (DetailViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailViewState setCustomerNotificationContextInput$lambda$16$lambda$15(LocalDate localDate, LocalDate localDate2, String str, DetailViewState setState) {
        AbstractC46506w0 abstractC46506w0M146517a;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (localDate == null || localDate2 == null || str == null) {
            abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
        } else {
            AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
            AbstractC46506w0 abstractC46506w0 = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            AbstractC46506w0 abstractC46506w02 = null;
            AbstractC46506w0 abstractC46506w03 = null;
            AbstractC46506w0 abstractC46506w04 = null;
            AbstractC46506w0 abstractC46506w05 = null;
            abstractC46506w0M146517a = new AbstractC46506w0.Present(new CustomerNotificationOptionalContextInput(abstractC46506w02, new AbstractC46506w0.Present(C41062e.m123518e(new CustomerNotificationOptionalContextJourneyCriteriaInput(bVar.m146519c(new DateRangeInput(new DateInput(localDate2.getDayOfMonth(), localDate2.getMonthOfYear(), localDate2.getYear()), new DateInput(localDate.getDayOfMonth(), localDate.getMonthOfYear(), localDate.getYear()))), bVar.m146519c(new CustomerNotificationOptionalContextJourneyCriteriaLocationInput(abstractC46506w0, null, bVar.m146518b(str), 3, null)), abstractC46506w0, 4, defaultConstructorMarker))), abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w0, 61, defaultConstructorMarker));
        }
        return DetailViewState.copy$default(setState, false, null, null, null, false, null, null, false, null, false, null, null, abstractC46506w0M146517a, false, false, false, false, false, null, 520191, null);
    }

    private final void setState(Function1<? super DetailViewState, DetailViewState> reducer) {
        this._viewState.setValue(reducer.invoke(getViewState().getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEffect(CarDetailViewEffect effect) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C137321(effect, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTripSaveItemVM(TripsSaveItem tripsSaveItem) {
        this.sharedViewModel.updateTripSaveItemVM(tripsSaveItem);
    }

    @Override // com.expedia.cars.detail.CarDetailViewModel
    @NotNull
    public Function1<CarDetailEvents, Unit> getAction() {
        return new Function1() { // from class: com.expedia.cars.detail.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarDetailViewModelImpl._get_action_$lambda$1(this.f51018d, (CarDetailEvents) obj);
            }
        };
    }

    @Override // com.expedia.cars.detail.CarDetailViewModel
    @NotNull
    public InterfaceC5604i<CarDetailViewEffect> getEffect() {
        return this.effect;
    }

    @NotNull
    public final InterfaceC5605i0<CarDetailEvents> getOneShotEvents() {
        return this.oneShotEvents;
    }

    @Override // com.expedia.cars.detail.CarDetailViewModel
    @NotNull
    public UISPrimePageIdentity getPageIdentity() {
        return new UISPrimePageIdentity(UISConstants.UISPrimeFunnelLocationType.DETAILS.getValue(), UISConstants.UISPrimeProductType.CARS.getValue(), CarConstants.DETAILS);
    }

    @Override // com.expedia.cars.detail.CarDetailViewModel
    @NotNull
    public TripsSaveItemVM getTripsSaveItemVM(@NotNull TripsSaveItem tripsSaveItem) {
        Intrinsics.checkNotNullParameter(tripsSaveItem, "tripsSaveItem");
        return this.sharedViewModel.getTripsSaveItemVM(tripsSaveItem);
    }

    @Override // com.expedia.cars.detail.CarDetailViewModel
    @NotNull
    public InterfaceC5625s0<DetailViewState> getViewState() {
        return this.viewState;
    }

    public final void initiateSaveOnCarsEffect(@NotNull View view, @NotNull final CarsInteraction carsInteraction) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(carsInteraction, "carsInteraction");
        if (carsInteraction instanceof CarsInteraction.SaveTripItemLoadingState) {
            setState(new Function1() { // from class: com.expedia.cars.detail.v0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CarDetailViewModelImpl.initiateSaveOnCarsEffect$lambda$2(carsInteraction, (DetailViewState) obj);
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
        super.onCleared();
        this.rumTrackerProvider.trackEvent(new ViewUnload(ScreenId.CARS_INFO_SITE.getId(), null, 2, 0 == true ? 1 : 0));
    }

    @Override // com.expedia.cars.detail.CarDetailViewModel
    public boolean shouldUsePrepareCheckoutMutation() {
        return EvaluationDataExtensionsKt.isVariant(this.tnlEvaluator.evaluateAndLog(TnLMVTValue.CAR_PREPARE_CHECKOUT_MUTATION_FEATURE_GATE.getExperimentId())) && EvaluationDataExtensionsKt.isVariant(this.tnlEvaluator.evaluateAndLog(TnLMVTValue.CAR_DNH_FOR_PREPARE_CHECKOUT_MUTATION.getExperimentId()));
    }

    @Override // com.expedia.cars.detail.CarDetailViewModel
    @NotNull
    public CarsKeyRentalPolicy showKeyRentalPolicy() {
        EvaluationData evaluationDataEvaluateAndLog = this.tnlEvaluator.evaluateAndLog(TnLMVTValue.CARS_APP_HIGHLIGHTING_KEY_RENTAL_POLICY_DETAILS.getExperimentId());
        return EvaluationDataExtensionsKt.isVariantOne(evaluationDataEvaluateAndLog) ? CarsKeyRentalPolicy.POLICY_WITH_WHITE_BACKGROUND : EvaluationDataExtensionsKt.isVariantTwo(evaluationDataEvaluateAndLog) ? CarsKeyRentalPolicy.POLICY_WITH_GREY_BACKGROUND : CarsKeyRentalPolicy.NO_POLICY;
    }

    @Override // com.expedia.cars.detail.CarDetailViewModel
    @NotNull
    public CarsMapOnPdp showMapsOnPDP() {
        EvaluationData evaluationDataEvaluate = this.tnlEvaluator.evaluate(TnLMVTValue.CARS_MAPS_ON_PDP.getExperimentId());
        return EvaluationDataExtensionsKt.isVariantOne(evaluationDataEvaluate) ? CarsMapOnPdp.MAP_LINK_ONLY : EvaluationDataExtensionsKt.isVariantTwo(evaluationDataEvaluate) ? CarsMapOnPdp.MAP_LINK_WITH_IMAGE : CarsMapOnPdp.DEFAULT;
    }

    @Override // com.expedia.cars.detail.CarDetailViewModel
    public boolean showReassuranceMessage() {
        return EvaluationDataExtensionsKt.isVariant(this.tnlEvaluator.evaluateAndLog(TnLMVTValue.REASSURANCE_MESSAGING.getExperimentId()));
    }
}
