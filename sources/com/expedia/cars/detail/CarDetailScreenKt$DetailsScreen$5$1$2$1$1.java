package com.expedia.cars.detail;

import androidx.compose.material.C2770l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: CarDetailScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.cars.detail.CarDetailScreenKt$DetailsScreen$5$1$2$1$1", m123675f = "CarDetailScreen.kt", m123676l = {292, 293}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class CarDetailScreenKt$DetailsScreen$5$1$2$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C2770l $scaffoldState;
    final /* synthetic */ boolean $show;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarDetailScreenKt$DetailsScreen$5$1$2$1$1(boolean z14, C2770l c2770l, Continuation<? super CarDetailScreenKt$DetailsScreen$5$1$2$1$1> continuation) {
        super(2, continuation);
        this.$show = z14;
        this.$scaffoldState = c2770l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CarDetailScreenKt$DetailsScreen$5$1$2$1$1(this.$show, this.$scaffoldState, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        if (r5.m11000b(r4) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (r5.m10999a(r4) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L17:
            kotlin.ResultKt.m122984b(r5)
            goto L40
        L1b:
            kotlin.ResultKt.m122984b(r5)
            boolean r5 = r4.$show
            if (r5 == 0) goto L31
            androidx.compose.material.l r5 = r4.$scaffoldState
            androidx.compose.material.m r5 = r5.getBottomSheetState()
            r4.label = r3
            java.lang.Object r4 = r5.m11000b(r4)
            if (r4 != r0) goto L40
            goto L3f
        L31:
            androidx.compose.material.l r5 = r4.$scaffoldState
            androidx.compose.material.m r5 = r5.getBottomSheetState()
            r4.label = r2
            java.lang.Object r4 = r5.m10999a(r4)
            if (r4 != r0) goto L40
        L3f:
            return r0
        L40:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.detail.CarDetailScreenKt$DetailsScreen$5$1$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((CarDetailScreenKt$DetailsScreen$5$1$2$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
