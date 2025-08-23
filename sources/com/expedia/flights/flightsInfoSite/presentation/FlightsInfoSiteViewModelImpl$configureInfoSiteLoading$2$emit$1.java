package com.expedia.flights.flightsInfoSite.presentation;

import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteLoadingData;
import com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FlightsInfoSiteViewModelImpl.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$2", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {589, 595}, m123677m = "emit")
/* loaded from: classes5.dex */
public final class FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$2$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlightsInfoSiteViewModelImpl.C145082<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$2$emit$1(FlightsInfoSiteViewModelImpl.C145082<? super T> c145082, Continuation<? super FlightsInfoSiteViewModelImpl$configureInfoSiteLoading$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = c145082;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((FlightsInfoSiteLoadingData) null, (Continuation<? super Unit>) this);
    }
}
