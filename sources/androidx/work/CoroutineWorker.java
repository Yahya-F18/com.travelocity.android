package androidx.work;

import android.content.Context;
import androidx.work.AbstractC4956u;
import com.expedia.cars.utils.Navigation;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import du3.C23268a;
import java.util.concurrent.ExecutionException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p803z8.C86922c;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84061e2;
import xv3.C84086k;
import xv3.C84106p;
import xv3.C84107p0;
import xv3.InterfaceC84039a0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: CoroutineWorker.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\tH¦@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\rJ\u001b\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0018\u0010\u000bJ\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010!\u001a\b\u0012\u0004\u0012\u00020\t0 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R \u0010&\u001a\u00020%8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b*\u0010\u001a\u001a\u0004\b(\u0010)\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, m122960d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/u;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", Navigation.CAR_SEARCH_PARAMS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/google/common/util/concurrent/o;", "Landroidx/work/u$a;", "startWork", "()Lcom/google/common/util/concurrent/o;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/work/l;", "getForegroundInfo", "Landroidx/work/g;", "data", "", "setProgress", "(Landroidx/work/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foregroundInfo", "setForeground", "(Landroidx/work/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getForegroundInfoAsync", "onStopped", "()V", "Lxv3/a0;", "job", "Lxv3/a0;", "getJob$work_runtime_release", "()Lxv3/a0;", "Lz8/c;", "future", "Lz8/c;", "getFuture$work_runtime_release", "()Lz8/c;", "Lxv3/k0;", "coroutineContext", "Lxv3/k0;", "getCoroutineContext", "()Lxv3/k0;", "getCoroutineContext$annotations", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes12.dex */
public abstract class CoroutineWorker extends AbstractC4956u {

    @NotNull
    private final AbstractC84087k0 coroutineContext;

    @NotNull
    private final C86922c<AbstractC4956u.a> future;

    @NotNull
    private final InterfaceC84039a0 job;

    /* compiled from: CoroutineWorker.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", m123675f = "CoroutineWorker.kt", m123676l = {134}, m123677m = "invokeSuspend")
    /* renamed from: androidx.work.CoroutineWorker$a */
    public static final class C4884a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f26775d;

        /* renamed from: e */
        public int f26776e;

