package ew3;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.ReqResponseLog;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import dw3.C23605a;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rx3.InterfaceC66731b;
import rx3.InterfaceC66732c;
import xv3.AbstractC84038a;
import xv3.C84056d2;
import xv3.C84106p;

/* compiled from: ReactiveFlow.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B-\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u000b\u0010!\u001a\u00020 8\u0002X\u0082\u0004R\u0019\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00130 8\u0002X\u0082\u0004¨\u0006#"}, m122960d2 = {"Lew3/c;", "T", "Lrx3/c;", "Lxv3/a;", "", "Law3/i;", CancelUrlParams.flow, "Lrx3/b;", "subscriber", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Law3/i;Lrx3/b;Lkotlin/coroutines/CoroutineContext;)V", "cancel", "()V", "", "n", ReqResponseLog.KEY_REQUEST, "(J)V", "Lkotlin/coroutines/Continuation;", "f1", "()Lkotlin/coroutines/Continuation;", "g1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e1", "g", "Law3/i;", "h", "Lrx3/b;", "", "cancellationRequested", "Z", "", "requested", "producer", "kotlinx-coroutines-reactive"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ew3.c */
/* loaded from: classes11.dex */
public final class C25874c<T> extends AbstractC84038a<Unit> implements InterfaceC66732c {

    /* renamed from: i */
    public static final /* synthetic */ AtomicLongFieldUpdater f93704i = AtomicLongFieldUpdater.newUpdater(C25874c.class, "requested$volatile");

    /* renamed from: j */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f93705j = AtomicReferenceFieldUpdater.newUpdater(C25874c.class, Object.class, "producer$volatile");
    private volatile boolean cancellationRequested;

    /* renamed from: g, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final InterfaceC5604i<T> flow;

    /* renamed from: h, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final InterfaceC66731b<? super T> subscriber;
    private volatile /* synthetic */ Object producer$volatile;
    private volatile /* synthetic */ long requested$volatile;

    /* compiled from: ReactiveFlow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ew3.c$a */
    public static final class a<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ C25874c<T> f93708d;

        public a(C25874c<T> c25874c) {
            this.f93708d = c25874c;
        }

