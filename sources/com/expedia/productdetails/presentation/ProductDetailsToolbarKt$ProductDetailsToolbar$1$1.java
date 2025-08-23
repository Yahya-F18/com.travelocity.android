package com.expedia.productdetails.presentation;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.view.ComponentActivity;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expediagroup.egds.tokens.C18515R;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import nd3.AbstractC54976y;
import xv3.InterfaceC84103o0;

/* compiled from: ProductDetailsToolbar.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.productdetails.presentation.ProductDetailsToolbarKt$ProductDetailsToolbar$1$1", m123675f = "ProductDetailsToolbar.kt", m123676l = {82}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class ProductDetailsToolbarKt$ProductDetailsToolbar$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC53426d3<Boolean> $carouselVisible;
    final /* synthetic */ ComponentActivity $componentActivityContext;
    final /* synthetic */ boolean $isDarkMode;
    final /* synthetic */ InterfaceC53449i1<AbstractC54976y> $toolbarType;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailsToolbarKt$ProductDetailsToolbar$1$1(InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC53449i1<AbstractC54976y> interfaceC53449i1, ComponentActivity componentActivity, boolean z14, Continuation<? super ProductDetailsToolbarKt$ProductDetailsToolbar$1$1> continuation) {
        super(2, continuation);
        this.$carouselVisible = interfaceC53426d3;
        this.$toolbarType = interfaceC53449i1;
        this.$componentActivityContext = componentActivity;
        this.$isDarkMode = z14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(InterfaceC53426d3 interfaceC53426d3) {
        return ((Boolean) interfaceC53426d3.getValue()).booleanValue();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductDetailsToolbarKt$ProductDetailsToolbar$1$1(this.$carouselVisible, this.$toolbarType, this.$componentActivityContext, this.$isDarkMode, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            final InterfaceC53426d3<Boolean> interfaceC53426d3 = this.$carouselVisible;
            InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: com.expedia.productdetails.presentation.d0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(ProductDetailsToolbarKt$ProductDetailsToolbar$1$1.invokeSuspend$lambda$0(interfaceC53426d3));
                }
            }));
            final InterfaceC53449i1<AbstractC54976y> interfaceC53449i1 = this.$toolbarType;
            final ComponentActivity componentActivity = this.$componentActivityContext;
            final boolean z14 = this.$isDarkMode;
            InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.productdetails.presentation.ProductDetailsToolbarKt$ProductDetailsToolbar$1$1.2
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                }

                public final Object emit(boolean z15, Continuation<? super Unit> continuation) {
                    interfaceC53449i1.setValue(ProductDetailsToolbarKt.getToolbarType(z15));
                    ProductDetailsToolbarKt.m280050setStatusBarColorRPmYEkk(componentActivity, z15 ? Color.INSTANCE.m13137g() : ColorKt.Color(componentActivity.getColor(C18515R.color.toolbar__background_color)), z14, z15);
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (interfaceC5604iM25707t.collect(interfaceC5606j, this) == objM68194g) {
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
        return ((ProductDetailsToolbarKt$ProductDetailsToolbar$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
