package com.expedia.productdetails.presentation;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.C1914g0;
import com.expedia.productdetails.data.ComponentPositionProvider;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: ProductDetailsScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.productdetails.presentation.ProductDetailsScreenKt$ProductDetailsScreen$actionHandler$1$1$1", m123675f = "ProductDetailsScreen.kt", m123676l = {239}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class ProductDetailsScreenKt$ProductDetailsScreen$actionHandler$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ComponentPositionProvider $componentPositionProvider;
    final /* synthetic */ ProductDetailsAction $it;
    final /* synthetic */ ScrollState $scrollState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailsScreenKt$ProductDetailsScreen$actionHandler$1$1$1(ScrollState scrollState, ComponentPositionProvider componentPositionProvider, ProductDetailsAction productDetailsAction, Continuation<? super ProductDetailsScreenKt$ProductDetailsScreen$actionHandler$1$1$1> continuation) {
        super(2, continuation);
        this.$scrollState = scrollState;
        this.$componentPositionProvider = componentPositionProvider;
        this.$it = productDetailsAction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductDetailsScreenKt$ProductDetailsScreen$actionHandler$1$1$1(this.$scrollState, this.$componentPositionProvider, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            ScrollState scrollState = this.$scrollState;
            float componentPosition = this.$componentPositionProvider.getComponentPosition(((ProductDetailsAction.ScrollToComponent) this.$it).getComponentId());
            this.label = 1;
            if (C1914g0.m6875b(scrollState, componentPosition, null, this, 2, null) == objM68194g) {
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
        return ((ProductDetailsScreenKt$ProductDetailsScreen$actionHandler$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
