package androidx.view;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: CoroutineLiveData.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bb\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012-\u0010\n\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005¢\u0006\u0002\b\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R;\u0010\n\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\"¨\u0006%"}, m122960d2 = {"Landroidx/lifecycle/c;", "T", "", "Landroidx/lifecycle/f;", "liveData", "Lkotlin/Function2;", "Landroidx/lifecycle/f0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "", "timeoutInMs", "Lxv3/o0;", "scope", "Lkotlin/Function0;", "onDone", "<init>", "(Landroidx/lifecycle/f;Lkotlin/jvm/functions/Function2;JLxv3/o0;Lkotlin/jvm/functions/Function0;)V", "h", "()V", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/lifecycle/f;", "b", "Lkotlin/jvm/functions/Function2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "d", "Lxv3/o0;", "e", "Lkotlin/jvm/functions/Function0;", "Lxv3/b2;", PhoneLaunchActivity.TAG, "Lxv3/b2;", "runningJob", "cancellationJob", "lifecycle-livedata_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.c */
/* loaded from: classes.dex */
public final class C4081c<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C4090f<T> liveData;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC4091f0<T>, Continuation<? super Unit>, Object> block;

    /* renamed from: c, reason: from kotlin metadata */
    public final long timeoutInMs;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onDone;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC84046b2 runningJob;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC84046b2 cancellationJob;

    /* compiled from: CoroutineLiveData.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.lifecycle.BlockRunner$cancel$1", m123675f = "CoroutineLiveData.kt", m123676l = {188}, m123677m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f22447d;

        /* renamed from: e */
        public final /* synthetic */ C4081c<T> f22448e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C4081c<T> c4081c, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22448e = c4081c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f22448e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f22447d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                long j14 = this.f22448e.timeoutInMs;
                this.f22447d = 1;
                if (C84143y0.m264760b(j14, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            if (!this.f22448e.liveData.m18667h()) {
                InterfaceC84046b2 interfaceC84046b2 = this.f22448e.runningJob;
                if (interfaceC84046b2 != null) {
                    InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
                }
                this.f22448e.runningJob = null;
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CoroutineLiveData.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.lifecycle.BlockRunner$maybeRun$1", m123675f = "CoroutineLiveData.kt", m123676l = {177}, m123677m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.c$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f22449d;

        /* renamed from: e */
        public /* synthetic */ Object f22450e;

        /* renamed from: f */
        public final /* synthetic */ C4081c<T> f22451f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C4081c<T> c4081c, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f22451f = c4081c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f22451f, continuation);
            bVar.f22450e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f22449d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C4094g0 c4094g0 = new C4094g0(this.f22451f.liveData, ((InterfaceC84103o0) this.f22450e).getCoroutineContext());
                Function2 function2 = this.f22451f.block;
                this.f22449d = 1;
                if (function2.invoke(c4094g0, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f22451f.onDone.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4081c(@NotNull C4090f<T> liveData, @NotNull Function2<? super InterfaceC4091f0<T>, ? super Continuation<? super Unit>, ? extends Object> block, long j14, @NotNull InterfaceC84103o0 scope, @NotNull Function0<Unit> onDone) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        this.liveData = liveData;
        this.block = block;
        this.timeoutInMs = j14;
        this.scope = scope;
        this.onDone = onDone;
    }

    /* renamed from: g */
    public final void m18637g() {
        if (this.cancellationJob != null) {
            throw new IllegalStateException("Cancel call cannot happen without a maybeRun");
        }
        this.cancellationJob = C84086k.m264625d(this.scope, C84060e1.m264496c().mo270681K0(), null, new a(this, null), 2, null);
    }

    /* renamed from: h */
    public final void m18638h() {
        InterfaceC84046b2 interfaceC84046b2 = this.cancellationJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.cancellationJob = null;
        if (this.runningJob != null) {
            return;
        }
        this.runningJob = C84086k.m264625d(this.scope, null, null, new b(this, null), 3, null);
    }
}
