package com.expedia.packages.common;

import aw3.InterfaceC5604i;
import com.expedia.packages.utils.NetworkResult;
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

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: BaseViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "T", "Lxv3/o0;", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "<anonymous>", "(Lxv3/o0;)Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.packages.common.BaseViewModel$addJob$1$flow$1", m123675f = "BaseViewModel.kt", m123676l = {51}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class BaseViewModel$addJob$1$flow$1<T> extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends T>>>, Object> {
    final /* synthetic */ Function1<Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends T>>>, Object> $task;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseViewModel$addJob$1$flow$1(Function1<? super Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends T>>>, ? extends Object> function1, Continuation<? super BaseViewModel$addJob$1$flow$1> continuation) {
        super(2, continuation);
        this.$task = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseViewModel$addJob$1$flow$1(this.$task, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 != 0) {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return obj;
        }
        ResultKt.m122984b(obj);
        Function1<Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends T>>>, Object> function1 = this.$task;
        this.label = 1;
        Object objInvoke = function1.invoke(this);
        return objInvoke == objM68194g ? objM68194g : objInvoke;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        return this.$task.invoke(this);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<? extends NetworkResult<? extends T>>> continuation) {
        return ((BaseViewModel$addJob$1$flow$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
