package com.expedia.flights.results.flexSearch.presentation.viewmodel;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.results.common.presentation.tracking.FlightsTrackingHelper;
import com.expedia.flights.results.flexSearch.FlightsFlexSearchV2ConstantsKt;
import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchV2CardState;
import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchV2UseCase;
import com.expedia.flights.results.flexSearch.domain.datamodels.request.FlightsFlexSearchV2Request;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ExposureInput;
import org.jetbrains.annotations.NotNull;
import p026ap.FlightsFlexibleDiscoverySearchQuery;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsFlexSearchV2ViewModel.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0015\u001a\u00020\u000e2\u001a\u0010\u0014\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0010J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0011H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u00020\u000e2\n\u0010$\u001a\u00060\"j\u0002`#¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010*R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020-008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R(\u00105\u001a\b\u0012\u0004\u0012\u00020\u001b0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010/\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010/R\u001f\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0013008\u0006¢\u0006\f\n\u0004\b;\u00102\u001a\u0004\b<\u00104R\u0014\u0010=\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010?\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010>¨\u0006@"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/presentation/viewmodel/FlightsFlexSearchV2ViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2UseCase;", "flexGridUseCase", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "sharedViewModel", "Lcom/expedia/flights/results/common/presentation/tracking/FlightsTrackingHelper;", "flightsTrackingHelper", "<init>", "(Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2UseCase;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;Lcom/expedia/flights/results/common/presentation/tracking/FlightsTrackingHelper;)V", "", "fetchFlexGridData", "()V", "", "Lkotlin/Pair;", "", "analyticsItems", "trackDisplayEvent", "(Ljava/util/List;)V", "checkAndRetryFetchFlexGridData", "Lmd0/lw0;", "getFlexGridExposureInput", "()Ljava/util/List;", "", "isRecompositionRequired", "refreshFlexCompose", "(Z)V", "cheapestListingPrice", "setCheapestPrice", "(Ljava/lang/String;)V", "", "Lcom/expedia/flights/results/LegNumber;", FlightsConstants.LEG_NUMBER, "setLegNumber", "(I)V", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2UseCase;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "Lcom/expedia/flights/results/common/presentation/tracking/FlightsTrackingHelper;", "Law3/e0;", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2CardState;", "_uiState", "Law3/e0;", "Law3/s0;", "uiState", "Law3/s0;", "getUiState", "()Law3/s0;", "forceFlexRecomposition", "getForceFlexRecomposition", "()Law3/e0;", "setForceFlexRecomposition", "(Law3/e0;)V", "_cheapestPriceState", "cheapestPriceState", "getCheapestPriceState", "isFlightsAuthFlexGridV2Enabled", "()Z", "isFlightsUnauthFlexGridV2Enabled", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsFlexSearchV2ViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<String> _cheapestPriceState;

    @NotNull
    private final InterfaceC5597e0<FlightsFlexSearchV2CardState> _uiState;

    @NotNull
    private final InterfaceC5625s0<String> cheapestPriceState;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final FlightsFlexSearchV2UseCase flexGridUseCase;

    @NotNull
    private FlightsTrackingHelper flightsTrackingHelper;

    @NotNull
    private InterfaceC5597e0<Boolean> forceFlexRecomposition;

    @NotNull
    private FlightsSharedViewModel sharedViewModel;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final InterfaceC5625s0<FlightsFlexSearchV2CardState> uiState;

    /* compiled from: FlightsFlexSearchV2ViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.flexSearch.presentation.viewmodel.FlightsFlexSearchV2ViewModel$fetchFlexGridData$1", m123675f = "FlightsFlexSearchV2ViewModel.kt", m123676l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.results.flexSearch.presentation.viewmodel.FlightsFlexSearchV2ViewModel$fetchFlexGridData$1 */
    public static final class C149041 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlightsFlexSearchV2Request $request;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C149041(FlightsFlexSearchV2Request flightsFlexSearchV2Request, Continuation<? super C149041> continuation) {
            super(2, continuation);
            this.$request = flightsFlexSearchV2Request;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C149041 c149041 = FlightsFlexSearchV2ViewModel.this.new C149041(this.$request, continuation);
            c149041.L$0 = obj;
            return c149041;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlightsFlexSearchV2CardState error;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
                FlightsFlexSearchV2UseCase flightsFlexSearchV2UseCase = FlightsFlexSearchV2ViewModel.this.flexGridUseCase;
                FlightsFlexSearchV2Request flightsFlexSearchV2Request = this.$request;
                this.L$0 = interfaceC84103o0;
                this.label = 1;
                obj = flightsFlexSearchV2UseCase.execute2(flightsFlexSearchV2Request, (Continuation<? super EGResult<FlightsFlexibleDiscoverySearchQuery.Data>>) this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            EGResult eGResult = (EGResult) obj;
            if (eGResult instanceof EGResult.Success) {
                InterfaceC5597e0 interfaceC5597e0 = FlightsFlexSearchV2ViewModel.this._uiState;
                FlightsFlexibleDiscoverySearchQuery.FlexibleSearch flexibleSearch = ((FlightsFlexibleDiscoverySearchQuery.Data) ((EGResult.Success) eGResult).getData()).getFlexibleSearch();
                if (flexibleSearch != null) {
                    String value = FlightsFlexSearchV2ViewModel.this.getCheapestPriceState().getValue();
                    error = value != null ? new FlightsFlexSearchV2CardState.LoadedWithCheapestPrice(flexibleSearch, value) : new FlightsFlexSearchV2CardState.Loaded(flexibleSearch);
                } else {
                    error = new FlightsFlexSearchV2CardState.Error(new Throwable());
                }
                interfaceC5597e0.setValue(error);
            } else if (eGResult instanceof EGResult.Error) {
                EGResult.Error error2 = (EGResult.Error) eGResult;
                FlightsFlexSearchV2ViewModel.this._uiState.setValue(new FlightsFlexSearchV2CardState.Error(error2.getThrowable()));
                FlightsFlexSearchV2ViewModel flightsFlexSearchV2ViewModel = FlightsFlexSearchV2ViewModel.this;
                String message = error2.getThrowable().getMessage();
                if (message == null) {
                    message = FlightsFlexSearchV2ConstantsKt.BACKEND_ERROR_LINK_NAME;
                }
                flightsFlexSearchV2ViewModel.trackDisplayEvent(C41062e.m123518e(new Pair(FlightsFlexSearchV2ConstantsKt.BACKEND_ERROR_EVENT_NAME, message)));
            } else {
                if (!(eGResult instanceof EGResult.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
                FlightsFlexSearchV2ViewModel.this._uiState.setValue(FlightsFlexSearchV2CardState.Loading.INSTANCE);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C149041) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsFlexSearchV2ViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.results.flexSearch.presentation.viewmodel.FlightsFlexSearchV2ViewModel$refreshFlexCompose$1", m123675f = "FlightsFlexSearchV2ViewModel.kt", m123676l = {121}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.results.flexSearch.presentation.viewmodel.FlightsFlexSearchV2ViewModel$refreshFlexCompose$1 */
    public static final class C149051 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isRecompositionRequired;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C149051(boolean z14, Continuation<? super C149051> continuation) {
            super(2, continuation);
            this.$isRecompositionRequired = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightsFlexSearchV2ViewModel.this.new C149051(this.$isRecompositionRequired, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0<Boolean> forceFlexRecomposition = FlightsFlexSearchV2ViewModel.this.getForceFlexRecomposition();
                Boolean boolM123669a = Boxing.m123669a(this.$isRecompositionRequired);
                this.label = 1;
                if (forceFlexRecomposition.emit(boolM123669a, this) == objM68194g) {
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
            return ((C149051) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightsFlexSearchV2ViewModel(@NotNull FlightsFlexSearchV2UseCase flexGridUseCase, @NotNull TnLEvaluator tnLEvaluator, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull FlightsSharedViewModel sharedViewModel, @NotNull FlightsTrackingHelper flightsTrackingHelper) {
        Intrinsics.checkNotNullParameter(flexGridUseCase, "flexGridUseCase");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(flightsTrackingHelper, "flightsTrackingHelper");
        this.flexGridUseCase = flexGridUseCase;
        this.tnLEvaluator = tnLEvaluator;
        this.contextInputProvider = contextInputProvider;
        this.sharedViewModel = sharedViewModel;
        this.flightsTrackingHelper = flightsTrackingHelper;
        InterfaceC5597e0<FlightsFlexSearchV2CardState> interfaceC5597e0M25784a = C5629u0.m25784a(FlightsFlexSearchV2CardState.Loading.INSTANCE);
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = interfaceC5597e0M25784a;
        this.forceFlexRecomposition = C5629u0.m25784a(Boolean.FALSE);
        InterfaceC5597e0<String> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._cheapestPriceState = interfaceC5597e0M25784a2;
        this.cheapestPriceState = interfaceC5597e0M25784a2;
        fetchFlexGridData();
        refreshFlexCompose(true);
    }

    private final void fetchFlexGridData() {
        this._uiState.setValue(FlightsFlexSearchV2CardState.Loading.INSTANCE);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C149041(new FlightsFlexSearchV2Request(this.contextInputProvider.createContextInput(getFlexGridExposureInput()), this.sharedViewModel.getSearchHandler().getFlightSearchQueryParams().getSearchParams().getJourneyCriteria(), this.sharedViewModel.getSearchHandler().getFlightSearchContextInput(this.sharedViewModel.getSearchHandler().getFlightSearchQueryParams().getLegNumber()), AbstractC46506w0.INSTANCE.m146519c(this.sharedViewModel.getSearchHandler().getFlightSearchQueryParams().getSearchParams().getSearchPreferences())), null), 3, null);
    }

    private final boolean isFlightsAuthFlexGridV2Enabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_FLEX_GRID_AUTH_GLOBAL, false, 2, null);
    }

    private final boolean isFlightsUnauthFlexGridV2Enabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_FLEX_GRID_OK_UNAUTH_GLOBAL, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackDisplayEvent(List<Pair<String, String>> analyticsItems) {
        if (analyticsItems != null) {
            this.flightsTrackingHelper.trackImpressionEvent(analyticsItems);
        }
    }

    public final void checkAndRetryFetchFlexGridData() {
        if (this._uiState.getValue() instanceof FlightsFlexSearchV2CardState.Error) {
            fetchFlexGridData();
        }
    }

    @NotNull
    public final InterfaceC5625s0<String> getCheapestPriceState() {
        return this.cheapestPriceState;
    }

    @NotNull
    public final List<ExposureInput> getFlexGridExposureInput() {
        if (isFlightsAuthFlexGridV2Enabled()) {
            TnLEvaluator tnLEvaluator = this.tnLEvaluator;
            TnLMVTValue tnLMVTValue = TnLMVTValue.FLIGHTS_FSR_FLEX_GRID_AUTH_GLOBAL;
            return C41062e.m123518e(new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator, tnLMVTValue, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, tnLMVTValue, false, 2, null).getExperimentId())));
        }
        if (!isFlightsUnauthFlexGridV2Enabled()) {
            return C41063f.m123527n();
        }
        TnLEvaluator tnLEvaluator2 = this.tnLEvaluator;
        TnLMVTValue tnLMVTValue2 = TnLMVTValue.FLIGHTS_FSR_FLEX_GRID_OK_UNAUTH_GLOBAL;
        return C41062e.m123518e(new ExposureInput(TnLEvaluator.DefaultImpls.getEvaluationData$default(tnLEvaluator2, tnLMVTValue2, false, 2, null).getBucketValue(), String.valueOf(TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, tnLMVTValue2, false, 2, null).getExperimentId())));
    }

    @NotNull
    public final InterfaceC5597e0<Boolean> getForceFlexRecomposition() {
        return this.forceFlexRecomposition;
    }

    @NotNull
    public final InterfaceC5625s0<FlightsFlexSearchV2CardState> getUiState() {
        return this.uiState;
    }

    public final void refreshFlexCompose(boolean isRecompositionRequired) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C149051(isRecompositionRequired, null), 3, null);
    }

    public final void setCheapestPrice(@NotNull String cheapestListingPrice) {
        Intrinsics.checkNotNullParameter(cheapestListingPrice, "cheapestListingPrice");
        InterfaceC5597e0<String> interfaceC5597e0 = this._cheapestPriceState;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), cheapestListingPrice)) {
        }
        FlightsFlexSearchV2CardState value = this._uiState.getValue();
        FlightsFlexSearchV2CardState.Loaded loaded = value instanceof FlightsFlexSearchV2CardState.Loaded ? (FlightsFlexSearchV2CardState.Loaded) value : null;
        if (loaded != null) {
            InterfaceC5597e0<FlightsFlexSearchV2CardState> interfaceC5597e02 = this._uiState;
            while (!interfaceC5597e02.compareAndSet(interfaceC5597e02.getValue(), new FlightsFlexSearchV2CardState.LoadedWithCheapestPrice(loaded.getResult(), cheapestListingPrice))) {
            }
        }
    }

    public final void setForceFlexRecomposition(@NotNull InterfaceC5597e0<Boolean> interfaceC5597e0) {
        Intrinsics.checkNotNullParameter(interfaceC5597e0, "<set-?>");
        this.forceFlexRecomposition = interfaceC5597e0;
    }

    public final void setLegNumber(int legNumber) {
        this.flightsTrackingHelper.setLegNumber(legNumber);
    }
}
