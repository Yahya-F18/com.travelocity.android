package com.expedia.bookings.services.searchform;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormRepo.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.bookings.services.searchform.SearchFormRepoImpl", m123675f = "SearchFormRepo.kt", m123676l = {22}, m123677m = "lodgingSearchForm-IoAF18A")
/* loaded from: classes5.dex */
public final class SearchFormRepoImpl$lodgingSearchForm$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SearchFormRepoImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFormRepoImpl$lodgingSearchForm$1(SearchFormRepoImpl searchFormRepoImpl, Continuation<? super SearchFormRepoImpl$lodgingSearchForm$1> continuation) {
        super(continuation);
        this.this$0 = searchFormRepoImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo279915lodgingSearchFormIoAF18A = this.this$0.mo279915lodgingSearchFormIoAF18A(this);
        return objMo279915lodgingSearchFormIoAF18A == C23268a.m68194g() ? objMo279915lodgingSearchFormIoAF18A : Result.m122973a(objMo279915lodgingSearchFormIoAF18A);
    }
}
