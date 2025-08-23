package com.expedia.bookings.utils;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import vj0.InterfaceC77834c;
import xv3.InterfaceC84103o0;

/* compiled from: CacheableSignalProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.utils.CacheableSignalProvider$subscribe$1$1$1", m123675f = "CacheableSignalProvider.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class CacheableSignalProvider$subscribe$1$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC77834c<?, ?> $cachedSignal;
    final /* synthetic */ Function1<Throwable, Unit> $onError;
    final /* synthetic */ Function1<S, Unit> $onSignal;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CacheableSignalProvider$subscribe$1$1$1(Function1<? super S, Unit> function1, InterfaceC77834c<?, ?> interfaceC77834c, Function1<? super Throwable, Unit> function12, Continuation<? super CacheableSignalProvider$subscribe$1$1$1> continuation) {
        super(2, continuation);
        this.$onSignal = function1;
        this.$cachedSignal = interfaceC77834c;
        this.$onError = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CacheableSignalProvider$subscribe$1$1$1(this.$onSignal, this.$cachedSignal, this.$onError, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        try {
            Function1<S, Unit> function1 = this.$onSignal;
            InterfaceC77834c<?, ?> interfaceC77834c = this.$cachedSignal;
            Intrinsics.m123813h(interfaceC77834c, "null cannot be cast to non-null type S of com.expedia.bookings.utils.CacheableSignalProvider.subscribe");
            function1.invoke(interfaceC77834c);
            return Unit.f159932a;
        } catch (Throwable th4) {
            Function1<Throwable, Unit> function12 = this.$onError;
            if (function12 == null) {
                return null;
            }
            function12.invoke(th4);
            return Unit.f159932a;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((CacheableSignalProvider$subscribe$1$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
