package com.expedia.search.p140ui.startsearch;

import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearches;
import com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesSuccess;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.search.p141vo.StartSearchState;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import me.DealsEntryPointQuery;

/* compiled from: StartSearchViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\n\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesSuccess;", "searches", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "loadStatus", "", "pullRefreshing", "Lme/a$b;", "dealsEntry", "Lcom/expedia/search/vo/StartSearchState;", "<anonymous>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesSuccess;Lcom/expedia/bookings/platformfeatures/result/EGResult;ZLme/a$b;)Lcom/expedia/search/vo/StartSearchState;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.search.ui.startsearch.StartSearchViewModelImpl$state$1", m123675f = "StartSearchViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class StartSearchViewModelImpl$state$1 extends SuspendLambda implements Function5<SDUITripsRecentSearchesSuccess, EGResult<? extends SDUITripsRecentSearches>, Boolean, DealsEntryPointQuery.Data, Continuation<? super StartSearchState>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ StartSearchViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartSearchViewModelImpl$state$1(StartSearchViewModelImpl startSearchViewModelImpl, Continuation<? super StartSearchViewModelImpl$state$1> continuation) {
        super(5, continuation);
        this.this$0 = startSearchViewModelImpl;
    }

    public final Object invoke(SDUITripsRecentSearchesSuccess sDUITripsRecentSearchesSuccess, EGResult<? extends SDUITripsRecentSearches> eGResult, boolean z14, DealsEntryPointQuery.Data data, Continuation<? super StartSearchState> continuation) {
        StartSearchViewModelImpl$state$1 startSearchViewModelImpl$state$1 = new StartSearchViewModelImpl$state$1(this.this$0, continuation);
        startSearchViewModelImpl$state$1.L$0 = sDUITripsRecentSearchesSuccess;
        startSearchViewModelImpl$state$1.L$1 = eGResult;
        startSearchViewModelImpl$state$1.Z$0 = z14;
        startSearchViewModelImpl$state$1.L$2 = data;
        return startSearchViewModelImpl$state$1.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        return this.this$0.presenter.viewState(this.this$0.lobSelectorBlock, this.this$0.searchFormBlock, (SDUITripsRecentSearchesSuccess) this.L$0, (EGResult) this.L$1, this.Z$0, (DealsEntryPointQuery.Data) this.L$2);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Object invoke(SDUITripsRecentSearchesSuccess sDUITripsRecentSearchesSuccess, EGResult<? extends SDUITripsRecentSearches> eGResult, Boolean bool, DealsEntryPointQuery.Data data, Continuation<? super StartSearchState> continuation) {
        return invoke(sDUITripsRecentSearchesSuccess, eGResult, bool.booleanValue(), data, continuation);
    }
}
