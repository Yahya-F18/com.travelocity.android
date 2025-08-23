package com.expedia.packages.psr.common.interceptors;

import du3.C23268a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: PackagesUISPrimeMergeTraceIdInterceptor.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.psr.common.interceptors.PackagesUISPrimeMergeTraceIdInterceptor$intercept$1$2$1", m123675f = "PackagesUISPrimeMergeTraceIdInterceptor.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class PackagesUISPrimeMergeTraceIdInterceptor$intercept$1$2$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map.Entry<String, String> $it;
    final /* synthetic */ String $traceId;
    int label;
    final /* synthetic */ PackagesUISPrimeMergeTraceIdInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagesUISPrimeMergeTraceIdInterceptor$intercept$1$2$1(Map.Entry<String, String> entry, String str, PackagesUISPrimeMergeTraceIdInterceptor packagesUISPrimeMergeTraceIdInterceptor, Continuation<? super PackagesUISPrimeMergeTraceIdInterceptor$intercept$1$2$1> continuation) {
        super(2, continuation);
        this.$it = entry;
        this.$traceId = str;
        this.this$0 = packagesUISPrimeMergeTraceIdInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackagesUISPrimeMergeTraceIdInterceptor$intercept$1$2$1(this.$it, this.$traceId, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        PackagesUISPrimeMergeTraceIdInterceptor.INSTANCE.mergeTraceId(this.$it.getKey(), this.$traceId, this.this$0.uisPrimeProvider, this.this$0._traceIdFlow);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((PackagesUISPrimeMergeTraceIdInterceptor$intercept$1$2$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
