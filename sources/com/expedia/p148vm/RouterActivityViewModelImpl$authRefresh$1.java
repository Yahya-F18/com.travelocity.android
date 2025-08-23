package com.expedia.p148vm;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RouterActivityViewModelImpl.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@DebugMetadata(m123674c = "com.expedia.vm.RouterActivityViewModelImpl", m123675f = "RouterActivityViewModelImpl.kt", m123676l = {336}, m123677m = "authRefresh-IoAF18A")
/* loaded from: classes6.dex */
public final class RouterActivityViewModelImpl$authRefresh$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RouterActivityViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RouterActivityViewModelImpl$authRefresh$1(RouterActivityViewModelImpl routerActivityViewModelImpl, Continuation<? super RouterActivityViewModelImpl$authRefresh$1> continuation) {
        super(continuation);
        this.this$0 = routerActivityViewModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM280075authRefreshIoAF18A = this.this$0.m280075authRefreshIoAF18A(this);
        return objM280075authRefreshIoAF18A == C23268a.m68194g() ? objM280075authRefreshIoAF18A : Result.m122973a(objM280075authRefreshIoAF18A);
    }
}
