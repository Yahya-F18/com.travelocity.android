package com.expedia.cars.search;

import com.expedia.cars.search.CarSearchResultsViewModelImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import uz2.AbstractC76863d;
import x20.BrandResultsListingCarsAdQuery;

/* compiled from: CarSearchResultsViewModelImpl.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.cars.search.CarSearchResultsViewModelImpl$fetchCarsBRLData$2$1", m123675f = "CarSearchResultsViewModelImpl.kt", m123676l = {391, 425, 435}, m123677m = "emit")
/* loaded from: classes5.dex */
public final class CarSearchResultsViewModelImpl$fetchCarsBRLData$2$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CarSearchResultsViewModelImpl.C139322.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CarSearchResultsViewModelImpl$fetchCarsBRLData$2$1$emit$1(CarSearchResultsViewModelImpl.C139322.AnonymousClass1<? super T> anonymousClass1, Continuation<? super CarSearchResultsViewModelImpl$fetchCarsBRLData$2$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((AbstractC76863d<BrandResultsListingCarsAdQuery.Data>) null, (Continuation<? super Unit>) this);
    }
}
