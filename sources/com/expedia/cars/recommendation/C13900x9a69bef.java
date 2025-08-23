package com.expedia.cars.recommendation;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.C1914g0;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: CustomerRecommendationScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.cars.recommendation.CustomerRecommendationScreenKt$CustomerRecommendationScreen$6$1$2$1$1$1", m123675f = "CustomerRecommendationScreen.kt", m123676l = {146}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.cars.recommendation.CustomerRecommendationScreenKt$CustomerRecommendationScreen$6$1$2$1$1$1 */
/* loaded from: classes5.dex */
public final class C13900x9a69bef extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ScrollState $scrollState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13900x9a69bef(ScrollState scrollState, Continuation<? super C13900x9a69bef> continuation) {
        super(2, continuation);
        this.$scrollState = scrollState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13900x9a69bef(this.$scrollState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            ScrollState scrollState = this.$scrollState;
            this.label = 1;
            if (C1914g0.m6875b(scrollState, 800.0f, null, this, 2, null) == objM68194g) {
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
        return ((C13900x9a69bef) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
