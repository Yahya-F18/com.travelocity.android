package p199e4;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.C88752k;
import zv3.InterfaceC88748g;

/* compiled from: SimpleActor.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bh\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\t\u0012\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R3\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, m122960d2 = {"Le4/k;", "T", "", "Lxv3/o0;", "scope", "Lkotlin/Function1;", "", "", "onComplete", "Lkotlin/Function2;", "onUndeliveredElement", "Lkotlin/coroutines/Continuation;", "consumeMessage", "<init>", "(Lxv3/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "msg", "e", "(Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxv3/o0;", "b", "Lkotlin/jvm/functions/Function2;", "Lzv3/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzv3/g;", "messageQueue", "Ljava/util/concurrent/atomic/AtomicInteger;", "d", "Ljava/util/concurrent/atomic/AtomicInteger;", "remainingMessages", "datastore-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: e4.k */
/* loaded from: classes.dex */
public final class C23930k<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<T, Continuation<? super Unit>, Object> consumeMessage;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC88748g<T> messageQueue;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger remainingMessages;

    /* compiled from: SimpleActor.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n"}, m122960d2 = {"<anonymous>", "", "T", "ex", ""}, m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: e4.k$a */
    public static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Throwable, Unit> f83962d;

        /* renamed from: e */
        public final /* synthetic */ C23930k<T> f83963e;

        /* renamed from: f */
        public final /* synthetic */ Function2<T, Throwable, Unit> f83964f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Throwable, Unit> function1, C23930k<T> c23930k, Function2<? super T, ? super Throwable, Unit> function2) {
            super(1);
            this.f83962d = function1;
            this.f83963e = c23930k;
            this.f83964f = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            Unit unit;
            this.f83962d.invoke(th4);
            this.f83963e.messageQueue.mo136339q(th4);
            do {
                Object objM278932f = C88752k.m278932f(this.f83963e.messageQueue.mo278858n());
                if (objM278932f == null) {
                    unit = null;
                } else {
                    this.f83964f.invoke(objM278932f, th4);
                    unit = Unit.f159932a;
                }
            } while (unit != null);
        }
    }

    /* compiled from: SimpleActor.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    @DebugMetadata(m123674c = "androidx.datastore.core.SimpleActor$offer$2", m123675f = "SimpleActor.kt", m123676l = {122, 122}, m123677m = "invokeSuspend")
    /* renamed from: e4.k$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f83965d;

        /* renamed from: e */
        public int f83966e;

        /* renamed from: f */
        public final /* synthetic */ C23930k<T> f83967f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C23930k<T> c23930k, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f83967f = c23930k;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f83967f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
        
            if (r1.invoke(r6, r5) != r0) goto L21;
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0056 A[PHI: r1 r6
  0x0056: PHI (r1v1 kotlin.jvm.functions.Function2) = (r1v2 kotlin.jvm.functions.Function2), (r1v4 kotlin.jvm.functions.Function2) binds: [B:16:0x0053, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
  0x0056: PHI (r6v8 java.lang.Object) = (r6v15 java.lang.Object), (r6v0 java.lang.Object) binds: [B:16:0x0053, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005f -> B:21:0x0062). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f83966e
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r6)
                goto L62
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                java.lang.Object r1 = r5.f83965d
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                kotlin.ResultKt.m122984b(r6)
                goto L56
            L22:
                kotlin.ResultKt.m122984b(r6)
                e4.k<T> r6 = r5.f83967f
                java.util.concurrent.atomic.AtomicInteger r6 = p199e4.C23930k.m70370c(r6)
                int r6 = r6.get()
                if (r6 <= 0) goto L33
                r6 = r3
                goto L34
            L33:
                r6 = 0
            L34:
                if (r6 == 0) goto L71
            L36:
                e4.k<T> r6 = r5.f83967f
                xv3.o0 r6 = p199e4.C23930k.m70371d(r6)
                xv3.C84107p0.m264719f(r6)
                e4.k<T> r6 = r5.f83967f
                kotlin.jvm.functions.Function2 r1 = p199e4.C23930k.m70368a(r6)
                e4.k<T> r6 = r5.f83967f
                zv3.g r6 = p199e4.C23930k.m70369b(r6)
                r5.f83965d = r1
                r5.f83966e = r3
                java.lang.Object r6 = r6.mo278843e(r5)
                if (r6 != r0) goto L56
                goto L61
            L56:
                r4 = 0
                r5.f83965d = r4
                r5.f83966e = r2
                java.lang.Object r6 = r1.invoke(r6, r5)
                if (r6 != r0) goto L62
            L61:
                return r0
            L62:
                e4.k<T> r6 = r5.f83967f
                java.util.concurrent.atomic.AtomicInteger r6 = p199e4.C23930k.m70370c(r6)
                int r6 = r6.decrementAndGet()
                if (r6 != 0) goto L36
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            L71:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "Check failed."
                r5.<init>(r6)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: p199e4.C23930k.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C23930k(@NotNull InterfaceC84103o0 scope, @NotNull Function1<? super Throwable, Unit> onComplete, @NotNull Function2<? super T, ? super Throwable, Unit> onUndeliveredElement, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> consumeMessage) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onUndeliveredElement, "onUndeliveredElement");
        Intrinsics.checkNotNullParameter(consumeMessage, "consumeMessage");
        this.scope = scope;
        this.consumeMessage = consumeMessage;
        this.messageQueue = C88751j.m278926b(Integer.MAX_VALUE, null, null, 6, null);
        this.remainingMessages = new AtomicInteger(0);
        InterfaceC84046b2 interfaceC84046b2 = (InterfaceC84046b2) scope.getCoroutineContext().get(InterfaceC84046b2.INSTANCE);
        if (interfaceC84046b2 == null) {
            return;
        }
        interfaceC84046b2.mo264438x(new a(onComplete, this, onUndeliveredElement));
    }

    /* renamed from: e */
    public final void m70372e(T msg) throws Throwable {
        Object objMo136338j = this.messageQueue.mo136338j(msg);
        if (objMo136338j instanceof C88752k.Closed) {
            Throwable thM278931e = C88752k.m278931e(objMo136338j);
            if (thM278931e != null) {
                throw thM278931e;
            }
            throw new ClosedSendChannelException("Channel was closed normally");
        }
        if (!C88752k.m278935i(objMo136338j)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.remainingMessages.getAndIncrement() == 0) {
            C84086k.m264625d(this.scope, null, null, new b(this, null), 3, null);
        }
    }
}
