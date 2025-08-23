package com.expedia.flights.results.recyclerView.viewHolders;

import com.expedia.flights.results.sponsoredContent.SponsoredContentActionHandler;
import du3.C23268a;
import js2.AbstractC37958f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsResultsListingViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsListingViewHolder$SetFULComponent$1$1$2$1$1", m123675f = "FlightsResultsListingViewHolder.kt", m123676l = {611}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class FlightsResultsListingViewHolder$SetFULComponent$1$1$2$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AbstractC37958f $action;
    final /* synthetic */ SponsoredContentActionHandler $sponsoredContentActionHandler;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsResultsListingViewHolder$SetFULComponent$1$1$2$1$1(SponsoredContentActionHandler sponsoredContentActionHandler, AbstractC37958f abstractC37958f, Continuation<? super FlightsResultsListingViewHolder$SetFULComponent$1$1$2$1$1> continuation) {
        super(2, continuation);
        this.$sponsoredContentActionHandler = sponsoredContentActionHandler;
        this.$action = abstractC37958f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlightsResultsListingViewHolder$SetFULComponent$1$1$2$1$1(this.$sponsoredContentActionHandler, this.$action, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            SponsoredContentActionHandler sponsoredContentActionHandler = this.$sponsoredContentActionHandler;
            AbstractC37958f abstractC37958f = this.$action;
            this.label = 1;
            if (sponsoredContentActionHandler.handleSponsoredContentAction(abstractC37958f, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((FlightsResultsListingViewHolder$SetFULComponent$1$1$2$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