        /* renamed from: f */
        public final /* synthetic */ C4950q<C4945l> f26777f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineWorker f26778g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4884a(C4950q<C4945l> c4950q, CoroutineWorker coroutineWorker, Continuation<? super C4884a> continuation) {
            super(2, continuation);
            this.f26777f = c4950q;
            this.f26778g = coroutineWorker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new C4884a(this.f26777f, this.f26778g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C4950q c4950q;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f26776e;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C4950q<C4945l> c4950q2 = this.f26777f;
                CoroutineWorker coroutineWorker = this.f26778g;
                this.f26775d = c4950q2;
                this.f26776e = 1;
                Object foregroundInfo = coroutineWorker.getForegroundInfo(this);
                if (foregroundInfo == objM68194g) {
                    return objM68194g;
                }
                obj = foregroundInfo;
                c4950q = c4950q2;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4950q = (C4950q) this.f26775d;
                ResultKt.m122984b(obj);
            }
            c4950q.m23590b(obj);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C4884a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CoroutineWorker.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.work.CoroutineWorker$startWork$1", m123675f = "CoroutineWorker.kt", m123676l = {68}, m123677m = "invokeSuspend")
    /* renamed from: androidx.work.CoroutineWorker$b */
    public static final class C4885b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f26779d;

        public C4885b(Continuation<? super C4885b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return CoroutineWorker.this.new C4885b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f26779d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    CoroutineWorker coroutineWorker = CoroutineWorker.this;
                    this.f26779d = 1;
                    obj = coroutineWorker.doWork(this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                CoroutineWorker.this.getFuture$work_runtime_release().mo272755o((AbstractC4956u.a) obj);
            } catch (Throwable th4) {
                CoroutineWorker.this.getFuture$work_runtime_release().mo272756p(th4);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C4885b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.job = C84061e2.m264499b(null, 1, null);
        C86922c<AbstractC4956u.a> c86922cM272766s = C86922c.m272766s();
        Intrinsics.checkNotNullExpressionValue(c86922cM272766s, "create()");
        this.future = c86922cM272766s;
        c86922cM272766s.addListener(new Runnable() { // from class: androidx.work.f
            @Override // java.lang.Runnable
            public final void run() {
                CoroutineWorker._init_$lambda$0(this.f26859d);
            }
        }, getTaskExecutor().mo955d());
        this.coroutineContext = C84060e1.m264494a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(CoroutineWorker this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.future.isCancelled()) {
            InterfaceC84046b2.a.m264439a(this$0.job, null, 1, null);
        }
    }

    public static /* synthetic */ Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker, Continuation<? super C4945l> continuation) {
        throw new IllegalStateException("Not implemented");
    }

    public abstract Object doWork(@NotNull Continuation<? super AbstractC4956u.a> continuation);

    @NotNull
    public AbstractC84087k0 getCoroutineContext() {
        return this.coroutineContext;
    }

    public Object getForegroundInfo(@NotNull Continuation<? super C4945l> continuation) {
        return getForegroundInfo$suspendImpl(this, continuation);
    }

    @Override // androidx.work.AbstractC4956u
    @NotNull
    public final InterfaceFutureC19207o<C4945l> getForegroundInfoAsync() {
        InterfaceC84039a0 interfaceC84039a0M264499b = C84061e2.m264499b(null, 1, null);
        InterfaceC84103o0 interfaceC84103o0M264714a = C84107p0.m264714a(getCoroutineContext().plus(interfaceC84039a0M264499b));
        C4950q c4950q = new C4950q(interfaceC84039a0M264499b, null, 2, null);
        C84086k.m264625d(interfaceC84103o0M264714a, null, null, new C4884a(c4950q, this, null), 3, null);
        return c4950q;
    }

    @NotNull
    public final C86922c<AbstractC4956u.a> getFuture$work_runtime_release() {
        return this.future;
    }

    @NotNull
    /* renamed from: getJob$work_runtime_release, reason: from getter */
    public final InterfaceC84039a0 getJob() {
        return this.job;
    }

    @Override // androidx.work.AbstractC4956u
    public final void onStopped() {
        super.onStopped();
        this.future.cancel(false);
    }

    public final Object setForeground(@NotNull C4945l c4945l, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        InterfaceFutureC19207o<Void> foregroundAsync = setForegroundAsync(c4945l);
        Intrinsics.checkNotNullExpressionValue(foregroundAsync, "setForegroundAsync(foregroundInfo)");
        if (foregroundAsync.isDone()) {
            try {
                foregroundAsync.get();
            } catch (ExecutionException e14) {
                Throwable cause = e14.getCause();
                if (cause == null) {
                    throw e14;
                }
                throw cause;
            }
        } else {
            C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
            c84106p.m264689B();
            foregroundAsync.addListener(new RunnableC4953s(c84106p, foregroundAsync), EnumC4906i.INSTANCE);
            c84106p.mo106807O(new C4954t(foregroundAsync));
            Object objM264711u = c84106p.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            if (objM264711u == C23268a.m68194g()) {
                return objM264711u;
            }
        }
        return Unit.f159932a;
    }

    public final Object setProgress(@NotNull C4902g c4902g, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        InterfaceFutureC19207o<Void> progressAsync = setProgressAsync(c4902g);
        Intrinsics.checkNotNullExpressionValue(progressAsync, "setProgressAsync(data)");
        if (progressAsync.isDone()) {
            try {
                progressAsync.get();
            } catch (ExecutionException e14) {
                Throwable cause = e14.getCause();
                if (cause == null) {
                    throw e14;
                }
                throw cause;
            }
        } else {
            C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
            c84106p.m264689B();
            progressAsync.addListener(new RunnableC4953s(c84106p, progressAsync), EnumC4906i.INSTANCE);
            c84106p.mo106807O(new C4954t(progressAsync));
            Object objM264711u = c84106p.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            if (objM264711u == C23268a.m68194g()) {
                return objM264711u;
            }
        }
        return Unit.f159932a;
    }

    @Override // androidx.work.AbstractC4956u
    @NotNull
    public final InterfaceFutureC19207o<AbstractC4956u.a> startWork() {
        C84086k.m264625d(C84107p0.m264714a(getCoroutineContext().plus(this.job)), null, null, new C4885b(null), 3, null);
        return this.future;
    }

    @Deprecated
    public static /* synthetic */ void getCoroutineContext$annotations() {
    }
}
