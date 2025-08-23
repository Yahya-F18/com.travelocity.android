package com.expedia.cars.sortAndFilter;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import nr2.C55921b;
import qz0.EnumC63456e;
import tz2.C74592x;
import xv3.InterfaceC84103o0;

/* compiled from: SortAndFilterScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.cars.sortAndFilter.SortAndFilterScreenKt$SortAndFilterScreen$2$1", m123675f = "SortAndFilterScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class SortAndFilterScreenKt$SortAndFilterScreen$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ CarsSortAndFilterSharedUIViewModel $sharedUIViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SortAndFilterScreenKt$SortAndFilterScreen$2$1(CarsSortAndFilterSharedUIViewModel carsSortAndFilterSharedUIViewModel, Continuation<? super SortAndFilterScreenKt$SortAndFilterScreen$2$1> continuation) {
        super(2, continuation);
        this.$sharedUIViewModel = carsSortAndFilterSharedUIViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SortAndFilterScreenKt$SortAndFilterScreen$2$1(this.$sharedUIViewModel, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        this.$sharedUIViewModel.trackFilterPageLoad();
        C55921b.m174486c(C74592x.m234673a(this.$sharedUIViewModel.getTrackingProvider()), EnumC63456e.f253217f, null, 2, null);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((SortAndFilterScreenKt$SortAndFilterScreen$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
