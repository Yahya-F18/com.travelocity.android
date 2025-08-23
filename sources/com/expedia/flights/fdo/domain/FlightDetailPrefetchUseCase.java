package com.expedia.flights.fdo.domain;

import com.expedia.flights.flightsInfoSite.domain.UseCase;
import du3.C23268a;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p32.FlightsSelectedJourneySection;
import q32.AbstractC61916c;
import xv3.AbstractC84087k0;

/* compiled from: FlightDetailPrefetchUseCase.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002*\u0012\u0004\u0012\u00020\u0002\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00060\u0001B\u001b\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ4\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\r\u001a\u00020\u0002H\u0097@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/flights/fdo/domain/FlightDetailPrefetchUseCase;", "Lcom/expedia/flights/flightsInfoSite/domain/UseCase;", "Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;", "Ljava/util/HashMap;", "", "Lp32/q;", "Lkotlin/collections/HashMap;", "Lcom/expedia/flights/fdo/domain/FlightDetailSideSheetRepository;", "flightDetailSideSheetRepository", "Lxv3/k0;", "dispatcher", "<init>", "(Lcom/expedia/flights/fdo/domain/FlightDetailSideSheetRepository;Lxv3/k0;)V", "input", "doWork", "(Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/flights/fdo/domain/FlightDetailSideSheetRepository;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightDetailPrefetchUseCase extends UseCase<FlightsDetailSearchParams, HashMap<String, FlightsSelectedJourneySection>> {
    public static final int $stable = 8;

    @NotNull
    private final FlightDetailSideSheetRepository flightDetailSideSheetRepository;

    /* compiled from: FlightDetailPrefetchUseCase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase", m123675f = "FlightDetailPrefetchUseCase.kt", m123676l = {21, 22}, m123677m = "doWork")
    /* renamed from: com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase$doWork$1 */
    public static final class C144601 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C144601(Continuation<? super C144601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlightDetailPrefetchUseCase.this.doWork((FlightsDetailSearchParams) null, (Continuation<? super HashMap<String, FlightsSelectedJourneySection>>) this);
        }
    }

    /* compiled from: FlightDetailPrefetchUseCase.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lq32/c;", "result", "", "<anonymous>", "(Lq32/c;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase$doWork$2", m123675f = "FlightDetailPrefetchUseCase.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase$doWork$2 */
    public static final class C144612 extends SuspendLambda implements Function2<AbstractC61916c, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public C144612(Continuation<? super C144612> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C144612 c144612 = new C144612(continuation);
            c144612.L$0 = obj;
            return c144612;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Boxing.m123669a(((AbstractC61916c) this.L$0) instanceof AbstractC61916c.FlightsJourneyDetailsModel);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AbstractC61916c abstractC61916c, Continuation<? super Boolean> continuation) {
            return ((C144612) create(abstractC61916c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightDetailPrefetchUseCase(@NotNull FlightDetailSideSheetRepository flightDetailSideSheetRepository, @NotNull AbstractC84087k0 dispatcher) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(flightDetailSideSheetRepository, "flightDetailSideSheetRepository");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.flightDetailSideSheetRepository = flightDetailSideSheetRepository;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (r7 == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.flights.flightsInfoSite.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork(@org.jetbrains.annotations.NotNull com.expedia.flights.fdo.domain.FlightsDetailSearchParams r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.HashMap<java.lang.String, p32.FlightsSelectedJourneySection>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase.C144601
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase$doWork$1 r0 = (com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase.C144601) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase$doWork$1 r0 = new com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase$doWork$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$0
            com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase r5 = (com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase) r5
            kotlin.ResultKt.m122984b(r7)
            goto L63
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            java.lang.Object r5 = r0.L$0
            com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase r5 = (com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase) r5
            kotlin.ResultKt.m122984b(r7)
            goto L50
        L40:
            kotlin.ResultKt.m122984b(r7)
            com.expedia.flights.fdo.domain.FlightDetailSideSheetRepository r7 = r5.flightDetailSideSheetRepository
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r7 = r7.fetchDetails(r6, r0)
            if (r7 != r1) goto L50
            goto L62
        L50:
            aw3.i r7 = (aw3.InterfaceC5604i) r7
            com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase$doWork$2 r6 = new com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase$doWork$2
            r2 = 0
            r6.<init>(r2)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r7 = aw3.C5608k.m25656G(r7, r6, r0)
            if (r7 != r1) goto L63
        L62:
            return r1
        L63:
            q32.c r7 = (q32.AbstractC61916c) r7
            if (r7 == 0) goto L70
            q32.c$d r7 = (q32.AbstractC61916c.FlightsJourneyDetailsModel) r7
            java.util.HashMap r5 = r7.m193151a()
            if (r5 == 0) goto L70
            return r5
        L70:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.fdo.domain.FlightDetailPrefetchUseCase.doWork(com.expedia.flights.fdo.domain.FlightsDetailSearchParams, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
