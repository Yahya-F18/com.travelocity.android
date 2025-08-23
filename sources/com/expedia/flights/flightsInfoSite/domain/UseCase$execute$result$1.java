package com.expedia.flights.flightsInfoSite.domain;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* JADX INFO: Add missing generic type declarations: [P] */
/* compiled from: UseCase.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000 \u0001*\u00020\u0001H\n"}, m122960d2 = {"P", "Lxv3/o0;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.domain.UseCase$execute$result$1", m123675f = "UseCase.kt", m123676l = {14}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class UseCase$execute$result$1<P> extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super P>, Object> {
    final /* synthetic */ T $input;
    int label;
    final /* synthetic */ UseCase<T, P> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UseCase$execute$result$1(UseCase<? super T, ? extends P> useCase, T t14, Continuation<? super UseCase$execute$result$1> continuation) {
        super(2, continuation);
        this.this$0 = useCase;
        this.$input = t14;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UseCase$execute$result$1(this.this$0, this.$input, continuation);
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
        UseCase<T, P> useCase = this.this$0;
        T t14 = this.$input;
        this.label = 1;
        Object objDoWork = useCase.doWork(t14, this);
        return objDoWork == objM68194g ? objM68194g : objDoWork;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super P> continuation) {
        return ((UseCase$execute$result$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
