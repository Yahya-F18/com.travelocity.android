package com.expedia.bookings.services.trips;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecentSearchRepo.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.services.trips.RecentSearchRepoImpl", m123675f = "RecentSearchRepo.kt", m123676l = {29}, m123677m = "fetchRecentSearches-gIAlu-s")
/* loaded from: classes5.dex */
public final class RecentSearchRepoImpl$fetchRecentSearches$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecentSearchRepoImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentSearchRepoImpl$fetchRecentSearches$1(RecentSearchRepoImpl recentSearchRepoImpl, Continuation<? super RecentSearchRepoImpl$fetchRecentSearches$1> continuation) {
        super(continuation);
        this.this$0 = recentSearchRepoImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo279917fetchRecentSearchesgIAlus = this.this$0.mo279917fetchRecentSearchesgIAlus(null, this);
        return objMo279917fetchRecentSearchesgIAlus == C23268a.m68194g() ? objMo279917fetchRecentSearchesgIAlus : Result.m122973a(objMo279917fetchRecentSearchesgIAlus);
    }
}
