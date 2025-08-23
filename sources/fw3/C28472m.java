package fw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tt3.C74134a;
import ws3.AbstractC80857y;
import xs3.InterfaceC83962c;
import xv3.AbstractC84087k0;
import xv3.C84107p0;
import xv3.C84143y0;
import xv3.InterfaceC84070g1;
import xv3.InterfaceC84103o0;

/* compiled from: RxScheduler.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001ao\u0010\u0010\u001a\u00020\u000f*\u00020\u00042\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\b2F\u0010\u000e\u001aB\u00124\u00122\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\nj\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\n\u0012\b\u0012\u00060\u0005j\u0002`\u00060\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011*8\b\u0002\u0010\u0012\"\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\n2\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\n¨\u0006\u0013"}, m122960d2 = {"Lws3/y;", "Lxv3/k0;", "e", "(Lws3/y;)Lxv3/k0;", "Lxv3/o0;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "delayMillis", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "adaptForScheduling", "Lxs3/c;", PhoneLaunchActivity.TAG, "(Lxv3/o0;Ljava/lang/Runnable;JLkotlin/jvm/functions/Function1;)Lxs3/c;", "Task", "kotlinx-coroutines-rx3"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fw3.m */
/* loaded from: classes11.dex */
public final class C28472m {

    /* compiled from: RxScheduler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.rx3.RxSchedulerKt", m123675f = "RxScheduler.kt", m123676l = {122}, m123677m = "scheduleTask$task")
    /* renamed from: fw3.m$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f105583d;

        /* renamed from: e */
        public /* synthetic */ Object f105584e;

        /* renamed from: f */
        public int f105585f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f105584e = obj;
            this.f105585f |= Integer.MIN_VALUE;
            return C28472m.m84814h(null, null, null, this);
        }
    }

    /* compiled from: RxScheduler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fw3.m$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC83962c f105586d;

        /* renamed from: e */
        public final /* synthetic */ CoroutineContext f105587e;

        /* renamed from: f */
        public final /* synthetic */ Runnable f105588f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC83962c interfaceC83962c, CoroutineContext coroutineContext, Runnable runnable) {
            super(1, Intrinsics.Kotlin.class, "task", "scheduleTask$task(Lio/reactivex/rxjava3/disposables/Disposable;Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            this.f105586d = interfaceC83962c;
            this.f105587e = coroutineContext;
            this.f105588f = runnable;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return C28472m.m84814h(this.f105586d, this.f105587e, this.f105588f, continuation);
        }
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC84087k0 m84811e(@NotNull AbstractC80857y abstractC80857y) {
        return abstractC80857y instanceof C28462c ? ((C28462c) abstractC80857y).f105547c : new C28475p(abstractC80857y);
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [T, xv3.g1] */
    /* renamed from: f */
    public static final InterfaceC83962c m84812f(InterfaceC84103o0 interfaceC84103o0, Runnable runnable, long j14, Function1<? super Function1<? super Continuation<? super Unit>, ? extends Object>, ? extends Runnable> function1) {
        CoroutineContext coroutineContext = interfaceC84103o0.getCoroutineContext();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InterfaceC83962c interfaceC83962cM264287m = InterfaceC83962c.m264287m(new Runnable() { // from class: fw3.k
            @Override // java.lang.Runnable
            public final void run() {
                C28472m.m84813g(objectRef);
            }
        });
        Runnable runnableInvoke = function1.invoke(new b(interfaceC83962cM264287m, coroutineContext, C74134a.m233757v(runnable)));
        if (!C84107p0.m264720g(interfaceC84103o0)) {
            return InterfaceC83962c.m264285i();
        }
        if (j14 <= 0) {
            runnableInvoke.run();
            return interfaceC83962cM264287m;
        }
        objectRef.f160328d = C84143y0.m264762d(coroutineContext).mo61088i0(j14, runnableInvoke, coroutineContext);
        return interfaceC83962cM264287m;
    }

    /* renamed from: g */
    public static final void m84813g(Ref.ObjectRef objectRef) {
        InterfaceC84070g1 interfaceC84070g1 = (InterfaceC84070g1) objectRef.f160328d;
        if (interfaceC84070g1 != null) {
            interfaceC84070g1.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m84814h(xs3.InterfaceC83962c r4, kotlin.coroutines.CoroutineContext r5, final java.lang.Runnable r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof fw3.C28472m.a
            if (r0 == 0) goto L13
            r0 = r7
            fw3.m$a r0 = (fw3.C28472m.a) r0
            int r1 = r0.f105585f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f105585f = r1
            goto L18
        L13:
            fw3.m$a r0 = new fw3.m$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f105584e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f105585f
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.f105583d
            r5 = r4
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Throwable -> L2e
            goto L58
        L2e:
            r4 = move-exception
            goto L55
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.m122984b(r7)
            boolean r4 = r4.isDisposed()
            if (r4 == 0) goto L44
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L44:
            fw3.l r4 = new fw3.l     // Catch: java.lang.Throwable -> L2e
            r4.<init>()     // Catch: java.lang.Throwable -> L2e
            r0.f105583d = r5     // Catch: java.lang.Throwable -> L2e
            r0.f105585f = r3     // Catch: java.lang.Throwable -> L2e
            r6 = 0
            java.lang.Object r4 = xv3.C84144y1.m264766c(r6, r4, r0, r3, r6)     // Catch: java.lang.Throwable -> L2e
            if (r4 != r1) goto L58
            return r1
        L55:
            fw3.C28466g.m84798a(r4, r5)
        L58:
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: fw3.C28472m.m84814h(xs3.c, kotlin.coroutines.CoroutineContext, java.lang.Runnable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: i */
    public static final Unit m84815i(Runnable runnable) {
        runnable.run();
        return Unit.f159932a;
    }
}
