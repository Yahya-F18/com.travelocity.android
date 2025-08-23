package com.expedia.cars.domain;

import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.InvokeError;
import com.expedia.bookings.utils.InvokeStatus;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: Interactor.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"R", "Law3/j;", "Lcom/expedia/bookings/utils/InvokeStatus;", "", "t", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.cars.domain.PaginationInteractor$responseFlow$2", m123675f = "Interactor.kt", m123676l = {76}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class PaginationInteractor$responseFlow$2<R> extends SuspendLambda implements Function3<InterfaceC5606j<? super InvokeStatus<? extends R>>, Throwable, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public PaginationInteractor$responseFlow$2(Continuation<? super PaginationInteractor$responseFlow$2> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC5606j<? super InvokeStatus<? extends R>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
        PaginationInteractor$responseFlow$2 paginationInteractor$responseFlow$2 = new PaginationInteractor$responseFlow$2(continuation);
        paginationInteractor$responseFlow$2.L$0 = interfaceC5606j;
        paginationInteractor$responseFlow$2.L$1 = th4;
        return paginationInteractor$responseFlow$2.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
            InvokeError invokeError = new InvokeError((Throwable) this.L$1, null, 2, null);
            this.L$0 = null;
            this.label = 1;
            if (interfaceC5606j.emit(invokeError, this) == objM68194g) {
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
}
