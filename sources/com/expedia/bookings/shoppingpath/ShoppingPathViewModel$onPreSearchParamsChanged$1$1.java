package com.expedia.bookings.shoppingpath;

import aw3.InterfaceC5595d0;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.shoppingpath.ShoppingPathActivityEvents;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import md0.PropertySearchCriteriaInput;
import xv3.InterfaceC84103o0;

/* compiled from: ShoppingPathViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.shoppingpath.ShoppingPathViewModel$onPreSearchParamsChanged$1$1", m123675f = "ShoppingPathViewModel.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class ShoppingPathViewModel$onPreSearchParamsChanged$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ PropertySearchCriteriaInput $it;
    int label;
    final /* synthetic */ ShoppingPathViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingPathViewModel$onPreSearchParamsChanged$1$1(ShoppingPathViewModel shoppingPathViewModel, PropertySearchCriteriaInput propertySearchCriteriaInput, Continuation<? super ShoppingPathViewModel$onPreSearchParamsChanged$1$1> continuation) {
        super(2, continuation);
        this.this$0 = shoppingPathViewModel;
        this.$it = propertySearchCriteriaInput;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShoppingPathViewModel$onPreSearchParamsChanged$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5595d0 interfaceC5595d0 = this.this$0._onEvents;
            ShoppingPathActivityEvents.OnPreSearch onPreSearch = new ShoppingPathActivityEvents.OnPreSearch(this.$it);
            this.label = 1;
            if (interfaceC5595d0.emit(onPreSearch, this) == objM68194g) {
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
        return ((ShoppingPathViewModel$onPreSearchParamsChanged$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
