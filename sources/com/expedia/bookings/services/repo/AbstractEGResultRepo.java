package com.expedia.bookings.services.repo;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.appsflyer.attribution.RequestError;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractEGResultRepo.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b0\n2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\n2\u0006\u0010\t\u001a\u00028\u0000H$¢\u0006\u0004\b\u000e\u0010\rJ\u0018\u0010\u000f\u001a\u00028\u00022\u0006\u0010\t\u001a\u00028\u0000H¤@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u0002H$¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00028\u0000H$¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00028\u0002H$¢\u0006\u0004\b\u001c\u0010\u0016J\u0017\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00028\u0002H$¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010 \u001a\u00020\u00192\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00028\u0001H¤@¢\u0006\u0004\b \u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/services/repo/AbstractEGResultRepo;", "P", "R", "T", "Lcom/expedia/bookings/services/repo/EGResultRepo;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "load", "(Ljava/lang/Object;)Law3/i;", "loadOfflineData", "fetch", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ReqResponseLog.KEY_RESPONSE, "parseResponse", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "shouldFetch", "(Ljava/lang/Object;)Z", "", "t", "", "onError", "(Ljava/lang/Throwable;Ljava/lang/Object;)V", "isError", "throwOnError", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "result", "save", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class AbstractEGResultRepo<P, R, T> implements EGResultRepo<P, R> {

    @NotNull
    private final CoroutineContext coroutineContext;

    /* compiled from: AbstractEGResultRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"R", "Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.repo.AbstractEGResultRepo$load$1", m123675f = "AbstractEGResultRepo.kt", m123676l = {19, 21, 22, 25, 30, 31, 36}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.services.repo.AbstractEGResultRepo$load$1 */
    public static final class C125761 extends SuspendLambda implements Function2<InterfaceC5606j<? super EGResult<? extends R>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ P $params;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ AbstractEGResultRepo<P, R, T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C125761(AbstractEGResultRepo<? super P, R, T> abstractEGResultRepo, P p14, Continuation<? super C125761> continuation) {
            super(2, continuation);
            this.this$0 = abstractEGResultRepo;
            this.$params = p14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C125761 c125761 = new C125761(this.this$0, this.$params, continuation);
            c125761.L$0 = obj;
            return c125761;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super EGResult<? extends R>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C125761) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
        
            if (aw3.C5608k.m25712y(r1, r3, r7) == r0) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00ce, code lost:
        
            if (aw3.C5608k.m25712y(r3, r5, r7) == r0) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0101, code lost:
        
            if (aw3.C5608k.m25712y(r3, r4, r7) != r0) goto L40;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0093 A[PHI: r1
  0x0093: PHI (r1v8 aw3.j) = (r1v5 aw3.j), (r1v10 aw3.j) binds: [B:24:0x0090, B:10:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00d1  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r1 r8
  0x0029: PHI (r1v11 aw3.j) = (r1v8 aw3.j), (r1v20 aw3.j) binds: [B:27:0x00a0, B:8:0x0022] A[DONT_GENERATE, DONT_INLINE]
  0x0029: PHI (r8v12 java.lang.Object) = (r8v11 java.lang.Object), (r8v0 java.lang.Object) binds: [B:27:0x00a0, B:8:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(final java.lang.Object r8) {
            /*
                Method dump skipped, instructions count: 284
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.repo.AbstractEGResultRepo.C125761.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: AbstractEGResultRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"R", "Law3/j;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "t", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.services.repo.AbstractEGResultRepo$load$2", m123675f = "AbstractEGResultRepo.kt", m123676l = {RequestError.NO_DEV_KEY}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.services.repo.AbstractEGResultRepo$load$2 */
    public static final class C125772 extends SuspendLambda implements Function3<InterfaceC5606j<? super EGResult<? extends R>>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ P $params;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;
        final /* synthetic */ AbstractEGResultRepo<P, R, T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C125772(AbstractEGResultRepo<? super P, R, T> abstractEGResultRepo, P p14, Continuation<? super C125772> continuation) {
            super(3, continuation);
            this.this$0 = abstractEGResultRepo;
            this.$params = p14;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super EGResult<? extends R>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C125772 c125772 = new C125772(this.this$0, this.$params, continuation);
            c125772.L$0 = interfaceC5606j;
            c125772.L$1 = th4;
            return c125772.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                final Throwable th4 = (Throwable) this.L$1;
                this.this$0.onError(th4, this.$params);
                final InterfaceC5604i<R> interfaceC5604iLoadOfflineData = this.this$0.loadOfflineData(this.$params);
                InterfaceC5604i<EGResult.Error<? extends R>> interfaceC5604i = new InterfaceC5604i<EGResult.Error<? extends R>>() { // from class: com.expedia.bookings.services.repo.AbstractEGResultRepo$load$2$invokeSuspend$$inlined$map$1

                    /* compiled from: Emitters.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.services.repo.AbstractEGResultRepo$load$2$invokeSuspend$$inlined$map$1$2 */
                    public static final class C125752<T> implements InterfaceC5606j {
                        final /* synthetic */ Throwable $t$inlined;
                        final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @DebugMetadata(m123674c = "com.expedia.bookings.services.repo.AbstractEGResultRepo$load$2$invokeSuspend$$inlined$map$1$2", m123675f = "AbstractEGResultRepo.kt", m123676l = {50}, m123677m = "emit")
                        /* renamed from: com.expedia.bookings.services.repo.AbstractEGResultRepo$load$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return C125752.this.emit(null, this);
                            }
                        }

                        public C125752(InterfaceC5606j interfaceC5606j, Throwable th4) {
                            this.$this_unsafeFlow = interfaceC5606j;
                            this.$t$inlined = th4;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // aw3.InterfaceC5606j
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof com.expedia.bookings.services.repo.AbstractEGResultRepo$load$2$invokeSuspend$$inlined$map$1.C125752.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.expedia.bookings.services.repo.AbstractEGResultRepo$load$2$invokeSuspend$$inlined$map$1$2$1 r0 = (com.expedia.bookings.services.repo.AbstractEGResultRepo$load$2$invokeSuspend$$inlined$map$1.C125752.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.expedia.bookings.services.repo.AbstractEGResultRepo$load$2$invokeSuspend$$inlined$map$1$2$1 r0 = new com.expedia.bookings.services.repo.AbstractEGResultRepo$load$2$invokeSuspend$$inlined$map$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = du3.C23268a.m68194g()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.m122984b(r6)
                                goto L46
                            L29:
                                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                r4.<init>(r5)
                                throw r4
                            L31:
                                kotlin.ResultKt.m122984b(r6)
                                aw3.j r6 = r4.$this_unsafeFlow
                                com.expedia.bookings.platformfeatures.result.EGResult$Error r2 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
                                java.lang.Throwable r4 = r4.$t$inlined
                                r2.<init>(r5, r4)
                                r0.label = r3
                                java.lang.Object r4 = r6.emit(r2, r0)
                                if (r4 != r1) goto L46
                                return r1
                            L46:
                                kotlin.Unit r4 = kotlin.Unit.f159932a
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.services.repo.AbstractEGResultRepo$load$2$invokeSuspend$$inlined$map$1.C125752.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // aw3.InterfaceC5604i
                    public Object collect(InterfaceC5606j interfaceC5606j2, Continuation continuation) {
                        Object objCollect = interfaceC5604iLoadOfflineData.collect(new C125752(interfaceC5606j2, th4), continuation);
                        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
                    }
                };
                this.L$0 = null;
                this.label = 1;
                if (C5608k.m25712y(interfaceC5606j, interfaceC5604i, this) == objM68194g) {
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

    public AbstractEGResultRepo(@NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.coroutineContext = coroutineContext;
    }

    public abstract Object fetch(P p14, @NotNull Continuation<? super T> continuation);

    public abstract boolean isError(T response);

    @Override // com.expedia.bookings.services.repo.EGResultRepo
    @NotNull
    public final InterfaceC5604i<EGResult<R>> load(P params) {
        return C5608k.m25663N(C5608k.m25688g(C5608k.m25659J(new C125761(this, params, null)), new C125772(this, params, null)), this.coroutineContext);
    }

    @NotNull
    public abstract InterfaceC5604i<R> loadOfflineData(P params);

    public void onError(@NotNull Throwable t14, P params) {
        Intrinsics.checkNotNullParameter(t14, "t");
    }

    public abstract R parseResponse(T response);

    public abstract Object save(P p14, R r14, @NotNull Continuation<? super Unit> continuation);

    public abstract boolean shouldFetch(P params);

    @NotNull
    public abstract Throwable throwOnError(T response);
}
