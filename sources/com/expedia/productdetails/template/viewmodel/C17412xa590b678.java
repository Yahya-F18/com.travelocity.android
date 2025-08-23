package com.expedia.productdetails.template.viewmodel;

import aw3.InterfaceC5597e0;
import com.expedia.productdetails.template.adapter.AliasResponseReader;
import com.expedia.productdetails.template.viewmodel.ProductTemplateComponentWrapperViewModel;
import com.expedia.utils.GsonExtensionsKt;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46511z;
import ma.C46466c0;
import ma.InterfaceC46460a;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: ProductTemplateComponentWrapperViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.productdetails.template.viewmodel.ProductTemplateComponentWrapperViewModel$processTemplateResponse$1", m123675f = "ProductTemplateComponentWrapperViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.productdetails.template.viewmodel.ProductTemplateComponentWrapperViewModel$processTemplateResponse$1 */
/* loaded from: classes6.dex */
public final class C17412xa590b678 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<T, R> $dataMapper;
    final /* synthetic */ InterfaceC46460a<T> $delegate;
    final /* synthetic */ Object $prefetchedData;
    final /* synthetic */ List<AbstractC46511z> $selections;
    int label;
    final /* synthetic */ ProductTemplateComponentWrapperViewModel<R> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C17412xa590b678(Object obj, ProductTemplateComponentWrapperViewModel<R> productTemplateComponentWrapperViewModel, List<? extends AbstractC46511z> list, Function1<? super T, ? extends R> function1, InterfaceC46460a<T> interfaceC46460a, Continuation<? super C17412xa590b678> continuation) {
        super(2, continuation);
        this.$prefetchedData = obj;
        this.this$0 = productTemplateComponentWrapperViewModel;
        this.$selections = list;
        this.$dataMapper = function1;
        this.$delegate = interfaceC46460a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C17412xa590b678(this.$prefetchedData, this.this$0, this.$selections, this.$dataMapper, this.$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        AliasResponseReader aliasResponseReader = null;
        this.this$0.setupAliasReader(GsonExtensionsKt.toJsonString(this.$prefetchedData), ProductTemplateComponentWrapperViewModel.collectAliasMap$product_details_release$default(this.this$0, this.$selections, null, 2, null));
        try {
            ((ProductTemplateComponentWrapperViewModel) this.this$0)._templateComponentState.setValue(ProductTemplateComponentWrapperViewModel.ProductComponentTemplateState.PrefetchedData.INSTANCE);
            InterfaceC5597e0 interfaceC5597e0 = ((ProductTemplateComponentWrapperViewModel) this.this$0)._templateComponentDataState;
            Function1<T, R> function1 = this.$dataMapper;
            InterfaceC46460a<T> interfaceC46460a = this.$delegate;
            AliasResponseReader aliasResponseReader2 = ((ProductTemplateComponentWrapperViewModel) this.this$0).aliasResponseReader;
            if (aliasResponseReader2 == null) {
                Intrinsics.m123828w("aliasResponseReader");
            } else {
                aliasResponseReader = aliasResponseReader2;
            }
            interfaceC5597e0.setValue(new AbstractC76863d.Success(function1.invoke(interfaceC46460a.fromJson(aliasResponseReader, C46466c0.f186428i)), false, null, null, C41077t.m123590j(), 14, null));
        } catch (Exception e14) {
            ((ProductTemplateComponentWrapperViewModel) this.this$0)._templateComponentDataState.setValue(new AbstractC76863d.Error(null, e14, null, null, C41077t.m123590j(), 12, null));
            ((ProductTemplateComponentWrapperViewModel) this.this$0)._templateComponentState.setValue(ProductTemplateComponentWrapperViewModel.ProductComponentTemplateState.Default.INSTANCE);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((C17412xa590b678) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
