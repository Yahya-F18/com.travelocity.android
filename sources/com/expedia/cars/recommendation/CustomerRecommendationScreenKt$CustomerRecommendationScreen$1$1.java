package com.expedia.cars.recommendation;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: CustomerRecommendationScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.cars.recommendation.CustomerRecommendationScreenKt$CustomerRecommendationScreen$1$1", m123675f = "CustomerRecommendationScreen.kt", m123676l = {68}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class CustomerRecommendationScreenKt$CustomerRecommendationScreen$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<String, Unit> $openWeb;
    final /* synthetic */ CustomerRecommendationViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CustomerRecommendationScreenKt$CustomerRecommendationScreen$1$1(CustomerRecommendationViewModel customerRecommendationViewModel, Function1<? super String, Unit> function1, Continuation<? super CustomerRecommendationScreenKt$CustomerRecommendationScreen$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = customerRecommendationViewModel;
        this.$openWeb = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomerRecommendationScreenKt$CustomerRecommendationScreen$1$1(this.$viewModel, this.$openWeb, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5604i<CustomerRecommendationViewEffect> effect = this.$viewModel.getEffect();
            final Function1<String, Unit> function1 = this.$openWeb;
            InterfaceC5606j<? super CustomerRecommendationViewEffect> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.cars.recommendation.CustomerRecommendationScreenKt$CustomerRecommendationScreen$1$1.1
                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((CustomerRecommendationViewEffect) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(CustomerRecommendationViewEffect customerRecommendationViewEffect, Continuation<? super Unit> continuation) {
                    CustomerRecommendationScreenKt.observeDetailEffect(customerRecommendationViewEffect, function1);
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (effect.collect(interfaceC5606j, this) == objM68194g) {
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
        return ((CustomerRecommendationScreenKt$CustomerRecommendationScreen$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
