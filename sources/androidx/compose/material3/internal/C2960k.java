package androidx.compose.material3.internal;

import androidx.compose.foundation.EnumC2657v0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: InternalMutatorMutex.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0019\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0015j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0011`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/material3/internal/k;", "", "<init>", "()V", "R", "Landroidx/compose/foundation/v0;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "", "", "e", "(Lkotlin/jvm/functions/Function0;)Z", "Landroidx/compose/material3/internal/k$a;", "mutator", PhoneLaunchActivity.TAG, "(Landroidx/compose/material3/internal/k$a;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/material3/internal/InternalAtomicReference;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Liw3/a;", "b", "Liw3/a;", "mutex", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material3.internal.k */
/* loaded from: classes.dex */
public final class C2960k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<a> currentMutator = new AtomicReference<>(null);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35699a mutex = C35705g.m106817b(false, 1, null);

    /* compiled from: InternalMutatorMutex.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/material3/internal/k$a;", "", "Landroidx/compose/foundation/v0;", "priority", "Lxv3/b2;", "job", "<init>", "(Landroidx/compose/foundation/v0;Lxv3/b2;)V", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material3/internal/k$a;)Z", "", "b", "()V", "Landroidx/compose/foundation/v0;", "getPriority", "()Landroidx/compose/foundation/v0;", "Lxv3/b2;", "getJob", "()Lxv3/b2;", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.internal.k$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EnumC2657v0 priority;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC84046b2 job;

        public a(@NotNull EnumC2657v0 enumC2657v0, @NotNull InterfaceC84046b2 interfaceC84046b2) {
            this.priority = enumC2657v0;
            this.job = interfaceC84046b2;
        }

        /* renamed from: a */
        public final boolean m11871a(@NotNull a other) {
            return this.priority.compareTo(other.priority) >= 0;
        }

        /* renamed from: b */
        public final void m11872b() {
            InterfaceC84046b2.a.m264439a(this.job, null, 1, null);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: InternalMutatorMutex.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, m122960d2 = {"R", "Lxv3/o0;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.internal.InternalMutatorMutex$mutate$2", m123675f = "InternalMutatorMutex.kt", m123676l = {180, 103}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.material3.internal.k$b */
    public static final class b<R> extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super R>, Object> {

        /* renamed from: d */
        public Object f17039d;

        /* renamed from: e */
        public Object f17040e;

        /* renamed from: f */
        public Object f17041f;

        /* renamed from: g */
        public int f17042g;

        /* renamed from: h */
        public /* synthetic */ Object f17043h;

        /* renamed from: i */
        public final /* synthetic */ EnumC2657v0 f17044i;

        /* renamed from: j */
        public final /* synthetic */ C2960k f17045j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Continuation<? super R>, Object> f17046k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(EnumC2657v0 enumC2657v0, C2960k c2960k, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f17044i = enumC2657v0;
            this.f17045j = c2960k;
            this.f17046k = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f17044i, this.f17045j, this.f17046k, continuation);
            bVar.f17043h = obj;
            return bVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, iw3.a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            a aVar;
            InterfaceC35699a interfaceC35699a;
            C2960k c2960k;
            Function1<Continuation<? super R>, Object> function1;
            Throwable th4;
            a aVar2;
            C2960k c2960k2;
            InterfaceC35699a interfaceC35699a2;
            Object objM68194g = C23268a.m68194g();
            ?? r14 = this.f17042g;
            try {
                try {
                    if (r14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f17043h;
                        EnumC2657v0 enumC2657v0 = this.f17044i;
                        CoroutineContext.Element element = interfaceC84103o0.getCoroutineContext().get(InterfaceC84046b2.INSTANCE);
                        Intrinsics.m123812g(element);
                        aVar = new a(enumC2657v0, (InterfaceC84046b2) element);
                        this.f17045j.m11870f(aVar);
                        interfaceC35699a = this.f17045j.mutex;
                        Function1<Continuation<? super R>, Object> function12 = this.f17046k;
                        c2960k = this.f17045j;
                        this.f17043h = aVar;
                        this.f17039d = interfaceC35699a;
                        this.f17040e = function12;
                        this.f17041f = c2960k;
                        this.f17042g = 1;
                        if (interfaceC35699a.mo106785d(null, this) != objM68194g) {
                            function1 = function12;
                        }
                        return objM68194g;
                    }
                    if (r14 != 1) {
                        if (r14 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2960k2 = (C2960k) this.f17040e;
                        interfaceC35699a2 = (InterfaceC35699a) this.f17039d;
                        aVar2 = (a) this.f17043h;
                        try {
                            ResultKt.m122984b(obj);
                            C76896e1.m240924a(c2960k2.currentMutator, aVar2, null);
                            interfaceC35699a2.mo106786e(null);
                            return obj;
                        } catch (Throwable th5) {
                            th4 = th5;
                            C76896e1.m240924a(c2960k2.currentMutator, aVar2, null);
                            throw th4;
                        }
                    }
                    C2960k c2960k3 = (C2960k) this.f17041f;
                    function1 = (Function1) this.f17040e;
                    InterfaceC35699a interfaceC35699a3 = (InterfaceC35699a) this.f17039d;
                    a aVar3 = (a) this.f17043h;
                    ResultKt.m122984b(obj);
                    c2960k = c2960k3;
                    aVar = aVar3;
                    interfaceC35699a = interfaceC35699a3;
                    this.f17043h = aVar;
                    this.f17039d = interfaceC35699a;
                    this.f17040e = c2960k;
                    this.f17041f = null;
                    this.f17042g = 2;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke != objM68194g) {
                        InterfaceC35699a interfaceC35699a4 = interfaceC35699a;
                        obj = objInvoke;
                        aVar2 = aVar;
                        interfaceC35699a2 = interfaceC35699a4;
                        c2960k2 = c2960k;
                        C76896e1.m240924a(c2960k2.currentMutator, aVar2, null);
                        interfaceC35699a2.mo106786e(null);
                        return obj;
                    }
                    return objM68194g;
                } catch (Throwable th6) {
                    th4 = th6;
                    aVar2 = aVar;
                    c2960k2 = c2960k;
                    C76896e1.m240924a(c2960k2.currentMutator, aVar2, null);
                    throw th4;
                }
            } catch (Throwable th7) {
                r14.mo106786e(null);
                throw th7;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super R> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public final <R> Object m11868d(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        return C84107p0.m264718e(new b(enumC2657v0, this, function1, null), continuation);
    }

    /* renamed from: e */
    public final boolean m11869e(@NotNull Function0<Unit> block) {
        boolean zM106788b = InterfaceC35699a.a.m106788b(this.mutex, null, 1, null);
        if (!zM106788b) {
            return zM106788b;
        }
        try {
            block.invoke();
            return zM106788b;
        } finally {
            InterfaceC35699a.a.m106789c(this.mutex, null, 1, null);
        }
    }

    /* renamed from: f */
    public final void m11870f(a mutator) {
        a aVar;
        do {
            aVar = this.currentMutator.get();
            if (aVar != null && !mutator.m11871a(aVar)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!C76896e1.m240924a(this.currentMutator, aVar, mutator));
        if (aVar != null) {
            aVar.m11872b();
        }
    }
}
