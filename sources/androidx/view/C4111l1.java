package androidx.view;

import androidx.view.AbstractC4126q;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84106p;
import xv3.InterfaceC84098n;

/* compiled from: WithLifecycleState.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a@\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0081@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"R", "Landroidx/lifecycle/q;", "Landroidx/lifecycle/q$b;", "state", "", "dispatchNeeded", "Lxv3/k0;", "lifecycleDispatcher", "Lkotlin/Function0;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/q;Landroidx/lifecycle/q$b;ZLxv3/k0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lifecycle-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.lifecycle.l1 */
/* loaded from: classes.dex */
public final class C4111l1 {

    /* compiled from: WithLifecycleState.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, m122960d2 = {"<anonymous>", "", "R", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.lifecycle.l1$a */
    public static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC84087k0 f22541d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC4126q f22542e;

        /* renamed from: f */
        public final /* synthetic */ b f22543f;

        /* compiled from: Runnable.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "run", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.lifecycle.l1$a$a, reason: collision with other inner class name */
        public static final class RunnableC89256a implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ AbstractC4126q f22544d;

            /* renamed from: e */
            public final /* synthetic */ b f22545e;

            public RunnableC89256a(AbstractC4126q abstractC4126q, b bVar) {
                this.f22544d = abstractC4126q;
                this.f22545e = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f22544d.mo18746d(this.f22545e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC84087k0 abstractC84087k0, AbstractC4126q abstractC4126q, b bVar) {
            super(1);
            this.f22541d = abstractC84087k0;
            this.f22542e = abstractC4126q;
            this.f22543f = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            AbstractC84087k0 abstractC84087k0 = this.f22541d;
            EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f160155d;
            if (abstractC84087k0.mo61167w0(emptyCoroutineContext)) {
                this.f22541d.mo15152q0(emptyCoroutineContext, new RunnableC89256a(this.f22542e, this.f22543f));
            } else {
                this.f22542e.mo18746d(this.f22543f);
            }
        }
    }

    /* compiled from: WithLifecycleState.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"androidx/lifecycle/l1$b", "Landroidx/lifecycle/u;", "Landroidx/lifecycle/x;", "source", "Landroidx/lifecycle/q$a;", "event", "", "onStateChanged", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V", "lifecycle-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.l1$b */
    public static final class b implements InterfaceC4139u {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4126q.b f22546d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC4126q f22547e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84098n<R> f22548f;

        /* renamed from: g */
        public final /* synthetic */ Function0<R> f22549g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC4126q.b bVar, AbstractC4126q abstractC4126q, InterfaceC84098n<? super R> interfaceC84098n, Function0<? extends R> function0) {
            this.f22546d = bVar;
            this.f22547e = abstractC4126q;
            this.f22548f = interfaceC84098n;
            this.f22549g = function0;
        }

        @Override // androidx.view.InterfaceC4139u
        public void onStateChanged(@NotNull InterfaceC4149x source, @NotNull AbstractC4126q.a event) {
            Object objM122974b;
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event != AbstractC4126q.a.INSTANCE.m18753c(this.f22546d)) {
                if (event == AbstractC4126q.a.ON_DESTROY) {
                    this.f22547e.mo18746d(this);
                    Continuation continuation = this.f22548f;
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m122974b(ResultKt.m122983a(new LifecycleDestroyedException())));
                    return;
                }
                return;
            }
            this.f22547e.mo18746d(this);
            Continuation continuation2 = this.f22548f;
            Function0<R> function0 = this.f22549g;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                objM122974b = Result.m122974b(function0.invoke());
            } catch (Throwable th4) {
                Result.Companion companion3 = Result.INSTANCE;
                objM122974b = Result.m122974b(ResultKt.m122983a(th4));
            }
            continuation2.resumeWith(objM122974b);
        }
    }

    /* compiled from: Runnable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "run", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.lifecycle.l1$c */
    public static final class c implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4126q f22550d;

        /* renamed from: e */
        public final /* synthetic */ b f22551e;

        public c(AbstractC4126q abstractC4126q, b bVar) {
            this.f22550d = abstractC4126q;
            this.f22551e = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f22550d.mo18743a(this.f22551e);
        }
    }

    @PublishedApi
    /* renamed from: a */
    public static final <R> Object m18716a(@NotNull AbstractC4126q abstractC4126q, @NotNull AbstractC4126q.b bVar, boolean z14, @NotNull AbstractC84087k0 abstractC84087k0, @NotNull Function0<? extends R> function0, @NotNull Continuation<? super R> continuation) {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        b bVar2 = new b(bVar, abstractC4126q, c84106p, function0);
        if (z14) {
            abstractC84087k0.mo15152q0(EmptyCoroutineContext.f160155d, new c(abstractC4126q, bVar2));
        } else {
            abstractC4126q.mo18743a(bVar2);
        }
        c84106p.mo106807O(new a(abstractC84087k0, abstractC4126q, bVar2));
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }
}
