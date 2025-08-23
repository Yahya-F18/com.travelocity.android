package t32;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightsAncillaryCriteriaInput;
import org.jetbrains.annotations.NotNull;
import ro.AndroidFlightsAncillarySummaryLoadedQuery;
import tz2.InterfaceC74575g;
import u32.InterfaceC74747c;
import u32.SeatAndBagsUnavailabilityCardData;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;

/* compiled from: SeatAndBagsUnavailabilityCardRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lt32/a;", "Lu32/c;", "Luz2/n;", "sharedUIRepo", "Ltz2/g;", "contextInputProvider", "<init>", "(Luz2/n;Ltz2/g;)V", "Lmd0/b01;", "ancillaryCriteriaInput", "Law3/i;", "Luz2/d;", "Lu32/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/b01;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "b", "Ltz2/g;", "Lt32/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lt32/b;", "responseMapper", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t32.a */
/* loaded from: classes19.dex */
public final class C71604a implements InterfaceC74747c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74575g contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C71605b responseMapper;

    /* compiled from: SeatAndBagsUnavailabilityCardRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lu32/b;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.ancillaries.ancillaryCard.data.SeatAndBagsUnavailabilityCardRepositoryImpl$invoke$2", m123675f = "SeatAndBagsUnavailabilityCardRepositoryImpl.kt", m123676l = {24, 29}, m123677m = "invokeSuspend")
    /* renamed from: t32.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends SeatAndBagsUnavailabilityCardData>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f286980d;

        /* renamed from: e */
        public /* synthetic */ Object f286981e;

        /* renamed from: g */
        public final /* synthetic */ FlightsAncillaryCriteriaInput f286983g;

        /* compiled from: SeatAndBagsUnavailabilityCardRepositoryImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: t32.a$a$a, reason: collision with other inner class name */
        public static final class C90150a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<SeatAndBagsUnavailabilityCardData>> f286984d;

            /* renamed from: e */
            public final /* synthetic */ C71604a f286985e;

            /* JADX WARN: Multi-variable type inference failed */
            public C90150a(InterfaceC5606j<? super AbstractC76863d<SeatAndBagsUnavailabilityCardData>> interfaceC5606j, C71604a c71604a) {
                this.f286984d = interfaceC5606j;
                this.f286985e = c71604a;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<AndroidFlightsAncillarySummaryLoadedQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f286984d.emit(this.f286985e.responseMapper.m223496h(abstractC76863d), continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f286983g = flightsAncillaryCriteriaInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C71604a.this.new a(this.f286983g, continuation);
            aVar.f286981e = obj;
            return aVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<SeatAndBagsUnavailabilityCardData>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x006e, code lost:
        
            if (r14.collect(r15, r11) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r14.f286980d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r15)
                goto L71
            L12:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1a:
                java.lang.Object r1 = r14.f286981e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r15)
                r11 = r14
                goto L58
            L23:
                kotlin.ResultKt.m122984b(r15)
                java.lang.Object r15 = r14.f286981e
                r1 = r15
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                t32.a r15 = t32.C71604a.this
                uz2.n r4 = t32.C71604a.m223487d(r15)
                ro.a r5 = new ro.a
                t32.a r15 = t32.C71604a.this
                tz2.g r15 = t32.C71604a.m223485b(r15)
                md0.u40 r6 = r15.contextInput()
                md0.b01 r7 = r14.f286983g
                r9 = 4
                r10 = 0
                r8 = 0
                r5.<init>(r6, r7, r8, r9, r10)
                r14.f286981e = r1
                r14.f286980d = r3
                r6 = 0
                r7 = 0
                r9 = 0
                r10 = 0
                r12 = 62
                r13 = 0
                r11 = r14
                java.lang.Object r15 = uz2.InterfaceC76873n.a.m240799a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                if (r15 != r0) goto L58
                goto L70
            L58:
                aw3.i r15 = (aw3.InterfaceC5604i) r15
                aw3.i r14 = aw3.C5608k.m25686f(r15)
                t32.a$a$a r15 = new t32.a$a$a
                t32.a r3 = t32.C71604a.this
                r15.<init>(r1, r3)
                r1 = 0
                r11.f286981e = r1
                r11.f286980d = r2
                java.lang.Object r14 = r14.collect(r15, r11)
                if (r14 != r0) goto L71
            L70:
                return r0
            L71:
                kotlin.Unit r14 = kotlin.Unit.f159932a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: t32.C71604a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends SeatAndBagsUnavailabilityCardData>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<SeatAndBagsUnavailabilityCardData>>) interfaceC5606j, continuation);
        }
    }

    public C71604a(@NotNull InterfaceC76873n sharedUIRepo, @NotNull InterfaceC74575g contextInputProvider) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInputProvider = contextInputProvider;
        this.responseMapper = new C71605b();
    }

    @Override // u32.InterfaceC74747c
    /* renamed from: a */
    public Object mo223488a(@NotNull FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<SeatAndBagsUnavailabilityCardData>>> continuation) {
        return C5608k.m25659J(new a(flightsAncillaryCriteriaInput, null));
    }
}
