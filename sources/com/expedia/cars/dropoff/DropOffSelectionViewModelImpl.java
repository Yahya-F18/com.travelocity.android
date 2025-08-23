package com.expedia.cars.dropoff;

import android.net.Uri;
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
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.utils.InvokeError;
import com.expedia.bookings.utils.InvokeStarted;
import com.expedia.bookings.utils.InvokeStatus;
import com.expedia.bookings.utils.InvokeSuccess;
import com.expedia.cars.analytics.CarsTracking;
import com.expedia.cars.common.BaseComponentsKt;
import com.expedia.cars.data.CarSearchParamsData;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.Button;
import com.expedia.cars.data.details.Url;
import com.expedia.cars.data.dropoff.DropOffParamsDataKt;
import com.expedia.cars.data.dropoff.DropOffSelection;
import com.expedia.cars.domain.DropOffSelectionUseCase;
import com.expedia.cars.dropoff.DropOffSelectionViewEffect;
import com.expedia.cars.dropoff.DropOffSelectionViewEvents;
import com.expedia.cars.dropoff.DropOffSelectionViewModelImpl;
import com.expedia.cars.performance.CarDropOffKeyComponentsKt;
import com.expedia.cars.search.CarSearchInputParamsKt;
import com.expedia.cars.telemetry.CarsPageUsableTimeEvent;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import com.expedia.cars.utils.LocalDateSerializer;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.StringExtensionsKt;
import com.expedia.cars.utils.UriSerializer;
import com.expedia.performance.tracker.model.ScreenId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.p063eg.clickstream.serde.Key;
import du3.C23268a;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.EnumC47048bv;
import md0.PrimaryCarCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;
import tl.CarAnalytics;
import tl.CarOfferCard;
import tp3.C73923a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.InterfaceC88748g;

