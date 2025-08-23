package com.expedia.bookings.utils;

import aw3.InterfaceC5606j;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: FlowExt.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"T", "Law3/j;", "", "cause", "", "attempt", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;J)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.utils.FlowExtKt$retryWithExponentialBackoff$3", m123675f = "FlowExt.kt", m123676l = {721}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class FlowExtKt$retryWithExponentialBackoff$3<T> extends SuspendLambda implements Function4<InterfaceC5606j<? super T>, Throwable, Long, Continuation<? super Boolean>, Object> {
    final /* synthetic */ long $maxAttempt;
    final /* synthetic */ Function2<Throwable, Continuation<? super Boolean>, Object> $predicate;
    /* synthetic */ long J$0;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowExtKt$retryWithExponentialBackoff$3(long j14, Function2<? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super FlowExtKt$retryWithExponentialBackoff$3> continuation) {
        super(4, continuation);
        this.$maxAttempt = j14;
        this.$predicate = function2;
    }

    public final Object invoke(InterfaceC5606j<? super T> interfaceC5606j, Throwable th4, long j14, Continuation<? super Boolean> continuation) {
        FlowExtKt$retryWithExponentialBackoff$3 flowExtKt$retryWithExponentialBackoff$3 = new FlowExtKt$retryWithExponentialBackoff$3(this.$maxAttempt, this.$predicate, continuation);
        flowExtKt$retryWithExponentialBackoff$3.L$0 = th4;
        flowExtKt$retryWithExponentialBackoff$3.J$0 = j14;
        return flowExtKt$retryWithExponentialBackoff$3.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            Throwable th4 = (Throwable) this.L$0;
            if (this.J$0 < this.$maxAttempt) {
                Function2<Throwable, Continuation<? super Boolean>, Object> function2 = this.$predicate;
                this.label = 1;
                obj = function2.invoke(th4, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            }
            return Boxing.m123669a(z);
        }
        if (i14 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        boolean z14 = ((Boolean) obj).booleanValue();
        return Boxing.m123669a(z14);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Throwable th4, Long l14, Continuation<? super Boolean> continuation) {
        return invoke((InterfaceC5606j) obj, th4, l14.longValue(), continuation);
    }
}
