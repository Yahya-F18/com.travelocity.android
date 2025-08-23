package com.expedia.flights.flightsInfoSite.presentation;

import com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p649up.FlightsInfoSiteMessagingCardQuery;

/* compiled from: FlightsInfoSiteViewModelImpl.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureFlightsInfoSiteMessagingCard$2", m123675f = "FlightsInfoSiteViewModelImpl.kt", m123676l = {612, 619, 623, 627}, m123677m = "emit")
/* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModelImpl$configureFlightsInfoSiteMessagingCard$2$emit$1 */
/* loaded from: classes5.dex */
public final class C14506x9f736aec extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlightsInfoSiteViewModelImpl.C145052<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C14506x9f736aec(FlightsInfoSiteViewModelImpl.C145052<? super T> c145052, Continuation<? super C14506x9f736aec> continuation) {
        super(continuation);
        this.this$0 = c145052;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((FlightsInfoSiteMessagingCardQuery.Data) null, (Continuation<? super Unit>) this);
    }
}
