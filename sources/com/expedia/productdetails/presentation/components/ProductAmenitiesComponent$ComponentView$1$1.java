package com.expedia.productdetails.presentation.components;

import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import du3.C23268a;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import rl2.C65702l;
import xv3.InterfaceC84103o0;

/* compiled from: ProductAmenitiesComponent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.productdetails.presentation.components.ProductAmenitiesComponent$ComponentView$1$1", m123675f = "ProductAmenitiesComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class ProductAmenitiesComponent$ComponentView$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C65702l $amenitiesViewModel;
    final /* synthetic */ Function1<ProductDetailsAction, Unit> $onAction;
    final /* synthetic */ InterfaceC53426d3<Boolean> $shouldScrollToRooms$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProductAmenitiesComponent$ComponentView$1$1(Function1<? super ProductDetailsAction, Unit> function1, C65702l c65702l, InterfaceC53426d3<Boolean> interfaceC53426d3, Continuation<? super ProductAmenitiesComponent$ComponentView$1$1> continuation) {
        super(2, continuation);
        this.$onAction = function1;
        this.$amenitiesViewModel = c65702l;
        this.$shouldScrollToRooms$delegate = interfaceC53426d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductAmenitiesComponent$ComponentView$1$1(this.$onAction, this.$amenitiesViewModel, this.$shouldScrollToRooms$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        if (ProductAmenitiesComponent.ComponentView$lambda$1(this.$shouldScrollToRooms$delegate)) {
            this.$onAction.invoke(new ProductDetailsAction.ScrollToComponent(ProductDetailsComponentId.UNIT_CATEGORIZATION.getIdentifier()));
            this.$amenitiesViewModel.m205904r3(false);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((ProductAmenitiesComponent$ComponentView$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
