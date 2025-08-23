package com.expedia.flights.fdo.presentation;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase;
import com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase;
import com.expedia.flights.fdo.domain.FlightsDetailSearchParams;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar;
import du3.C23268a;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p32.FlightsSelectedJourneySection;
import r32.AbstractC63616a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightDetailSideSheetViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001;B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R \u0010/\u001a\b\u0012\u0004\u0012\u00020+0.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0016\u00103\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R0\u00108\u001a\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020605j\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u000206`78\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010:¨\u0006<"}, m122960d2 = {"Lcom/expedia/flights/fdo/presentation/FlightDetailSideSheetViewModelImpl;", "Lcom/expedia/flights/fdo/presentation/FlightDetailSideSheetViewModel;", "Lcom/expedia/flights/fdo/domain/FlightDetailSideSheetUseCase;", "flightDetailSideSheetUseCase", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/flights/fdo/domain/FlightDetailPrefetchUseCase;", "flightDetailPrefetchUseCase", "<init>", "(Lcom/expedia/flights/fdo/domain/FlightDetailSideSheetUseCase;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/flights/fdo/domain/FlightDetailPrefetchUseCase;)V", "", "canRetryNetworkCall", "()Z", "Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;", "flightsDetailSearchParams", "", "setFlightDetailSearchParams", "(Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;)V", "prefetchFlightDetailFSRData", "()V", "", "journeyIdentifier", "getFlightDetailBasisJCID", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "retryExhausted", "retry", "(Lkotlin/jvm/functions/Function0;)V", "resetFlightSelectedJourneyDetailsCache", "Lcom/expedia/flights/fdo/domain/FlightDetailSideSheetUseCase;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/flights/fdo/domain/FlightDetailPrefetchUseCase;", "", "remainingErrorRetryCount", "I", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "toolbar", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "getToolbar", "()Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "setToolbar", "(Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;)V", "Law3/e0;", "Lr32/a;", "_uiState", "Law3/e0;", "Law3/s0;", "uiState", "Law3/s0;", "getUiState", "()Law3/s0;", "cachedJourneyIdentifier", "Ljava/lang/String;", "Ljava/util/HashMap;", "Lp32/q;", "Lkotlin/collections/HashMap;", "flightsSelectedJourneySectionHashMap", "Ljava/util/HashMap;", "Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;", "Companion", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightDetailSideSheetViewModelImpl extends FlightDetailSideSheetViewModel {

    @NotNull
    public static final String FLIGHT_DETAIL_ACTION_REQUEST_KEY = "requestKey";

    @NotNull
    public static final String FLIGHT_DETAIL_SELECTED_INDEX = "selectedIndex";

    @NotNull
    public static final String FLIGHT_DETAIL_TOOLBAR = "toolbar";

    @NotNull
    public static final String FLIGHT_DETAIL_TRIP_TYPE = "tripType";

    @NotNull
    public static final String FLIGHT_SEARCH_JOURNEY_CRITERIA = "FLIGHT_SEARCH_JOURNEY_CRITERIA";

    @NotNull
    public static final String FLIGHT_SELECTED_VIEW_POSITION = "selected_view_position";

    @NotNull
    private final InterfaceC5597e0<AbstractC63616a> _uiState;
    private String cachedJourneyIdentifier;

    @NotNull
    private final FlightDetailPrefetchUseCase flightDetailPrefetchUseCase;

    @NotNull
    private final FlightDetailSideSheetUseCase flightDetailSideSheetUseCase;
    private FlightsDetailSearchParams flightsDetailSearchParams;

    @NotNull
    private final HashMap<String, FlightsSelectedJourneySection> flightsSelectedJourneySectionHashMap;
    private int remainingErrorRetryCount;

    @NotNull
    private final StringSource stringSource;
    public Toolbar toolbar;

    @NotNull
    private final InterfaceC5625s0<AbstractC63616a> uiState;
    public static final int $stable = 8;

    /* compiled from: FlightDetailSideSheetViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl$getFlightDetailBasisJCID$1", m123675f = "FlightDetailSideSheetViewModelImpl.kt", m123676l = {60, RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl$getFlightDetailBasisJCID$1 */
    public static final class C144711 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $journeyIdentifier;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C144711(String str, Continuation<? super C144711> continuation) {
            super(2, continuation);
            this.$journeyIdentifier = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C144711 c144711 = FlightDetailSideSheetViewModelImpl.this.new C144711(this.$journeyIdentifier, continuation);
            c144711.L$0 = obj;
            return c144711;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x00a6, code lost:
        
            if (r3.collect(r6, r17) == r1) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                r17 = this;
                r0 = r17
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L2c
                if (r2 == r4) goto L1e
                if (r2 != r3) goto L16
                kotlin.ResultKt.m122984b(r18)
                goto La9
            L16:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1e:
                java.lang.Object r2 = r0.L$1
                java.lang.String r2 = (java.lang.String) r2
                java.lang.Object r4 = r0.L$0
                com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl r4 = (com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl) r4
                kotlin.ResultKt.m122984b(r18)
                r3 = r18
                goto L8c
            L2c:
                kotlin.ResultKt.m122984b(r18)
                java.lang.Object r2 = r0.L$0
                xv3.o0 r2 = (xv3.InterfaceC84103o0) r2
                com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl r2 = com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl.this
                java.util.HashMap r2 = com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl.access$getFlightsSelectedJourneySectionHashMap$p(r2)
                java.lang.String r6 = r0.$journeyIdentifier
                java.lang.Object r2 = r2.get(r6)
                p32.q r2 = (p32.FlightsSelectedJourneySection) r2
                if (r2 == 0) goto L52
                com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl r0 = com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl.this
                aw3.e0 r0 = com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl.access$get_uiState$p(r0)
                r32.a$c r1 = new r32.a$c
                r1.<init>(r2)
                r0.setValue(r1)
                goto La9
            L52:
                com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl r2 = com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl.this
                java.lang.String r7 = r0.$journeyIdentifier
                com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase r6 = com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl.access$getFlightDetailSideSheetUseCase$p(r2)
                com.expedia.flights.fdo.domain.FlightsDetailSearchParams r8 = com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl.access$getFlightsDetailSearchParams$p(r2)
                if (r8 != 0) goto L66
                java.lang.String r8 = "flightsDetailSearchParams"
                kotlin.jvm.internal.Intrinsics.m123828w(r8)
                r8 = r5
            L66:
                r14 = 126(0x7e, float:1.77E-43)
                r15 = 0
                r9 = r6
                r6 = r8
                r8 = 0
                r10 = r9
                r9 = 0
                r11 = r10
                r10 = 0
                r12 = r11
                r11 = 0
                r13 = r12
                r12 = 0
                r16 = r13
                r13 = 0
                r3 = r16
                com.expedia.flights.fdo.domain.FlightsDetailSearchParams r6 = com.expedia.flights.fdo.domain.FlightsDetailSearchParams.copy$default(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
                r0.L$0 = r2
                r0.L$1 = r7
                r0.label = r4
                java.lang.Object r3 = r3.execute(r6, r0)
                if (r3 != r1) goto L8a
                goto La8
            L8a:
                r4 = r2
                r2 = r7
            L8c:
                com.expedia.bookings.platformfeatures.result.EGResult r3 = (com.expedia.bookings.platformfeatures.result.EGResult) r3
                java.lang.Object r3 = r3.getData()
                aw3.i r3 = (aw3.InterfaceC5604i) r3
                if (r3 == 0) goto La9
                com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl$getFlightDetailBasisJCID$1$2$1 r6 = new com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl$getFlightDetailBasisJCID$1$2$1
                r6.<init>()
                r0.L$0 = r5
                r0.L$1 = r5
                r2 = 2
                r0.label = r2
                java.lang.Object r0 = r3.collect(r6, r0)
                if (r0 != r1) goto La9
            La8:
                return r1
            La9:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl.C144711.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C144711) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightDetailSideSheetViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl$prefetchFlightDetailFSRData$1", m123675f = "FlightDetailSideSheetViewModelImpl.kt", m123676l = {46}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl$prefetchFlightDetailFSRData$1 */
    public static final class C144731 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C144731(Continuation<? super C144731> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightDetailSideSheetViewModelImpl.this.new C144731(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                FlightDetailPrefetchUseCase flightDetailPrefetchUseCase = FlightDetailSideSheetViewModelImpl.this.flightDetailPrefetchUseCase;
                FlightsDetailSearchParams flightsDetailSearchParams = FlightDetailSideSheetViewModelImpl.this.flightsDetailSearchParams;
                if (flightsDetailSearchParams == null) {
                    Intrinsics.m123828w("flightsDetailSearchParams");
                    flightsDetailSearchParams = null;
                }
                this.label = 1;
                obj = flightDetailPrefetchUseCase.execute(flightsDetailSearchParams, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            HashMap map = (HashMap) ((EGResult) obj).getData();
            if (map != null) {
                FlightDetailSideSheetViewModelImpl.this.flightsSelectedJourneySectionHashMap.putAll(map);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C144731) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FlightDetailSideSheetViewModelImpl(@NotNull FlightDetailSideSheetUseCase flightDetailSideSheetUseCase, @NotNull StringSource stringSource, @NotNull FlightDetailPrefetchUseCase flightDetailPrefetchUseCase) {
        Intrinsics.checkNotNullParameter(flightDetailSideSheetUseCase, "flightDetailSideSheetUseCase");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(flightDetailPrefetchUseCase, "flightDetailPrefetchUseCase");
        this.flightDetailSideSheetUseCase = flightDetailSideSheetUseCase;
        this.stringSource = stringSource;
        this.flightDetailPrefetchUseCase = flightDetailPrefetchUseCase;
        this.remainingErrorRetryCount = 3;
        InterfaceC5597e0<AbstractC63616a> interfaceC5597e0M25784a = C5629u0.m25784a(AbstractC63616a.d.f253840b);
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a);
        this.flightsSelectedJourneySectionHashMap = new HashMap<>();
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

    @Override // com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel
    public void getFlightDetailBasisJCID(@NotNull String journeyIdentifier) {
        Intrinsics.checkNotNullParameter(journeyIdentifier, "journeyIdentifier");
        this.cachedJourneyIdentifier = journeyIdentifier;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C144711(journeyIdentifier, null), 3, null);
    }

    @Override // com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel
    @NotNull
    public Toolbar getToolbar() {
        Toolbar toolbar = this.toolbar;
        if (toolbar != null) {
            return toolbar;
        }
        Intrinsics.m123828w("toolbar");
        return null;
    }

    @Override // com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel
    @NotNull
    public InterfaceC5625s0<AbstractC63616a> getUiState() {
        return this.uiState;
    }

    @Override // com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel
    public void prefetchFlightDetailFSRData() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C144731(null), 3, null);
    }

    @Override // com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel
    public void resetFlightSelectedJourneyDetailsCache() {
        this.flightsSelectedJourneySectionHashMap.clear();
    }

    @Override // com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel
    public void retry(@NotNull Function0<Unit> retryExhausted) {
        Intrinsics.checkNotNullParameter(retryExhausted, "retryExhausted");
        if (!canRetryNetworkCall()) {
            retryExhausted.invoke();
            return;
        }
        String str = this.cachedJourneyIdentifier;
        if (str == null) {
            Intrinsics.m123828w("cachedJourneyIdentifier");
            str = null;
        }
        getFlightDetailBasisJCID(str);
    }

    @Override // com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModel
    public void setFlightDetailSearchParams(@NotNull FlightsDetailSearchParams flightsDetailSearchParams) {
        Intrinsics.checkNotNullParameter(flightsDetailSearchParams, "flightsDetailSearchParams");
        this.flightsDetailSearchParams = flightsDetailSearchParams;
    }

    public void setToolbar(@NotNull Toolbar toolbar) {
        Intrinsics.checkNotNullParameter(toolbar, "<set-?>");
        this.toolbar = toolbar;
    }
}
