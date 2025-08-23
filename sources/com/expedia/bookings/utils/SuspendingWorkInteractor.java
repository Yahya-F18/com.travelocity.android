package com.expedia.bookings.utils;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: NetworkInteractor.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u000f*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00050\u0004:\u0001\u000fB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00050\t2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f0\t2\u0006\u0010\b\u001a\u00028\u0000H¦@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/utils/SuspendingWorkInteractor;", "", "P", "T", "Lcom/expedia/bookings/utils/SubjectInteractor;", "Lcom/expedia/bookings/utils/InvokeStatus;", "<init>", "()V", Navigation.CAR_SEARCH_PARAMS, "Law3/i;", "createObservable", "(Ljava/lang/Object;)Law3/i;", "Luz2/d;", "doWork", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class SuspendingWorkInteractor<P, T> extends SubjectInteractor<P, InvokeStatus<? extends T>> {
    public static final int $stable = 0;
    private static final long DEFAULT_TIMEOUT_MS = 120000;

    /* compiled from: NetworkInteractor.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Law3/j;", "Lcom/expedia/bookings/utils/InvokeStatus;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$1", m123675f = "NetworkInteractor.kt", m123676l = {66, 75}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$1 */
    public static final class C128871 extends SuspendLambda implements Function2<InterfaceC5606j<? super InvokeStatus<? extends T>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ P $params;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SuspendingWorkInteractor<P, T> this$0;

        /* compiled from: NetworkInteractor.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Law3/i;", "", "<anonymous>", "(Lxv3/o0;)Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$1$1", m123675f = "NetworkInteractor.kt", m123676l = {67, 68}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super InterfaceC5604i<? extends Unit>>, Object> {
            final /* synthetic */ InterfaceC5606j<InvokeStatus<? extends T>> $$this$flow;
            final /* synthetic */ P $params;
            int label;
            final /* synthetic */ SuspendingWorkInteractor<P, T> this$0;

            /* compiled from: NetworkInteractor.kt */
            @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "", "", "it", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$1$1$2", m123675f = "NetworkInteractor.kt", m123676l = {71}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$1$1$2, reason: invalid class name */
            public static final class AnonymousClass2 extends SuspendLambda implements Function3<InterfaceC5606j<? super Unit>, Throwable, Continuation<? super Unit>, Object> {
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
                public final Object invoke(InterfaceC5606j<? super Unit> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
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
                        InvokeError invokeError = new InvokeError(th4, null, 2, null);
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

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<? extends Unit>> continuation) {
                return invoke2(interfaceC84103o0, (Continuation<? super InterfaceC5604i<Unit>>) continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
            
                if (r5 == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r4.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r5)
                    goto L3b
                L12:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L1a:
                    kotlin.ResultKt.m122984b(r5)
                    goto L2e
                L1e:
                    kotlin.ResultKt.m122984b(r5)
                    aw3.j<com.expedia.bookings.utils.InvokeStatus<? extends T>> r5 = r4.$$this$flow
                    com.expedia.bookings.utils.InvokeStarted r1 = com.expedia.bookings.utils.InvokeStarted.INSTANCE
                    r4.label = r3
                    java.lang.Object r5 = r5.emit(r1, r4)
                    if (r5 != r0) goto L2e
                    goto L3a
                L2e:
                    com.expedia.bookings.utils.SuspendingWorkInteractor<P, T> r5 = r4.this$0
                    P r1 = r4.$params
                    r4.label = r2
                    java.lang.Object r5 = r5.doWork(r1, r4)
                    if (r5 != r0) goto L3b
                L3a:
                    return r0
                L3b:
                    aw3.i r5 = (aw3.InterfaceC5604i) r5
                    aw3.j<com.expedia.bookings.utils.InvokeStatus<? extends T>> r0 = r4.$$this$flow
                    com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$1$1$invokeSuspend$$inlined$map$1 r1 = new com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$1$1$invokeSuspend$$inlined$map$1
                    r1.<init>()
                    com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$1$1$2 r5 = new com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$1$1$2
                    aw3.j<com.expedia.bookings.utils.InvokeStatus<? extends T>> r4 = r4.$$this$flow
                    r0 = 0
                    r5.<init>(r4, r0)
                    aw3.i r4 = aw3.C5608k.m25688g(r1, r5)
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.SuspendingWorkInteractor.C128871.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC84103o0 interfaceC84103o0, Continuation<? super InterfaceC5604i<Unit>> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C128871(SuspendingWorkInteractor<P, T> suspendingWorkInteractor, P p14, Continuation<? super C128871> continuation) {
            super(2, continuation);
            this.this$0 = suspendingWorkInteractor;
            this.$params = p14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C128871 c128871 = new C128871(this.this$0, this.$params, continuation);
            c128871.L$0 = obj;
            return c128871;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super InvokeStatus<? extends T>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C128871) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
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
        /* JADX WARN: Type inference failed for: r7v0, types: [com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v1, types: [com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$1, kotlin.coroutines.Continuation] */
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
                com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$1$1 r8 = new com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$1$1     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
                com.expedia.bookings.utils.SuspendingWorkInteractor<P, T> r5 = r7.this$0     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L23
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
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.SuspendingWorkInteractor.C128871.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: NetworkInteractor.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"T", "Law3/j;", "Lcom/expedia/bookings/utils/InvokeStatus;", "", "t", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$2", m123675f = "NetworkInteractor.kt", m123676l = {78}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.SuspendingWorkInteractor$createObservable$2 */
    public static final class C128882 extends SuspendLambda implements Function3<InterfaceC5606j<? super InvokeStatus<? extends T>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C128882(Continuation<? super C128882> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super InvokeStatus<? extends T>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C128882 c128882 = new C128882(continuation);
            c128882.L$0 = interfaceC5606j;
            c128882.L$1 = th4;
            return c128882.invokeSuspend(Unit.f159932a);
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
        return C5608k.m25688g(C5608k.m25659J(new C128871(this, params, null)), new C128882(null));
    }

    public abstract Object doWork(@NotNull P p14, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends T>>> continuation);
}
