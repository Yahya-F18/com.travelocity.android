package com.expedia.bookings.services.travelgraph;

import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;

/* compiled from: TravelGraphRepo.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ$\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/services/travelgraph/TravelGraphRepoImpl;", "Lcom/expedia/bookings/services/travelgraph/TravelGraphRepo;", "Lcom/expedia/bookings/services/travelgraph/TravelGraphApi;", "remoteDataSource", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posProvider", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "duaidProvider", "Lxv3/k0;", "dispatcher", "<init>", "(Lcom/expedia/bookings/services/travelgraph/TravelGraphApi;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lxv3/k0;)V", "", "Lcom/expedia/bookings/services/travelgraph/TravelGraphLOBFilters;", "lobFilters", "Lkotlin/Result;", "Lcom/expedia/bookings/data/travelgraph/TravelGraphUserHistoryResponse;", "loadUserHistory-gIAlu-s", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadUserHistory", "Lcom/expedia/bookings/services/travelgraph/TravelGraphApi;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lxv3/k0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TravelGraphRepoImpl implements TravelGraphRepo {

    @NotNull
    private final AbstractC84087k0 dispatcher;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    @NotNull
    private final IPOSInfoProvider posProvider;

    @NotNull
    private final TravelGraphApi remoteDataSource;

    @NotNull
    private final UserState userState;

    public TravelGraphRepoImpl(@NotNull TravelGraphApi remoteDataSource, @NotNull IPOSInfoProvider posProvider, @NotNull UserState userState, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(posProvider, "posProvider");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.remoteDataSource = remoteDataSource;
        this.posProvider = posProvider;
        this.userState = userState;
        this.duaidProvider = duaidProvider;
        this.dispatcher = dispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.services.travelgraph.TravelGraphRepo
    /* renamed from: loadUserHistory-gIAlu-s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279916loadUserHistorygIAlus(@org.jetbrains.annotations.NotNull java.util.List<? extends com.expedia.bookings.services.travelgraph.TravelGraphLOBFilters> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<com.expedia.bookings.data.travelgraph.TravelGraphUserHistoryResponse>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.services.travelgraph.TravelGraphRepoImpl$loadUserHistory$1
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.services.travelgraph.TravelGraphRepoImpl$loadUserHistory$1 r0 = (com.expedia.bookings.services.travelgraph.TravelGraphRepoImpl$loadUserHistory$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.services.travelgraph.TravelGraphRepoImpl$loadUserHistory$1 r0 = new com.expedia.bookings.services.travelgraph.TravelGraphRepoImpl$loadUserHistory$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r7)
            goto L45
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.m122984b(r7)
            xv3.k0 r7 = r5.dispatcher
            com.expedia.bookings.services.travelgraph.TravelGraphRepoImpl$loadUserHistory$2 r2 = new com.expedia.bookings.services.travelgraph.TravelGraphRepoImpl$loadUserHistory$2
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.label = r3
            java.lang.Object r7 = xv3.C84078i.m264606g(r7, r2, r0)
            if (r7 != r1) goto L45
            return r1
        L45:
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r5 = r7.getValue()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.travelgraph.TravelGraphRepoImpl.mo279916loadUserHistorygIAlus(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
