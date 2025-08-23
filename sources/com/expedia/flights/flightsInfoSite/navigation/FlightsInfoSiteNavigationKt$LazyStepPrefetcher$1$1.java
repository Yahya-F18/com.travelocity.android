package com.expedia.flights.flightsInfoSite.navigation;

import androidx.view.AbstractC4086d1;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsInfoSiteNavigation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.navigation.FlightsInfoSiteNavigationKt$LazyStepPrefetcher$1$1", m123675f = "FlightsInfoSiteNavigation.kt", m123676l = {259}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class FlightsInfoSiteNavigationKt$LazyStepPrefetcher$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<T, Continuation<? super Unit>, Object> $initialize;

    /* JADX INFO: Incorrect field signature: TT; */
    final /* synthetic */ AbstractC4086d1 $stepViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Incorrect types in method signature: (Lkotlin/jvm/functions/Function2<-TT;-Lkotlin/coroutines/Continuation<-Lkotlin/Unit;>;+Ljava/lang/Object;>;TT;Lkotlin/coroutines/Continuation<-Lcom/expedia/flights/flightsInfoSite/navigation/FlightsInfoSiteNavigationKt$LazyStepPrefetcher$1$1;>;)V */
    public FlightsInfoSiteNavigationKt$LazyStepPrefetcher$1$1(Function2 function2, AbstractC4086d1 abstractC4086d1, Continuation continuation) {
        super(2, continuation);
        this.$initialize = function2;
        this.$stepViewModel = abstractC4086d1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlightsInfoSiteNavigationKt$LazyStepPrefetcher$1$1(this.$initialize, this.$stepViewModel, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            Function2<T, Continuation<? super Unit>, Object> function2 = this.$initialize;
            AbstractC4086d1 abstractC4086d1 = this.$stepViewModel;
            this.label = 1;
            if (function2.invoke(abstractC4086d1, this) == objM68194g) {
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
        return ((FlightsInfoSiteNavigationKt$LazyStepPrefetcher$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
