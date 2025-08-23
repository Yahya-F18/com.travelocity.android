package o42;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import m42.AbstractC46175d;
import ma.AbstractC46506w0;
import md0.FlightsDetailCriteriaInput;
import n42.C53681b;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PriceDropProtectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R#\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, m122960d2 = {"Lo42/i;", "Landroidx/lifecycle/d1;", "Lmd0/x21;", "ancillaryDetailCriteriaInput", "Ln42/b;", "priceDropProtectionUseCase", "<init>", "(Lmd0/x21;Ln42/b;)V", "Lk42/f;", "updatedInputs", "", "s3", "(Lk42/f;)V", "d", "Ln42/b;", "Law3/e0;", "e", "Law3/e0;", "flightsDetailCriteriaInput", "", PhoneLaunchActivity.TAG, "_refreshTrigger", "Law3/s0;", "Lm42/d;", "g", "Law3/s0;", "r3", "()Law3/s0;", "getPriceDropProtectionUiState$annotations", "()V", "priceDropProtectionUiState", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o42.i */
/* loaded from: classes19.dex */
public final class C56978i extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C53681b priceDropProtectionUseCase;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<FlightsDetailCriteriaInput> flightsDetailCriteriaInput;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Long> _refreshTrigger;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC46175d> priceDropProtectionUiState;

    /* compiled from: PriceDropProtectionViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.pricedropprotection.presentation.PriceDropProtectionViewModel$priceDropProtectionUiState$1", m123675f = "PriceDropProtectionViewModel.kt", m123676l = {43}, m123677m = "invokeSuspend")
    /* renamed from: o42.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super Long>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f225716d;

        /* renamed from: e */
        public /* synthetic */ Object f225717e;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(continuation);
            aVar.f225717e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super Long> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f225716d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f225717e;
                Long lM123673e = Boxing.m123673e(System.currentTimeMillis());
                this.f225716d = 1;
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

    /* compiled from: PriceDropProtectionViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lmd0/x21;", "detailCriteriaInput", "", "<unused var>", "<anonymous>", "(Lmd0/x21;J)Lmd0/x21;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.pricedropprotection.presentation.PriceDropProtectionViewModel$priceDropProtectionUiState$2", m123675f = "PriceDropProtectionViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: o42.i$b */
    public static final class b extends SuspendLambda implements Function3<FlightsDetailCriteriaInput, Long, Continuation<? super FlightsDetailCriteriaInput>, Object> {

        /* renamed from: d */
        public int f225718d;

        /* renamed from: e */
        public /* synthetic */ Object f225719e;

        public b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlightsDetailCriteriaInput flightsDetailCriteriaInput, Long l14, Continuation<? super FlightsDetailCriteriaInput> continuation) {
            return m177640m(flightsDetailCriteriaInput, l14.longValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f225718d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return (FlightsDetailCriteriaInput) this.f225719e;
        }

        /* renamed from: m */
        public final Object m177640m(FlightsDetailCriteriaInput flightsDetailCriteriaInput, long j14, Continuation<? super FlightsDetailCriteriaInput> continuation) {
            b bVar = new b(continuation);
            bVar.f225719e = flightsDetailCriteriaInput;
            return bVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: o42.i$c */
    public static final class c implements InterfaceC5604i<AbstractC46175d> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f225720d;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: o42.i$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f225721d;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.pricedropprotection.presentation.PriceDropProtectionViewModel$priceDropProtectionUiState$lambda$3$$inlined$map$1$2", m123675f = "PriceDropProtectionViewModel.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: o42.i$c$a$a, reason: collision with other inner class name */
            public static final class C90023a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f225722d;

                /* renamed from: e */
                public int f225723e;

                public C90023a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f225722d = obj;
                    this.f225723e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j) {
                this.f225721d = interfaceC5606j;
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
                    boolean r0 = r6 instanceof o42.C56978i.c.a.C90023a
                    if (r0 == 0) goto L13
                    r0 = r6
                    o42.i$c$a$a r0 = (o42.C56978i.c.a.C90023a) r0
                    int r1 = r0.f225723e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f225723e = r1
                    goto L18
                L13:
                    o42.i$c$a$a r0 = new o42.i$c$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f225722d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f225723e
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
                    aw3.j r4 = r4.f225721d
                    uz2.d r5 = (uz2.AbstractC76863d) r5
                    boolean r6 = r5 instanceof uz2.AbstractC76863d.Success
                    if (r6 == 0) goto L4f
                    uz2.d$c r5 = (uz2.AbstractC76863d.Success) r5
                    java.lang.Object r5 = r5.mo240752a()
                    m42.c r5 = (m42.PriceDropProtectionToggleCard) r5
                    if (r5 == 0) goto L4c
                    m42.d$c r6 = new m42.d$c
                    r6.<init>(r5)
                    goto L5c
                L4c:
                    m42.d$a r6 = m42.AbstractC46175d.a.f185421a
                    goto L5c
                L4f:
                    boolean r6 = r5 instanceof uz2.AbstractC76863d.Loading
                    if (r6 == 0) goto L56
                    m42.d$b r6 = m42.AbstractC46175d.b.f185422a
                    goto L5c
                L56:
                    boolean r5 = r5 instanceof uz2.AbstractC76863d.Error
                    if (r5 == 0) goto L68
                    m42.d$a r6 = m42.AbstractC46175d.a.f185421a
                L5c:
                    r0.f225723e = r3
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
                throw new UnsupportedOperationException("Method not decompiled: o42.C56978i.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public c(InterfaceC5604i interfaceC5604i) {
            this.f225720d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super AbstractC46175d> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f225720d.collect(new a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: PriceDropProtectionViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.pricedropprotection.presentation.PriceDropProtectionViewModel$refreshPriceDropProtection$1", m123675f = "PriceDropProtectionViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: o42.i$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f225725d;

        /* renamed from: e */
        public final /* synthetic */ FlightInfoSiteDetailsStepInputParams f225726e;

        /* renamed from: f */
        public final /* synthetic */ C56978i f225727f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams, C56978i c56978i, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f225726e = flightInfoSiteDetailsStepInputParams;
            this.f225727f = c56978i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f225726e, this.f225727f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AbstractC46506w0<FlightsDetailCriteriaInput> abstractC46506w0M115666d;
            FlightsDetailCriteriaInput flightsDetailCriteriaInputM146515a;
            C23268a.m68194g();
            if (this.f225725d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams = this.f225726e;
            if (flightInfoSiteDetailsStepInputParams != null && (abstractC46506w0M115666d = flightInfoSiteDetailsStepInputParams.m115666d()) != null && (flightsDetailCriteriaInputM146515a = abstractC46506w0M115666d.m146515a()) != null) {
                this.f225727f.flightsDetailCriteriaInput.setValue(flightsDetailCriteriaInputM146515a);
            }
            this.f225727f._refreshTrigger.setValue(Boxing.m123673e(System.currentTimeMillis()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Merge.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.pricedropprotection.presentation.PriceDropProtectionViewModel$special$$inlined$flatMapLatest$1", m123675f = "PriceDropProtectionViewModel.kt", m123676l = {190, 189}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: o42.i$e */
    public static final class e extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC46175d>, FlightsDetailCriteriaInput, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f225728d;

        /* renamed from: e */
        public /* synthetic */ Object f225729e;

        /* renamed from: f */
        public /* synthetic */ Object f225730f;

        /* renamed from: g */
        public final /* synthetic */ C56978i f225731g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Continuation continuation, C56978i c56978i) {
            super(3, continuation);
            this.f225731g = c56978i;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super AbstractC46175d> interfaceC5606j, FlightsDetailCriteriaInput flightsDetailCriteriaInput, Continuation<? super Unit> continuation) {
            e eVar = new e(continuation, this.f225731g);
            eVar.f225729e = interfaceC5606j;
            eVar.f225730f = flightsDetailCriteriaInput;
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
                int r1 = r5.f225728d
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
                java.lang.Object r1 = r5.f225729e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r6)
                goto L3f
            L22:
                kotlin.ResultKt.m122984b(r6)
                java.lang.Object r6 = r5.f225729e
                r1 = r6
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                java.lang.Object r6 = r5.f225730f
                md0.x21 r6 = (md0.FlightsDetailCriteriaInput) r6
                o42.i r4 = r5.f225731g
                n42.b r4 = o42.C56978i.m177636p3(r4)
                r5.f225729e = r1
                r5.f225728d = r3
                java.lang.Object r6 = r4.m168354a(r6, r5)
                if (r6 != r0) goto L3f
                goto L51
            L3f:
                aw3.i r6 = (aw3.InterfaceC5604i) r6
                o42.i$c r3 = new o42.i$c
                r3.<init>(r6)
                r6 = 0
                r5.f225729e = r6
                r5.f225728d = r2
                java.lang.Object r5 = aw3.C5608k.m25712y(r1, r3, r5)
                if (r5 != r0) goto L52
            L51:
                return r0
            L52:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: o42.C56978i.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C56978i(@NotNull FlightsDetailCriteriaInput ancillaryDetailCriteriaInput, @NotNull C53681b priceDropProtectionUseCase) {
        Intrinsics.checkNotNullParameter(ancillaryDetailCriteriaInput, "ancillaryDetailCriteriaInput");
        Intrinsics.checkNotNullParameter(priceDropProtectionUseCase, "priceDropProtectionUseCase");
        this.priceDropProtectionUseCase = priceDropProtectionUseCase;
        this.flightsDetailCriteriaInput = C5629u0.m25784a(new FlightsDetailCriteriaInput(null, null, null, AbstractC46506w0.INSTANCE.m146517a(), null, "", null, null, null, null, 983, null));
        this._refreshTrigger = C5629u0.m25784a(Long.valueOf(System.currentTimeMillis()));
        InterfaceC5597e0<FlightsDetailCriteriaInput> interfaceC5597e0 = this.flightsDetailCriteriaInput;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), ancillaryDetailCriteriaInput)) {
        }
        this.priceDropProtectionUiState = C5608k.m25683d0(C5608k.m25697k0(C5608k.m25707t(C5608k.m25702o(this.flightsDetailCriteriaInput, C5608k.m25671V(this._refreshTrigger, new a(null)), new b(null))), new e(null, this)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), AbstractC46175d.b.f185422a);
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC5625s0<AbstractC46175d> m177638r3() {
        return this.priceDropProtectionUiState;
    }

    /* renamed from: s3 */
    public final void m177639s3(FlightInfoSiteDetailsStepInputParams updatedInputs) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(updatedInputs, this, null), 3, null);
    }
}
