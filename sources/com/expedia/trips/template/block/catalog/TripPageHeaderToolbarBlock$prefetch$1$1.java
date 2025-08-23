package com.expedia.trips.template.block.catalog;

import a03.InterfaceC0087n;
import cc0.SharedUIAndroid_TripsPageToolbarQuery;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: TripPageHeaderToolbarBlock.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.template.block.catalog.TripPageHeaderToolbarBlock$prefetch$1$1", m123675f = "TripPageHeaderToolbarBlock.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class TripPageHeaderToolbarBlock$prefetch$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ SharedUIAndroid_TripsPageToolbarQuery $query;
    final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripsPageToolbarQuery.Data> $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripPageHeaderToolbarBlock$prefetch$1$1(InterfaceC0087n<SharedUIAndroid_TripsPageToolbarQuery.Data> interfaceC0087n, SharedUIAndroid_TripsPageToolbarQuery sharedUIAndroid_TripsPageToolbarQuery, Continuation<? super TripPageHeaderToolbarBlock$prefetch$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = interfaceC0087n;
        this.$query = sharedUIAndroid_TripsPageToolbarQuery;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TripPageHeaderToolbarBlock$prefetch$1$1(this.$viewModel, this.$query, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        this.$viewModel.mo241L2(this.$query, TripPageHeaderToolbarBlock.cacheStrategy, TripPageHeaderToolbarBlock.fetchStrategy, true);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((TripPageHeaderToolbarBlock$prefetch$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
