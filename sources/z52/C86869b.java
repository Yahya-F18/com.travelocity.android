package z52;

import a62.InterfaceC0303h;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.account.presenter.Presenter;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import h62.FlightListingsQueryInputs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p584rr.FlightListingsLoadingQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import uz2.InterfaceC76873n;
import wz2.EnumC81214a;

/* compiled from: FlightListingsLoadingRepoImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lz52/b;", "La62/h;", "Luz2/n;", "sharedUIRepo", "<init>", "(Luz2/n;)V", "Lh62/c;", "queryInputs", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Law3/i;", "Luz2/d;", "Lrr/b$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lh62/c;Lwz2/a;Luz2/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z52.b */
/* loaded from: classes19.dex */
public final class C86869b implements InterfaceC0303h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* compiled from: FlightListingsLoadingRepoImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lrr/b$b;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.search.data.repo.FlightListingsLoadingRepoImpl$getData$2", m123675f = "FlightListingsLoadingRepoImpl.kt", m123676l = {24, Presenter.FLAG_SKIP_ANIMATION_TIME, 38}, m123677m = "invokeSuspend")
    /* renamed from: z52.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends FlightListingsLoadingQuery.Data>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358639d;

        /* renamed from: e */
        public /* synthetic */ Object f358640e;

        /* renamed from: f */
        public final /* synthetic */ FlightListingsQueryInputs f358641f;

        /* renamed from: g */
        public final /* synthetic */ C86869b f358642g;

        /* renamed from: h */
        public final /* synthetic */ EnumC81214a f358643h;

        /* renamed from: i */
        public final /* synthetic */ EnumC76865f f358644i;

        /* compiled from: FlightListingsLoadingRepoImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: z52.b$a$a, reason: collision with other inner class name */
        public static final class C90357a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<AbstractC76863d<FlightListingsLoadingQuery.Data>> f358645d;

            /* JADX WARN: Multi-variable type inference failed */
            public C90357a(InterfaceC5606j<? super AbstractC76863d<FlightListingsLoadingQuery.Data>> interfaceC5606j) {
                this.f358645d = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<FlightListingsLoadingQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f358645d.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightListingsQueryInputs flightListingsQueryInputs, C86869b c86869b, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f358641f = flightListingsQueryInputs;
            this.f358642g = c86869b;
            this.f358643h = enumC81214a;
            this.f358644i = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f358641f, this.f358642g, this.f358643h, this.f358644i, continuation);
            aVar.f358640e = obj;
            return aVar;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<FlightListingsLoadingQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00b0, code lost:
        
            if (r0.collect(r1, r25) != r10) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            /*
                r25 = this;
                r7 = r25
                java.lang.Object r10 = du3.C23268a.m68194g()
                int r0 = r7.f358639d
                r11 = 3
                r1 = 1
                r2 = 2
                r12 = 0
                if (r0 == 0) goto L35
                if (r0 == r1) goto L2c
                if (r0 == r2) goto L21
                if (r0 != r11) goto L19
                kotlin.ResultKt.m122984b(r26)
                goto Lb3
            L19:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L21:
                java.lang.Object r0 = r7.f358640e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r26)
                r13 = r0
                r0 = r26
                goto L9d
            L2c:
                java.lang.Object r0 = r7.f358640e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                kotlin.ResultKt.m122984b(r26)
            L33:
                r13 = r0
                goto L4c
            L35:
                kotlin.ResultKt.m122984b(r26)
                java.lang.Object r0 = r7.f358640e
                aw3.j r0 = (aw3.InterfaceC5606j) r0
                uz2.d$b r3 = new uz2.d$b
                r3.<init>(r12, r12, r2, r12)
                r7.f358640e = r0
                r7.f358639d = r1
                java.lang.Object r1 = r0.emit(r3, r7)
                if (r1 != r10) goto L33
                goto Lb2
            L4c:
                d62.a$a r14 = d62.C21290a.INSTANCE
                h62.c r0 = r7.f358641f
                md0.u40 r15 = r0.getContextInput()
                h62.c r0 = r7.f358641f
                java.util.List r16 = r0.m93612f()
                h62.c r0 = r7.f358641f
                java.util.List r17 = r0.m93617k()
                h62.c r0 = r7.f358641f
                md0.db3 r18 = r0.getShoppingContext()
                h62.c r0 = r7.f358641f
                md0.o91 r19 = r0.getFlightsSearchContext()
                h62.c r0 = r7.f358641f
                md0.hq1 r20 = r0.getInsuranceCriteria()
                h62.c r0 = r7.f358641f
                md0.ge3 r21 = r0.getShoppingSearchCriteria()
                r23 = 128(0x80, float:1.794E-43)
                r24 = 0
                r22 = 0
                rr.b r1 = d62.C21290a.Companion.m62522c(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                z52.b r0 = r7.f358642g
                uz2.n r0 = z52.C86869b.m272623b(r0)
                wz2.a r3 = r7.f358643h
                uz2.f r4 = r7.f358644i
                r7.f358640e = r13
                r7.f358639d = r2
                r2 = 0
                r5 = 0
                r6 = 0
                r8 = 50
                r9 = 0
                java.lang.Object r0 = uz2.InterfaceC76873n.a.m240799a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                if (r0 != r10) goto L9d
                goto Lb2
            L9d:
                aw3.i r0 = (aw3.InterfaceC5604i) r0
                aw3.i r0 = aw3.C5608k.m25686f(r0)
                z52.b$a$a r1 = new z52.b$a$a
                r1.<init>(r13)
                r7.f358640e = r12
                r7.f358639d = r11
                java.lang.Object r0 = r0.collect(r1, r7)
                if (r0 != r10) goto Lb3
            Lb2:
                return r10
            Lb3:
                kotlin.Unit r0 = kotlin.Unit.f159932a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: z52.C86869b.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends FlightListingsLoadingQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<FlightListingsLoadingQuery.Data>>) interfaceC5606j, continuation);
        }
    }

    public C86869b(@NotNull InterfaceC76873n sharedUIRepo) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        this.sharedUIRepo = sharedUIRepo;
    }

    @Override // a62.InterfaceC0303h
    /* renamed from: a */
    public Object mo872a(@NotNull FlightListingsQueryInputs flightListingsQueryInputs, @NotNull EnumC81214a enumC81214a, @NotNull EnumC76865f enumC76865f, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<FlightListingsLoadingQuery.Data>>> continuation) {
        return C5608k.m25659J(new a(flightListingsQueryInputs, this, enumC81214a, enumC76865f, null));
    }
}
