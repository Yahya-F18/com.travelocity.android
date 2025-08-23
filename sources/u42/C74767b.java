package u42;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import du3.C23268a;
import gq.FlightsInfoSiteProgressIndicatorQuery;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightsDetailCriteriaInput;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74575g;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import v42.FlightInfoSiteStepIndicator;
import v42.InterfaceC77259c;

/* compiled from: FlightInfoSiteStepperRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lu42/b;", "Lv42/c;", "Luz2/n;", "sharedUIRepo", "Ltz2/g;", "contextInputProvider", "<init>", "(Luz2/n;Ltz2/g;)V", "Lmd0/x21;", "input", "Law3/i;", "Luz2/d;", "Lv42/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/x21;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "b", "Ltz2/g;", "Lu42/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lu42/a;", "responseMapper", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u42.b */
/* loaded from: classes19.dex */
public final class C74767b implements InterfaceC77259c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74575g contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C74766a responseMapper;

    /* compiled from: FlightInfoSiteStepperRepositoryImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lv42/b;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.stepper.data.FlightInfoSiteStepperRepositoryImpl$invoke$2", m123675f = "FlightInfoSiteStepperRepositoryImpl.kt", m123676l = {ConnectionResult.API_DISABLED, Constants.MAX_NUMBER_OF_DAYS_SELECTED}, m123677m = "invokeSuspend")
    /* renamed from: u42.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends FlightInfoSiteStepIndicator>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f302323d;

        /* renamed from: e */
        public /* synthetic */ Object f302324e;

        /* renamed from: g */
        public final /* synthetic */ FlightsDetailCriteriaInput f302326g;

        /* compiled from: FlightInfoSiteStepperRepositoryImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: u42.b$a$a, reason: collision with other inner class name */
        public static final class C90169a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<FlightInfoSiteStepIndicator>> f302327d;

            /* renamed from: e */
            public final /* synthetic */ C74767b f302328e;

            /* JADX WARN: Multi-variable type inference failed */
            public C90169a(InterfaceC5606j<? super AbstractC76863d<FlightInfoSiteStepIndicator>> interfaceC5606j, C74767b c74767b) {
                this.f302327d = interfaceC5606j;
                this.f302328e = c74767b;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<FlightsInfoSiteProgressIndicatorQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f302327d.emit(this.f302328e.responseMapper.m235049d(abstractC76863d), continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightsDetailCriteriaInput flightsDetailCriteriaInput, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f302326g = flightsDetailCriteriaInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C74767b.this.new a(this.f302326g, continuation);
            aVar.f302324e = obj;
            return aVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<FlightInfoSiteStepIndicator>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0074, code lost:
        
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
                int r1 = r14.f302323d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r15)
                goto L77
            L12:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1a:
                java.lang.Object r1 = r14.f302324e
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r15)
                r11 = r14
                goto L5e
            L23:
                kotlin.ResultKt.m122984b(r15)
                java.lang.Object r15 = r14.f302324e
                r1 = r15
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                u42.b r15 = u42.C74767b.this
                uz2.n r4 = u42.C74767b.m235052d(r15)
                gq.a r5 = new gq.a
                u42.b r15 = u42.C74767b.this
                tz2.g r15 = u42.C74767b.m235050b(r15)
                md0.u40 r6 = r15.contextInput()
                ma.w0$b r15 = ma.AbstractC46506w0.INSTANCE
                md0.x21 r7 = r14.f302326g
                ma.w0$c r7 = r15.m146518b(r7)
                r9 = 4
                r10 = 0
                r8 = 0
                r5.<init>(r6, r7, r8, r9, r10)
                r14.f302324e = r1
                r14.f302323d = r3
                r6 = 0
                r7 = 0
                r9 = 0
                r10 = 0
                r12 = 62
                r13 = 0
                r11 = r14
                java.lang.Object r15 = uz2.InterfaceC76873n.a.m240799a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                if (r15 != r0) goto L5e
                goto L76
            L5e:
                aw3.i r15 = (aw3.InterfaceC5604i) r15
                aw3.i r14 = aw3.C5608k.m25686f(r15)
                u42.b$a$a r15 = new u42.b$a$a
                u42.b r3 = u42.C74767b.this
                r15.<init>(r1, r3)
                r1 = 0
                r11.f302324e = r1
                r11.f302323d = r2
                java.lang.Object r14 = r14.collect(r15, r11)
                if (r14 != r0) goto L77
            L76:
                return r0
            L77:
                kotlin.Unit r14 = kotlin.Unit.f159932a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: u42.C74767b.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends FlightInfoSiteStepIndicator>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<FlightInfoSiteStepIndicator>>) interfaceC5606j, continuation);
        }
    }

    public C74767b(@NotNull InterfaceC76873n sharedUIRepo, @NotNull InterfaceC74575g contextInputProvider) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInputProvider = contextInputProvider;
        this.responseMapper = new C74766a();
    }

    @Override // v42.InterfaceC77259c
    /* renamed from: a */
    public Object mo235053a(@NotNull FlightsDetailCriteriaInput flightsDetailCriteriaInput, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<FlightInfoSiteStepIndicator>>> continuation) {
        return C5608k.m25659J(new a(flightsDetailCriteriaInput, null));
    }
}
