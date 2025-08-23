package androidx.view;

import androidx.view.AbstractC4126q;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84061e2;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Lifecycle.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Landroidx/lifecycle/s;", "Landroidx/lifecycle/r;", "Landroidx/lifecycle/u;", "Landroidx/lifecycle/q;", "lifecycle", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Landroidx/lifecycle/q;Lkotlin/coroutines/CoroutineContext;)V", "", "b", "()V", "Landroidx/lifecycle/x;", "source", "Landroidx/lifecycle/q$a;", "event", "onStateChanged", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V", "d", "Landroidx/lifecycle/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/lifecycle/q;", "e", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "lifecycle-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.s */
/* loaded from: classes.dex */
public final class C4134s extends AbstractC4128r implements InterfaceC4139u {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4126q lifecycle;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext coroutineContext;

    /* compiled from: Lifecycle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", m123675f = "Lifecycle.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.s$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f22628d;

        /* renamed from: e */
        public /* synthetic */ Object f22629e;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = C4134s.this.new a(continuation);
            aVar.f22629e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f22628d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f22629e;
            if (C4134s.this.getLifecycle().getState().compareTo(AbstractC4126q.b.INITIALIZED) >= 0) {
                C4134s.this.getLifecycle().mo18743a(C4134s.this);
            } else {
                C84061e2.m264502e(interfaceC84103o0.getCoroutineContext(), null, 1, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C4134s(@NotNull AbstractC4126q lifecycle, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.lifecycle = lifecycle;
        this.coroutineContext = coroutineContext;
        if (getLifecycle().getState() == AbstractC4126q.b.DESTROYED) {
            C84061e2.m264502e(getCoroutineContext(), null, 1, null);
        }
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public AbstractC4126q getLifecycle() {
        return this.lifecycle;
    }

    /* renamed from: b */
    public final void m18765b() {
        C84086k.m264625d(this, C84060e1.m264496c().mo270681K0(), null, new a(null), 2, null);
    }

    @Override // xv3.InterfaceC84103o0
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // androidx.view.InterfaceC4139u
    public void onStateChanged(@NotNull InterfaceC4149x source, @NotNull AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (getLifecycle().getState().compareTo(AbstractC4126q.b.DESTROYED) <= 0) {
            getLifecycle().mo18746d(this);
            C84061e2.m264502e(getCoroutineContext(), null, 1, null);
        }
    }
}
