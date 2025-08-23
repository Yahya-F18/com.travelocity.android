package c42;

import aw3.C5608k;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.model.PinConfig;
import d42.C21253a;
import d42.C21255c;
import d42.C21257e;
import du3.C23268a;
import e42.InterfaceC23942a;
import g42.FlightsInfoSiteAncillaryInput;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p516pp.FlightsSeatAncillaryDetailsLoadedQuery;
import p516pp.FlightsSeatCellDetailsLoadingQuery;
import p516pp.SeatDetailsUpdateMutation;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import tz2.InterfaceC74575g;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import xv3.C84060e1;

/* compiled from: SeatDetailsRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000b0\n2\u0006\u0010\t\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lc42/d;", "Le42/a;", "Luz2/n;", "sharedUIRepo", "Ltz2/g;", "contextInputProvider", "<init>", "(Luz2/n;Ltz2/g;)V", "Lg42/b;", "input", "Law3/i;", "Luz2/d;", "Lc42/e;", "b", "(Lg42/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lc42/f;", "Lc42/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lc42/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lro/b$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luz2/n;", "Ltz2/g;", "Ld42/c;", "Ld42/c;", "responseMapper", "Ld42/e;", "d", "Ld42/e;", "mutationResponseMapper", "Ld42/a;", "e", "Ld42/a;", "seatCellDetailsLoadingMapper", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c42.d */
/* loaded from: classes19.dex */
public final class C7504d implements InterfaceC23942a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74575g contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C21255c responseMapper;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C21257e mutationResponseMapper;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C21253a seatCellDetailsLoadingMapper;

    /* compiled from: SeatDetailsRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.data.SeatDetailsRepositoryImpl", m123675f = "SeatDetailsRepositoryImpl.kt", m123676l = {PinConfig.BITMAP_LENGTH_DP, 44}, m123677m = "invoke")
    /* renamed from: c42.d$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f38727d;

        /* renamed from: e */
        public Object f38728e;

        /* renamed from: f */
        public /* synthetic */ Object f38729f;

        /* renamed from: h */
        public int f38731h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f38729f = obj;
            this.f38731h |= Integer.MIN_VALUE;
            return C7504d.this.mo31419b(null, this);
        }
    }

    /* compiled from: SeatDetailsRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c42.d$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<AbstractC7505e>> f38732d;

        /* renamed from: e */
        public final /* synthetic */ C7504d f38733e;

        public b(InterfaceC5597e0<AbstractC76863d<AbstractC7505e>> interfaceC5597e0, C7504d c7504d) {
            this.f38732d = interfaceC5597e0;
            this.f38733e = c7504d;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<FlightsSeatAncillaryDetailsLoadedQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objEmit = this.f38732d.emit(this.f38733e.responseMapper.m62408d(abstractC76863d), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    /* compiled from: SeatDetailsRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.data.SeatDetailsRepositoryImpl", m123675f = "SeatDetailsRepositoryImpl.kt", m123676l = {54, 60}, m123677m = "invokeMutation")
    /* renamed from: c42.d$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f38734d;

        /* renamed from: e */
        public Object f38735e;

        /* renamed from: f */
        public /* synthetic */ Object f38736f;

        /* renamed from: h */
        public int f38738h;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f38736f = obj;
            this.f38738h |= Integer.MIN_VALUE;
            return C7504d.this.mo31420c(null, this);
        }
    }

    /* compiled from: SeatDetailsRepositoryImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c42.d$d */
    public static final class d<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<AbstractC7507g>> f38739d;

        /* renamed from: e */
        public final /* synthetic */ C7504d f38740e;

        public d(InterfaceC5597e0<AbstractC76863d<AbstractC7507g>> interfaceC5597e0, C7504d c7504d) {
            this.f38739d = interfaceC5597e0;
            this.f38740e = c7504d;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<SeatDetailsUpdateMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            Object objEmit = this.f38739d.emit(this.f38740e.mutationResponseMapper.m62411c(abstractC76863d), continuation);
            return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
        }
    }

    /* compiled from: SeatDetailsRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lro/b$e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.seats.data.SeatDetailsRepositoryImpl$invokeSeatCellDetails$2", m123675f = "SeatDetailsRepositoryImpl.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT, 71, 78}, m123677m = "invokeSuspend")
    /* renamed from: c42.d$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends AndroidFlightsAncillarySummaryLoadingQuery.Data>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f38741d;

        /* renamed from: e */
        public /* synthetic */ Object f38742e;

        /* renamed from: g */
        public final /* synthetic */ FlightsInfoSiteAncillaryInput f38744g;

        /* compiled from: SeatDetailsRepositoryImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: c42.d$e$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<AndroidFlightsAncillarySummaryLoadingQuery.Data>> f38745d;

            /* renamed from: e */
            public final /* synthetic */ C7504d f38746e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC5606j<? super AbstractC76863d<AndroidFlightsAncillarySummaryLoadingQuery.Data>> interfaceC5606j, C7504d c7504d) {
                this.f38745d = interfaceC5606j;
                this.f38746e = c7504d;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<FlightsSeatCellDetailsLoadingQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f38745d.emit(this.f38746e.seatCellDetailsLoadingMapper.m62403c(abstractC76863d), continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(FlightsInfoSiteAncillaryInput flightsInfoSiteAncillaryInput, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f38744g = flightsInfoSiteAncillaryInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = C7504d.this.new e(this.f38744g, continuation);
            eVar.f38742e = obj;
            return eVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<AndroidFlightsAncillarySummaryLoadingQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0099, code lost:
        
            if (r0.collect(r1, r14) != r10) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r10 = du3.C23268a.m68194g()
                int r0 = r14.f38741d
                r11 = 3
                r1 = 1
                r2 = 2
                r12 = 0
                if (r0 == 0) goto L32
                if (r0 == r1) goto L29
                if (r0 == r2) goto L1f
                if (r0 != r11) goto L17
                kotlin.ResultKt.m122984b(r15)
                goto L9c
            L17:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1f:
                java.lang.Object r0 = r14.f38742e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r15)
                r13 = r0
                r0 = r15
                goto L84
            L29:
                java.lang.Object r0 = r14.f38742e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r15)
            L30:
                r13 = r0
                goto L49
            L32:
                kotlin.ResultKt.m122984b(r15)
                java.lang.Object r0 = r14.f38742e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                uz2.d$b r3 = new uz2.d$b
                r3.<init>(r12, r12, r2, r12)
                r14.f38742e = r0
                r14.f38741d = r1
                java.lang.Object r1 = r0.emit(r3, r14)
                if (r1 != r10) goto L30
                goto L9b
            L49:
                c42.d r0 = c42.C7504d.this
                uz2.n r0 = c42.C7504d.m31417h(r0)
                pp.b r1 = new pp.b
                c42.d r3 = c42.C7504d.this
                tz2.g r3 = c42.C7504d.m31413d(r3)
                md0.u40 r3 = r3.contextInput()
                g42.b r4 = r14.f38744g
                md0.b01 r4 = r4.getAncillaryCriteria()
                g42.b r5 = r14.f38744g
                ma.w0 r5 = r5.m86004e()
                g42.b r6 = r14.f38744g
                ma.w0 r6 = r6.m86003d()
                r1.<init>(r3, r4, r5, r6)
                r14.f38742e = r13
                r14.f38741d = r2
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r8 = 62
                r9 = 0
                r7 = r14
                java.lang.Object r0 = uz2.InterfaceC76873n.a.m240799a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                if (r0 != r10) goto L84
                goto L9b
            L84:
                aw3.i r0 = (aw3.InterfaceC5604i) r0
                aw3.i r0 = aw3.C5608k.m25686f(r0)
                c42.d$e$a r1 = new c42.d$e$a
                c42.d r2 = c42.C7504d.this
                r1.<init>(r13, r2)
                r14.f38742e = r12
                r14.f38741d = r11
                java.lang.Object r0 = r0.collect(r1, r14)
                if (r0 != r10) goto L9c
            L9b:
                return r10
            L9c:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: c42.C7504d.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends AndroidFlightsAncillarySummaryLoadingQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<AndroidFlightsAncillarySummaryLoadingQuery.Data>>) interfaceC5606j, continuation);
        }
    }

    public C7504d(@NotNull InterfaceC76873n sharedUIRepo, @NotNull InterfaceC74575g contextInputProvider) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInputProvider = contextInputProvider;
        this.responseMapper = new C21255c();
        this.mutationResponseMapper = new C21257e();
        this.seatCellDetailsLoadingMapper = new C21253a();
    }

    @Override // e42.InterfaceC23942a
    /* renamed from: a */
    public Object mo31418a(@NotNull FlightsInfoSiteAncillaryInput flightsInfoSiteAncillaryInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<AndroidFlightsAncillarySummaryLoadingQuery.Data>>> continuation) {
        return C5608k.m25663N(C5608k.m25659J(new e(flightsInfoSiteAncillaryInput, null)), C84060e1.m264496c());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // e42.InterfaceC23942a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo31419b(@org.jetbrains.annotations.NotNull g42.FlightsInfoSiteAncillaryInput r17, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<? extends c42.AbstractC7505e>>> r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            boolean r2 = r1 instanceof c42.C7504d.a
            if (r2 == 0) goto L18
            r2 = r1
            c42.d$a r2 = (c42.C7504d.a) r2
            int r3 = r2.f38731h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.f38731h = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            c42.d$a r2 = new c42.d$a
            r2.<init>(r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.f38729f
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r10.f38731h
            r4 = 1
            r13 = 2
            r14 = 0
            if (r3 == 0) goto L4f
            if (r3 == r4) goto L3f
            if (r3 != r13) goto L37
            java.lang.Object r0 = r10.f38727d
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            kotlin.ResultKt.m122984b(r1)
            return r0
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r10.f38728e
            aw3.e0 r0 = (aw3.InterfaceC5597e0) r0
            java.lang.Object r3 = r10.f38727d
            c42.d r3 = (c42.C7504d) r3
            kotlin.ResultKt.m122984b(r1)
            r15 = r1
            r1 = r0
            r0 = r3
            r3 = r15
            goto L8a
        L4f:
            kotlin.ResultKt.m122984b(r1)
            uz2.d$b r1 = new uz2.d$b
            r1.<init>(r14, r14, r13, r14)
            aw3.e0 r1 = aw3.C5629u0.m25784a(r1)
            uz2.n r3 = r0.sharedUIRepo
            pp.a r5 = new pp.a
            tz2.g r6 = r0.contextInputProvider
            md0.u40 r6 = r6.contextInput()
            md0.b01 r7 = r17.getAncillaryCriteria()
            ma.w0 r8 = r17.m86004e()
            ma.w0 r9 = r17.m86003d()
            r5.<init>(r6, r7, r8, r9)
            r10.f38727d = r0
            r10.f38728e = r1
            r10.f38731h = r4
            r4 = r5
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 62
            r12 = 0
            java.lang.Object r3 = uz2.InterfaceC76873n.a.m240799a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 != r2) goto L8a
            goto La1
        L8a:
            aw3.i r3 = (aw3.InterfaceC5604i) r3
            aw3.i r3 = aw3.C5608k.m25686f(r3)
            c42.d$b r4 = new c42.d$b
            r4.<init>(r1, r0)
            r10.f38727d = r1
            r10.f38728e = r14
            r10.f38731h = r13
            java.lang.Object r0 = r3.collect(r4, r10)
            if (r0 != r2) goto La2
        La1:
            return r2
        La2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: c42.C7504d.mo31419b(g42.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // e42.InterfaceC23942a
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo31420c(@org.jetbrains.annotations.NotNull c42.SeatDetailsUpdateInput r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<? extends c42.AbstractC7507g>>> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof c42.C7504d.c
            if (r0 == 0) goto L14
            r0 = r12
            c42.d$c r0 = (c42.C7504d.c) r0
            int r1 = r0.f38738h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f38738h = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            c42.d$c r0 = new c42.d$c
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r4.f38736f
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r4.f38738h
            r2 = 1
            r7 = 2
            r8 = 0
            if (r1 == 0) goto L47
            if (r1 == r2) goto L3b
            if (r1 != r7) goto L33
            java.lang.Object r10 = r4.f38734d
            aw3.e0 r10 = (aw3.InterfaceC5597e0) r10
            kotlin.ResultKt.m122984b(r12)
            return r10
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3b:
            java.lang.Object r10 = r4.f38735e
            aw3.e0 r10 = (aw3.InterfaceC5597e0) r10
            java.lang.Object r11 = r4.f38734d
            c42.d r11 = (c42.C7504d) r11
            kotlin.ResultKt.m122984b(r12)
            goto L7d
        L47:
            kotlin.ResultKt.m122984b(r12)
            uz2.d$b r12 = new uz2.d$b
            r12.<init>(r8, r8, r7, r8)
            aw3.e0 r12 = aw3.C5629u0.m25784a(r12)
            uz2.n r1 = r10.sharedUIRepo
            tz2.g r3 = r10.contextInputProvider
            md0.u40 r3 = r3.contextInput()
            ma.w0 r5 = r11.m31438b()
            md0.u21 r11 = r11.getDetailAncillaryUpdateCriteriaInput()
            r6 = r2
            pp.c r2 = new pp.c
            r2.<init>(r3, r11, r5)
            r4.f38734d = r10
            r4.f38735e = r12
            r4.f38738h = r6
            r3 = 0
            r5 = 2
            r6 = 0
            java.lang.Object r11 = uz2.InterfaceC76873n.a.m240801c(r1, r2, r3, r4, r5, r6)
            if (r11 != r0) goto L79
            goto L94
        L79:
            r9 = r11
            r11 = r10
            r10 = r12
            r12 = r9
        L7d:
            aw3.i r12 = (aw3.InterfaceC5604i) r12
            aw3.i r12 = aw3.C5608k.m25686f(r12)
            c42.d$d r1 = new c42.d$d
            r1.<init>(r10, r11)
            r4.f38734d = r10
            r4.f38735e = r8
            r4.f38738h = r7
            java.lang.Object r11 = r12.collect(r1, r4)
            if (r11 != r0) goto L95
        L94:
            return r0
        L95:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: c42.C7504d.mo31420c(c42.f, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
