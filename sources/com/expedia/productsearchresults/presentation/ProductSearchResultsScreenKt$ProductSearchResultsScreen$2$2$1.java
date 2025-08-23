package com.expedia.productsearchresults.presentation;

import android.view.View;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import com.expedia.productsearchresults.template.ProductSearchResultsParams;
import du3.C23268a;
import kb2.TripsViewData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: ProductSearchResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.productsearchresults.presentation.ProductSearchResultsScreenKt$ProductSearchResultsScreen$2$2$1", m123675f = "ProductSearchResultsScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class ProductSearchResultsScreenKt$ProductSearchResultsScreen$2$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<ProductSearchResultsAction, Unit> $onAction;
    final /* synthetic */ ProductSearchResultsParams $params;
    final /* synthetic */ View $view;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProductSearchResultsScreenKt$ProductSearchResultsScreen$2$2$1(ProductSearchResultsParams productSearchResultsParams, Function1<? super ProductSearchResultsAction, Unit> function1, View view, Continuation<? super ProductSearchResultsScreenKt$ProductSearchResultsScreen$2$2$1> continuation) {
        super(2, continuation);
        this.$params = productSearchResultsParams;
        this.$onAction = function1;
        this.$view = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductSearchResultsScreenKt$ProductSearchResultsScreen$2$2$1(this.$params, this.$onAction, this.$view, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        TripsViewData value = this.$params.getTripsViewDataState().getValue();
        if (value != null) {
            ProductSearchResultsParams productSearchResultsParams = this.$params;
            productSearchResultsParams.getTripsViewDataHandler().handle(this.$view, null, value);
        }
        this.$onAction.invoke(ProductSearchResultsAction.CleanTripsData.INSTANCE);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((ProductSearchResultsScreenKt$ProductSearchResultsScreen$2$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
