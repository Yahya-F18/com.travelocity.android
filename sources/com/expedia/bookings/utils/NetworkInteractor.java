package com.expedia.bookings.utils;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.cars.utils.Navigation;
import com.google.android.gms.common.ConnectionResult;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: NetworkInteractor.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b'\u0018\u0000 \u0010*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002:\u0001\u0010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J.\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0005\u001a\u00028\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00028\u0000H¤@¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/utils/NetworkInteractor;", "P", "", "<init>", "()V", Navigation.CAR_SEARCH_PARAMS, "", "timeoutMs", "Law3/i;", "Lcom/expedia/bookings/utils/InvokeStatus;", "", "invoke", "(Ljava/lang/Object;J)Law3/i;", "executeSync", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doWork", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class NetworkInteractor<P> {
    public static final int $stable = 0;
    private static final long DEFAULT_TIMEOUT_MS = 120000;

    /* compiled from: NetworkInteractor.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/utils/InvokeStatus;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.NetworkInteractor$invoke$1", m123675f = "NetworkInteractor.kt", m123676l = {21, 27}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.NetworkInteractor$invoke$1 */
    public static final class C128731 extends SuspendLambda implements Function2<InterfaceC5606j<? super InvokeStatus<? extends Unit>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ P $params;
        final /* synthetic */ long $timeoutMs;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ NetworkInteractor<P> this$0;

        /* compiled from: NetworkInteractor.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.utils.NetworkInteractor$invoke$1$1", m123675f = "NetworkInteractor.kt", m123676l = {22, ConnectionResult.API_DISABLED, 24}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.utils.NetworkInteractor$invoke$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ InterfaceC5606j<InvokeStatus<Unit>> $$this$flow;
            final /* synthetic */ P $params;
            int label;
            final /* synthetic */ NetworkInteractor<P> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(InterfaceC5606j<? super InvokeStatus<Unit>> interfaceC5606j, NetworkInteractor<? super P> networkInteractor, P p14, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$$this$flow = interfaceC5606j;
                this.this$0 = networkInteractor;
                this.$params = p14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$$this$flow, this.this$0, this.$params, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
            
                if (r7.emit(r1, r6) != r0) goto L21;
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r6.label
                    r2 = 3
                    r3 = 1
                    r4 = 2
                    if (r1 == 0) goto L25
                    if (r1 == r3) goto L21
                    if (r1 == r4) goto L1d
                    if (r1 != r2) goto L15
                    kotlin.ResultKt.m122984b(r7)
                    goto L55
                L15:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1d:
                    kotlin.ResultKt.m122984b(r7)
                    goto L42
                L21:
                    kotlin.ResultKt.m122984b(r7)
                    goto L35
                L25:
                    kotlin.ResultKt.m122984b(r7)
                    aw3.j<com.expedia.bookings.utils.InvokeStatus<kotlin.Unit>> r7 = r6.$$this$flow
                    com.expedia.bookings.utils.InvokeStarted r1 = com.expedia.bookings.utils.InvokeStarted.INSTANCE
                    r6.label = r3
                    java.lang.Object r7 = r7.emit(r1, r6)
                    if (r7 != r0) goto L35
                    goto L54
                L35:
                    com.expedia.bookings.utils.NetworkInteractor<P> r7 = r6.this$0
                    P r1 = r6.$params
                    r6.label = r4
                    java.lang.Object r7 = r7.doWork(r1, r6)
                    if (r7 != r0) goto L42
                    goto L54
                L42:
                    aw3.j<com.expedia.bookings.utils.InvokeStatus<kotlin.Unit>> r7 = r6.$$this$flow
                    com.expedia.bookings.utils.InvokeSuccess r1 = new com.expedia.bookings.utils.InvokeSuccess
                    kotlin.Unit r3 = kotlin.Unit.f159932a
                    r5 = 0
                    r1.<init>(r3, r5, r4, r5)
                    r6.label = r2
                    java.lang.Object r6 = r7.emit(r1, r6)
                    if (r6 != r0) goto L55
                L54:
                    return r0
                L55:
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.NetworkInteractor.C128731.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C128731(long j14, NetworkInteractor<? super P> networkInteractor, P p14, Continuation<? super C128731> continuation) {
            super(2, continuation);
            this.$timeoutMs = j14;
            this.this$0 = networkInteractor;
            this.$params = p14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C128731 c128731 = new C128731(this.$timeoutMs, this.this$0, this.$params, continuation);
            c128731.L$0 = obj;
            return c128731;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super InvokeStatus<Unit>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C128731) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
        
            if (r9 == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            if (r1.emit(r2, r9) != r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
        
            return r0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [aw3.j] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r9v0, types: [com.expedia.bookings.utils.NetworkInteractor$invoke$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r9v1, types: [com.expedia.bookings.utils.NetworkInteractor$invoke$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r9v5 */
        /* JADX WARN: Type inference failed for: r9v7 */
        /* JADX WARN: Type inference failed for: r9v8 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.label
                r2 = 1
                r3 = 2
                r4 = 0
                if (r1 == 0) goto L25
                if (r1 == r2) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.m122984b(r10)
                goto L53
            L13:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1b:
                java.lang.Object r1 = r9.L$0
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                kotlin.ResultKt.m122984b(r10)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                goto L53
            L23:
                r10 = move-exception
                goto L43
            L25:
                kotlin.ResultKt.m122984b(r10)
                java.lang.Object r10 = r9.L$0
                r1 = r10
                aw3.j r1 = (aw3.InterfaceC5606j) r1
                long r5 = r9.$timeoutMs     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                com.expedia.bookings.utils.NetworkInteractor$invoke$1$1 r10 = new com.expedia.bookings.utils.NetworkInteractor$invoke$1$1     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                com.expedia.bookings.utils.NetworkInteractor<P> r7 = r9.this$0     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                P r8 = r9.$params     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                r10.<init>(r1, r7, r8, r4)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                r9.L$0 = r1     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                r9.label = r2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                java.lang.Object r9 = xv3.C84047b3.m264446c(r5, r10, r9)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                if (r9 != r0) goto L53
                goto L52
            L43:
                com.expedia.bookings.utils.InvokeError r2 = new com.expedia.bookings.utils.InvokeError
                r2.<init>(r10, r4, r3, r4)
                r9.L$0 = r4
                r9.label = r3
                java.lang.Object r9 = r1.emit(r2, r9)
                if (r9 != r0) goto L53
            L52:
                return r0
            L53:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.NetworkInteractor.C128731.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super InvokeStatus<? extends Unit>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super InvokeStatus<Unit>>) interfaceC5606j, continuation);
        }
    }

    /* compiled from: NetworkInteractor.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Law3/j;", "Lcom/expedia/bookings/utils/InvokeStatus;", "", "", "t", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.NetworkInteractor$invoke$2", m123675f = "NetworkInteractor.kt", m123676l = {29}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.NetworkInteractor$invoke$2 */
    public static final class C128742 extends SuspendLambda implements Function3<InterfaceC5606j<? super InvokeStatus<? extends Unit>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C128742(Continuation<? super C128742> continuation) {
            super(3, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super InvokeStatus<Unit>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C128742 c128742 = new C128742(continuation);
            c128742.L$0 = interfaceC5606j;
            c128742.L$1 = th4;
            return c128742.invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
                InvokeError invokeError = new InvokeError((Throwable) this.L$1, null, 2, 0 == true ? 1 : 0);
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

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super InvokeStatus<? extends Unit>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super InvokeStatus<Unit>>) interfaceC5606j, th4, continuation);
        }
    }

    public static /* synthetic */ InterfaceC5604i invoke$default(NetworkInteractor networkInteractor, Object obj, long j14, int i14, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
        }
        if ((i14 & 2) != 0) {
            j14 = DEFAULT_TIMEOUT_MS;
        }
        return networkInteractor.invoke(obj, j14);
    }

    public abstract Object doWork(P p14, @NotNull Continuation<? super Unit> continuation);

    public final Object executeSync(P p14, @NotNull Continuation<? super Unit> continuation) {
        Object objDoWork = doWork(p14, continuation);
        return objDoWork == C23268a.m68194g() ? objDoWork : Unit.f159932a;
    }

    @NotNull
    public final InterfaceC5604i<InvokeStatus<Unit>> invoke(P params, long timeoutMs) {
        return C5608k.m25688g(C5608k.m25659J(new C128731(timeoutMs, this, params, null)), new C128742(null));
    }
}
