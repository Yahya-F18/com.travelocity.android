package v32;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.Navigation;
import du3.C23268a;
import k42.FlightInfoSiteDetailsStepInputParams;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.FlightsAncillaryCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.p01;
import org.jetbrains.annotations.NotNull;
import u32.AbstractC74748d;
import u32.C74749e;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SeatAndBagsUnavailabilityCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R#\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, m122960d2 = {"Lv32/a;", "Landroidx/lifecycle/d1;", "Lu32/e;", "seatAndBagsUnavailabilityCardUseCase", "<init>", "(Lu32/e;)V", "Lk42/f;", Navigation.CAR_SEARCH_PARAMS, "", "r3", "(Lk42/f;)V", "updatedInput", "s3", "d", "Lu32/e;", "Law3/e0;", "Lmd0/b01;", "e", "Law3/e0;", "ancillaryCriteriaFlow", "Law3/d0;", "", PhoneLaunchActivity.TAG, "Law3/d0;", "_refreshTrigger", "Law3/s0;", "Lu32/d;", "g", "Law3/s0;", "q3", "()Law3/s0;", "getSeatAndBagsUnavailabilityCardUiState$annotations", "()V", "seatAndBagsUnavailabilityCardUiState", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v32.a */
/* loaded from: classes19.dex */
public final class C77235a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C74749e seatAndBagsUnavailabilityCardUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<FlightsAncillaryCriteriaInput> ancillaryCriteriaFlow;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<Long> _refreshTrigger;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC74748d> seatAndBagsUnavailabilityCardUiState;

    /* compiled from: SeatAndBagsUnavailabilityCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.ancillaryCard.presentation.SeatAndBagsUnavailabilityCardViewModel$refreshFlightInfoSiteStepper$1", m123675f = "SeatAndBagsUnavailabilityCardViewModel.kt", m123676l = {69}, m123677m = "invokeSuspend")
    /* renamed from: v32.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f313829d;

        /* renamed from: e */
        public final /* synthetic */ FlightInfoSiteDetailsStepInputParams f313830e;

        /* renamed from: f */
        public final /* synthetic */ C77235a f313831f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams, C77235a c77235a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f313830e = flightInfoSiteDetailsStepInputParams;
            this.f313831f = c77235a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f313830e, this.f313831f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f313829d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams = this.f313830e;
                if (flightInfoSiteDetailsStepInputParams != null) {
                    C77235a c77235a = this.f313831f;
                    c77235a.m242449r3(flightInfoSiteDetailsStepInputParams);
                    InterfaceC5595d0 interfaceC5595d0 = c77235a._refreshTrigger;
                    Long lM123673e = Boxing.m123673e(System.currentTimeMillis());
                    this.f313829d = 1;
                    if (interfaceC5595d0.emit(lM123673e, this) == objM68194g) {
                        return objM68194g;
                    }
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SeatAndBagsUnavailabilityCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.ancillaryCard.presentation.SeatAndBagsUnavailabilityCardViewModel$seatAndBagsUnavailabilityCardUiState$1", m123675f = "SeatAndBagsUnavailabilityCardViewModel.kt", m123676l = {36}, m123677m = "invokeSuspend")
    /* renamed from: v32.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC5606j<? super Long>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f313832d;

        /* renamed from: e */
        public /* synthetic */ Object f313833e;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(continuation);
            bVar.f313833e = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super Long> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f313832d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f313833e;
                Long lM123673e = Boxing.m123673e(System.currentTimeMillis());
                this.f313832d = 1;
                if (interfaceC5606j.emit(lM123673e, this) == objM68194g) {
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
    }

    /* compiled from: SeatAndBagsUnavailabilityCardViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lmd0/b01;", "journeyContinuationId", "", "<unused var>", "<anonymous>", "(Lmd0/b01;J)Lmd0/b01;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.ancillaryCard.presentation.SeatAndBagsUnavailabilityCardViewModel$seatAndBagsUnavailabilityCardUiState$2", m123675f = "SeatAndBagsUnavailabilityCardViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: v32.a$c */
    public static final class c extends SuspendLambda implements Function3<FlightsAncillaryCriteriaInput, Long, Continuation<? super FlightsAncillaryCriteriaInput>, Object> {

        /* renamed from: d */
        public int f313834d;

        /* renamed from: e */
        public /* synthetic */ Object f313835e;

        public c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, Long l14, Continuation<? super FlightsAncillaryCriteriaInput> continuation) {
            return m242451m(flightsAncillaryCriteriaInput, l14.longValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f313834d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return (FlightsAncillaryCriteriaInput) this.f313835e;
        }

        /* renamed from: m */
        public final Object m242451m(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, long j14, Continuation<? super FlightsAncillaryCriteriaInput> continuation) {
            c cVar = new c(continuation);
            cVar.f313835e = flightsAncillaryCriteriaInput;
            return cVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v32.a$d */
    public static final class d implements InterfaceC5604i<AbstractC74748d> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f313836d;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: v32.a$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f313837d;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.ancillaryCard.presentation.SeatAndBagsUnavailabilityCardViewModel$seatAndBagsUnavailabilityCardUiState$lambda$2$$inlined$map$1$2", m123675f = "SeatAndBagsUnavailabilityCardViewModel.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: v32.a$d$a$a, reason: collision with other inner class name */
            public static final class C90213a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f313838d;

                /* renamed from: e */
                public int f313839e;

                public C90213a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f313838d = obj;
                    this.f313839e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j) {
                this.f313837d = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof v32.C77235a.d.a.C90213a
                    if (r0 == 0) goto L13
                    r0 = r6
                    v32.a$d$a$a r0 = (v32.C77235a.d.a.C90213a) r0
                    int r1 = r0.f313839e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f313839e = r1
                    goto L18
                L13:
                    v32.a$d$a$a r0 = new v32.a$d$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f313838d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f313839e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L65
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r4 = r4.f313837d
                    uz2.d r5 = (uz2.AbstractC76863d) r5
                    boolean r6 = r5 instanceof uz2.AbstractC76863d.Success
                    if (r6 == 0) goto L4f
                    uz2.d$c r5 = (uz2.AbstractC76863d.Success) r5
                    java.lang.Object r5 = r5.mo240752a()
                    u32.b r5 = (u32.SeatAndBagsUnavailabilityCardData) r5
                    if (r5 == 0) goto L4c
                    u32.d$c r6 = new u32.d$c
                    r6.<init>(r5)
                    goto L5c
                L4c:
                    u32.d$a r6 = u32.AbstractC74748d.a.f302265a
                    goto L5c
                L4f:
                    boolean r6 = r5 instanceof uz2.AbstractC76863d.Error
                    if (r6 == 0) goto L56
                    u32.d$a r6 = u32.AbstractC74748d.a.f302265a
                    goto L5c
                L56:
                    boolean r5 = r5 instanceof uz2.AbstractC76863d.Loading
                    if (r5 == 0) goto L68
                    u32.d$b r6 = u32.AbstractC74748d.b.f302266a
                L5c:
                    r0.f313839e = r3
                    java.lang.Object r4 = r4.emit(r6, r0)
                    if (r4 != r1) goto L65
                    return r1
                L65:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                L68:
                    kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
                    r4.<init>()
                    throw r4
                */
                throw new UnsupportedOperationException("Method not decompiled: v32.C77235a.d.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public d(InterfaceC5604i interfaceC5604i) {
            this.f313836d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super AbstractC74748d> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f313836d.collect(new a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: Merge.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.ancillaryCard.presentation.SeatAndBagsUnavailabilityCardViewModel$special$$inlined$flatMapLatest$1", m123675f = "SeatAndBagsUnavailabilityCardViewModel.kt", m123676l = {190, 189}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: v32.a$e */
    public static final class e extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC74748d>, FlightsAncillaryCriteriaInput, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f313841d;

        /* renamed from: e */
        public /* synthetic */ Object f313842e;

        /* renamed from: f */
        public /* synthetic */ Object f313843f;

        /* renamed from: g */
        public final /* synthetic */ C77235a f313844g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Continuation continuation, C77235a c77235a) {
            super(3, continuation);
            this.f313844g = c77235a;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super AbstractC74748d> interfaceC5606j, FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, Continuation<? super Unit> continuation) {
            e eVar = new e(continuation, this.f313844g);
            eVar.f313842e = interfaceC5606j;
            eVar.f313843f = flightsAncillaryCriteriaInput;
            return eVar.invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
        
            if (aw3.C5608k.m25712y(r1, r3, r5) == r0) goto L15;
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
                int r1 = r5.f313841d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r6)
                goto L52
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                java.lang.Object r1 = r5.f313842e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r6)
                goto L3f
            L22:
                kotlin.ResultKt.m122984b(r6)
                java.lang.Object r6 = r5.f313842e
                r1 = r6
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                java.lang.Object r6 = r5.f313843f
                md0.b01 r6 = (md0.FlightsAncillaryCriteriaInput) r6
                v32.a r4 = r5.f313844g
                u32.e r4 = v32.C77235a.m242446o3(r4)
                r5.f313842e = r1
                r5.f313841d = r3
                java.lang.Object r6 = r4.m235030a(r6, r5)
                if (r6 != r0) goto L3f
                goto L51
            L3f:
                aw3.i r6 = (aw3.InterfaceC5604i) r6
                v32.a$d r3 = new v32.a$d
                r3.<init>(r6)
                r6 = 0
                r5.f313842e = r6
                r5.f313841d = r2
                java.lang.Object r5 = aw3.C5608k.m25712y(r1, r3, r5)
                if (r5 != r0) goto L52
            L51:
                return r0
            L52:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: v32.C77235a.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C77235a(@NotNull C74749e seatAndBagsUnavailabilityCardUseCase) {
        Intrinsics.checkNotNullParameter(seatAndBagsUnavailabilityCardUseCase, "seatAndBagsUnavailabilityCardUseCase");
        this.seatAndBagsUnavailabilityCardUseCase = seatAndBagsUnavailabilityCardUseCase;
        InterfaceC5597e0<FlightsAncillaryCriteriaInput> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this.ancillaryCriteriaFlow = interfaceC5597e0M25784a;
        InterfaceC5595d0<Long> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, null, 6, null);
        this._refreshTrigger = interfaceC5595d0M25715b;
        this.seatAndBagsUnavailabilityCardUiState = C5608k.m25683d0(C5608k.m25697k0(C5608k.m25707t(C5608k.m25702o(C5608k.m25652C(interfaceC5597e0M25784a), C5608k.m25671V(interfaceC5595d0M25715b, new b(null)), new c(null))), new e(null, this)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), AbstractC74748d.b.f302266a);
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC5625s0<AbstractC74748d> m242448q3() {
        return this.seatAndBagsUnavailabilityCardUiState;
    }

    /* renamed from: r3 */
    public final void m242449r3(@NotNull FlightInfoSiteDetailsStepInputParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        FlightsDetailCriteriaInput flightsDetailCriteriaInputM146515a = params.m115666d().m146515a();
        if (flightsDetailCriteriaInputM146515a != null) {
            InterfaceC5597e0<FlightsAncillaryCriteriaInput> interfaceC5597e0 = this.ancillaryCriteriaFlow;
            AbstractC46506w0<String> abstractC46506w0M162048l = flightsDetailCriteriaInputM146515a.m162048l();
            interfaceC5597e0.setValue(new FlightsAncillaryCriteriaInput(null, null, null, null, p01.f197416i, null, params.m115665c(), flightsDetailCriteriaInputM146515a.getJourneyContinuationId(), abstractC46506w0M162048l, 47, null));
        }
    }

    /* renamed from: s3 */
    public final void m242450s3(FlightInfoSiteDetailsStepInputParams updatedInput) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(updatedInput, this, null), 3, null);
    }
}
