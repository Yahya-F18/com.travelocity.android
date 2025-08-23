package com.expedia.cars.search;

import com.expedia.bookings.utils.InvokeStatus;
import com.expedia.cars.search.CarSearchResultsViewModelImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p579rl.CarsSearchResultsQuery;

/* compiled from: CarSearchResultsViewModelImpl.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$1$1", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {318}, m123677m = "emit")
/* loaded from: classes5.dex */
public final class CarSearchResultsViewModelImpl$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CarSearchResultsViewModelImpl.C139291.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CarSearchResultsViewModelImpl$1$1$emit$1(CarSearchResultsViewModelImpl.C139291.AnonymousClass1<? super T> anonymousClass1, Continuation<? super CarSearchResultsViewModelImpl$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((InvokeStatus<CarsSearchResultsQuery.Data>) null, (Continuation<? super Unit>) this);
    }
}