        @Override // aw3.InterfaceC5606j
        public final Object emit(T t14, Continuation<? super Unit> continuation) {
            this.f93708d.subscriber.onNext(t14);
            if (C25874c.m76691i1().decrementAndGet(this.f93708d) > 0) {
                C84056d2.m264474k(this.f93708d.getCoroutineContext());
                return Unit.f159932a;
            }
            C25874c<T> c25874c = this.f93708d;
            C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
            c84106p.m264689B();
            C25874c.m76690h1().set(c25874c, c84106p);
            Object objM264711u = c84106p.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
        }
    }

    /* compiled from: Continuation.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b¸\u0006\u0000"}, m122960d2 = {"kotlin/coroutines/ContinuationKt$Continuation$1", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "result", "", "resumeWith", "(Ljava/lang/Object;)V", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "kotlin-stdlib"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ew3.c$b */
    public static final class b implements Continuation<Unit> {

        /* renamed from: d */
        public final /* synthetic */ CoroutineContext f93709d;

        /* renamed from: e */
        public final /* synthetic */ C25874c f93710e;

        public b(CoroutineContext coroutineContext, C25874c c25874c) {
            this.f93709d = coroutineContext;
            this.f93710e = c25874c;
        }

        @Override // kotlin.coroutines.Continuation
        /* renamed from: getContext, reason: from getter */
        public CoroutineContext getF93709d() {
            return this.f93709d;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object result) throws Throwable {
            C23605a.m69405c(new c(this.f93710e), this.f93710e);
        }
    }

    /* compiled from: ReactiveFlow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ew3.c$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {
        public c(Object obj) {
            super(1, obj, C25874c.class, "flowProcessing", "flowProcessing(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C25874c) this.receiver).m76694g1(continuation);
        }
    }

    /* compiled from: ReactiveFlow.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.reactive.FlowSubscription", m123675f = "ReactiveFlow.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED}, m123677m = "flowProcessing")
    /* renamed from: ew3.c$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f93711d;

        /* renamed from: e */
        public /* synthetic */ Object f93712e;

        /* renamed from: f */
        public final /* synthetic */ C25874c<T> f93713f;

        /* renamed from: g */
        public int f93714g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C25874c<T> c25874c, Continuation<? super d> continuation) {
            super(continuation);
            this.f93713f = c25874c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f93712e = obj;
            this.f93714g |= Integer.MIN_VALUE;
            return this.f93713f.m76694g1(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C25874c(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull InterfaceC66731b<? super T> interfaceC66731b, @NotNull CoroutineContext coroutineContext) {
        super(coroutineContext, false, true);
        this.flow = interfaceC5604i;
        this.subscriber = interfaceC66731b;
        this.producer$volatile = m76693f1();
    }

    /* renamed from: h1 */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m76690h1() {
        return f93705j;
    }

    /* renamed from: i1 */
    public static final /* synthetic */ AtomicLongFieldUpdater m76691i1() {
        return f93704i;
    }

    @Override // rx3.InterfaceC66732c
    public void cancel() throws Throwable {
        this.cancellationRequested = true;
        mo264434d(null);
    }

    /* renamed from: e1 */
    public final Object m76692e1(Continuation<? super Unit> continuation) {
        Object objCollect = this.flow.collect(new a(this), continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    /* renamed from: f1 */
    public final Continuation<Unit> m76693f1() {
        return new b(getCoroutineContext(), this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: g1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m76694g1(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ew3.C25874c.d
            if (r0 == 0) goto L13
            r0 = r5
            ew3.c$d r0 = (ew3.C25874c.d) r0
            int r1 = r0.f93714g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f93714g = r1
            goto L18
        L13:
            ew3.c$d r0 = new ew3.c$d
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f93712e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f93714g
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.f93711d
            ew3.c r4 = (ew3.C25874c) r4
            kotlin.ResultKt.m122984b(r5)     // Catch: java.lang.Throwable -> L2d
            goto L45
        L2d:
            r5 = move-exception
            goto L56
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.m122984b(r5)
            r0.f93711d = r4     // Catch: java.lang.Throwable -> L2d
            r0.f93714g = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r5 = r4.m76692e1(r0)     // Catch: java.lang.Throwable -> L2d
            if (r5 != r1) goto L45
            return r1
        L45:
            rx3.b<? super T> r5 = r4.subscriber     // Catch: java.lang.Throwable -> L4b
            r5.onComplete()     // Catch: java.lang.Throwable -> L4b
            goto L53
        L4b:
            r5 = move-exception
            kotlin.coroutines.CoroutineContext r4 = r4.getCoroutineContext()
            xv3.C84095m0.m264670a(r4, r5)
        L53:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L56:
            boolean r0 = r4.cancellationRequested
            if (r0 == 0) goto L66
            boolean r0 = r4.mo264413a()
            if (r0 != 0) goto L66
            java.util.concurrent.CancellationException r0 = r4.mo264432Z()
            if (r5 == r0) goto L77
        L66:
            rx3.b<? super T> r0 = r4.subscriber     // Catch: java.lang.Throwable -> L6c
            r0.onError(r5)     // Catch: java.lang.Throwable -> L6c
            goto L77
        L6c:
            r0 = move-exception
            au3.C5427b.m25156a(r5, r0)
            kotlin.coroutines.CoroutineContext r4 = r4.getCoroutineContext()
            xv3.C84095m0.m264670a(r4, r5)
        L77:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ew3.C25874c.m76694g1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // rx3.InterfaceC66732c
    public void request(long n14) {
        long j14;
        C25874c<T> c25874c;
        Continuation continuation;
        if (n14 <= 0) {
            return;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f93704i;
        while (true) {
            j14 = atomicLongFieldUpdater.get(this);
            long j15 = j14 + n14;
            if (j15 <= 0) {
                j15 = Long.MAX_VALUE;
            }
            c25874c = this;
            if (atomicLongFieldUpdater.compareAndSet(c25874c, j14, j15)) {
                break;
            } else {
                this = c25874c;
            }
        }
        if (j14 <= 0) {
            do {
                continuation = (Continuation) f93705j.getAndSet(c25874c, null);
            } while (continuation == null);
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m122974b(Unit.f159932a));
        }
    }
}
