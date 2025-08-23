package com.expedia.bookings.utils;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.time.Duration;
import xv3.C84143y0;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: FlowExt.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Law3/j;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.utils.FlowExtKt$retryWhenWithExponentialBackoff$1", m123675f = "FlowExt.kt", m123676l = {740}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlowExtKt$retryWhenWithExponentialBackoff$1<T> extends SuspendLambda implements Function2<InterfaceC5606j<? super T>, Continuation<? super Unit>, Object> {
    final /* synthetic */ double $factor;
    final /* synthetic */ long $initialDelay;
    final /* synthetic */ long $maxDelay;
    final /* synthetic */ Function4<InterfaceC5606j<? super T>, Throwable, Long, Continuation<? super Boolean>, Object> $predicate;
    final /* synthetic */ InterfaceC5604i<T> $this_retryWhenWithExponentialBackoff;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: FlowExt.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"T", "Law3/j;", "", "cause", "", "attempt", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;J)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.FlowExtKt$retryWhenWithExponentialBackoff$1$1", m123675f = "FlowExt.kt", m123676l = {734, 736}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.FlowExtKt$retryWhenWithExponentialBackoff$1$1 */
    public static final class C128681 extends SuspendLambda implements Function4<InterfaceC5606j<? super T>, Throwable, Long, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Ref.LongRef $currentDelay;
        final /* synthetic */ double $factor;
        final /* synthetic */ long $maxDelay;
        final /* synthetic */ Function4<InterfaceC5606j<? super T>, Throwable, Long, Continuation<? super Boolean>, Object> $predicate;
        double D$0;
        /* synthetic */ long J$0;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C128681(Function4<? super InterfaceC5606j<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> function4, Ref.LongRef longRef, double d14, long j14, Continuation<? super C128681> continuation) {
            super(4, continuation);
            this.$predicate = function4;
            this.$currentDelay = longRef;
            this.$factor = d14;
            this.$maxDelay = j14;
        }

        public final Object invoke(InterfaceC5606j<? super T> interfaceC5606j, Throwable th4, long j14, Continuation<? super Boolean> continuation) {
            C128681 c128681 = new C128681(this.$predicate, this.$currentDelay, this.$factor, this.$maxDelay, continuation);
            c128681.L$0 = interfaceC5606j;
            c128681.L$1 = th4;
            c128681.J$0 = j14;
            return c128681.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.LongRef longRef;
            Object obj2;
            double d14;
            long j14;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j<? super T> interfaceC5606j = (InterfaceC5606j) this.L$0;
                Throwable th4 = (Throwable) this.L$1;
                long j15 = this.J$0;
                Function4<InterfaceC5606j<? super T>, Throwable, Long, Continuation<? super Boolean>, Object> function4 = this.$predicate;
                Long lM123673e = Boxing.m123673e(j15);
                this.L$0 = null;
                this.label = 1;
                obj = function4.invoke(interfaceC5606j, th4, lM123673e, this);
                if (obj != objM68194g) {
                }
                return objM68194g;
            }
            if (i14 != 1) {
                if (i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j14 = this.J$0;
                d14 = this.D$0;
                longRef = (Ref.LongRef) this.L$1;
                obj2 = this.L$0;
                ResultKt.m122984b(obj);
                longRef.f160327d = ((Duration) C41123b.m123976n(Duration.m130472m(Duration.m130460R(longRef.f160327d, d14)), Duration.m130472m(j14))).getRawValue();
                return obj2;
            }
            ResultKt.m122984b(obj);
            longRef = this.$currentDelay;
            double d15 = this.$factor;
            long j16 = this.$maxDelay;
            if (!((Boolean) obj).booleanValue()) {
                return obj;
            }
            long j17 = longRef.f160327d;
            this.L$0 = obj;
            this.L$1 = longRef;
            this.D$0 = d15;
            this.J$0 = j16;
            this.label = 2;
            if (C84143y0.m264761c(j17, this) != objM68194g) {
                obj2 = obj;
                d14 = d15;
                j14 = j16;
                longRef.f160327d = ((Duration) C41123b.m123976n(Duration.m130472m(Duration.m130460R(longRef.f160327d, d14)), Duration.m130472m(j14))).getRawValue();
                return obj2;
            }
            return objM68194g;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Throwable th4, Long l14, Continuation<? super Boolean> continuation) {
            return invoke((InterfaceC5606j) obj, th4, l14.longValue(), continuation);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowExtKt$retryWhenWithExponentialBackoff$1(long j14, InterfaceC5604i<? extends T> interfaceC5604i, Function4<? super InterfaceC5606j<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> function4, double d14, long j15, Continuation<? super FlowExtKt$retryWhenWithExponentialBackoff$1> continuation) {
        super(2, continuation);
        this.$initialDelay = j14;
        this.$this_retryWhenWithExponentialBackoff = interfaceC5604i;
        this.$predicate = function4;
        this.$factor = d14;
        this.$maxDelay = j15;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FlowExtKt$retryWhenWithExponentialBackoff$1 flowExtKt$retryWhenWithExponentialBackoff$1 = new FlowExtKt$retryWhenWithExponentialBackoff$1(this.$initialDelay, this.$this_retryWhenWithExponentialBackoff, this.$predicate, this.$factor, this.$maxDelay, continuation);
        flowExtKt$retryWhenWithExponentialBackoff$1.L$0 = obj;
        return flowExtKt$retryWhenWithExponentialBackoff$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super Unit> continuation) {
        return ((FlowExtKt$retryWhenWithExponentialBackoff$1) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.L$0;
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.f160327d = this.$initialDelay;
            InterfaceC5604i interfaceC5604iM25675Z = C5608k.m25675Z(this.$this_retryWhenWithExponentialBackoff, new C128681(this.$predicate, longRef, this.$factor, this.$maxDelay, null));
            this.label = 1;
            if (C5608k.m25712y(interfaceC5606j, interfaceC5604iM25675Z, this) == objM68194g) {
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