/* compiled from: DropOffSelectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002Ba\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012$\b\u0001\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000b0\t\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u0017\u0010!\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010&\u001a\u00020\u00172\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020)2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010,R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010-R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010.R0\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010/R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00100R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00101R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00102R\u001a\u00105\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000204078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R \u0010?\u001a\b\u0012\u0004\u0012\u00020;0>8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001a0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0F8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010G\u001a\u0004\bH\u0010IR \u0010$\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00170J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010L¨\u0006M"}, m122960d2 = {"Lcom/expedia/cars/dropoff/DropOffSelectionViewModelImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/cars/dropoff/DropOffSelectionViewModel;", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lcom/expedia/cars/domain/DropOffSelectionUseCase;", "dropOffSelectionUseCase", "Lcom/expedia/cars/analytics/CarsTracking;", "carsTracking", "", "Lcom/expedia/analytics/tracking/uisPrime/Component;", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "carsTelemetryLogger", "Ltj0/c0;", "rumTrackerProvider", "<init>", "(Landroidx/lifecycle/s0;Lcom/expedia/cars/domain/DropOffSelectionUseCase;Lcom/expedia/cars/analytics/CarsTracking;Ljava/util/Map;Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/cars/telemetry/CarsTelemetryLogger;Ltj0/c0;)V", "", "logPageUsableTime", "()V", "Lcom/expedia/cars/dropoff/DropOffSelectionViewEffect;", "effect", "showEffect", "(Lcom/expedia/cars/dropoff/DropOffSelectionViewEffect;)V", "handleEvents", "Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents$FetchDropOffData;", Key.EVENTS, "fetchDropOffData", "(Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents$FetchDropOffData;)V", "Lcom/expedia/cars/data/details/Action;", "action", "args", "handleActions", "(Lcom/expedia/cars/data/details/Action;Ljava/lang/Object;)V", "url", "Lmd0/ge3;", "getSecondarySearchCriteria", "(Ljava/lang/String;)Lmd0/ge3;", "Landroidx/lifecycle/s0;", "Lcom/expedia/cars/domain/DropOffSelectionUseCase;", "Lcom/expedia/cars/analytics/CarsTracking;", "Ljava/util/Map;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "Ltj0/c0;", "Law3/d0;", "Lcom/expedia/cars/dropoff/DropOffSelectionViewEvents;", "_oneShotEvents", "Law3/d0;", "Law3/i0;", "oneShotEvents", "Law3/i0;", "Law3/e0;", "Lcom/expedia/cars/dropoff/DropOffSelectionViewState;", "_viewState", "Law3/e0;", "Law3/s0;", "viewState", "Law3/s0;", "getViewState", "()Law3/s0;", "Lzv3/g;", "_effect", "Lzv3/g;", "Law3/i;", "Law3/i;", "getEffect", "()Law3/i;", "Lkotlin/Function1;", "getAction", "()Lkotlin/jvm/functions/Function1;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DropOffSelectionViewModelImpl extends AbstractC4086d1 implements DropOffSelectionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC88748g<DropOffSelectionViewEffect> _effect;

    @NotNull
    private final InterfaceC5595d0<DropOffSelectionViewEvents> _oneShotEvents;

    @NotNull
    private final InterfaceC5597e0<DropOffSelectionViewState> _viewState;

    @NotNull
    private final CarsTelemetryLogger carsTelemetryLogger;

    @NotNull
    private final CarsTracking carsTracking;

    @NotNull
    private final DropOffSelectionUseCase dropOffSelectionUseCase;

    @NotNull
    private final InterfaceC5604i<DropOffSelectionViewEffect> effect;

    @NotNull
    private final Map<Component, Map<String, Object>> extensions;

    @NotNull
    private final InterfaceC5605i0<DropOffSelectionViewEvents> oneShotEvents;

    @NotNull
    private final PageUsableData pageUsableData;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final C4135s0 savedStateHandle;

    @NotNull
    private final InterfaceC5625s0<DropOffSelectionViewState> viewState;

    /* compiled from: DropOffSelectionViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.dropoff.DropOffSelectionViewModelImpl$1", m123675f = "DropOffSelectionViewModel.kt", m123676l = {77}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.dropoff.DropOffSelectionViewModelImpl$1 */
    public static final class C138121 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: DropOffSelectionViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.cars.dropoff.DropOffSelectionViewModelImpl$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ DropOffSelectionViewModelImpl this$0;

            public AnonymousClass1(DropOffSelectionViewModelImpl dropOffSelectionViewModelImpl) {
                this.this$0 = dropOffSelectionViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map, kotlin.jvm.internal.DefaultConstructorMarker] */
            /* JADX WARN: Type inference failed for: r0v2 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v6 */
            public static final DropOffSelectionViewState emit$lambda$0(InvokeStatus invokeStatus, DropOffSelectionViewModelImpl dropOffSelectionViewModelImpl, DropOffSelectionViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                boolean z14 = invokeStatus instanceof InvokeStarted;
                DropOffSelection dropOffSelection = 0;
                dropOffSelection = 0;
                if (invokeStatus instanceof InvokeSuccess) {
                    InvokeSuccess invokeSuccess = (InvokeSuccess) invokeStatus;
                    if (((DropOffSelection) invokeSuccess.getData()).getCarDropOffOfferCard().size() > 1) {
                        dropOffSelectionViewModelImpl.extensions.put(Component.CarDropOffResults.INSTANCE, invokeSuccess.getExtensionsMap());
                        dropOffSelectionViewModelImpl.carsTracking.trackOmnitureEvent();
                        dropOffSelectionViewModelImpl.logPageUsableTime();
                        dropOffSelectionViewModelImpl.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.CARS_DROP_OFF.getId(), dropOffSelection, 2, dropOffSelection));
                        dropOffSelection = (DropOffSelection) invokeSuccess.getData();
                    }
                }
                return new DropOffSelectionViewState(z14, invokeStatus instanceof InvokeError, dropOffSelection, null, 8, null);
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((InvokeStatus<DropOffSelection>) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(final InvokeStatus<DropOffSelection> invokeStatus, Continuation<? super Unit> continuation) {
                InterfaceC5597e0 interfaceC5597e0 = this.this$0._viewState;
                final DropOffSelectionViewModelImpl dropOffSelectionViewModelImpl = this.this$0;
                BaseComponentsKt.setState(interfaceC5597e0, new Function1() { // from class: com.expedia.cars.dropoff.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DropOffSelectionViewModelImpl.C138121.AnonymousClass1.emit$lambda$0(invokeStatus, dropOffSelectionViewModelImpl, (DropOffSelectionViewState) obj);
                    }
                });
                if (invokeStatus instanceof InvokeSuccess) {
                    InvokeSuccess invokeSuccess = (InvokeSuccess) invokeStatus;
                    Object data = invokeSuccess.getData();
                    DropOffSelectionViewModelImpl dropOffSelectionViewModelImpl2 = this.this$0;
                    DropOffSelection dropOffSelection = (DropOffSelection) data;
                    if (dropOffSelection.getCarDropOffOfferCard().size() == 1) {
                        dropOffSelectionViewModelImpl2.extensions.put(Component.CarDropOffResults.INSTANCE, invokeSuccess.getExtensionsMap());
                        dropOffSelectionViewModelImpl2.carsTracking.trackOmnitureEvent();
                        Button selectButton = dropOffSelection.getCarDropOffOfferCard().get(0).getSelectButton();
                        Url url = selectButton.getUrl();
                        if (url != null) {
                            dropOffSelectionViewModelImpl2.getAction().invoke(new DropOffSelectionViewEvents.HandleAction(selectButton.getAction(), StringExtensionsKt.encode(url.getRelativePath())));
                        }
                    }
                }
                return Unit.f159932a;
            }
        }

        public C138121(Continuation<? super C138121> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DropOffSelectionViewModelImpl.this.new C138121(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<InvokeStatus<? extends T>> flow = DropOffSelectionViewModelImpl.this.dropOffSelectionUseCase.getFlow();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(DropOffSelectionViewModelImpl.this);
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
            return ((C138121) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DropOffSelectionViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC47048bv.values().length];
            try {
                iArr[EnumC47048bv.f188809N.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC47048bv.f188829r.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC47048bv.f188824m.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC47048bv.f188821j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: DropOffSelectionViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.dropoff.DropOffSelectionViewModelImpl$handleEvents$1", m123675f = "DropOffSelectionViewModel.kt", m123676l = {134}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.dropoff.DropOffSelectionViewModelImpl$handleEvents$1 */
    public static final class C138131 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: DropOffSelectionViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.cars.dropoff.DropOffSelectionViewModelImpl$handleEvents$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ DropOffSelectionViewModelImpl this$0;

            public AnonymousClass1(DropOffSelectionViewModelImpl dropOffSelectionViewModelImpl) {
                this.this$0 = dropOffSelectionViewModelImpl;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final DropOffSelectionViewState emit$lambda$2(DropOffSelectionViewEvents dropOffSelectionViewEvents, DropOffSelectionViewState setState) {
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return DropOffSelectionViewState.copy$default(setState, false, false, null, new DropOffMapState(((DropOffSelectionViewEvents.ViewMap) dropOffSelectionViewEvents).getVendorLocationId(), true), 7, null);
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((DropOffSelectionViewEvents) obj, (Continuation<? super Unit>) continuation);
            }

            public final Object emit(final DropOffSelectionViewEvents dropOffSelectionViewEvents, Continuation<? super Unit> continuation) {
                if (dropOffSelectionViewEvents instanceof DropOffSelectionViewEvents.FetchDropOffData) {
                    this.this$0.fetchDropOffData((DropOffSelectionViewEvents.FetchDropOffData) dropOffSelectionViewEvents);
                } else if (dropOffSelectionViewEvents instanceof DropOffSelectionViewEvents.HandleAction) {
                    DropOffSelectionViewEvents.HandleAction handleAction = (DropOffSelectionViewEvents.HandleAction) dropOffSelectionViewEvents;
                    this.this$0.handleActions(handleAction.getAction(), handleAction.getArgs());
                    CarAnalytics analytics = handleAction.getAction().getAnalytics();
                    if (analytics != null) {
                        this.this$0.carsTracking.trackClick(analytics);
                    }
                } else {
                    if (!(dropOffSelectionViewEvents instanceof DropOffSelectionViewEvents.ViewMap)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    CarAnalytics carAnalytics = ((DropOffSelectionViewEvents.ViewMap) dropOffSelectionViewEvents).getCarAnalytics();
                    if (carAnalytics != null) {
                        this.this$0.carsTracking.trackClick(carAnalytics);
                    }
                    BaseComponentsKt.setState(this.this$0._viewState, new Function1() { // from class: com.expedia.cars.dropoff.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DropOffSelectionViewModelImpl.C138131.AnonymousClass1.emit$lambda$2(dropOffSelectionViewEvents, (DropOffSelectionViewState) obj);
                        }
                    });
                }
                return Unit.f159932a;
            }
        }

        public C138131(Continuation<? super C138131> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DropOffSelectionViewModelImpl.this.new C138131(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0 interfaceC5605i0 = DropOffSelectionViewModelImpl.this.oneShotEvents;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(DropOffSelectionViewModelImpl.this);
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
            return ((C138131) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DropOffSelectionViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.dropoff.DropOffSelectionViewModelImpl$showEffect$1", m123675f = "DropOffSelectionViewModel.kt", m123676l = {129}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.dropoff.DropOffSelectionViewModelImpl$showEffect$1 */
    public static final class C138141 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ DropOffSelectionViewEffect $effect;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C138141(DropOffSelectionViewEffect dropOffSelectionViewEffect, Continuation<? super C138141> continuation) {
            super(2, continuation);
            this.$effect = dropOffSelectionViewEffect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DropOffSelectionViewModelImpl.this.new C138141(this.$effect, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g interfaceC88748g = DropOffSelectionViewModelImpl.this._effect;
                DropOffSelectionViewEffect dropOffSelectionViewEffect = this.$effect;
                this.label = 1;
                if (interfaceC88748g.mo136340t(dropOffSelectionViewEffect, this) == objM68194g) {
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
            return ((C138141) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DropOffSelectionViewModelImpl(@NotNull C4135s0 savedStateHandle, @NotNull DropOffSelectionUseCase dropOffSelectionUseCase, @NotNull CarsTracking carsTracking, @NotNull Map<Component, Map<String, Object>> extensions, @NotNull PageUsableData pageUsableData, @NotNull CarsTelemetryLogger carsTelemetryLogger, @NotNull InterfaceC72640c0 rumTrackerProvider) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(dropOffSelectionUseCase, "dropOffSelectionUseCase");
        Intrinsics.checkNotNullParameter(carsTracking, "carsTracking");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(carsTelemetryLogger, "carsTelemetryLogger");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        this.savedStateHandle = savedStateHandle;
        this.dropOffSelectionUseCase = dropOffSelectionUseCase;
        this.carsTracking = carsTracking;
        this.extensions = extensions;
        this.pageUsableData = pageUsableData;
        this.carsTelemetryLogger = carsTelemetryLogger;
        this.rumTrackerProvider = rumTrackerProvider;
        InterfaceC5595d0<DropOffSelectionViewEvents> interfaceC5595d0M25715b = C5609k0.m25715b(1, 32, null, 4, null);
        this._oneShotEvents = interfaceC5595d0M25715b;
        this.oneShotEvents = interfaceC5595d0M25715b;
        InterfaceC5597e0<DropOffSelectionViewState> interfaceC5597e0M25784a = C5629u0.m25784a(new DropOffSelectionViewState(false, false, null, null, 15, null));
        this._viewState = interfaceC5597e0M25784a;
        this.viewState = interfaceC5597e0M25784a;
        InterfaceC88748g<DropOffSelectionViewEffect> interfaceC88748gM278926b = C88751j.m278926b(0, null, null, 7, null);
        this._effect = interfaceC88748gM278926b;
        this.effect = C5608k.m25674Y(interfaceC88748gM278926b);
        PageUsableData.markPageLoadStarted$default(pageUsableData, 0L, 1, null);
        ScreenId screenId = ScreenId.CARS_DROP_OFF;
        rumTrackerProvider.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), CarDropOffKeyComponentsKt.carDropOffKeyComponentIds(), 0 == true ? 1 : 0, 8, null));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C138121(null), 3, null);
        handleEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_action_$lambda$0(DropOffSelectionViewModelImpl dropOffSelectionViewModelImpl, DropOffSelectionViewEvents act) {
        Intrinsics.checkNotNullParameter(act, "act");
        BaseComponentsKt.sendEvent(act, dropOffSelectionViewModelImpl._oneShotEvents);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchDropOffData(DropOffSelectionViewEvents.FetchDropOffData events) {
        CarSearchParamsData carSearchParamsData;
        DropOffSelectionUseCase dropOffSelectionUseCase = this.dropOffSelectionUseCase;
        String str = (String) this.savedStateHandle.m18773g(Navigation.NAV_PRIMARY_PARAMS);
        if (str != null) {
            C19428f c19428fM53937e = new C19428f().m53937e(LocalDate.class, new LocalDateSerializer()).m53937e(Uri.class, new UriSerializer());
            Intrinsics.checkNotNullExpressionValue(c19428fM53937e, "registerTypeAdapter(...)");
            C19427e c19427eM53935c = c19428fM53937e.m53935c();
            Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
            carSearchParamsData = (CarSearchParamsData) c19427eM53935c.m53907m(str, new C73923a<CarSearchParamsData>() { // from class: com.expedia.cars.dropoff.DropOffSelectionViewModelImpl$fetchDropOffData$$inlined$toDataClass$1
            }.getType());
        } else {
            carSearchParamsData = null;
        }
        Intrinsics.m123812g(carSearchParamsData);
        PrimaryCarCriteriaInput primarySearchCriteria = CarSearchInputParamsKt.getPrimarySearchCriteria(carSearchParamsData);
        CarOfferCard.InfositeURL infoSiteUrl = events.getInfoSiteUrl();
        dropOffSelectionUseCase.invoke(new DropOffSelectionUseCase.DropOffSearchRequest(primarySearchCriteria, getSecondarySearchCriteria(infoSiteUrl != null ? infoSiteUrl.getRelativePath() : null)));
    }

    public static /* synthetic */ ShoppingSearchCriteriaInput getSecondarySearchCriteria$default(DropOffSelectionViewModelImpl dropOffSelectionViewModelImpl, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        return dropOffSelectionViewModelImpl.getSecondarySearchCriteria(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleActions(Action action, Object args) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[action.getActionType().ordinal()];
        if (i14 == 1) {
            showEffect(new DropOffSelectionViewEffect.Navigate(action, args));
            return;
        }
        if (i14 == 2) {
            showEffect(new DropOffSelectionViewEffect.Navigate(action, args));
        } else if (i14 == 3) {
            showEffect(new DropOffSelectionViewEffect.Navigate(action, args));
        } else {
            if (i14 != 4) {
                return;
            }
            BaseComponentsKt.setState(this._viewState, new Function1() { // from class: com.expedia.cars.dropoff.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DropOffSelectionViewModelImpl.handleActions$lambda$2((DropOffSelectionViewState) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DropOffSelectionViewState handleActions$lambda$2(DropOffSelectionViewState setState) {
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return DropOffSelectionViewState.copy$default(setState, false, false, null, null, 7, null);
    }

    private final void handleEvents() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C138131(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logPageUsableTime() {
        PageUsableData.markAllViewsLoaded$default(this.pageUsableData, 0L, 1, null);
        Long loadTimeInMillis = this.pageUsableData.getLoadTimeInMillis();
        if (loadTimeInMillis != null) {
            this.carsTracking.trackPageUsableTime(loadTimeInMillis.longValue());
            this.carsTelemetryLogger.log(new CarsPageUsableTimeEvent(), C41077t.m123594n(new Pair("PUT", loadTimeInMillis.toString()), new Pair("pageName", this.carsTracking.getPageName())));
        }
    }

    private final void showEffect(DropOffSelectionViewEffect effect) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C138141(effect, null), 3, null);
    }

    @Override // com.expedia.cars.dropoff.DropOffSelectionViewModel
    @NotNull
    public Function1<DropOffSelectionViewEvents, Unit> getAction() {
        return new Function1() { // from class: com.expedia.cars.dropoff.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DropOffSelectionViewModelImpl._get_action_$lambda$0(this.f51089d, (DropOffSelectionViewEvents) obj);
            }
        };
    }

    @Override // com.expedia.cars.dropoff.DropOffSelectionViewModel
    @NotNull
    public InterfaceC5604i<DropOffSelectionViewEffect> getEffect() {
        return this.effect;
    }

    @NotNull
    public final ShoppingSearchCriteriaInput getSecondarySearchCriteria(String url) {
        return new ShoppingSearchCriteriaInput(null, null, null, null, AbstractC46506w0.INSTANCE.m146519c(url != null ? DropOffParamsDataKt.getSecondaryParamsForDropOff(url) : null), 15, null);
    }

    @Override // com.expedia.cars.dropoff.DropOffSelectionViewModel
    @NotNull
    public InterfaceC5625s0<DropOffSelectionViewState> getViewState() {
        return this.viewState;
    }
}
