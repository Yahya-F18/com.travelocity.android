package com.expedia.cars.domain;

import aw3.InterfaceC5606j;
import com.expedia.cars.domain.PaginationInteractor;
import com.expedia.cars.network.search.CarPagingSource;
import com.expedia.cars.utils.Navigation;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: Add missing generic type declarations: [P, R, T] */
/* compiled from: Interactor.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0002\"\u000e\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u00052\u0006\u0010\u0007\u001a\u00028\u0002H\n"}, m122960d2 = {"", "T", "R", "Lcom/expedia/cars/domain/PaginationInteractor$Parameters;", "P", "Law3/j;", "Lcom/expedia/cars/network/search/CarPagingSource;", Navigation.CAR_SEARCH_PARAMS, "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.cars.domain.PaginationInteractor$sharedPagingSourceFlow$1", m123675f = "Interactor.kt", m123676l = {43}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class PaginationInteractor$sharedPagingSourceFlow$1<P, R, T> extends SuspendLambda implements Function3<InterfaceC5606j<? super CarPagingSource<T, R>>, P, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PaginationInteractor<P, T, R> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaginationInteractor$sharedPagingSourceFlow$1(PaginationInteractor<P, T, R> paginationInteractor, Continuation<? super PaginationInteractor$sharedPagingSourceFlow$1> continuation) {
        super(3, continuation);
        this.this$0 = paginationInteractor;
    }

    /* JADX WARN: Incorrect types in method signature: (Law3/j<-Lcom/expedia/cars/network/search/CarPagingSource<TT;TR;>;>;TP;Lkotlin/coroutines/Continuation<-Lkotlin/Unit;>;)Ljava/lang/Object; */
    public final Object invoke(InterfaceC5606j interfaceC5606j, PaginationInteractor.Parameters parameters, Continuation continuation) {
        PaginationInteractor$sharedPagingSourceFlow$1 paginationInteractor$sharedPagingSourceFlow$1 = new PaginationInteractor$sharedPagingSourceFlow$1(this.this$0, continuation);
        paginationInteractor$sharedPagingSourceFlow$1.L$0 = interfaceC5606j;
        paginationInteractor$sharedPagingSourceFlow$1.L$1 = parameters;
        return paginationInteractor$sharedPagingSourceFlow$1.invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
            CarPagingSource<T, R> carPagingSourceDoWork = this.this$0.doWork((PaginationInteractor.Parameters) this.L$1);
            this.L$0 = null;
            this.label = 1;
            if (interfaceC5606j.emit(carPagingSourceDoWork, this) == objM68194g) {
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

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Continuation<? super Unit> continuation) {
        return invoke((InterfaceC5606j) obj, (PaginationInteractor.Parameters) obj2, (Continuation) continuation);
    }
}
