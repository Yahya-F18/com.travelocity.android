package com.expedia.flights.flightsInfoSite.domain;

import aw3.InterfaceC5604i;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInputProvider;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteRepository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p649up.FlightsInfoSiteMessagingCardQuery;
import xv3.AbstractC84087k0;

/* compiled from: FlightsInfoSiteMessagingCardUseCase.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ \u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/domain/FlightsInfoSiteMessagingCardUseCase;", "Lcom/expedia/flights/flightsInfoSite/domain/UseCase;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInputProvider;", "Law3/i;", "Lup/b$f;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteRepository;", "flightsInfoSiteRepository", "Lxv3/k0;", "dispatcher", "<init>", "(Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteRepository;Lxv3/k0;)V", "input", "doWork", "(Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteQueryInputProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/flights/flightsInfoSite/data/FlightsInfoSiteRepository;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsInfoSiteMessagingCardUseCase extends UseCase<FlightsInfoSiteQueryInputProvider, InterfaceC5604i<? extends FlightsInfoSiteMessagingCardQuery.Data>> {
    public static final int $stable = 8;

    @NotNull
    private final FlightsInfoSiteRepository flightsInfoSiteRepository;

    /* compiled from: FlightsInfoSiteMessagingCardUseCase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteMessagingCardUseCase", m123675f = "FlightsInfoSiteMessagingCardUseCase.kt", m123676l = {20}, m123677m = "doWork")
    /* renamed from: com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteMessagingCardUseCase$doWork$1 */
    public static final class C144801 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C144801(Continuation<? super C144801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlightsInfoSiteMessagingCardUseCase.this.doWork2((FlightsInfoSiteQueryInputProvider) null, (Continuation<? super InterfaceC5604i<FlightsInfoSiteMessagingCardQuery.Data>>) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsInfoSiteMessagingCardUseCase(@NotNull FlightsInfoSiteRepository flightsInfoSiteRepository, @NotNull AbstractC84087k0 dispatcher) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(flightsInfoSiteRepository, "flightsInfoSiteRepository");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.flightsInfoSiteRepository = flightsInfoSiteRepository;
    }

    @Override // com.expedia.flights.flightsInfoSite.domain.UseCase
    public /* bridge */ /* synthetic */ Object doWork(FlightsInfoSiteQueryInputProvider flightsInfoSiteQueryInputProvider, Continuation<? super InterfaceC5604i<? extends FlightsInfoSiteMessagingCardQuery.Data>> continuation) {
        return doWork2(flightsInfoSiteQueryInputProvider, (Continuation<? super InterfaceC5604i<FlightsInfoSiteMessagingCardQuery.Data>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: doWork, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork2(@org.jetbrains.annotations.NotNull com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInputProvider r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<p649up.FlightsInfoSiteMessagingCardQuery.Data>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteMessagingCardUseCase.C144801
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteMessagingCardUseCase$doWork$1 r0 = (com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteMessagingCardUseCase.C144801) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteMessagingCardUseCase$doWork$1 r0 = new com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteMessagingCardUseCase$doWork$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r6)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteRepository r4 = r4.flightsInfoSiteRepository
            r0.label = r3
            java.lang.Object r6 = r4.fetchMessagingCardData(r5, r0)
            if (r6 != r1) goto L3f
            return r1
        L3f:
            ma.e r6 = (ma.C46469e) r6
            D extends ma.u0$a r4 = r6.data
            aw3.i r4 = aw3.C5608k.m25661L(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.domain.FlightsInfoSiteMessagingCardUseCase.doWork2(com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteQueryInputProvider, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
