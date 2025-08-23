package com.expedia.flights.fdo.domain;

import aw3.InterfaceC5604i;
import com.expedia.flights.flightsInfoSite.domain.UseCase;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import r32.AbstractC63616a;
import xv3.AbstractC84087k0;

/* compiled from: FlightDetailSideSheetUseCase.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0097@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/flights/fdo/domain/FlightDetailSideSheetUseCase;", "Lcom/expedia/flights/flightsInfoSite/domain/UseCase;", "Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;", "Law3/i;", "Lr32/a;", "Lcom/expedia/flights/fdo/domain/FlightDetailSideSheetRepository;", "flightDetailSideSheetRepository", "Lxv3/k0;", "dispatcher", "<init>", "(Lcom/expedia/flights/fdo/domain/FlightDetailSideSheetRepository;Lxv3/k0;)V", "input", "doWork", "(Lcom/expedia/flights/fdo/domain/FlightsDetailSearchParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/flights/fdo/domain/FlightDetailSideSheetRepository;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightDetailSideSheetUseCase extends UseCase<FlightsDetailSearchParams, InterfaceC5604i<? extends AbstractC63616a>> {
    public static final int $stable = 8;

    @NotNull
    private final FlightDetailSideSheetRepository flightDetailSideSheetRepository;

    /* compiled from: FlightDetailSideSheetUseCase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase", m123675f = "FlightDetailSideSheetUseCase.kt", m123676l = {22}, m123677m = "doWork")
    /* renamed from: com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase$doWork$1 */
    public static final class C144631 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C144631(Continuation<? super C144631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlightDetailSideSheetUseCase.this.doWork((FlightsDetailSearchParams) null, (Continuation<? super InterfaceC5604i<? extends AbstractC63616a>>) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightDetailSideSheetUseCase(@NotNull FlightDetailSideSheetRepository flightDetailSideSheetRepository, @NotNull AbstractC84087k0 dispatcher) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(flightDetailSideSheetRepository, "flightDetailSideSheetRepository");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.flightDetailSideSheetRepository = flightDetailSideSheetRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.flights.flightsInfoSite.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork(@org.jetbrains.annotations.NotNull final com.expedia.flights.fdo.domain.FlightsDetailSearchParams r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends r32.AbstractC63616a>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase.C144631
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase$doWork$1 r0 = (com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase.C144631) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase$doWork$1 r0 = new com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase$doWork$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r4 = r0.L$1
            r5 = r4
            com.expedia.flights.fdo.domain.FlightsDetailSearchParams r5 = (com.expedia.flights.fdo.domain.FlightsDetailSearchParams) r5
            java.lang.Object r4 = r0.L$0
            com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase r4 = (com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase) r4
            kotlin.ResultKt.m122984b(r6)
            goto L4c
        L32:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3a:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.flights.fdo.domain.FlightDetailSideSheetRepository r6 = r4.flightDetailSideSheetRepository
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r6.fetchDetails(r5, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            aw3.i r6 = (aw3.InterfaceC5604i) r6
            com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase$doWork$$inlined$map$1 r0 = new com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase$doWork$$inlined$map$1
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.fdo.domain.FlightDetailSideSheetUseCase.doWork(com.expedia.flights.fdo.domain.FlightsDetailSearchParams, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
