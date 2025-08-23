package com.expedia.bookings.services.travelgraph;

import com.expedia.bookings.utils.Constants;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelGraphRepo.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.services.travelgraph.TravelGraphRepoImpl", m123675f = "TravelGraphRepo.kt", m123676l = {Constants.MAX_NUMBER_OF_DAYS_SELECTED}, m123677m = "loadUserHistory-gIAlu-s")
/* loaded from: classes5.dex */
public final class TravelGraphRepoImpl$loadUserHistory$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TravelGraphRepoImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TravelGraphRepoImpl$loadUserHistory$1(TravelGraphRepoImpl travelGraphRepoImpl, Continuation<? super TravelGraphRepoImpl$loadUserHistory$1> continuation) {
        super(continuation);
        this.this$0 = travelGraphRepoImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo279916loadUserHistorygIAlus = this.this$0.mo279916loadUserHistorygIAlus(null, this);
        return objMo279916loadUserHistorygIAlus == C23268a.m68194g() ? objMo279916loadUserHistorygIAlus : Result.m122973a(objMo279916loadUserHistorygIAlus);
    }
}
