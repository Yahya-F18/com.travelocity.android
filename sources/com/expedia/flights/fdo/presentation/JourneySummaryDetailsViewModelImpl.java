package com.expedia.flights.fdo.presentation;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.fdo.domain.FlightsDetailQueryParams;
import com.expedia.flights.fdo.domain.JourneySummaryDetailUseCase;
import com.expedia.flights.fdo.domain.SelectedFareData;
import com.expedia.flights.fdo.domain.TravelerDetailInput;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import com.expedia.mobile.egtnl.bucket.EvaluationData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.ExposureInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.FlightsSearchContextInput;
import md0.FlightsTravelerDetailsInput;
import md0.MultiItemContextInput;
import md0.ShoppingContextInput;
import md0.td1;
import md0.ud1;
import org.jetbrains.annotations.NotNull;
import r32.AbstractC63616a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: JourneySummaryDetailsViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001eH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010+\u001a\b\u0012\u0004\u0012\u00020'0*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00101\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Lcom/expedia/flights/fdo/presentation/JourneySummaryDetailsViewModelImpl;", "Lcom/expedia/flights/fdo/presentation/JourneySummaryDetailsViewModel;", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "flightsSharedViewModel", "Lcom/expedia/flights/fdo/domain/JourneySummaryDetailUseCase;", "journeySummaryDetailUseCase", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;Lcom/expedia/flights/fdo/domain/JourneySummaryDetailUseCase;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/flights/fdo/domain/SelectedFareData;", "selectedFareData", "Lcom/expedia/flights/fdo/domain/FlightsDetailQueryParams;", "getFlightDetailQueryParams", "(Lcom/expedia/flights/fdo/domain/SelectedFareData;)Lcom/expedia/flights/fdo/domain/FlightsDetailQueryParams;", "getFlightDetailUDPQueryParams", "", "Lmd0/lw0;", "getFDOExposureInputs", "()Ljava/util/List;", "", "canRetryNetworkCall", "()Z", "", "selectedPillId", "", "getFlightDetails", "(Lcom/expedia/flights/fdo/domain/SelectedFareData;Ljava/lang/String;)V", "Lkotlin/Function0;", "retryExhausted", "retry", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "Lcom/expedia/flights/fdo/domain/JourneySummaryDetailUseCase;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Law3/e0;", "Lr32/a;", "_uiState", "Law3/e0;", "Law3/s0;", "uiState", "Law3/s0;", "getUiState", "()Law3/s0;", "cachedSelectedFareData", "Lcom/expedia/flights/fdo/domain/SelectedFareData;", "cachedSelectedPillId", "Ljava/lang/String;", "", "remainingErrorRetryCount", "I", "Companion", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class JourneySummaryDetailsViewModelImpl extends JourneySummaryDetailsViewModel {

    @NotNull
    public static final String FLIGHT_DETAIL_SELECTED_PILL_ID = "selectedId";

    @NotNull
    public static final String FLIGHT_SELECTED_FARE = "FLIGHT_SELECTED_FARE";

    @NotNull
    private final InterfaceC5597e0<AbstractC63616a> _uiState;
    private SelectedFareData cachedSelectedFareData;
    private String cachedSelectedPillId;

    @NotNull
    private final FlightsSharedViewModel flightsSharedViewModel;

    @NotNull
    private final JourneySummaryDetailUseCase journeySummaryDetailUseCase;
    private int remainingErrorRetryCount;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final InterfaceC5625s0<AbstractC63616a> uiState;
    public static final int $stable = 8;

    /* compiled from: JourneySummaryDetailsViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModelImpl$getFlightDetails$1", m123675f = "JourneySummaryDetailsViewModelImpl.kt", m123676l = {60, Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModelImpl$getFlightDetails$1 */
    public static final class C144741 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlightsDetailQueryParams $queryParams;
        final /* synthetic */ String $selectedPillId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C144741(FlightsDetailQueryParams flightsDetailQueryParams, String str, Continuation<? super C144741> continuation) {
            super(2, continuation);
            this.$queryParams = flightsDetailQueryParams;
            this.$selectedPillId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JourneySummaryDetailsViewModelImpl.this.new C144741(this.$queryParams, this.$selectedPillId, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
        
            if (r6.collect(r1, r5) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r6)
                goto L4e
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L32
            L1e:
                kotlin.ResultKt.m122984b(r6)
                com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModelImpl r6 = com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModelImpl.this
                com.expedia.flights.fdo.domain.JourneySummaryDetailUseCase r6 = com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModelImpl.access$getJourneySummaryDetailUseCase$p(r6)
                com.expedia.flights.fdo.domain.FlightsDetailQueryParams r1 = r5.$queryParams
                r5.label = r3
                java.lang.Object r6 = r6.execute(r1, r5)
                if (r6 != r0) goto L32
                goto L4d
            L32:
                com.expedia.bookings.platformfeatures.result.EGResult r6 = (com.expedia.bookings.platformfeatures.result.EGResult) r6
                java.lang.Object r6 = r6.getData()
                aw3.i r6 = (aw3.InterfaceC5604i) r6
                if (r6 == 0) goto L4e
                com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModelImpl$getFlightDetails$1$1 r1 = new com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModelImpl$getFlightDetails$1$1
                com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModelImpl r3 = com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModelImpl.this
                java.lang.String r4 = r5.$selectedPillId
                r1.<init>()
                r5.label = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L4e
            L4d:
                return r0
            L4e:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModelImpl.C144741.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C144741) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public JourneySummaryDetailsViewModelImpl(@NotNull FlightsSharedViewModel flightsSharedViewModel, @NotNull JourneySummaryDetailUseCase journeySummaryDetailUseCase, @NotNull StringSource stringSource, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(flightsSharedViewModel, "flightsSharedViewModel");
        Intrinsics.checkNotNullParameter(journeySummaryDetailUseCase, "journeySummaryDetailUseCase");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.flightsSharedViewModel = flightsSharedViewModel;
        this.journeySummaryDetailUseCase = journeySummaryDetailUseCase;
        this.stringSource = stringSource;
        this.tnLEvaluator = tnLEvaluator;
        InterfaceC5597e0<AbstractC63616a> interfaceC5597e0M25784a = C5629u0.m25784a(AbstractC63616a.d.f253840b);
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a);
        this.remainingErrorRetryCount = 3;
    }

    private final boolean canRetryNetworkCall() {
        int i14 = this.remainingErrorRetryCount;
        if (i14 == 0) {
            this.remainingErrorRetryCount = 3;
            return false;
        }
        this.remainingErrorRetryCount = i14 - 1;
        return true;
    }

    private final List<ExposureInput> getFDOExposureInputs() {
        ArrayList arrayList = new ArrayList();
        EvaluationData evaluationData$default = TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_NEW_FLIGHT_DETAILS_CARD_TEST, false, 2, null);
        arrayList.add(new ExposureInput(evaluationData$default.getBucketValue(), String.valueOf(evaluationData$default.getExperimentId())));
        return arrayList;
    }

    private final FlightsDetailQueryParams getFlightDetailQueryParams(SelectedFareData selectedFareData) {
        ContextInput contextInputCreateContextInput = this.flightsSharedViewModel.getSearchHandler().getBexApiContextInputProvider().createContextInput(getFDOExposureInputs());
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new FlightsDetailQueryParams(contextInputCreateContextInput, null, companion.m146519c(new FlightsDetailCriteriaInput(null, null, null, null, null, selectedFareData.getJourneyIdentifier(), null, companion.m146518b(new FlightsOneClickFareLastSelectedTokensInput(null, companion.m146519c(selectedFareData.getLastSelectedOfferToken()), 1, null)), null, companion.m146519c(selectedFareData.getUpsellToken()), 351, null)), null, null, false, 58, null);
    }

    private final FlightsDetailQueryParams getFlightDetailUDPQueryParams(SelectedFareData selectedFareData) {
        List listM123527n;
        List<TravelerDetailInput> travelerDetails = selectedFareData.getTravelerDetails();
        if (travelerDetails != null) {
            List<TravelerDetailInput> list = travelerDetails;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            for (TravelerDetailInput travelerDetailInput : list) {
                listM123527n.add(new FlightsTravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(travelerDetailInput.getAge()), travelerDetailInput.getCount(), td1.INSTANCE.m158532b(travelerDetailInput.getType())));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        List list2 = listM123527n;
        ContextInput contextInput = this.flightsSharedViewModel.getSearchHandler().getBexApiContextInputProvider().getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(new ShoppingContextInput(companion.m146518b(new MultiItemContextInput(String.valueOf(selectedFareData.getMultiItemId()), selectedFareData.getPackageType(), null, 4, null))));
        boolean zIsNotNull = GenericExtensionKt.isNotNull(selectedFareData.getMultiItemId());
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(selectedFareData.getUpsellToken());
        return new FlightsDetailQueryParams(contextInput, companion.m146518b(new FlightsDetailComponentsCriteriaInput(new FlightsSearchContextInput(null, null, null, null, null, null, ud1.INSTANCE.m159106c(String.valueOf(selectedFareData.getTripType())), 63, null), C41063f.m123527n(), selectedFareData.getJourneyIdentifier(), null, null, null, list2, abstractC46506w0M146519c, 56, null)), null, presentM146518b, null, zIsNotNull, 20, null);
    }

    @Override // com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModel
    public void getFlightDetails(@NotNull SelectedFareData selectedFareData, String selectedPillId) {
        Intrinsics.checkNotNullParameter(selectedFareData, "selectedFareData");
        this.cachedSelectedFareData = selectedFareData;
        this.cachedSelectedPillId = selectedPillId;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C144741(this.flightsSharedViewModel.isPackagesFlow() ? getFlightDetailUDPQueryParams(selectedFareData) : getFlightDetailQueryParams(selectedFareData), selectedPillId, null), 3, null);
    }

    @Override // com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModel
    @NotNull
    public InterfaceC5625s0<AbstractC63616a> getUiState() {
        return this.uiState;
    }

    @Override // com.expedia.flights.fdo.presentation.JourneySummaryDetailsViewModel
    public void retry(@NotNull Function0<Unit> retryExhausted) {
        Intrinsics.checkNotNullParameter(retryExhausted, "retryExhausted");
        if (!canRetryNetworkCall()) {
            retryExhausted.invoke();
            return;
        }
        SelectedFareData selectedFareData = this.cachedSelectedFareData;
        if (selectedFareData == null) {
            Intrinsics.m123828w("cachedSelectedFareData");
            selectedFareData = null;
        }
        getFlightDetails(selectedFareData, this.cachedSelectedPillId);
    }
}
