package kotlin;

import androidx.compose.animation.core.MutationInterruptedException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: InternalMutatorMutex.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0015\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0011j\n\u0012\u0006\u0012\u0004\u0018\u00010\f`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lv/f1;", "", "<init>", "()V", "R", "Lv/d1;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(Lv/d1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv/f1$a;", "mutator", "", PhoneLaunchActivity.TAG, "(Lv/f1$a;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/animation/core/AtomicReference;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Liw3/a;", "b", "Liw3/a;", "mutex", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.f1 */
/* loaded from: classes.dex */
public final class C76900f1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<a> currentMutator = new AtomicReference<>(null);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35699a mutex = C35705g.m106817b(false, 1, null);

    /* compiled from: InternalMutatorMutex.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lv/f1$a;", "", "Lv/d1;", "priority", "Lxv3/b2;", "job", "<init>", "(Lv/d1;Lxv3/b2;)V", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/f1$a;)Z", "", "b", "()V", "Lv/d1;", "getPriority", "()Lv/d1;", "Lxv3/b2;", "getJob", "()Lxv3/b2;", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v.f1$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EnumC76892d1 priority;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC84046b2 job;

        public a(@NotNull EnumC76892d1 enumC76892d1, @NotNull InterfaceC84046b2 interfaceC84046b2) {
            this.priority = enumC76892d1;
            this.job = interfaceC84046b2;
        }

        /* renamed from: a */
        public final boolean m240938a(@NotNull a other) {
            return this.priority.compareTo(other.priority) >= 0;
        }

        /* renamed from: b */
        public final void m240939b() {
            this.job.mo264434d(new MutationInterruptedException());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: InternalMutatorMutex.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, m122960d2 = {"R", "Lxv3/o0;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.animation.core.MutatorMutex$mutate$2", m123675f = "InternalMutatorMutex.kt", m123676l = {178, WebSocketProtocol.PAYLOAD_SHORT}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: v.f1$b */
    public static final class b<R> extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super R>, Object> {

        /* renamed from: d */
        public Object f312146d;

        /* renamed from: e */
        public Object f312147e;

        /* renamed from: f */
        public Object f312148f;

        /* renamed from: g */
        public int f312149g;

        /* renamed from: h */
        public /* synthetic */ Object f312150h;

        /* renamed from: i */
        public final /* synthetic */ EnumC76892d1 f312151i;

        /* renamed from: j */
        public final /* synthetic */ C76900f1 f312152j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Continuation<? super R>, Object> f312153k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(EnumC76892d1 enumC76892d1, C76900f1 c76900f1, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f312151i = enumC76892d1;
            this.f312152j = c76900f1;
            this.f312153k = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f312151i, this.f312152j, this.f312153k, continuation);
            bVar.f312150h = obj;
            return bVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, iw3.a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            a aVar;
            InterfaceC35699a interfaceC35699a;
            C76900f1 c76900f1;
            Function1<Continuation<? super R>, Object> function1;
            Throwable th4;
            a aVar2;
            C76900f1 c76900f12;
            InterfaceC35699a interfaceC35699a2;
            Object objM68194g = C23268a.m68194g();
            ?? r14 = this.f312149g;
            try {
                try {
                    if (r14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f312150h;
                        EnumC76892d1 enumC76892d1 = this.f312151i;
                        CoroutineContext.Element element = interfaceC84103o0.getCoroutineContext().get(InterfaceC84046b2.INSTANCE);
                        Intrinsics.m123812g(element);
                        aVar = new a(enumC76892d1, (InterfaceC84046b2) element);
                        this.f312152j.m240937f(aVar);
                        interfaceC35699a = this.f312152j.mutex;
                        Function1<Continuation<? super R>, Object> function12 = this.f312153k;
                        c76900f1 = this.f312152j;
                        this.f312150h = aVar;
                        this.f312146d = interfaceC35699a;
                        this.f312147e = function12;
                        this.f312148f = c76900f1;
                        this.f312149g = 1;
                        if (interfaceC35699a.mo106785d(null, this) != objM68194g) {
                            function1 = function12;
                        }
                        return objM68194g;
                    }
                    if (r14 != 1) {
                        if (r14 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c76900f12 = (C76900f1) this.f312147e;
                        interfaceC35699a2 = (InterfaceC35699a) this.f312146d;
                        aVar2 = (a) this.f312150h;
                        try {
                            ResultKt.m122984b(obj);
                            C76896e1.m240924a(c76900f12.currentMutator, aVar2, null);
                            interfaceC35699a2.mo106786e(null);
                            return obj;
                        } catch (Throwable th5) {
                            th4 = th5;
                            C76896e1.m240924a(c76900f12.currentMutator, aVar2, null);
                            throw th4;
                        }
                    }
                    C76900f1 c76900f13 = (C76900f1) this.f312148f;
                    function1 = (Function1) this.f312147e;
                    InterfaceC35699a interfaceC35699a3 = (InterfaceC35699a) this.f312146d;
                    a aVar3 = (a) this.f312150h;
                    ResultKt.m122984b(obj);
                    c76900f1 = c76900f13;
                    aVar = aVar3;
                    interfaceC35699a = interfaceC35699a3;
                    this.f312150h = aVar;
                    this.f312146d = interfaceC35699a;
                    this.f312147e = c76900f1;
                    this.f312148f = null;
                    this.f312149g = 2;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke != objM68194g) {
                        InterfaceC35699a interfaceC35699a4 = interfaceC35699a;
                        obj = objInvoke;
                        aVar2 = aVar;
                        interfaceC35699a2 = interfaceC35699a4;
                        c76900f12 = c76900f1;
                        C76896e1.m240924a(c76900f12.currentMutator, aVar2, null);
                        interfaceC35699a2.mo106786e(null);
                        return obj;
                    }
                    return objM68194g;
                } catch (Throwable th6) {
                    th4 = th6;
                    aVar2 = aVar;
                    c76900f12 = c76900f1;
                    C76896e1.m240924a(c76900f12.currentMutator, aVar2, null);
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

    /* renamed from: e */
    public static /* synthetic */ Object m240935e(C76900f1 c76900f1, EnumC76892d1 enumC76892d1, Function1 function1, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC76892d1 = EnumC76892d1.Default;
        }
        return c76900f1.m240936d(enumC76892d1, function1, continuation);
    }

    /* renamed from: d */
    public final <R> Object m240936d(@NotNull EnumC76892d1 enumC76892d1, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        return C84107p0.m264718e(new b(enumC76892d1, this, function1, null), continuation);
    }

    /* renamed from: f */
    public final void m240937f(a mutator) {
        a aVar;
        do {
            aVar = this.currentMutator.get();
            if (aVar != null && !mutator.m240938a(aVar)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!C76896e1.m240924a(this.currentMutator, aVar, mutator));
        if (aVar != null) {
            aVar.m240939b();
        }
    }
}
