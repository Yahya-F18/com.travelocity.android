package kotlin;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.GuestsPickerUtils;
import kotlin.InterfaceC53507w0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: PausableMonotonicFrameClock.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0007J9\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00028\u00000\nH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ln0/l1;", "Ln0/w0;", "frameClock", "<init>", "(Ln0/w0;)V", "", "e", "()V", "i", "R", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "frameTimeNanos", "onFrame", "m", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Ln0/w0;", "Ln0/r0;", "Ln0/r0;", "latch", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.l1 */
/* loaded from: classes.dex */
public final class C53464l1 implements InterfaceC53507w0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53507w0 frameClock;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C53487r0 latch = new C53487r0();

    /* compiled from: PausableMonotonicFrameClock.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.runtime.PausableMonotonicFrameClock", m123675f = "PausableMonotonicFrameClock.kt", m123676l = {GuestsPickerUtils.MAX_RAIL_SENIORS_AGE, Constants.MERCH_WEB_VIEW_REQUEST_CODE}, m123677m = "withFrameNanos")
    /* renamed from: n0.l1$a */
    public static final class a<R> extends ContinuationImpl {

        /* renamed from: d */
        public Object f214185d;

        /* renamed from: e */
        public Object f214186e;

        /* renamed from: f */
        public /* synthetic */ Object f214187f;

        /* renamed from: h */
        public int f214189h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f214187f = obj;
            this.f214189h |= Integer.MIN_VALUE;
            return C53464l1.this.mo15177m(null, this);
        }
    }

    public C53464l1(@NotNull InterfaceC53507w0 interfaceC53507w0) {
        this.frameClock = interfaceC53507w0;
    }

    /* renamed from: e */
    public final void m167487e() {
        this.latch.m167602d();
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r14, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) InterfaceC53507w0.a.m167670a(this, r14, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.Key<E> key) {
        return (E) InterfaceC53507w0.a.m167671b(this, key);
    }

    /* renamed from: i */
    public final void m167488i() {
        this.latch.m167604f();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlin.InterfaceC53507w0
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <R> java.lang.Object mo15177m(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends R> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super R> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlin.C53464l1.a
            if (r0 == 0) goto L13
            r0 = r7
            n0.l1$a r0 = (kotlin.C53464l1.a) r0
            int r1 = r0.f214189h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f214189h = r1
            goto L18
        L13:
            n0.l1$a r0 = new n0.l1$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f214187f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f214189h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r7)
            return r7
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.f214186e
            r6 = r5
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Object r5 = r0.f214185d
            n0.l1 r5 = (kotlin.C53464l1) r5
            kotlin.ResultKt.m122984b(r7)
            goto L53
        L41:
            kotlin.ResultKt.m122984b(r7)
            n0.r0 r7 = r5.latch
            r0.f214185d = r5
            r0.f214186e = r6
            r0.f214189h = r4
            java.lang.Object r7 = r7.m167601c(r0)
            if (r7 != r1) goto L53
            goto L62
        L53:
            n0.w0 r5 = r5.frameClock
            r7 = 0
            r0.f214185d = r7
            r0.f214186e = r7
            r0.f214189h = r3
            java.lang.Object r5 = r5.mo15177m(r6, r0)
            if (r5 != r1) goto L63
        L62:
            return r1
        L63:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C53464l1.mo15177m(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.Key<?> key) {
        return InterfaceC53507w0.a.m167672c(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return InterfaceC53507w0.a.m167673d(this, coroutineContext);
    }
}
