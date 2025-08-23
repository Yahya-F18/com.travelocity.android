package com.expedia.cars.components;

import com.expedia.cars.data.ProgressIndicatorConfig;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: AnimatedProgressIndicator.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.cars.components.AnimatedProgressIndicatorKt$AnimatedProgressIndicator$1$1", m123675f = "AnimatedProgressIndicator.kt", m123676l = {25}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class AnimatedProgressIndicatorKt$AnimatedProgressIndicator$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProgressIndicatorConfig $config;
    final /* synthetic */ InterfaceC53449i1<Float> $progress$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedProgressIndicatorKt$AnimatedProgressIndicator$1$1(ProgressIndicatorConfig progressIndicatorConfig, InterfaceC53449i1<Float> interfaceC53449i1, Continuation<? super AnimatedProgressIndicatorKt$AnimatedProgressIndicator$1$1> continuation) {
        super(2, continuation);
        this.$config = progressIndicatorConfig;
        this.$progress$delegate = interfaceC53449i1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnimatedProgressIndicatorKt$AnimatedProgressIndicator$1$1(this.$config, this.$progress$delegate, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0036 -> B:14:0x0039). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.m122984b(r6)
            goto L39
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L17:
            kotlin.ResultKt.m122984b(r6)
        L1a:
            n0.i1<java.lang.Float> r6 = r5.$progress$delegate
            float r6 = com.expedia.cars.components.AnimatedProgressIndicatorKt.access$AnimatedProgressIndicator$lambda$1(r6)
            com.expedia.cars.data.ProgressIndicatorConfig r1 = r5.$config
            float r1 = r1.getMaxProgress()
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 >= 0) goto L4a
            com.expedia.cars.data.ProgressIndicatorConfig r6 = r5.$config
            long r3 = r6.getDelayTime()
            r5.label = r2
            java.lang.Object r6 = xv3.C84143y0.m264760b(r3, r5)
            if (r6 != r0) goto L39
            return r0
        L39:
            n0.i1<java.lang.Float> r6 = r5.$progress$delegate
            float r1 = com.expedia.cars.components.AnimatedProgressIndicatorKt.access$AnimatedProgressIndicator$lambda$1(r6)
            com.expedia.cars.data.ProgressIndicatorConfig r3 = r5.$config
            float r3 = r3.getProgressIncrement()
            float r1 = r1 + r3
            com.expedia.cars.components.AnimatedProgressIndicatorKt.access$AnimatedProgressIndicator$lambda$2(r6, r1)
            goto L1a
        L4a:
            n0.i1<java.lang.Float> r5 = r5.$progress$delegate
            r6 = 1063675494(0x3f666666, float:0.9)
            com.expedia.cars.components.AnimatedProgressIndicatorKt.access$AnimatedProgressIndicator$lambda$2(r5, r6)
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.AnimatedProgressIndicatorKt$AnimatedProgressIndicator$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((AnimatedProgressIndicatorKt$AnimatedProgressIndicator$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
