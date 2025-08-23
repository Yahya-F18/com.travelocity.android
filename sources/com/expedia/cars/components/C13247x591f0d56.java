package com.expedia.cars.components;

import com.expedia.cars.search.CarSearchResultsEvent;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import tl.CarRecommendation;
import xv3.InterfaceC84103o0;

/* compiled from: ZeroOrRecommendedListComponent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.cars.components.ZeroOrRecommendedListComponentKt$ZeroOrLimitedRecommendedListComponent$1$2$1$1$1$1", m123675f = "ZeroOrRecommendedListComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* renamed from: com.expedia.cars.components.ZeroOrRecommendedListComponentKt$ZeroOrLimitedRecommendedListComponent$1$2$1$1$1$1 */
/* loaded from: classes5.dex */
public final class C13247x591f0d56 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<CarSearchResultsEvent, Unit> $action;
    final /* synthetic */ CarRecommendation $this_apply;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C13247x591f0d56(CarRecommendation carRecommendation, Function1<? super CarSearchResultsEvent, Unit> function1, Continuation<? super C13247x591f0d56> continuation) {
        super(2, continuation);
        this.$this_apply = carRecommendation;
        this.$action = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13247x591f0d56(this.$this_apply, this.$action, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        List<CarRecommendation.Analytic> listM230477a = this.$this_apply.m230477a();
        if (listM230477a != null) {
            List<CarRecommendation.Analytic> list = listM230477a;
            Function1<CarSearchResultsEvent, Unit> function1 = this.$action;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                function1.invoke(new CarSearchResultsEvent.SendAnalytics(((CarRecommendation.Analytic) it.next()).getCarAnalytics()));
                arrayList.add(Unit.f159932a);
            }
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((C13247x591f0d56) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
