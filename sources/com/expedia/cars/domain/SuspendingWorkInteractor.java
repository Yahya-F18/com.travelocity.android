package com.expedia.cars.domain;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.InvokeError;
import com.expedia.bookings.utils.InvokeStatus;
import com.expedia.bookings.utils.InvokeSuccess;
import com.expedia.bookings.utils.SubjectInteractor;
import com.expedia.cars.data.ServerResponse;
import com.expedia.cars.network.carapi.CarsServerException;
import com.expedia.cars.utils.Navigation;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: Interactor.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u000f*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u0004:\u0001\u000fB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\t2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f0\t2\u0006\u0010\b\u001a\u00028\u0000H¦@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/cars/domain/SuspendingWorkInteractor;", "", "P", "T", "Lcom/expedia/bookings/utils/SubjectInteractor;", "Lcom/expedia/bookings/utils/InvokeStatus;", "<init>", "()V", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "createObservable", "(Ljava/lang/Object;)Law3/i;", "Lcom/expedia/cars/data/ServerResponse;", "doWork", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class SuspendingWorkInteractor<P, T> extends SubjectInteractor<P, InvokeStatus<? extends T>> {
    public static final int $stable = 0;
    private static final long DEFAULT_TIMEOUT_MS = 120000;

    /* compiled from: Interactor.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Law3/j;", "Lcom/expedia/bookings/utils/InvokeStatus;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1", m123675f = "Interactor.kt", m123676l = {97, 112}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1 */
    public static final class C138031 extends SuspendLambda implements Function2<InterfaceC5606j<? super InvokeStatus<? extends T>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ P $params;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SuspendingWorkInteractor<P, T> this$0;

        /* compiled from: Interactor.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1$1", m123675f = "Interactor.kt", m123676l = {98, 100, 109}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ InterfaceC5606j<InvokeStatus<? extends T>> $$this$flow;
            final /* synthetic */ P $params;
            int label;
            final /* synthetic */ SuspendingWorkInteractor<P, T> this$0;

            /* compiled from: Interactor.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n"}, m122960d2 = {"<anonymous>", "", "T", "it", "Lcom/expedia/cars/data/ServerResponse;"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1$1$1", m123675f = "Interactor.kt", m123676l = {101}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C894321 extends SuspendLambda implements Function2<ServerResponse<T>, Continuation<? super Unit>, Object> {
                final /* synthetic */ InterfaceC5606j<InvokeStatus<? extends T>> $$this$flow;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C894321(InterfaceC5606j<? super InvokeStatus<? extends T>> interfaceC5606j, Continuation<? super C894321> continuation) {
                    super(2, continuation);
                    this.$$this$flow = interfaceC5606j;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C894321 c894321 = new C894321(this.$$this$flow, continuation);
                    c894321.L$0 = obj;
                    return c894321;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ServerResponse<T> serverResponse, Continuation<? super Unit> continuation) {
                    return ((C894321) create(serverResponse, continuation)).invokeSuspend(Unit.f159932a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.label;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        ServerResponse serverResponse = (ServerResponse) this.L$0;
                        InterfaceC5606j<InvokeStatus<? extends T>> interfaceC5606j = this.$$this$flow;
                        InvokeSuccess invokeSuccess = new InvokeSuccess(serverResponse.getData(), serverResponse.getExtensionsMap());
                        this.label = 1;
                        if (interfaceC5606j.emit(invokeSuccess, this) == objM68194g) {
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

            /* compiled from: Interactor.kt */
            @Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"T", "Law3/j;", "Lcom/expedia/cars/data/ServerResponse;", "", "t", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1$1$2", m123675f = "Interactor.kt", m123676l = {103}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1$1$2, reason: invalid class name */
            public static final class AnonymousClass2 extends SuspendLambda implements Function3<InterfaceC5606j<? super ServerResponse<T>>, Throwable, Continuation<? super Unit>, Object> {
                final /* synthetic */ InterfaceC5606j<InvokeStatus<? extends T>> $$this$flow;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public AnonymousClass2(InterfaceC5606j<? super InvokeStatus<? extends T>> interfaceC5606j, Continuation<? super AnonymousClass2> continuation) {
                    super(3, continuation);
                    this.$$this$flow = interfaceC5606j;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(InterfaceC5606j<? super ServerResponse<T>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$$this$flow, continuation);
                    anonymousClass2.L$0 = th4;
                    return anonymousClass2.invokeSuspend(Unit.f159932a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.label;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        Throwable th4 = (Throwable) this.L$0;
                        InterfaceC5606j<InvokeStatus<? extends T>> interfaceC5606j = this.$$this$flow;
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(InterfaceC5606j<? super InvokeStatus<? extends T>> interfaceC5606j, SuspendingWorkInteractor<P, T> suspendingWorkInteractor, P p14, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$$this$flow = interfaceC5606j;
                this.this$0 = suspendingWorkInteractor;
                this.$params = p14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$$this$flow, this.this$0, this.$params, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
            
                if (aw3.C5608k.m25694j(r6, r5) != r0) goto L21;
             */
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
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L25
                    if (r1 == r4) goto L21
                    if (r1 == r3) goto L1d
                    if (r1 != r2) goto L15
                    kotlin.ResultKt.m122984b(r6)
                    goto L64
                L15:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L1d:
                    kotlin.ResultKt.m122984b(r6)
                    goto L42
                L21:
                    kotlin.ResultKt.m122984b(r6)
                    goto L35
                L25:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j<com.expedia.bookings.utils.InvokeStatus<? extends T>> r6 = r5.$$this$flow
                    com.expedia.bookings.utils.InvokeStarted r1 = com.expedia.bookings.utils.InvokeStarted.INSTANCE
                    r5.label = r4
                    java.lang.Object r6 = r6.emit(r1, r5)
                    if (r6 != r0) goto L35
                    goto L63
                L35:
                    com.expedia.cars.domain.SuspendingWorkInteractor<P, T> r6 = r5.this$0
                    P r1 = r5.$params
                    r5.label = r3
                    java.lang.Object r6 = r6.doWork(r1, r5)
                    if (r6 != r0) goto L42
                    goto L63
                L42:
                    aw3.i r6 = (aw3.InterfaceC5604i) r6
                    com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1$1$1 r1 = new com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1$1$1
                    aw3.j<com.expedia.bookings.utils.InvokeStatus<? extends T>> r3 = r5.$$this$flow
                    r4 = 0
                    r1.<init>(r3, r4)
                    aw3.i r6 = aw3.C5608k.m25669T(r6, r1)
                    com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1$1$2 r1 = new com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1$1$2
                    aw3.j<com.expedia.bookings.utils.InvokeStatus<? extends T>> r3 = r5.$$this$flow
                    r1.<init>(r3, r4)
                    aw3.i r6 = aw3.C5608k.m25688g(r6, r1)
                    r5.label = r2
                    java.lang.Object r5 = aw3.C5608k.m25694j(r6, r5)
                    if (r5 != r0) goto L64
                L63:
                    return r0
                L64:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.domain.SuspendingWorkInteractor.C138031.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C138031(SuspendingWorkInteractor<P, T> suspendingWorkInteractor, P p14, Continuation<? super C138031> continuation) {
            super(2, continuation);
            this.this$0 = suspendingWorkInteractor;
            this.$params = p14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C138031 c138031 = new C138031(this.this$0, this.$params, continuation);
            c138031.L$0 = obj;
            return c138031;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super InvokeStatus<? extends T>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C138031) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
        
            if (r7 == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
        
            if (r1.emit(r2, r7) != r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
        
            return r0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [aw3.j] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r7v0, types: [com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v1, types: [com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r7v7 */
        /* JADX WARN: Type inference failed for: r7v8 */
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
                r2 = 1
                r3 = 2
                r4 = 0
                if (r1 == 0) goto L25
                if (r1 == r2) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.m122984b(r8)
                goto L54
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                java.lang.Object r1 = r7.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r8)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                goto L54
            L23:
                r8 = move-exception
                goto L44
            L25:
                kotlin.ResultKt.m122984b(r8)
                java.lang.Object r8 = r7.L$0
                r1 = r8
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1$1 r8 = new com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$1$1     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                com.expedia.cars.domain.SuspendingWorkInteractor<P, T> r5 = r7.this$0     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                P r6 = r7.$params     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                r8.<init>(r1, r5, r6, r4)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                r7.L$0 = r1     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                r7.label = r2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                r5 = 120000(0x1d4c0, double:5.9288E-319)
                java.lang.Object r7 = xv3.C84047b3.m264446c(r5, r8, r7)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                if (r7 != r0) goto L54
                goto L53
            L44:
                com.expedia.bookings.utils.InvokeError r2 = new com.expedia.bookings.utils.InvokeError
                r2.<init>(r8, r4, r3, r4)
                r7.L$0 = r4
                r7.label = r3
                java.lang.Object r7 = r1.emit(r2, r7)
                if (r7 != r0) goto L54
            L53:
                return r0
            L54:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.domain.SuspendingWorkInteractor.C138031.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: Interactor.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"T", "Law3/j;", "Lcom/expedia/bookings/utils/InvokeStatus;", "", "t", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$2", m123675f = "Interactor.kt", m123676l = {115}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.cars.domain.SuspendingWorkInteractor$createObservable$2 */
    public static final class C138042 extends SuspendLambda implements Function3<InterfaceC5606j<? super InvokeStatus<? extends T>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C138042(Continuation<? super C138042> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super InvokeStatus<? extends T>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C138042 c138042 = new C138042(continuation);
            c138042.L$0 = interfaceC5606j;
            c138042.L$1 = th4;
            return c138042.invokeSuspend(Unit.f159932a);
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

    @Override // com.expedia.bookings.utils.SubjectInteractor
    @NotNull
    public InterfaceC5604i<InvokeStatus<T>> createObservable(@NotNull P params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C5608k.m25688g(C5608k.m25659J(new C138031(this, params, null)), new C138042(null));
    }

    public abstract Object doWork(@NotNull P p14, @NotNull Continuation<? super InterfaceC5604i<ServerResponse<T>>> continuation);
}
