package com.expedia.cars.domain;

import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.InvokeError;
import com.expedia.bookings.utils.InvokeStatus;
import com.expedia.bookings.utils.InvokeSuccess;
import com.expedia.cars.data.ServerResponse;
import com.expedia.cars.network.carapi.CarsServerException;
import com.expedia.cars.network.search.CarPagingSource;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: Add missing generic type declarations: [R, T] */
/* compiled from: Interactor.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m122960d2 = {"R", "", "T", "Law3/j;", "Lcom/expedia/bookings/utils/InvokeStatus;", "Lcom/expedia/cars/network/search/CarPagingSource;", "pagingSource", "", "<anonymous>", "(Law3/j;Lcom/expedia/cars/network/search/CarPagingSource;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.cars.domain.PaginationInteractor$responseFlow$1", m123675f = "Interactor.kt", m123676l = {53, 69, 73}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class PaginationInteractor$responseFlow$1<R, T> extends SuspendLambda implements Function3<InterfaceC5606j<? super InvokeStatus<? extends R>>, CarPagingSource<T, R>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* compiled from: Interactor.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n"}, m122960d2 = {"<anonymous>", "", "R", "res", "Lcom/expedia/cars/data/ServerResponse;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.cars.domain.PaginationInteractor$responseFlow$1$1", m123675f = "Interactor.kt", m123676l = {60}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.domain.PaginationInteractor$responseFlow$1$1 */
    public static final class C138011 extends SuspendLambda implements Function2<ServerResponse<R>, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC5606j<InvokeStatus<? extends R>> $$this$transformLatest;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C138011(InterfaceC5606j<? super InvokeStatus<? extends R>> interfaceC5606j, Continuation<? super C138011> continuation) {
            super(2, continuation);
            this.$$this$transformLatest = interfaceC5606j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C138011 c138011 = new C138011(this.$$this$transformLatest, continuation);
            c138011.L$0 = obj;
            return c138011;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ServerResponse<R> serverResponse, Continuation<? super Unit> continuation) {
            return ((C138011) create(serverResponse, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ServerResponse serverResponse = (ServerResponse) this.L$0;
                Exception error = serverResponse.getError();
                if (error != null) {
                    throw error;
                }
                if (serverResponse.getExtensionsMap() != null) {
                    InterfaceC5606j<InvokeStatus<? extends R>> interfaceC5606j = this.$$this$transformLatest;
                    InvokeSuccess invokeSuccess = new InvokeSuccess(serverResponse.getData(), serverResponse.getExtensionsMap());
                    this.label = 1;
                    if (interfaceC5606j.emit(invokeSuccess, this) == objM68194g) {
                        return objM68194g;
                    }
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

    /* compiled from: Interactor.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"R", "Law3/j;", "Lcom/expedia/cars/data/ServerResponse;", "", "t", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.domain.PaginationInteractor$responseFlow$1$2", m123675f = "Interactor.kt", m123676l = {Constants.MERCH_WEB_VIEW_REQUEST_CODE}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.domain.PaginationInteractor$responseFlow$1$2 */
    public static final class C138022 extends SuspendLambda implements Function3<InterfaceC5606j<? super ServerResponse<R>>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC5606j<InvokeStatus<? extends R>> $$this$transformLatest;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C138022(InterfaceC5606j<? super InvokeStatus<? extends R>> interfaceC5606j, Continuation<? super C138022> continuation) {
            super(3, continuation);
            this.$$this$transformLatest = interfaceC5606j;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super ServerResponse<R>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C138022 c138022 = new C138022(this.$$this$transformLatest, continuation);
            c138022.L$0 = th4;
            return c138022.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Throwable th4 = (Throwable) this.L$0;
                InterfaceC5606j<InvokeStatus<? extends R>> interfaceC5606j = this.$$this$transformLatest;
                CarsServerException carsServerException = th4 instanceof CarsServerException ? (CarsServerException) th4 : null;
                InvokeError invokeError = new InvokeError(th4, carsServerException != null ? carsServerException.getExtensions() : null);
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

    public PaginationInteractor$responseFlow$1(Continuation<? super PaginationInteractor$responseFlow$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC5606j<? super InvokeStatus<? extends R>> interfaceC5606j, CarPagingSource<T, R> carPagingSource, Continuation<? super Unit> continuation) {
        PaginationInteractor$responseFlow$1 paginationInteractor$responseFlow$1 = new PaginationInteractor$responseFlow$1(continuation);
        paginationInteractor$responseFlow$1.L$0 = interfaceC5606j;
        paginationInteractor$responseFlow$1.L$1 = carPagingSource;
        return paginationInteractor$responseFlow$1.invokeSuspend(Unit.f159932a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0076, code lost:
    
        if (aw3.C5608k.m25694j(r8, r7) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0088, code lost:
    
        if (r1.emit(r3, r7) != r0) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [aw3.j] */
    /* JADX WARN: Type inference failed for: r1v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r7.label
            r2 = 3
            r3 = 1
            r4 = 2
            r5 = 0
            if (r1 == 0) goto L39
            if (r1 == r3) goto L2a
            if (r1 == r4) goto L1f
            if (r1 != r2) goto L17
            kotlin.ResultKt.m122984b(r8)
            goto L93
        L17:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1f:
            java.lang.Object r1 = r7.L$0
            aw3.j r1 = (aw3.InterfaceC5606j) r1
            kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L8b
            goto L93
        L28:
            r8 = move-exception
            goto L79
        L2a:
            java.lang.Object r1 = r7.L$1
            com.expedia.cars.network.search.CarPagingSource r1 = (com.expedia.cars.network.search.CarPagingSource) r1
            java.lang.Object r3 = r7.L$0
            aw3.j r3 = (aw3.InterfaceC5606j) r3
            kotlin.ResultKt.m122984b(r8)     // Catch: java.lang.Exception -> L36 java.util.concurrent.CancellationException -> L8b
            goto L56
        L36:
            r8 = move-exception
            r1 = r3
            goto L79
        L39:
            kotlin.ResultKt.m122984b(r8)
            java.lang.Object r8 = r7.L$0
            r1 = r8
            aw3.j r1 = (aw3.InterfaceC5606j) r1
            java.lang.Object r8 = r7.L$1
            com.expedia.cars.network.search.CarPagingSource r8 = (com.expedia.cars.network.search.CarPagingSource) r8
            com.expedia.bookings.utils.InvokeStarted r6 = com.expedia.bookings.utils.InvokeStarted.INSTANCE     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L8b
            r7.L$0 = r1     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L8b
            r7.L$1 = r8     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L8b
            r7.label = r3     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L8b
            java.lang.Object r3 = r1.emit(r6, r7)     // Catch: java.lang.Exception -> L28 java.util.concurrent.CancellationException -> L8b
            if (r3 != r0) goto L54
            goto L8a
        L54:
            r3 = r1
            r1 = r8
        L56:
            aw3.i r8 = r1.getResponse()     // Catch: java.lang.Exception -> L36 java.util.concurrent.CancellationException -> L8b
            com.expedia.cars.domain.PaginationInteractor$responseFlow$1$1 r1 = new com.expedia.cars.domain.PaginationInteractor$responseFlow$1$1     // Catch: java.lang.Exception -> L36 java.util.concurrent.CancellationException -> L8b
            r1.<init>(r3, r5)     // Catch: java.lang.Exception -> L36 java.util.concurrent.CancellationException -> L8b
            aw3.i r8 = aw3.C5608k.m25669T(r8, r1)     // Catch: java.lang.Exception -> L36 java.util.concurrent.CancellationException -> L8b
            com.expedia.cars.domain.PaginationInteractor$responseFlow$1$2 r1 = new com.expedia.cars.domain.PaginationInteractor$responseFlow$1$2     // Catch: java.lang.Exception -> L36 java.util.concurrent.CancellationException -> L8b
            r1.<init>(r3, r5)     // Catch: java.lang.Exception -> L36 java.util.concurrent.CancellationException -> L8b
            aw3.i r8 = aw3.C5608k.m25688g(r8, r1)     // Catch: java.lang.Exception -> L36 java.util.concurrent.CancellationException -> L8b
            r7.L$0 = r3     // Catch: java.lang.Exception -> L36 java.util.concurrent.CancellationException -> L8b
            r7.L$1 = r5     // Catch: java.lang.Exception -> L36 java.util.concurrent.CancellationException -> L8b
            r7.label = r4     // Catch: java.lang.Exception -> L36 java.util.concurrent.CancellationException -> L8b
            java.lang.Object r7 = aw3.C5608k.m25694j(r8, r7)     // Catch: java.lang.Exception -> L36 java.util.concurrent.CancellationException -> L8b
            if (r7 != r0) goto L93
            goto L8a
        L79:
            com.expedia.bookings.utils.InvokeError r3 = new com.expedia.bookings.utils.InvokeError
            r3.<init>(r8, r5, r4, r5)
            r7.L$0 = r5
            r7.L$1 = r5
            r7.label = r2
            java.lang.Object r7 = r1.emit(r3, r7)
            if (r7 != r0) goto L93
        L8a:
            return r0
        L8b:
            r7 = move-exception
            java.lang.String r7 = r7.getMessage()
            com.expedia.bookings.platformfeatures.Log.m41489e(r7)
        L93:
            kotlin.Unit r7 = kotlin.Unit.f159932a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.domain.PaginationInteractor$responseFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
