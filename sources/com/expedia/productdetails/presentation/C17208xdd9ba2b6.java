package com.expedia.productdetails.presentation;

import androidx.compose.foundation.ScrollState;
import com.expedia.productdetails.data.ComponentPositionProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: ProductDetailsScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.productdetails.presentation.ProductDetailsScreenKt$ProductDetailsScreen$3$1$1$onQueueEmpty$2$1", m123675f = "ProductDetailsScreen.kt", m123676l = {311, 312}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.productdetails.presentation.ProductDetailsScreenKt$ProductDetailsScreen$3$1$1$onQueueEmpty$2$1 */
/* loaded from: classes6.dex */
public final class C17208xdd9ba2b6 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ComponentPositionProvider $componentPositionProvider;
    final /* synthetic */ String $it;
    final /* synthetic */ Function1<ProductDetailsAction, Unit> $onAction;
    final /* synthetic */ ScrollState $scrollState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C17208xdd9ba2b6(ScrollState scrollState, ComponentPositionProvider componentPositionProvider, String str, Function1<? super ProductDetailsAction, Unit> function1, Continuation<? super C17208xdd9ba2b6> continuation) {
        super(2, continuation);
        this.$scrollState = scrollState;
        this.$componentPositionProvider = componentPositionProvider;
        this.$it = str;
        this.$onAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C17208xdd9ba2b6(this.$scrollState, this.$componentPositionProvider, this.$it, this.$onAction, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
    
        if (androidx.compose.foundation.gestures.C1914g0.m6875b(r3, r4, null, r6, 2, null) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r9.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.m122984b(r10)
            r6 = r9
            goto L42
        L13:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1b:
            kotlin.ResultKt.m122984b(r10)
            goto L2b
        L1f:
            kotlin.ResultKt.m122984b(r10)
            r9.label = r3
            java.lang.Object r10 = yv3.C86218g.m270688e(r9)
            if (r10 != r0) goto L2b
            goto L41
        L2b:
            androidx.compose.foundation.ScrollState r3 = r9.$scrollState
            com.expedia.productdetails.data.ComponentPositionProvider r10 = r9.$componentPositionProvider
            java.lang.String r1 = r9.$it
            float r4 = r10.getComponentPosition(r1)
            r9.label = r2
            r5 = 0
            r7 = 2
            r8 = 0
            r6 = r9
            java.lang.Object r9 = androidx.compose.foundation.gestures.C1914g0.m6875b(r3, r4, r5, r6, r7, r8)
            if (r9 != r0) goto L42
        L41:
            return r0
        L42:
            kotlin.jvm.functions.Function1<com.expedia.productdetails.presentation.ProductDetailsAction, kotlin.Unit> r9 = r6.$onAction
            com.expedia.productdetails.presentation.ProductDetailsAction$UpdateLastVisibleComponentIdForScroll r10 = new com.expedia.productdetails.presentation.ProductDetailsAction$UpdateLastVisibleComponentIdForScroll
            r0 = 0
            r10.<init>(r0)
            r9.invoke(r10)
            kotlin.Unit r9 = kotlin.Unit.f159932a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.presentation.C17208xdd9ba2b6.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((C17208xdd9ba2b6) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
