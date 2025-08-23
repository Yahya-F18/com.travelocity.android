package com.expedia.packages.cars.results.viewmodel;

import android.content.Context;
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
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.stepIndicator.StepIndicatorResponseAdapter;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.services.stepIndicator.StepIndicatorRepository;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.InvokeError;
import com.expedia.bookings.utils.InvokeStarted;
import com.expedia.bookings.utils.InvokeStatus;
import com.expedia.bookings.utils.InvokeSuccess;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.components.oneKey.OneKeyEvents;
import com.expedia.cars.components.oneKey.OneKeyEventsKt;
import com.expedia.cars.data.search.CarSearchResultsMapperKt;
import com.expedia.cars.data.search.SalesUnlocked;
import com.expedia.cars.domain.CarSearchResultsQueryUseCase;
import com.expedia.cars.search.CarSearchInputParamsKt;
import com.expedia.cars.search.CarSearchResultViewState;
import com.expedia.cars.search.CarSearchResultsEffect;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.search.CarSearchResultsStateKt;
import com.expedia.cars.search.CarsErrorContent;
import com.expedia.cars.search.ShoppingCriteriaUpdateType;
import com.expedia.cars.shared.CarSearchResultsSharedState;
import com.expedia.cars.shared.CarSearchResultsSharedViewModel;
import com.expedia.cars.sortAndFilter.CarsSortAndFilterSharedUIViewModel;
import com.expedia.cars.telemetry.CarsLoadingEvent;
import com.expedia.cars.telemetry.CarsPageUsableTimeEvent;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import com.expedia.cars.utils.PageUsableDataConstants;
import com.expedia.flights.data.StepIndicatorState;
import com.expedia.flights.shared.PkgLoadingScreen;
import com.expedia.packages.cars.results.helpers.PackagesCarResultsHelper;
import com.expedia.packages.cars.results.helpers.PackagesCarResultsHelperKt;
import com.expedia.packages.cars.results.helpers.PackagesCarResultsSortAndFilterHandler;
import com.expedia.packages.cars.results.helpers.PackagesCarsAPIError;
import com.expedia.packages.cars.results.helpers.PackagesCarsAPISuccess;
import com.expedia.packages.cars.results.performance.PackagesCarSrpKeyComponentsKt;
import com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl;
import com.expedia.packages.cars.sortAndFilter.PackagesCarsSortAndFilterSharedUIViewModel;
import com.expedia.packages.common.BaseViewModel;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductRepository;
import com.expedia.packages.network.checkout.PackagesPrepareCheckoutRepository;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.performance.tracker.model.ScreenId;
import com.expedia.util.SystemTimeSource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import du3.C23268a;
import e30.AndroidMultiItemStepIndicatorQuery;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.EnumC47048bv;
import md0.PrimaryCarCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.ak2;
import org.jetbrains.annotations.NotNull;
import p401l7.C43156c;
import p401l7.C43175l0;
import p43.StepIndicatorData;
import p579rl.C65668f;
import p579rl.CarsSearchResultsQuery;
import p813zj.ShoppingContext;
import p813zj.ShoppingSortAndFilters;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;
import tl.CarAction;
import tl.CarAnalytics;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: PackagesCarResultsViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000Ö\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BÓ\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012$\b\u0001\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u00130\u0011\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J(\u00108\u001a\u0002072\u0017\u00106\u001a\u0013\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020403¢\u0006\u0002\b5H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u0002072\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u000207H\u0002¢\u0006\u0004\b>\u0010?J!\u0010C\u001a\u0002072\u0006\u0010A\u001a\u00020@2\b\u0010B\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u000207H\u0002¢\u0006\u0004\bE\u0010?J\u001f\u0010J\u001a\u0002072\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u000207H\u0002¢\u0006\u0004\bL\u0010?J#\u0010Q\u001a\u0002072\b\u0010N\u001a\u0004\u0018\u00010M2\b\u0010P\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u000207H\u0002¢\u0006\u0004\bS\u0010?J\u000f\u0010T\u001a\u000207H\u0002¢\u0006\u0004\bT\u0010?J)\u0010Y\u001a\u0002072\u0006\u0010U\u001a\u00020M2\u0006\u0010V\u001a\u00020O2\b\u0010X\u001a\u0004\u0018\u00010WH\u0002¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u000207H\u0002¢\u0006\u0004\b[\u0010?J\u000f\u0010\\\u001a\u000207H\u0002¢\u0006\u0004\b\\\u0010?J\u001f\u0010_\u001a\u0002072\u0006\u0010]\u001a\u00020\u00142\u0006\u0010^\u001a\u00020\u0014H\u0002¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u000207H\u0002¢\u0006\u0004\ba\u0010?J\u001b\u0010d\u001a\u0002072\n\b\u0002\u0010c\u001a\u0004\u0018\u00010bH\u0002¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u0002072\u0006\u0010f\u001a\u00020\u0014H\u0002¢\u0006\u0004\bg\u0010hJ-\u0010k\u001a\u0002072\u0006\u0010;\u001a\u00020i2\u0014\b\u0002\u0010j\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\bk\u0010lJ\u000f\u0010n\u001a\u00020mH\u0002¢\u0006\u0004\bn\u0010oJ\u000f\u0010q\u001a\u00020pH\u0016¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u000207H\u0016¢\u0006\u0004\bs\u0010?J\u0017\u0010v\u001a\u0002072\u0006\u0010u\u001a\u00020tH\u0007¢\u0006\u0004\bv\u0010wJ(\u0010z\u001a\u0002072\u0017\u0010y\u001a\u0013\u0012\u0004\u0012\u00020x\u0012\u0004\u0012\u00020x03¢\u0006\u0002\b5H\u0007¢\u0006\u0004\bz\u00109J\u000f\u0010{\u001a\u000207H\u0016¢\u0006\u0004\b{\u0010?J\u0017\u0010}\u001a\u0002072\u0006\u0010|\u001a\u00020mH\u0007¢\u0006\u0004\b}\u0010~R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u007fR\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010\u0080\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010\u0081\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010\u0082\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010\u0083\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010\u0084\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u0085\u0001R1\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u00130\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u0086\u0001R\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010\u0087\u0001R\u0015\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010\u0088\u0001R\u0015\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010\u0089\u0001R\u0015\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001e\u0010\u008a\u0001R\u0015\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0010\u008b\u0001R\u0015\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\"\u0010\u008c\u0001R\u0015\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b$\u0010\u008d\u0001R\u0015\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010\u008e\u0001R\u0015\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b(\u0010\u008f\u0001R\u0015\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b*\u0010\u0090\u0001R\u0015\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b,\u0010\u0091\u0001R\u0015\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b.\u0010\u0092\u0001R\u0015\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b0\u0010\u0093\u0001R\u001e\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020:0\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R#\u0010\u0098\u0001\u001a\t\u0012\u0004\u0012\u00020:0\u0097\u00018\u0006¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001e\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u0002040\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001e\u0010\u009f\u0001\u001a\u00020m8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0005\b¡\u0001\u0010oR&\u0010£\u0001\u001a\t\u0012\u0004\u0012\u0002040¢\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R.\u0010ª\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030©\u00010¨\u00010§\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R\u001d\u0010¯\u0001\u001a\u00030®\u00018\u0006¢\u0006\u0010\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001R\u0019\u0010³\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001e\u0010¶\u0001\u001a\t\u0012\u0004\u0012\u00020t0µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R$\u0010u\u001a\t\u0012\u0004\u0012\u00020t0§\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bu\u0010«\u0001\u001a\u0006\b¸\u0001\u0010\u00ad\u0001R\"\u0010A\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u000207038VX\u0096\u0004¢\u0006\b\u001a\u0006\b¹\u0001\u0010º\u0001¨\u0006»\u0001"}, m122960d2 = {"Lcom/expedia/packages/cars/results/viewmodel/PackagesCarResultsViewModelImpl;", "Lcom/expedia/packages/common/BaseViewModel;", "Lcom/expedia/packages/cars/results/viewmodel/PackagesCarResultsViewModel;", "Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase;", "carResultsUseCase", "Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductRepository;", "changeSelectedProductRepository", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;", "prepareCheckoutRepository", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "stepIndicatorAdapter", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "stepIndicatorRepository", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "navigationSource", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "extensionProvider", "Lcom/expedia/packages/cars/results/helpers/PackagesCarResultsHelper;", "packagesCarResultsHelper", "Lcom/expedia/packages/cars/sortAndFilter/PackagesCarsSortAndFilterSharedUIViewModel;", "carsSortAndFilterVM", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "sharedViewModel", "Lcom/expedia/cars/data/search/SalesUnlocked;", "salesUnlocked", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/util/SystemTimeSource;", "systemTimeProvider", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "carsTelemetryLogger", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/cars/analytics/CarsTracking;", "carsTracking", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase;Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductRepository;Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;Lcom/expedia/packages/shared/PackagesNavigationSource;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Ljava/util/Map;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/packages/cars/results/helpers/PackagesCarResultsHelper;Lcom/expedia/packages/cars/sortAndFilter/PackagesCarsSortAndFilterSharedUIViewModel;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/packages/shared/PackagesSharedViewModel;Lcom/expedia/cars/data/search/SalesUnlocked;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/util/SystemTimeSource;Lcom/expedia/cars/telemetry/CarsTelemetryLogger;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Ltj0/c0;Lcom/expedia/cars/analytics/CarsTracking;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lkotlin/Function1;", "Lcom/expedia/packages/cars/results/viewmodel/PackageCarSearchResultViewState;", "Lkotlin/ExtensionFunctionType;", "reducer", "", "setState", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "event", "sendEvent", "(Lcom/expedia/cars/search/CarSearchResultsEvent;)V", "handleEvents", "()V", "Ltl/a;", "action", "args", "handleActions", "(Ltl/a;Ljava/lang/Object;)V", "initCollectors", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/androidcommon/signin/AccountTab;", "accountTab", "navigateUserToSignInSignUp", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/signin/AccountTab;)V", "handleSignInSignOut", "Lmd0/wv2;", "primaryCriteria", "Lmd0/ge3;", "secondarySearchCriteria", "refreshList", "(Lmd0/wv2;Lmd0/ge3;)V", "initObserver", "initializeToolbarData", "primaryCarCriteriaInput", "shoppingSearchCriteriaInput", "Lmd0/db3;", "shoppingContextInput", "fetchCarSearchResults", "(Lmd0/wv2;Lmd0/ge3;Lmd0/db3;)V", "makeStepIndicatorCall", "logPageUsableDataAndPerformanceTracker", "offerToken", "priceToken", "prepareCheckout", "(Ljava/lang/String;Ljava/lang/String;)V", "setPackageError", "Lcom/expedia/cars/search/CarsErrorContent;", "content", "setCarError", "(Lcom/expedia/cars/search/CarsErrorContent;)V", GrowthMobileProviderImpl.MESSAGE, "setCarToastError", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "additionalParams", "logTelemetryEvent", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;Ljava/util/Map;)V", "", "shouldShowOneKeyBanner", "()Z", "Lcom/expedia/cars/sortAndFilter/CarsSortAndFilterSharedUIViewModel;", "getCarSortAndFilterVM", "()Lcom/expedia/cars/sortAndFilter/CarsSortAndFilterSharedUIViewModel;", "setLoadingScreenTracker", "Lcom/expedia/cars/search/CarSearchResultsEffect;", "effect", "showEffect", "(Lcom/expedia/cars/search/CarSearchResultsEffect;)V", "Lcom/expedia/cars/search/CarSearchResultViewState;", "update", "updateCarSearchResultViewState", "onCleared", "isLoading", "setScreenLoader", "(Z)V", "Lcom/expedia/cars/domain/CarSearchResultsQueryUseCase;", "Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductRepository;", "Lcom/expedia/packages/network/checkout/PackagesPrepareCheckoutRepository;", "Lcom/expedia/bookings/androidcommon/stepIndicator/StepIndicatorResponseAdapter;", "Lcom/expedia/bookings/services/stepIndicator/StepIndicatorRepository;", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Ljava/util/Map;", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "Lcom/expedia/packages/cars/results/helpers/PackagesCarResultsHelper;", "Lcom/expedia/packages/cars/sortAndFilter/PackagesCarsSortAndFilterSharedUIViewModel;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Lcom/expedia/cars/data/search/SalesUnlocked;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lcom/expedia/util/SystemTimeSource;", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Ltj0/c0;", "Lcom/expedia/cars/analytics/CarsTracking;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Law3/d0;", "_oneShotEvents", "Law3/d0;", "Law3/i0;", "oneShotEvents", "Law3/i0;", "getOneShotEvents", "()Law3/i0;", "Law3/e0;", "_viewState", "Law3/e0;", "shouldShowAppShellMotion", "Z", "getShouldShowAppShellMotion", "Law3/s0;", "viewState", "Law3/s0;", "getViewState", "()Law3/s0;", "Law3/i;", "Ll7/l0;", "Lrl/g$j;", "searchResults", "Law3/i;", "getSearchResults", "()Law3/i;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "sessionId", "Ljava/lang/String;", "Lzv3/g;", "_effect", "Lzv3/g;", "getEffect", "getAction", "()Lkotlin/jvm/functions/Function1;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesCarResultsViewModelImpl extends BaseViewModel implements PackagesCarResultsViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC88748g<CarSearchResultsEffect> _effect;

    @NotNull
    private final InterfaceC5595d0<CarSearchResultsEvent> _oneShotEvents;

    @NotNull
    private final InterfaceC5597e0<PackageCarSearchResultViewState> _viewState;

    @NotNull
    private final CarSearchResultsQueryUseCase carResultsUseCase;

    @NotNull
    private final PackagesCarsSortAndFilterSharedUIViewModel carsSortAndFilterVM;

    @NotNull
    private final CarsTelemetryLogger carsTelemetryLogger;

    @NotNull
    private final CarsTracking carsTracking;

    @NotNull
    private final MishopUIChangeSelectedProductRepository changeSelectedProductRepository;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final InterfaceC5604i<CarSearchResultsEffect> effect;
    private final ExtensionProvider extensionProvider;

    @NotNull
    private final Map<Component, Map<String, Object>> extensions;

    @NotNull
    private final PackagesNavigationSource navigationSource;

    @NotNull
    private final InterfaceC5605i0<CarSearchResultsEvent> oneShotEvents;

    @NotNull
    private final PackagesCarResultsHelper packagesCarResultsHelper;

    @NotNull
    private final PageUsableData pageUsableData;

    @NotNull
    private final PackagesPrepareCheckoutRepository prepareCheckoutRepository;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final SalesUnlocked salesUnlocked;

    @NotNull
    private final InterfaceC5604i<C43175l0<CarsSearchResultsQuery.CarSearchListing>> searchResults;
    private String sessionId;

    @NotNull
    private final PackagesSharedViewModel sharedViewModel;
    private final boolean shouldShowAppShellMotion;

    @NotNull
    private final SignInLauncher signInLauncher;

    @NotNull
    private final StepIndicatorResponseAdapter stepIndicatorAdapter;

    @NotNull
    private final StepIndicatorRepository stepIndicatorRepository;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final SystemTimeSource systemTimeProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final InterfaceC5625s0<PackageCarSearchResultViewState> viewState;

    /* compiled from: PackagesCarResultsViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC47048bv.values().length];
            try {
                iArr[EnumC47048bv.f188831t.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC47048bv.f188806K.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: PackagesCarResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$fetchCarSearchResults$1", m123675f = "PackagesCarResultsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$fetchCarSearchResults$1 */
    public static final class C164251 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PrimaryCarCriteriaInput $primaryCarCriteriaInput;
        final /* synthetic */ ShoppingContextInput $shoppingContextInput;
        final /* synthetic */ ShoppingSearchCriteriaInput $shoppingSearchCriteriaInput;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C164251(PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingContextInput shoppingContextInput, Continuation<? super C164251> continuation) {
            super(2, continuation);
            this.$primaryCarCriteriaInput = primaryCarCriteriaInput;
            this.$shoppingSearchCriteriaInput = shoppingSearchCriteriaInput;
            this.$shoppingContextInput = shoppingContextInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesCarResultsViewModelImpl.this.new C164251(this.$primaryCarCriteriaInput, this.$shoppingSearchCriteriaInput, this.$shoppingContextInput, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PackagesCarResultsViewModelImpl.this.carResultsUseCase.invoke(new CarSearchResultsQueryUseCase.Parameters(this.$primaryCarCriteriaInput, this.$shoppingSearchCriteriaInput, this.$shoppingContextInput));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C164251) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesCarResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$handleEvents$1", m123675f = "PackagesCarResultsViewModelImpl.kt", m123676l = {184}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$handleEvents$1 */
    public static final class C164261 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: PackagesCarResultsViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$handleEvents$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ InterfaceC84103o0 $$this$launch;
            final /* synthetic */ PackagesCarResultsViewModelImpl this$0;

            public AnonymousClass1(PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl, InterfaceC84103o0 interfaceC84103o0) {
                this.this$0 = packagesCarResultsViewModelImpl;
                this.$$this$launch = interfaceC84103o0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit emit$lambda$10(PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl, final boolean z14) {
                packagesCarResultsViewModelImpl.updateCarSearchResultViewState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackagesCarResultsViewModelImpl.C164261.AnonymousClass1.emit$lambda$10$lambda$9(z14, (CarSearchResultViewState) obj);
                    }
                });
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final CarSearchResultViewState emit$lambda$10$lambda$9(boolean z14, CarSearchResultViewState updateCarSearchResultViewState) {
                Intrinsics.checkNotNullParameter(updateCarSearchResultViewState, "$this$updateCarSearchResultViewState");
                return CarSearchResultViewState.copy$default(updateCarSearchResultViewState, false, null, null, null, null, false, false, z14, false, false, false, null, null, null, null, null, false, false, false, false, false, false, false, null, false, false, null, null, 268435327, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final PackageCarSearchResultViewState emit$lambda$2$lambda$0(MultiItemSessionInfo multiItemSessionInfo, PackageCarSearchResultViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                ak2 packageType = PackagesCarResultsHelperKt.toPackageType(multiItemSessionInfo.getPackageType());
                if (packageType == null) {
                    packageType = ak2.f187878g;
                }
                return PackageCarSearchResultViewState.copy$default(setState, null, packageType, null, null, false, 29, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final CarSearchResultViewState emit$lambda$2$lambda$1(MultiItemSessionInfo multiItemSessionInfo, CarSearchResultViewState updateCarSearchResultViewState) {
                Intrinsics.checkNotNullParameter(updateCarSearchResultViewState, "$this$updateCarSearchResultViewState");
                return CarSearchResultViewState.copy$default(updateCarSearchResultViewState, false, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, false, false, false, false, false, false, false, null, false, false, PackagesCarResultsHelperKt.toPackageType(multiItemSessionInfo.getPackageType()), null, 201326591, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final CarSearchResultViewState emit$lambda$5$lambda$4(PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, CarSearchResultViewState updateCarSearchResultViewState) {
                Intrinsics.checkNotNullParameter(updateCarSearchResultViewState, "$this$updateCarSearchResultViewState");
                return CarSearchResultViewState.copy$default(updateCarSearchResultViewState, true, null, null, primaryCarCriteriaInput, null, false, false, false, false, false, false, null, shoppingSearchCriteriaInput, null, null, null, false, false, false, false, false, false, false, null, false, false, null, null, 268431350, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit emit$lambda$8(PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl, Context context, AccountTab accountTab) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(accountTab, "accountTab");
                packagesCarResultsViewModelImpl.navigateUserToSignInSignUp(context, accountTab);
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((CarSearchResultsEvent) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(CarSearchResultsEvent carSearchResultsEvent, Continuation<? super Unit> continuation) {
                final ShoppingSearchCriteriaInput shoppingSearchCriteriaInput;
                if (carSearchResultsEvent instanceof CarSearchResultsEvent.PackageInitializeSession) {
                    this.this$0.initializeToolbarData();
                    final MultiItemSessionInfo sessionInfo = ((CarSearchResultsEvent.PackageInitializeSession) carSearchResultsEvent).getSessionInfo();
                    if (sessionInfo != null) {
                        PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl = this.this$0;
                        packagesCarResultsViewModelImpl.sessionId = sessionInfo.getSessionId();
                        packagesCarResultsViewModelImpl.setState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesCarResultsViewModelImpl.C164261.AnonymousClass1.emit$lambda$2$lambda$0(sessionInfo, (PackageCarSearchResultViewState) obj);
                            }
                        });
                        packagesCarResultsViewModelImpl.updateCarSearchResultViewState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.i
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesCarResultsViewModelImpl.C164261.AnonymousClass1.emit$lambda$2$lambda$1(sessionInfo, (CarSearchResultViewState) obj);
                            }
                        });
                        packagesCarResultsViewModelImpl.pageUsableData.markPageLoadStarted(packagesCarResultsViewModelImpl.systemTimeProvider.currentTimeMillis());
                        InterfaceC72640c0 interfaceC72640c0 = packagesCarResultsViewModelImpl.rumTrackerProvider;
                        ScreenId screenId = ScreenId.PACKAGES_CARS_SRP;
                        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), PackagesCarSrpKeyComponentsKt.packagesCarSrpKeyComponentIds(), null, 8, null));
                        CarSearchResultsSharedViewModel.DefaultImpls.setSearchCriteria$default(packagesCarResultsViewModelImpl.carsSortAndFilterVM.getSharedViewModel(), packagesCarResultsViewModelImpl.getViewState().getValue().getCarSearchResultViewState().getPrimaryCarCriteriaInput(), packagesCarResultsViewModelImpl.getViewState().getValue().getCarSearchResultViewState().getShoppingSearchCriteriaInput(), null, true, 4, null);
                    } else {
                        this.this$0.setPackageError();
                    }
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.FetchResults) {
                    CarSearchResultsEvent.FetchResults fetchResults = (CarSearchResultsEvent.FetchResults) carSearchResultsEvent;
                    final PrimaryCarCriteriaInput primaryCarCriteriaInput = fetchResults.getPrimaryCarCriteriaInput();
                    if (fetchResults.getShouldResetFilter()) {
                        shoppingSearchCriteriaInput = CarSearchInputParamsKt.getSecondarySearchCriteria$default(null, Boxing.m123669a(this.this$0.carsSortAndFilterVM.getSharedViewModel().getViewState().getValue().isPointsApplied()), this.this$0.salesUnlocked.isSalesUnlocked(), 1, null);
                    } else {
                        shoppingSearchCriteriaInput = fetchResults.getShoppingSearchCriteriaInput();
                        if (shoppingSearchCriteriaInput == null) {
                            shoppingSearchCriteriaInput = this.this$0.packagesCarResultsHelper.getShoppingSearchCriteriaInput();
                        }
                    }
                    this.this$0.fetchCarSearchResults(primaryCarCriteriaInput, shoppingSearchCriteriaInput, fetchResults.getShoppingContextInput());
                    Unit unit = Unit.f159932a;
                    this.this$0.updateCarSearchResultViewState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.j
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PackagesCarResultsViewModelImpl.C164261.AnonymousClass1.emit$lambda$5$lambda$4(primaryCarCriteriaInput, shoppingSearchCriteriaInput, (CarSearchResultViewState) obj);
                        }
                    });
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.HandleAction) {
                    CarSearchResultsEvent.HandleAction handleAction = (CarSearchResultsEvent.HandleAction) carSearchResultsEvent;
                    this.this$0.handleActions(handleAction.getAction(), handleAction.getArgs());
                    CarAction.Analytics analytics = handleAction.getAction().getAnalytics();
                    if (analytics != null) {
                        this.this$0.getAction().invoke(new CarSearchResultsEvent.SendAnalytics(analytics.getCarAnalytics()));
                    }
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.UpdateSelection) {
                    if (this.this$0.sessionId != null) {
                        CarSearchResultsSharedViewModel.DefaultImpls.setSearchCriteria$default(this.this$0.carsSortAndFilterVM.getSharedViewModel(), null, PackagesCarResultsSortAndFilterHandler.INSTANCE.updateSecondaryCriteria(this.this$0.getViewState().getValue().getCarSearchResultViewState().getShoppingSearchCriteriaInput(), (CarSearchResultsEvent.UpdateSelection) carSearchResultsEvent), null, true, 5, null);
                    } else {
                        this.this$0.setPackageError();
                    }
                    CarAnalytics carAnalytics = ((CarSearchResultsEvent.UpdateSelection) carSearchResultsEvent).getCarAnalytics();
                    if (carAnalytics != null) {
                        this.this$0.getAction().invoke(new CarSearchResultsEvent.SendAnalytics(carAnalytics));
                    }
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.OneKey) {
                    OneKeyEvents events = ((CarSearchResultsEvent.OneKey) carSearchResultsEvent).getEvents();
                    final PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl2 = this.this$0;
                    Function2 function2 = new Function2() { // from class: com.expedia.packages.cars.results.viewmodel.k
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PackagesCarResultsViewModelImpl.C164261.AnonymousClass1.emit$lambda$8(packagesCarResultsViewModelImpl2, (Context) obj, (AccountTab) obj2);
                        }
                    };
                    final PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl3 = this.this$0;
                    OneKeyEventsKt.handleAction(events, function2, new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PackagesCarResultsViewModelImpl.C164261.AnonymousClass1.emit$lambda$10(packagesCarResultsViewModelImpl3, ((Boolean) obj).booleanValue());
                        }
                    });
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.SendAnalytics) {
                    this.this$0.carsTracking.trackClick(((CarSearchResultsEvent.SendAnalytics) carSearchResultsEvent).getCarAnalytics());
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.PackageCheckout) {
                    List listSplit$default = StringsKt.split$default(((CarSearchResultsEvent.PackageCheckout) carSearchResultsEvent).getArgs(), new String[]{AgentHeaderCreator.AGENT_DIVIDER}, false, 0, 6, null);
                    if (listSplit$default.size() == 2) {
                        this.this$0.prepareCheckout((String) listSplit$default.get(0), (String) listSplit$default.get(1));
                    } else {
                        PackagesCarResultsViewModelImpl.setCarError$default(this.this$0, null, 1, null);
                    }
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.Refresh) {
                    PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl4 = this.this$0;
                    packagesCarResultsViewModelImpl4.refreshList(packagesCarResultsViewModelImpl4.getViewState().getValue().getCarSearchResultViewState().getPrimaryCarCriteriaInput(), this.this$0.getViewState().getValue().getCarSearchResultViewState().getShoppingSearchCriteriaInput());
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.ResetFilters) {
                    PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl5 = this.this$0;
                    packagesCarResultsViewModelImpl5.refreshList(packagesCarResultsViewModelImpl5.getViewState().getValue().getCarSearchResultViewState().getPrimaryCarCriteriaInput(), this.this$0.packagesCarResultsHelper.getShoppingSearchCriteriaInput());
                    CarAnalytics carAnalytics2 = ((CarSearchResultsEvent.ResetFilters) carSearchResultsEvent).getCarAnalytics();
                    if (carAnalytics2 != null) {
                        this.this$0.getAction().invoke(new CarSearchResultsEvent.SendAnalytics(carAnalytics2));
                    }
                } else if (carSearchResultsEvent instanceof CarSearchResultsEvent.PackageReturnToSearch) {
                    this.this$0.navigationSource.navigateToSearch();
                }
                return Unit.f159932a;
            }
        }

        public C164261(Continuation<? super C164261> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C164261 c164261 = PackagesCarResultsViewModelImpl.this.new C164261(continuation);
            c164261.L$0 = obj;
            return c164261;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
                InterfaceC5605i0<CarSearchResultsEvent> oneShotEvents = PackagesCarResultsViewModelImpl.this.getOneShotEvents();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PackagesCarResultsViewModelImpl.this, interfaceC84103o0);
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
            return ((C164261) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesCarResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$initCollectors$1", m123675f = "PackagesCarResultsViewModelImpl.kt", m123676l = {320}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$initCollectors$1 */
    public static final class C164291 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: PackagesCarResultsViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$initCollectors$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ PackagesCarResultsViewModelImpl this$0;

            public AnonymousClass1(PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl) {
                this.this$0 = packagesCarResultsViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final C65668f.Data emit$lambda$0(CarsSearchResultsQuery.Data it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return CarSearchResultsMapperKt.toLegacyData(it);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final CarSearchResultViewState emit$lambda$1(CarSearchResultViewState updateCarSearchResultViewState) {
                Intrinsics.checkNotNullParameter(updateCarSearchResultViewState, "$this$updateCarSearchResultViewState");
                return CarSearchResultViewState.copy$default(updateCarSearchResultViewState, true, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, false, false, false, false, false, false, false, null, false, false, null, null, 268435324, null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final CarSearchResultViewState emit$lambda$2(PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl, C65668f.CarSearchOrRecommendations carSearchOrRecommendations, CarSearchResultViewState updateCarSearchResultViewState) {
                C65668f.CarsShoppingContext carsShoppingContext;
                Intrinsics.checkNotNullParameter(updateCarSearchResultViewState, "$this$updateCarSearchResultViewState");
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = updateCarSearchResultViewState.getShoppingSearchCriteriaInput();
                PackagesCarResultsSortAndFilterHandler packagesCarResultsSortAndFilterHandler = PackagesCarResultsSortAndFilterHandler.INSTANCE;
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2 = packagesCarResultsViewModelImpl.getViewState().getValue().getCarSearchResultViewState().getShoppingSearchCriteriaInput();
                ShoppingCriteriaUpdateType shoppingCriteriaUpdateType = ShoppingCriteriaUpdateType.ADD_WITH_UPDATE;
                C65668f.CarSearchResults carSearchResults = carSearchOrRecommendations.getCarSearchResults();
                String searchId = (carSearchResults == null || (carsShoppingContext = carSearchResults.getCarsShoppingContext()) == null) ? null : carsShoppingContext.getSearchId();
                if (searchId == null) {
                    searchId = "";
                }
                return CarSearchResultViewState.copy$default(updateCarSearchResultViewState, false, null, carSearchOrRecommendations.getCarSearchResults(), null, null, false, false, packagesCarResultsViewModelImpl.shouldShowOneKeyBanner(), false, false, false, null, ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInput, null, null, null, null, packagesCarResultsSortAndFilterHandler.getUpdatedSelections(shoppingSearchCriteriaInput2, new SelectedValueInput("searchId", searchId), shoppingCriteriaUpdateType), 15, null), null, carSearchOrRecommendations.m205717a(), null, false, false, false, false, false, false, false, null, false, false, null, null, 268414840, null);
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((InvokeStatus<CarsSearchResultsQuery.Data>) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(InvokeStatus<CarsSearchResultsQuery.Data> invokeStatus, Continuation<? super Unit> continuation) {
                String id4;
                C65668f.SortAndFilter sortAndFilter;
                C65668f.CarsShoppingContext carsShoppingContext;
                ShoppingContext.MultiItem multiItemData;
                Object objMapping = invokeStatus.mapping(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackagesCarResultsViewModelImpl.C164291.AnonymousClass1.emit$lambda$0((CarsSearchResultsQuery.Data) obj);
                    }
                });
                ShoppingSortAndFilters shoppingSortAndFilters = null;
                if (objMapping instanceof InvokeStarted) {
                    PackagesCarResultsViewModelImpl.logTelemetryEvent$default(this.this$0, new CarsLoadingEvent(), null, 2, null);
                    this.this$0.updateCarSearchResultViewState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PackagesCarResultsViewModelImpl.C164291.AnonymousClass1.emit$lambda$1((CarSearchResultViewState) obj);
                        }
                    });
                } else if (objMapping instanceof InvokeError) {
                    PackagesCarResultsViewModelImpl.logTelemetryEvent$default(this.this$0, new PackagesCarsAPIError(), null, 2, null);
                    PackagesCarResultsViewModelImpl.setCarError$default(this.this$0, null, 1, null);
                } else {
                    if (!(objMapping instanceof InvokeSuccess)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    final C65668f.CarSearchOrRecommendations carSearchOrRecommendations = ((C65668f.Data) ((InvokeSuccess) objMapping).getData()).getCarSearchOrRecommendations();
                    this.this$0.logPageUsableDataAndPerformanceTracker();
                    if (carSearchOrRecommendations.getCarsErrorContent() != null) {
                        PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl = this.this$0;
                        C65668f.CarsErrorContent carsErrorContent = carSearchOrRecommendations.getCarsErrorContent();
                        Intrinsics.m123812g(carsErrorContent);
                        packagesCarResultsViewModelImpl.setCarError(CarSearchResultsStateKt.error(carsErrorContent, this.this$0.stringSource));
                    } else {
                        PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl2 = this.this$0;
                        C65668f.CarSearchResults carSearchResults = carSearchOrRecommendations.getCarSearchResults();
                        if ((carSearchResults == null || (multiItemData = CarSearchResultsMapperKt.toMultiItemData(carSearchResults)) == null || (id4 = multiItemData.getId()) == null) && (id4 = this.this$0.sessionId) == null) {
                            Intrinsics.m123828w("sessionId");
                            id4 = null;
                        }
                        packagesCarResultsViewModelImpl2.sessionId = id4;
                        final PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl3 = this.this$0;
                        packagesCarResultsViewModelImpl3.updateCarSearchResultViewState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesCarResultsViewModelImpl.C164291.AnonymousClass1.emit$lambda$2(packagesCarResultsViewModelImpl3, carSearchOrRecommendations, (CarSearchResultViewState) obj);
                            }
                        });
                        CarSearchResultsSharedViewModel sharedViewModel = this.this$0.carsSortAndFilterVM.getSharedViewModel();
                        PrimaryCarCriteriaInput primaryCarCriteriaInput = this.this$0.getViewState().getValue().getCarSearchResultViewState().getPrimaryCarCriteriaInput();
                        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.this$0.getViewState().getValue().getCarSearchResultViewState().getShoppingSearchCriteriaInput();
                        PackagesCarResultsSortAndFilterHandler packagesCarResultsSortAndFilterHandler = PackagesCarResultsSortAndFilterHandler.INSTANCE;
                        ShoppingSearchCriteriaInput shoppingSearchCriteriaInput2 = this.this$0.getViewState().getValue().getCarSearchResultViewState().getShoppingSearchCriteriaInput();
                        ShoppingCriteriaUpdateType shoppingCriteriaUpdateType = ShoppingCriteriaUpdateType.ADD_WITH_UPDATE;
                        C65668f.CarSearchResults carSearchResults2 = carSearchOrRecommendations.getCarSearchResults();
                        String searchId = (carSearchResults2 == null || (carsShoppingContext = carSearchResults2.getCarsShoppingContext()) == null) ? null : carsShoppingContext.getSearchId();
                        if (searchId == null) {
                            searchId = "";
                        }
                        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM150476b = ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInput, null, null, null, null, packagesCarResultsSortAndFilterHandler.getUpdatedSelections(shoppingSearchCriteriaInput2, new SelectedValueInput("searchId", searchId), shoppingCriteriaUpdateType), 15, null);
                        C65668f.CarSearchResults carSearchResults3 = carSearchOrRecommendations.getCarSearchResults();
                        if (carSearchResults3 != null && (sortAndFilter = carSearchResults3.getSortAndFilter()) != null) {
                            shoppingSortAndFilters = sortAndFilter.getShoppingSortAndFilters();
                        }
                        CarSearchResultsSharedViewModel.DefaultImpls.setSearchCriteria$default(sharedViewModel, primaryCarCriteriaInput, shoppingSearchCriteriaInputM150476b, shoppingSortAndFilters, false, 8, null);
                    }
                }
                return Unit.f159932a;
            }
        }

        public C164291(Continuation<? super C164291> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesCarResultsViewModelImpl.this.new C164291(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<InvokeStatus<CarsSearchResultsQuery.Data>> responseFlow = PackagesCarResultsViewModelImpl.this.carResultsUseCase.getResponseFlow();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PackagesCarResultsViewModelImpl.this);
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
            return ((C164291) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesCarResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", "Lcom/expedia/cars/shared/CarSearchResultsSharedState;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$initObserver$1", m123675f = "PackagesCarResultsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$initObserver$1 */
    public static final class C164301 extends SuspendLambda implements Function2<CarSearchResultsSharedState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C164301(Continuation<? super C164301> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C164301 c164301 = PackagesCarResultsViewModelImpl.this.new C164301(continuation);
            c164301.L$0 = obj;
            return c164301;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CarSearchResultsSharedState carSearchResultsSharedState, Continuation<? super Unit> continuation) {
            return ((C164301) create(carSearchResultsSharedState, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CarSearchResultsSharedState carSearchResultsSharedState = (CarSearchResultsSharedState) this.L$0;
            if (carSearchResultsSharedState.getFetchResults()) {
                PrimaryCarCriteriaInput primaryCarCriteriaInput = carSearchResultsSharedState.getPrimaryCarCriteriaInput();
                if (primaryCarCriteriaInput == null) {
                    primaryCarCriteriaInput = PackagesCarResultsViewModelImpl.this.getViewState().getValue().getCarSearchResultViewState().getPrimaryCarCriteriaInput();
                }
                ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = carSearchResultsSharedState.getShoppingSearchCriteriaInput();
                if (shoppingSearchCriteriaInput == null) {
                    shoppingSearchCriteriaInput = PackagesCarResultsViewModelImpl.this.getViewState().getValue().getCarSearchResultViewState().getShoppingSearchCriteriaInput();
                }
                PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl = PackagesCarResultsViewModelImpl.this;
                if (primaryCarCriteriaInput != null && shoppingSearchCriteriaInput != null) {
                    packagesCarResultsViewModelImpl.refreshList(primaryCarCriteriaInput, shoppingSearchCriteriaInput);
                }
            }
            return Unit.f159932a;
        }
    }

    /* compiled from: PackagesCarResultsViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$makeStepIndicatorCall$1 */
    public static final class C164311<T> implements InterfaceC88517g {
        public C164311() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PackageCarSearchResultViewState accept$lambda$0(PackageCarSearchResultViewState setState) {
            Intrinsics.checkNotNullParameter(setState, "$this$setState");
            return PackageCarSearchResultViewState.copy$default(setState, null, null, StepIndicatorState.Loading.INSTANCE, null, false, 27, null);
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(InterfaceC83962c it) {
            Intrinsics.checkNotNullParameter(it, "it");
            PackagesCarResultsViewModelImpl.this.setState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackagesCarResultsViewModelImpl.C164311.accept$lambda$0((PackageCarSearchResultViewState) obj);
                }
            });
        }
    }

    /* compiled from: PackagesCarResultsViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$makeStepIndicatorCall$2 */
    public static final class C164322<T> implements InterfaceC88517g {
        public C164322() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PackageCarSearchResultViewState accept$lambda$0(PackageCarSearchResultViewState setState) {
            Intrinsics.checkNotNullParameter(setState, "$this$setState");
            return PackageCarSearchResultViewState.copy$default(setState, null, null, new StepIndicatorState.Error(new Throwable("Empty Step Indicator Data")), null, false, 27, null);
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            PackagesCarResultsViewModelImpl.this.setState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PackagesCarResultsViewModelImpl.C164322.accept$lambda$0((PackageCarSearchResultViewState) obj);
                }
            });
        }
    }

    /* compiled from: PackagesCarResultsViewModelImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$makeStepIndicatorCall$3 */
    public static final class C164333<T> implements InterfaceC88517g {
        public C164333() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PackageCarSearchResultViewState accept$lambda$0(StepIndicatorData stepIndicatorData, PackageCarSearchResultViewState setState) {
            Intrinsics.checkNotNullParameter(setState, "$this$setState");
            return PackageCarSearchResultViewState.copy$default(setState, null, null, new StepIndicatorState.Success(stepIndicatorData), null, false, 27, null);
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(Pair<Integer, ? extends EGResult<C46469e<AndroidMultiItemStepIndicatorQuery.Data>>> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (data.m122971f() instanceof EGResult.Success) {
                C46469e<AndroidMultiItemStepIndicatorQuery.Data> data2 = data.m122971f().getData();
                if ((data2 != null ? (AndroidMultiItemStepIndicatorQuery.Data) data2.data : null) != null) {
                    Map map = PackagesCarResultsViewModelImpl.this.extensions;
                    Component.StepIndicator stepIndicator = Component.StepIndicator.INSTANCE;
                    C46469e<AndroidMultiItemStepIndicatorQuery.Data> data3 = data.m122971f().getData();
                    map.put(stepIndicator, data3 != null ? data3.extensions : null);
                    StepIndicatorResponseAdapter stepIndicatorResponseAdapter = PackagesCarResultsViewModelImpl.this.stepIndicatorAdapter;
                    C46469e<AndroidMultiItemStepIndicatorQuery.Data> data4 = data.m122971f().getData();
                    Intrinsics.m123813h(data4, "null cannot be cast to non-null type com.apollographql.apollo.api.ApolloResponse<com.bex.graphqlmodels.spinner.stepIndicator.AndroidMultiItemStepIndicatorQuery.Data>");
                    C46469e<AndroidMultiItemStepIndicatorQuery.Data> c46469e = data4;
                    ExtensionProvider extensionProvider = PackagesCarResultsViewModelImpl.this.extensionProvider;
                    final StepIndicatorData mapped = stepIndicatorResponseAdapter.toMapped(c46469e, extensionProvider != null ? extensionProvider.getExtension(stepIndicator) : null, false);
                    if (mapped != null) {
                        PackagesCarResultsViewModelImpl.this.setState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.s
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesCarResultsViewModelImpl.C164333.accept$lambda$0(mapped, (PackageCarSearchResultViewState) obj);
                            }
                        });
                        PackagesCarResultsViewModelImpl.this.extensions.put(stepIndicator, mapped.m186021a());
                    }
                }
            }
        }
    }

    /* compiled from: PackagesCarResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$prepareCheckout$1", m123675f = "PackagesCarResultsViewModelImpl.kt", m123676l = {555, 566}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$prepareCheckout$1 */
    public static final class C164341 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $offerToken;
        final /* synthetic */ String $priceToken;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C164341(String str, String str2, Continuation<? super C164341> continuation) {
            super(2, continuation);
            this.$offerToken = str;
            this.$priceToken = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesCarResultsViewModelImpl.this.new C164341(this.$offerToken, this.$priceToken, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
        
            if (((aw3.InterfaceC5604i) r13).collect(r12, r11) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.label
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1f
                if (r1 == r2) goto L1a
                if (r1 != r3) goto L12
                kotlin.ResultKt.m122984b(r13)
                goto L66
            L12:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1a:
                kotlin.ResultKt.m122984b(r13)
                r11 = r12
                goto L54
            L1f:
                kotlin.ResultKt.m122984b(r13)
                com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl r13 = com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl.this
                com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductRepository r4 = com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl.access$getChangeSelectedProductRepository$p(r13)
                com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl r13 = com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl.this
                java.lang.String r13 = com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl.access$getSessionId$p(r13)
                r1 = 0
                if (r13 != 0) goto L38
                java.lang.String r13 = "sessionId"
                kotlin.jvm.internal.Intrinsics.m123828w(r13)
                r5 = r1
                goto L39
            L38:
                r5 = r13
            L39:
                md0.pw r13 = new md0.pw
                java.lang.String r6 = r12.$offerToken
                r13.<init>(r6, r1, r3, r1)
                java.util.List r8 = kotlin.collections.C41062e.m123518e(r13)
                md0.rd2 r10 = md0.rd2.f199081g
                java.lang.String r6 = r12.$priceToken
                r12.label = r2
                r7 = 0
                r9 = 0
                r11 = r12
                java.lang.Object r13 = r4.changeSelectedProduct(r5, r6, r7, r8, r9, r10, r11)
                if (r13 != r0) goto L54
                goto L65
            L54:
                aw3.i r13 = (aw3.InterfaceC5604i) r13
                com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$prepareCheckout$1$1 r12 = new com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$prepareCheckout$1$1
                com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl r1 = com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl.this
                r12.<init>()
                r11.label = r3
                java.lang.Object r12 = r13.collect(r12, r11)
                if (r12 != r0) goto L66
            L65:
                return r0
            L66:
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl.C164341.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C164341) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesCarResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$sendEvent$1", m123675f = "PackagesCarResultsViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$sendEvent$1 */
    public static final class C164351 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CarSearchResultsEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C164351(CarSearchResultsEvent carSearchResultsEvent, Continuation<? super C164351> continuation) {
            super(2, continuation);
            this.$event = carSearchResultsEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesCarResultsViewModelImpl.this.new C164351(this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PackagesCarResultsViewModelImpl.this._oneShotEvents.mo25601h(this.$event);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C164351) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PackagesCarResultsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$showEffect$1", m123675f = "PackagesCarResultsViewModelImpl.kt", m123676l = {178}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl$showEffect$1 */
    public static final class C164361 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CarSearchResultsEffect $effect;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C164361(CarSearchResultsEffect carSearchResultsEffect, Continuation<? super C164361> continuation) {
            super(2, continuation);
            this.$effect = carSearchResultsEffect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PackagesCarResultsViewModelImpl.this.new C164361(this.$effect, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g interfaceC88748g = PackagesCarResultsViewModelImpl.this._effect;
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
            return ((C164361) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ PackagesCarResultsViewModelImpl(CarSearchResultsQueryUseCase carSearchResultsQueryUseCase, MishopUIChangeSelectedProductRepository mishopUIChangeSelectedProductRepository, PackagesPrepareCheckoutRepository packagesPrepareCheckoutRepository, StepIndicatorResponseAdapter stepIndicatorResponseAdapter, StepIndicatorRepository stepIndicatorRepository, PackagesNavigationSource packagesNavigationSource, UserLoginStateChangeListener userLoginStateChangeListener, Map map, ExtensionProvider extensionProvider, PackagesCarResultsHelper packagesCarResultsHelper, PackagesCarsSortAndFilterSharedUIViewModel packagesCarsSortAndFilterSharedUIViewModel, TnLEvaluator tnLEvaluator, PackagesSharedViewModel packagesSharedViewModel, SalesUnlocked salesUnlocked, SignInLauncher signInLauncher, SystemTimeSource systemTimeSource, CarsTelemetryLogger carsTelemetryLogger, PageUsableData pageUsableData, InterfaceC72640c0 interfaceC72640c0, CarsTracking carsTracking, StringSource stringSource, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(carSearchResultsQueryUseCase, mishopUIChangeSelectedProductRepository, packagesPrepareCheckoutRepository, stepIndicatorResponseAdapter, stepIndicatorRepository, packagesNavigationSource, userLoginStateChangeListener, map, (i14 & 256) != 0 ? null : extensionProvider, packagesCarResultsHelper, packagesCarsSortAndFilterSharedUIViewModel, tnLEvaluator, packagesSharedViewModel, salesUnlocked, signInLauncher, systemTimeSource, carsTelemetryLogger, pageUsableData, interfaceC72640c0, carsTracking, stringSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_action_$lambda$0(PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl, CarSearchResultsEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        packagesCarResultsViewModelImpl.sendEvent(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchCarSearchResults(PrimaryCarCriteriaInput primaryCarCriteriaInput, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingContextInput shoppingContextInput) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C164251(primaryCarCriteriaInput, shoppingSearchCriteriaInput, shoppingContextInput, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleActions(CarAction action, Object args) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[action.getActionType().ordinal()];
        if (i14 == 1) {
            showEffect(new CarSearchResultsEffect.Navigate(action, args));
        } else {
            if (i14 != 2) {
                return;
            }
            refreshList(getViewState().getValue().getCarSearchResultViewState().getPrimaryCarCriteriaInput(), getViewState().getValue().getCarSearchResultViewState().getShoppingSearchCriteriaInput());
        }
    }

    private final void handleEvents() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C164261(null), 3, null);
    }

    private final void handleSignInSignOut() {
        final CarAction carAction = new CarAction(EnumC47048bv.f188806K, null, null);
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginStateChangeListener.getUserLoginStateChanged().distinct().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl.handleSignInSignOut.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                PackagesCarResultsViewModelImpl.this.handleActions(carAction, null);
            }
        }, new InterfaceC88517g() { // from class: com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModelImpl.handleSignInSignOut.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    private final void initCollectors() {
        C84086k.m264625d(C4089e1.m18680a(this), C84060e1.m264495b(), null, new C164291(null), 2, null);
    }

    private final void initObserver() {
        C5608k.m25664O(C5608k.m25669T(this.carsSortAndFilterVM.getSharedViewModel().getViewState(), new C164301(null)), C4089e1.m18680a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeToolbarData() {
        setState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesCarResultsViewModelImpl.initializeToolbarData$lambda$2(this.f53439d, (PackageCarSearchResultViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageCarSearchResultViewState initializeToolbarData$lambda$2(PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl, PackageCarSearchResultViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return PackageCarSearchResultViewState.copy$default(setState, null, null, null, packagesCarResultsViewModelImpl.packagesCarResultsHelper.getToolbarData(), false, 23, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logPageUsableDataAndPerformanceTracker() {
        this.pageUsableData.markAllViewsLoaded(this.systemTimeProvider.currentTimeMillis());
        Long loadTimeInMillis = this.pageUsableData.getLoadTimeInMillis();
        if (loadTimeInMillis != null) {
            this.carsTracking.trackPageUsableTime(loadTimeInMillis.longValue());
            this.carsTelemetryLogger.log(new CarsPageUsableTimeEvent(), C41077t.m123594n(new Pair("PUT", loadTimeInMillis.toString()), new Pair("pageName", this.carsTracking.getPageName() + PageUsableDataConstants.PAGE_NAME_APPEND_KEY)));
        }
        logTelemetryEvent$default(this, new PackagesCarsAPISuccess(), null, 2, null);
        this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.PACKAGES_CARS_SRP.getId(), null, 2, null));
    }

    private final void logTelemetryEvent(SystemEvent event, Map<String, String> additionalParams) {
        Map mapM123581c = C41076s.m123581c();
        mapM123581c.put("pageName", this.carsTracking.getPageName() + PageUsableDataConstants.PAGE_NAME_APPEND_KEY);
        mapM123581c.put(PackagesConstants.HC_FHC_TNL_IS_VARIANT, String.valueOf(TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.PACKAGES_ENABLE_HC_AND_FHC_ON_NATIVE, false, 2, null)));
        mapM123581c.putAll(additionalParams);
        this.carsTelemetryLogger.log(event, C41076s.m123580b(mapM123581c));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void logTelemetryEvent$default(PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl, SystemEvent systemEvent, Map map, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            map = C41077t.m123590j();
        }
        packagesCarResultsViewModelImpl.logTelemetryEvent(systemEvent, map);
    }

    private final void makeStepIndicatorCall() {
        StepIndicatorRepository stepIndicatorRepository = this.stepIndicatorRepository;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        String str = this.sessionId;
        if (str == null) {
            Intrinsics.m123828w("sessionId");
            str = null;
        }
        InterfaceC83962c interfaceC83962cSubscribe = StepIndicatorRepository.DefaultImpls.stepIndicator$default(stepIndicatorRepository, 0, PackagesConstants.PACKAGES_FC_CSR, null, companion.m146519c(str), null, null, 52, null).doOnSubscribe(new C164311()).doOnError(new C164322()).subscribe(new C164333());
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateUserToSignInSignUp(Context context, AccountTab accountTab) {
        this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, accountTab, false, null, null, 50, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareCheckout(String offerToken, String priceToken) {
        if (getViewState().getValue().getCarSearchResultViewState().getShowLoader()) {
            return;
        }
        setScreenLoader(true);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C164341(offerToken, priceToken, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshList(PrimaryCarCriteriaInput primaryCriteria, ShoppingSearchCriteriaInput secondarySearchCriteria) {
        makeStepIndicatorCall();
        if (primaryCriteria == null || secondarySearchCriteria == null) {
            setPackageError();
            return;
        }
        PackagesCarResultsHelper packagesCarResultsHelper = this.packagesCarResultsHelper;
        String str = this.sessionId;
        if (str == null) {
            Intrinsics.m123828w("sessionId");
            str = null;
        }
        sendEvent(new CarSearchResultsEvent.FetchResults(primaryCriteria, secondarySearchCriteria, packagesCarResultsHelper.getShoppingContextInput(str, getViewState().getValue().getPackageType()), false, 8, null));
    }

    private final void sendEvent(CarSearchResultsEvent event) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C164351(event, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCarError(final CarsErrorContent content) {
        updateCarSearchResultViewState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesCarResultsViewModelImpl.setCarError$lambda$7(content, this, (CarSearchResultViewState) obj);
            }
        });
    }

    public static /* synthetic */ void setCarError$default(PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl, CarsErrorContent carsErrorContent, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carsErrorContent = null;
        }
        packagesCarResultsViewModelImpl.setCarError(carsErrorContent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarSearchResultViewState setCarError$lambda$7(CarsErrorContent carsErrorContent, PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl, CarSearchResultViewState updateCarSearchResultViewState) {
        Intrinsics.checkNotNullParameter(updateCarSearchResultViewState, "$this$updateCarSearchResultViewState");
        return CarSearchResultViewState.copy$default(updateCarSearchResultViewState, false, carsErrorContent == null ? packagesCarResultsViewModelImpl.packagesCarResultsHelper.carError() : carsErrorContent, null, null, null, false, false, false, false, false, false, null, null, null, null, null, false, false, false, false, false, false, false, null, false, false, null, null, 268173308, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCarToastError(String message) {
        setScreenLoader(false);
        showEffect(new CarSearchResultsEffect.UserInactivityToast(message));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageCarSearchResultViewState setLoadingScreenTracker$lambda$1(PackageCarSearchResultViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return PackageCarSearchResultViewState.copy$default(setState, null, null, null, null, false, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPackageError() {
        updateCarSearchResultViewState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesCarResultsViewModelImpl.setPackageError$lambda$6(this.f53437d, (CarSearchResultViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarSearchResultViewState setPackageError$lambda$6(PackagesCarResultsViewModelImpl packagesCarResultsViewModelImpl, CarSearchResultViewState updateCarSearchResultViewState) {
        Intrinsics.checkNotNullParameter(updateCarSearchResultViewState, "$this$updateCarSearchResultViewState");
        return CarSearchResultViewState.copy$default(updateCarSearchResultViewState, false, packagesCarResultsViewModelImpl.packagesCarResultsHelper.packageError(), null, null, null, false, false, false, false, false, false, null, null, null, null, null, false, false, false, false, false, false, false, null, false, false, null, null, 268173308, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarSearchResultViewState setScreenLoader$lambda$5(boolean z14, CarSearchResultViewState updateCarSearchResultViewState) {
        Intrinsics.checkNotNullParameter(updateCarSearchResultViewState, "$this$updateCarSearchResultViewState");
        return CarSearchResultViewState.copy$default(updateCarSearchResultViewState, false, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, false, false, z14, false, false, false, false, null, false, false, null, null, 268173311, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setState(Function1<? super PackageCarSearchResultViewState, PackageCarSearchResultViewState> reducer) {
        this._viewState.setValue(reducer.invoke(getViewState().getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldShowOneKeyBanner() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageCarSearchResultViewState updateCarSearchResultViewState$lambda$3(Function1 function1, PackageCarSearchResultViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return PackageCarSearchResultViewState.copy$default(setState, (CarSearchResultViewState) function1.invoke(setState.getCarSearchResultViewState()), null, null, null, false, 30, null);
    }

    @Override // com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModel
    @NotNull
    public Function1<CarSearchResultsEvent, Unit> getAction() {
        return new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesCarResultsViewModelImpl._get_action_$lambda$0(this.f53436d, (CarSearchResultsEvent) obj);
            }
        };
    }

    @Override // com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModel
    @NotNull
    public CarsSortAndFilterSharedUIViewModel getCarSortAndFilterVM() {
        return this.carsSortAndFilterVM;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModel
    @NotNull
    public InterfaceC5604i<CarSearchResultsEffect> getEffect() {
        return this.effect;
    }

    @NotNull
    public final InterfaceC5605i0<CarSearchResultsEvent> getOneShotEvents() {
        return this.oneShotEvents;
    }

    @Override // com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModel
    @NotNull
    public InterfaceC5604i<C43175l0<CarsSearchResultsQuery.CarSearchListing>> getSearchResults() {
        return this.searchResults;
    }

    @Override // com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModel
    public boolean getShouldShowAppShellMotion() {
        return this.shouldShowAppShellMotion;
    }

    @Override // com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModel
    @NotNull
    public InterfaceC5625s0<PackageCarSearchResultViewState> getViewState() {
        return this.viewState;
    }

    @Override // com.expedia.packages.common.BaseViewModel, androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }

    @Override // com.expedia.packages.cars.results.viewmodel.PackagesCarResultsViewModel
    public void setLoadingScreenTracker() {
        this.sharedViewModel.setPackageLoadingScreenTracker(PkgLoadingScreen.CSR);
        setState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesCarResultsViewModelImpl.setLoadingScreenTracker$lambda$1((PackageCarSearchResultViewState) obj);
            }
        });
    }

    public final void setScreenLoader(final boolean isLoading) {
        updateCarSearchResultViewState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesCarResultsViewModelImpl.setScreenLoader$lambda$5(isLoading, (CarSearchResultViewState) obj);
            }
        });
    }

    public final void showEffect(@NotNull CarSearchResultsEffect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C164361(effect, null), 3, null);
    }

    public final void updateCarSearchResultViewState(@NotNull final Function1<? super CarSearchResultViewState, CarSearchResultViewState> update) {
        Intrinsics.checkNotNullParameter(update, "update");
        setState(new Function1() { // from class: com.expedia.packages.cars.results.viewmodel.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesCarResultsViewModelImpl.updateCarSearchResultViewState$lambda$3(update, (PackageCarSearchResultViewState) obj);
            }
        });
    }

    public PackagesCarResultsViewModelImpl(@NotNull CarSearchResultsQueryUseCase carResultsUseCase, @NotNull MishopUIChangeSelectedProductRepository changeSelectedProductRepository, @NotNull PackagesPrepareCheckoutRepository prepareCheckoutRepository, @NotNull StepIndicatorResponseAdapter stepIndicatorAdapter, @NotNull StepIndicatorRepository stepIndicatorRepository, @NotNull PackagesNavigationSource navigationSource, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull Map<Component, Map<String, Object>> extensions, ExtensionProvider extensionProvider, @NotNull PackagesCarResultsHelper packagesCarResultsHelper, @NotNull PackagesCarsSortAndFilterSharedUIViewModel carsSortAndFilterVM, @NotNull TnLEvaluator tnLEvaluator, @NotNull PackagesSharedViewModel sharedViewModel, @NotNull SalesUnlocked salesUnlocked, @NotNull SignInLauncher signInLauncher, @NotNull SystemTimeSource systemTimeProvider, @NotNull CarsTelemetryLogger carsTelemetryLogger, @NotNull PageUsableData pageUsableData, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull CarsTracking carsTracking, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(carResultsUseCase, "carResultsUseCase");
        Intrinsics.checkNotNullParameter(changeSelectedProductRepository, "changeSelectedProductRepository");
        Intrinsics.checkNotNullParameter(prepareCheckoutRepository, "prepareCheckoutRepository");
        Intrinsics.checkNotNullParameter(stepIndicatorAdapter, "stepIndicatorAdapter");
        Intrinsics.checkNotNullParameter(stepIndicatorRepository, "stepIndicatorRepository");
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(packagesCarResultsHelper, "packagesCarResultsHelper");
        Intrinsics.checkNotNullParameter(carsSortAndFilterVM, "carsSortAndFilterVM");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(salesUnlocked, "salesUnlocked");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(systemTimeProvider, "systemTimeProvider");
        Intrinsics.checkNotNullParameter(carsTelemetryLogger, "carsTelemetryLogger");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(carsTracking, "carsTracking");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.carResultsUseCase = carResultsUseCase;
        this.changeSelectedProductRepository = changeSelectedProductRepository;
        this.prepareCheckoutRepository = prepareCheckoutRepository;
        this.stepIndicatorAdapter = stepIndicatorAdapter;
        this.stepIndicatorRepository = stepIndicatorRepository;
        this.navigationSource = navigationSource;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.extensions = extensions;
        this.extensionProvider = extensionProvider;
        this.packagesCarResultsHelper = packagesCarResultsHelper;
        this.carsSortAndFilterVM = carsSortAndFilterVM;
        this.tnLEvaluator = tnLEvaluator;
        this.sharedViewModel = sharedViewModel;
        this.salesUnlocked = salesUnlocked;
        this.signInLauncher = signInLauncher;
        this.systemTimeProvider = systemTimeProvider;
        this.carsTelemetryLogger = carsTelemetryLogger;
        this.pageUsableData = pageUsableData;
        this.rumTrackerProvider = rumTrackerProvider;
        this.carsTracking = carsTracking;
        this.stringSource = stringSource;
        InterfaceC5595d0<CarSearchResultsEvent> interfaceC5595d0M25715b = C5609k0.m25715b(1, 8, null, 4, null);
        this._oneShotEvents = interfaceC5595d0M25715b;
        this.oneShotEvents = interfaceC5595d0M25715b;
        InterfaceC5597e0<PackageCarSearchResultViewState> interfaceC5597e0M25784a = C5629u0.m25784a(new PackageCarSearchResultViewState(new CarSearchResultViewState(false, null, null, packagesCarResultsHelper.getPrimaryCarCriteriaInput(), null, false, false, shouldShowOneKeyBanner(), true, false, false, null, packagesCarResultsHelper.getShoppingSearchCriteriaInput(), null, null, null, false, false, false, false, false, false, false, null, false, false, null, null, 268430967, null), null, null, null, sharedViewModel.getPackageLoadingScreenTracker().hasNotSeen(PkgLoadingScreen.CSR), 14, null));
        this._viewState = interfaceC5597e0M25784a;
        this.shouldShowAppShellMotion = sharedViewModel.isAppShellMotionEnabled();
        this.viewState = interfaceC5597e0M25784a;
        this.searchResults = C43156c.m136081a(carResultsUseCase.getPagingFlow(), C4089e1.m18680a(this));
        this.compositeDisposable = new C83961b();
        InterfaceC88748g<CarSearchResultsEffect> interfaceC88748gM278926b = C88751j.m278926b(0, null, null, 7, null);
        this._effect = interfaceC88748gM278926b;
        this.effect = C5608k.m25674Y(interfaceC88748gM278926b);
        handleEvents();
        initCollectors();
        initObserver();
        handleSignInSignOut();
    }
}
