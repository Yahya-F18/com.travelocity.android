package com.expedia.bookings.services.trips;

import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearches;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesSuccess;
import com.expedia.bookings.extensions.ApolloExtensionsKt;
import com.expedia.bookings.services.repo.EGOfflineDataSource;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import ma.C46469e;
import p703wg.RecentSearchesQuery;
import xv3.InterfaceC84103o0;

/* compiled from: RecentSearchRepo.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lkotlin/Result;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "<anonymous>", "(Lxv3/o0;)Lkotlin/Result;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.services.trips.RecentSearchRepoImpl$fetchRecentSearches$2", m123675f = "RecentSearchRepo.kt", m123676l = {31, 38}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class RecentSearchRepoImpl$fetchRecentSearches$2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Result<? extends SDUITripsRecentSearches>>, Object> {
    final /* synthetic */ String $expId;
    Object L$0;
    int label;
    final /* synthetic */ RecentSearchRepoImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentSearchRepoImpl$fetchRecentSearches$2(RecentSearchRepoImpl recentSearchRepoImpl, String str, Continuation<? super RecentSearchRepoImpl$fetchRecentSearches$2> continuation) {
        super(2, continuation);
        this.this$0 = recentSearchRepoImpl;
        this.$expId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecentSearchRepoImpl$fetchRecentSearches$2(this.this$0, this.$expId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM122974b;
        SDUITripsRecentSearches sDUITripsRecentSearches;
        SDUITripsRecentSearches sDUITripsRecentSearches2;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        try {
        } catch (Throwable th4) {
            Result.Companion companion = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(th4));
        }
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            RecentSearchNetworkDataSource recentSearchNetworkDataSource = this.this$0.networkDataSource;
            Unit unit = Unit.f159932a;
            this.label = 1;
            obj = recentSearchNetworkDataSource.fetch(unit, this);
            if (obj == objM68194g) {
            }
            return objM68194g;
        }
        if (i14 != 1) {
            if (i14 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sDUITripsRecentSearches2 = (SDUITripsRecentSearches) this.L$0;
            ResultKt.m122984b(obj);
            sDUITripsRecentSearches = sDUITripsRecentSearches2;
            objM122974b = Result.m122974b(sDUITripsRecentSearches);
            return Result.m122973a(objM122974b);
        }
        ResultKt.m122984b(obj);
        C46469e c46469e = (C46469e) obj;
        RecentSearchesQuery.Data data = (RecentSearchesQuery.Data) c46469e.data;
        if (data == null) {
            Result.Companion companion2 = Result.INSTANCE;
            objM122974b = Result.m122974b(ResultKt.m122983a(ApolloExtensionsKt.toIOException(c46469e.errors)));
            return Result.m122973a(objM122974b);
        }
        sDUITripsRecentSearches = (SDUITripsRecentSearches) this.this$0.parser.parse(data);
        if (sDUITripsRecentSearches instanceof SDUITripsRecentSearchesSuccess) {
            EGOfflineDataSource eGOfflineDataSource = this.this$0.offlineDataSource;
            String str = this.$expId;
            this.L$0 = sDUITripsRecentSearches;
            this.label = 2;
            if (eGOfflineDataSource.save(str, sDUITripsRecentSearches, this) != objM68194g) {
                sDUITripsRecentSearches2 = sDUITripsRecentSearches;
                sDUITripsRecentSearches = sDUITripsRecentSearches2;
            }
            return objM68194g;
        }
        objM122974b = Result.m122974b(sDUITripsRecentSearches);
        return Result.m122973a(objM122974b);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Result<? extends SDUITripsRecentSearches>> continuation) {
        return ((RecentSearchRepoImpl$fetchRecentSearches$2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
