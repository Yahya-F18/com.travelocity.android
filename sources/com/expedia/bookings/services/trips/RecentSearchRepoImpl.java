package com.expedia.bookings.services.trips;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearches;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesSuccess;
import com.expedia.bookings.services.repo.EGOfflineDataSource;
import com.expedia.bookings.services.repo.GraphDataParser;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p703wg.RecentSearchesQuery;

/* compiled from: RecentSearchRepo.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R$\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/services/trips/RecentSearchRepoImpl;", "Lcom/expedia/bookings/services/trips/RecentSearchRepo;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lcom/expedia/bookings/services/trips/RecentSearchNetworkDataSource;", "networkDataSource", "Lcom/expedia/bookings/services/repo/EGOfflineDataSource;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesSuccess;", "offlineDataSource", "Lcom/expedia/bookings/services/repo/GraphDataParser;", "Lwg/w$b;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "parser", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/expedia/bookings/services/trips/RecentSearchNetworkDataSource;Lcom/expedia/bookings/services/repo/EGOfflineDataSource;Lcom/expedia/bookings/services/repo/GraphDataParser;)V", "expId", "Lkotlin/Result;", "fetchRecentSearches-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchRecentSearches", "Law3/i;", "streamRecentSearches", "(Ljava/lang/String;)Law3/i;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/expedia/bookings/services/trips/RecentSearchNetworkDataSource;", "Lcom/expedia/bookings/services/repo/EGOfflineDataSource;", "Lcom/expedia/bookings/services/repo/GraphDataParser;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class RecentSearchRepoImpl implements RecentSearchRepo {

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private final RecentSearchNetworkDataSource networkDataSource;

    @NotNull
    private final EGOfflineDataSource<String, SDUITripsRecentSearchesSuccess> offlineDataSource;

    @NotNull
    private final GraphDataParser<RecentSearchesQuery.Data, SDUITripsRecentSearches> parser;

    public RecentSearchRepoImpl(@NotNull CoroutineContext coroutineContext, @NotNull RecentSearchNetworkDataSource networkDataSource, @NotNull EGOfflineDataSource<String, SDUITripsRecentSearchesSuccess> offlineDataSource, @NotNull GraphDataParser<RecentSearchesQuery.Data, SDUITripsRecentSearches> parser) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        Intrinsics.checkNotNullParameter(offlineDataSource, "offlineDataSource");
        Intrinsics.checkNotNullParameter(parser, "parser");
        this.coroutineContext = coroutineContext;
        this.networkDataSource = networkDataSource;
        this.offlineDataSource = offlineDataSource;
        this.parser = parser;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.expedia.bookings.services.trips.RecentSearchRepo
    /* renamed from: fetchRecentSearches-gIAlu-s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279917fetchRecentSearchesgIAlus(java.lang.String r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Result<? extends com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearches>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.expedia.bookings.services.trips.RecentSearchRepoImpl$fetchRecentSearches$1
            if (r0 == 0) goto L13
            r0 = r7
            com.expedia.bookings.services.trips.RecentSearchRepoImpl$fetchRecentSearches$1 r0 = (com.expedia.bookings.services.trips.RecentSearchRepoImpl$fetchRecentSearches$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.services.trips.RecentSearchRepoImpl$fetchRecentSearches$1 r0 = new com.expedia.bookings.services.trips.RecentSearchRepoImpl$fetchRecentSearches$1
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
            kotlin.coroutines.CoroutineContext r7 = r5.coroutineContext
            com.expedia.bookings.services.trips.RecentSearchRepoImpl$fetchRecentSearches$2 r2 = new com.expedia.bookings.services.trips.RecentSearchRepoImpl$fetchRecentSearches$2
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
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.trips.RecentSearchRepoImpl.mo279917fetchRecentSearchesgIAlus(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.expedia.bookings.services.trips.RecentSearchRepo
    @NotNull
    public InterfaceC5604i<SDUITripsRecentSearchesSuccess> streamRecentSearches(String expId) {
        return C5608k.m25707t(this.offlineDataSource.load(expId));
    }
}
