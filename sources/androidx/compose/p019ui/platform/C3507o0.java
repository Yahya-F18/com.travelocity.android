package androidx.compose.p019ui.platform;

import android.view.Choreographer;
import du3.C23268a;
import kotlin.InterfaceC53507w0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84106p;
import xv3.InterfaceC84098n;

/* compiled from: AndroidUiFrameClock.android.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\tH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/ui/platform/o0;", "Ln0/w0;", "Landroid/view/Choreographer;", "choreographer", "Landroidx/compose/ui/platform/m0;", "dispatcher", "<init>", "(Landroid/view/Choreographer;Landroidx/compose/ui/platform/m0;)V", "R", "Lkotlin/Function1;", "", "onFrame", "m", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Landroid/view/Choreographer;", "e", "()Landroid/view/Choreographer;", "Landroidx/compose/ui/platform/m0;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.o0 */
/* loaded from: classes.dex */
public final class C3507o0 implements InterfaceC53507w0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Choreographer choreographer;

    /* renamed from: e, reason: from kotlin metadata */
    public final C3497m0 dispatcher;

    /* compiled from: AndroidUiFrameClock.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, m122960d2 = {"<anonymous>", "", "R", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.o0$a */
    public static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3497m0 f19685d;

        /* renamed from: e */
        public final /* synthetic */ Choreographer.FrameCallback f19686e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3497m0 c3497m0, Choreographer.FrameCallback frameCallback) {
            super(1);
            this.f19685d = c3497m0;
            this.f19686e = frameCallback;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            this.f19685d.m15151h1(this.f19686e);
        }
    }

    /* compiled from: AndroidUiFrameClock.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, m122960d2 = {"<anonymous>", "", "R", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.platform.o0$b */
    public static final class b extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Choreographer.FrameCallback f19688e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Choreographer.FrameCallback frameCallback) {
            super(1);
            this.f19688e = frameCallback;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            C3507o0.this.getChoreographer().removeFrameCallback(this.f19688e);
        }
    }

    /* compiled from: AndroidUiFrameClock.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, m122960d2 = {"<anonymous>", "", "R", "frameTimeNanos", "", "doFrame"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.platform.o0$c */
    public static final class c implements Choreographer.FrameCallback {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84098n<R> f19689d;

        /* renamed from: e */
        public final /* synthetic */ C3507o0 f19690e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Long, R> f19691f;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC84098n<? super R> interfaceC84098n, C3507o0 c3507o0, Function1<? super Long, ? extends R> function1) {
            this.f19689d = interfaceC84098n;
            this.f19690e = c3507o0;
            this.f19691f = function1;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j14) {
            Object objM122974b;
            Continuation continuation = this.f19689d;
            Function1<Long, R> function1 = this.f19691f;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM122974b = Result.m122974b(function1.invoke(Long.valueOf(j14)));
            } catch (Throwable th4) {
                Result.Companion companion2 = Result.INSTANCE;
                objM122974b = Result.m122974b(ResultKt.m122983a(th4));
            }
            continuation.resumeWith(objM122974b);
        }
    }

    public C3507o0(@NotNull Choreographer choreographer, C3497m0 c3497m0) {
        this.choreographer = choreographer;
        this.dispatcher = c3497m0;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Choreographer getChoreographer() {
        return this.choreographer;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r14, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) InterfaceC53507w0.a.m167670a(this, r14, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.Key<E> key) {
        return (E) InterfaceC53507w0.a.m167671b(this, key);
    }

    @Override // kotlin.InterfaceC53507w0
    /* renamed from: m */
    public <R> Object mo15177m(@NotNull Function1<? super Long, ? extends R> function1, @NotNull Continuation<? super R> continuation) {
        C3497m0 c3497m0 = this.dispatcher;
        if (c3497m0 == null) {
            CoroutineContext.Element element = continuation.getContext().get(ContinuationInterceptor.INSTANCE);
            c3497m0 = element instanceof C3497m0 ? (C3497m0) element : null;
        }
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        c cVar = new c(c84106p, this, function1);
        if (c3497m0 == null || !Intrinsics.m123810e(c3497m0.getChoreographer(), getChoreographer())) {
            getChoreographer().postFrameCallback(cVar);
            c84106p.mo106807O(new b(cVar));
        } else {
            c3497m0.m15150g1(cVar);
            c84106p.mo106807O(new a(c3497m0, cVar));
        }
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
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
