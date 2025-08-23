package com.expedia.productdetails.presentation;

import ah1.InterfaceC0862e;
import androidx.compose.foundation.ScrollState;
import com.expedia.productdetails.data.ComponentPositionProvider;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.ProductDetailsScreenKt$ProductDetailsScreen$3$1;
import com.expedia.template.ShoppingScreenTemplateState;
import com.p063eg.android.core.template.models.TemplateComponent;
import du3.C23268a;
import java.util.List;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ProductDetailsScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.productdetails.presentation.ProductDetailsScreenKt$ProductDetailsScreen$3$1", m123675f = "ProductDetailsScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class ProductDetailsScreenKt$ProductDetailsScreen$3$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC0862e $choreographyManager;
    final /* synthetic */ ComponentPositionProvider $componentPositionProvider;
    final /* synthetic */ InterfaceC84103o0 $coroutineScope;
    final /* synthetic */ InterfaceC53426d3<UniversalDetailsState> $detailsState;
    final /* synthetic */ Function1<ProductDetailsAction, Unit> $onAction;
    final /* synthetic */ ScrollState $scrollState;
    final /* synthetic */ ShoppingScreenTemplateState.ProductDetailsTemplateState $templateState;
    final /* synthetic */ InterfaceC53449i1<List<TemplateComponent>> $visibleComponents$delegate;
    int label;

    /* compiled from: ProductDetailsScreen.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/expedia/productdetails/presentation/ProductDetailsScreenKt$ProductDetailsScreen$3$1$1", "Lah1/e$b;", "", "onQueueEmpty", "()V", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.productdetails.presentation.ProductDetailsScreenKt$ProductDetailsScreen$3$1$1 */
    public static final class C172071 implements InterfaceC0862e.b {
        final /* synthetic */ ComponentPositionProvider $componentPositionProvider;
        final /* synthetic */ InterfaceC84103o0 $coroutineScope;
        final /* synthetic */ InterfaceC53426d3<UniversalDetailsState> $detailsState;
        final /* synthetic */ Function1<ProductDetailsAction, Unit> $onAction;
        final /* synthetic */ ScrollState $scrollState;
        final /* synthetic */ ShoppingScreenTemplateState.ProductDetailsTemplateState $templateState;
        final /* synthetic */ InterfaceC53449i1<List<TemplateComponent>> $visibleComponents$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        public C172071(Function1<? super ProductDetailsAction, Unit> function1, ShoppingScreenTemplateState.ProductDetailsTemplateState productDetailsTemplateState, InterfaceC53426d3<UniversalDetailsState> interfaceC53426d3, InterfaceC53449i1<List<TemplateComponent>> interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, ScrollState scrollState, ComponentPositionProvider componentPositionProvider) {
            this.$onAction = function1;
            this.$templateState = productDetailsTemplateState;
            this.$detailsState = interfaceC53426d3;
            this.$visibleComponents$delegate = interfaceC53449i1;
            this.$coroutineScope = interfaceC84103o0;
            this.$scrollState = scrollState;
            this.$componentPositionProvider = componentPositionProvider;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onQueueEmpty$lambda$0(InterfaceC53449i1 interfaceC53449i1, List updatedComponents) {
            Intrinsics.checkNotNullParameter(updatedComponents, "updatedComponents");
            interfaceC53449i1.setValue(updatedComponents);
            return Unit.f159932a;
        }

        @Override // ah1.InterfaceC0862e.b
        public void onQueueEmpty() {
            String lastVisibleComponentId;
            this.$onAction.invoke(new ProductDetailsAction.ShowComponentsLoading(ProductDetailsScreenKt.ProductDetailsScreen$lambda$29(this.$visibleComponents$delegate).size() < this.$templateState.getDefaultScreenComponents().size()));
            ShoppingScreenTemplateState.ProductDetailsTemplateState productDetailsTemplateState = this.$templateState;
            List listProductDetailsScreen$lambda$29 = ProductDetailsScreenKt.ProductDetailsScreen$lambda$29(this.$visibleComponents$delegate);
            final InterfaceC53449i1<List<TemplateComponent>> interfaceC53449i1 = this.$visibleComponents$delegate;
            ProductDetailsScreenKt.loadNextBatch(productDetailsTemplateState, listProductDetailsScreen$lambda$29, new Function1() { // from class: com.expedia.productdetails.presentation.x
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProductDetailsScreenKt$ProductDetailsScreen$3$1.C172071.onQueueEmpty$lambda$0(interfaceC53449i1, (List) obj);
                }
            });
            if (ProductDetailsScreenKt.ProductDetailsScreen$lambda$29(this.$visibleComponents$delegate).size() != this.$templateState.getDefaultScreenComponents().size() || (lastVisibleComponentId = this.$detailsState.getValue().getLastVisibleComponentId()) == null) {
                return;
            }
            C84086k.m264625d(this.$coroutineScope, null, null, new C17208xdd9ba2b6(this.$scrollState, this.$componentPositionProvider, lastVisibleComponentId, this.$onAction, null), 3, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProductDetailsScreenKt$ProductDetailsScreen$3$1(InterfaceC0862e interfaceC0862e, Function1<? super ProductDetailsAction, Unit> function1, ShoppingScreenTemplateState.ProductDetailsTemplateState productDetailsTemplateState, InterfaceC53426d3<UniversalDetailsState> interfaceC53426d3, InterfaceC53449i1<List<TemplateComponent>> interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, ScrollState scrollState, ComponentPositionProvider componentPositionProvider, Continuation<? super ProductDetailsScreenKt$ProductDetailsScreen$3$1> continuation) {
        super(2, continuation);
        this.$choreographyManager = interfaceC0862e;
        this.$onAction = function1;
        this.$templateState = productDetailsTemplateState;
        this.$detailsState = interfaceC53426d3;
        this.$visibleComponents$delegate = interfaceC53449i1;
        this.$coroutineScope = interfaceC84103o0;
        this.$scrollState = scrollState;
        this.$componentPositionProvider = componentPositionProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductDetailsScreenKt$ProductDetailsScreen$3$1(this.$choreographyManager, this.$onAction, this.$templateState, this.$detailsState, this.$visibleComponents$delegate, this.$coroutineScope, this.$scrollState, this.$componentPositionProvider, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        this.$choreographyManager.mo2708a(new C172071(this.$onAction, this.$templateState, this.$detailsState, this.$visibleComponents$delegate, this.$coroutineScope, this.$scrollState, this.$componentPositionProvider));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((ProductDetailsScreenKt$ProductDetailsScreen$3$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
