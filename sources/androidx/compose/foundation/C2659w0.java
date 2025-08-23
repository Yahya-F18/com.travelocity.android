package androidx.compose.foundation;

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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: MutatorMutex.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bJW\u0010\u0010\u001a\u00028\u0001\"\u0004\b\u0000\u0010\f\"\u0004\b\u0001\u0010\u00042\u0006\u0010\r\u001a\u00028\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e¢\u0006\u0002\b\u000fH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u001b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0017j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0012`\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Landroidx/compose/foundation/w0;", "", "<init>", "()V", "R", "Landroidx/compose/foundation/v0;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "d", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "receiver", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/w0$a;", "mutator", "", "g", "(Landroidx/compose/foundation/w0$a;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/foundation/AtomicReference;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Liw3/a;", "b", "Liw3/a;", "mutex", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.w0 */
/* loaded from: classes.dex */
public final class C2659w0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<a> currentMutator = new AtomicReference<>(null);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35699a mutex = C35705g.m106817b(false, 1, null);

    /* compiled from: MutatorMutex.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/foundation/w0$a;", "", "Landroidx/compose/foundation/v0;", "priority", "Lxv3/b2;", "job", "<init>", "(Landroidx/compose/foundation/v0;Lxv3/b2;)V", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/w0$a;)Z", "", "b", "()V", "Landroidx/compose/foundation/v0;", "getPriority", "()Landroidx/compose/foundation/v0;", "Lxv3/b2;", "getJob", "()Lxv3/b2;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.w0$a */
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
        public final boolean m10494a(@NotNull a other) {
            return this.priority.compareTo(other.priority) >= 0;
        }

        /* renamed from: b */
        public final void m10495b() {
            this.job.mo264434d(new MutationInterruptedException());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: MutatorMutex.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, m122960d2 = {"R", "Lxv3/o0;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.MutatorMutex$mutate$2", m123675f = "MutatorMutex.kt", m123676l = {214, WebSocketProtocol.PAYLOAD_SHORT}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.w0$b */
    public static final class b<R> extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super R>, Object> {

        /* renamed from: d */
        public Object f13769d;

        /* renamed from: e */
        public Object f13770e;

        /* renamed from: f */
        public Object f13771f;

        /* renamed from: g */
        public int f13772g;

        /* renamed from: h */
        public /* synthetic */ Object f13773h;

        /* renamed from: i */
        public final /* synthetic */ EnumC2657v0 f13774i;

        /* renamed from: j */
        public final /* synthetic */ C2659w0 f13775j;

        /* renamed from: k */
        public final /* synthetic */ Function1<Continuation<? super R>, Object> f13776k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(EnumC2657v0 enumC2657v0, C2659w0 c2659w0, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f13774i = enumC2657v0;
            this.f13775j = c2659w0;
            this.f13776k = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f13774i, this.f13775j, this.f13776k, continuation);
            bVar.f13773h = obj;
            return bVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, iw3.a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            a aVar;
            InterfaceC35699a interfaceC35699a;
            C2659w0 c2659w0;
            Function1<Continuation<? super R>, Object> function1;
            Throwable th4;
            a aVar2;
            C2659w0 c2659w02;
            InterfaceC35699a interfaceC35699a2;
            Object objM68194g = C23268a.m68194g();
            ?? r14 = this.f13772g;
            try {
                try {
                    if (r14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f13773h;
                        EnumC2657v0 enumC2657v0 = this.f13774i;
                        CoroutineContext.Element element = interfaceC84103o0.getCoroutineContext().get(InterfaceC84046b2.INSTANCE);
                        Intrinsics.m123812g(element);
                        aVar = new a(enumC2657v0, (InterfaceC84046b2) element);
                        this.f13775j.m10493g(aVar);
                        interfaceC35699a = this.f13775j.mutex;
                        Function1<Continuation<? super R>, Object> function12 = this.f13776k;
                        c2659w0 = this.f13775j;
                        this.f13773h = aVar;
                        this.f13769d = interfaceC35699a;
                        this.f13770e = function12;
                        this.f13771f = c2659w0;
                        this.f13772g = 1;
                        if (interfaceC35699a.mo106785d(null, this) != objM68194g) {
                            function1 = function12;
                        }
                        return objM68194g;
                    }
                    if (r14 != 1) {
                        if (r14 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2659w02 = (C2659w0) this.f13770e;
                        interfaceC35699a2 = (InterfaceC35699a) this.f13769d;
                        aVar2 = (a) this.f13773h;
                        try {
                            ResultKt.m122984b(obj);
                            C76896e1.m240924a(c2659w02.currentMutator, aVar2, null);
                            interfaceC35699a2.mo106786e(null);
                            return obj;
                        } catch (Throwable th5) {
                            th4 = th5;
                            C76896e1.m240924a(c2659w02.currentMutator, aVar2, null);
                            throw th4;
                        }
                    }
                    C2659w0 c2659w03 = (C2659w0) this.f13771f;
                    function1 = (Function1) this.f13770e;
                    InterfaceC35699a interfaceC35699a3 = (InterfaceC35699a) this.f13769d;
                    a aVar3 = (a) this.f13773h;
                    ResultKt.m122984b(obj);
                    c2659w0 = c2659w03;
                    aVar = aVar3;
                    interfaceC35699a = interfaceC35699a3;
                    this.f13773h = aVar;
                    this.f13769d = interfaceC35699a;
                    this.f13770e = c2659w0;
                    this.f13771f = null;
                    this.f13772g = 2;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke != objM68194g) {
                        InterfaceC35699a interfaceC35699a4 = interfaceC35699a;
                        obj = objInvoke;
                        aVar2 = aVar;
                        interfaceC35699a2 = interfaceC35699a4;
                        c2659w02 = c2659w0;
                        C76896e1.m240924a(c2659w02.currentMutator, aVar2, null);
                        interfaceC35699a2.mo106786e(null);
                        return obj;
                    }
                    return objM68194g;
                } catch (Throwable th6) {
                    th4 = th6;
                    aVar2 = aVar;
                    c2659w02 = c2659w0;
                    C76896e1.m240924a(c2659w02.currentMutator, aVar2, null);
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

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: MutatorMutex.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008a@"}, m122960d2 = {"T", "R", "Lxv3/o0;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.MutatorMutex$mutateWith$2", m123675f = "MutatorMutex.kt", m123676l = {214, 167}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.w0$c */
    public static final class c<R> extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super R>, Object> {

        /* renamed from: d */
        public Object f13777d;

        /* renamed from: e */
        public Object f13778e;

        /* renamed from: f */
        public Object f13779f;

        /* renamed from: g */
        public Object f13780g;

        /* renamed from: h */
        public int f13781h;

        /* renamed from: i */
        public /* synthetic */ Object f13782i;

        /* renamed from: j */
        public final /* synthetic */ EnumC2657v0 f13783j;

        /* renamed from: k */
        public final /* synthetic */ C2659w0 f13784k;

        /* renamed from: l */
        public final /* synthetic */ Function2<T, Continuation<? super R>, Object> f13785l;

        /* renamed from: m */
        public final /* synthetic */ T f13786m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(EnumC2657v0 enumC2657v0, C2659w0 c2659w0, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, T t14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f13783j = enumC2657v0;
            this.f13784k = c2659w0;
            this.f13785l = function2;
            this.f13786m = t14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.f13783j, this.f13784k, this.f13785l, this.f13786m, continuation);
            cVar.f13782i = obj;
            return cVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, iw3.a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            a aVar;
            InterfaceC35699a interfaceC35699a;
            Function2 function2;
            C2659w0 c2659w0;
            Object obj2;
            Throwable th4;
            a aVar2;
            C2659w0 c2659w02;
            InterfaceC35699a interfaceC35699a2;
            Object objM68194g = C23268a.m68194g();
            ?? r14 = this.f13781h;
            try {
                try {
                    if (r14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f13782i;
                        EnumC2657v0 enumC2657v0 = this.f13783j;
                        CoroutineContext.Element element = interfaceC84103o0.getCoroutineContext().get(InterfaceC84046b2.INSTANCE);
                        Intrinsics.m123812g(element);
                        aVar = new a(enumC2657v0, (InterfaceC84046b2) element);
                        this.f13784k.m10493g(aVar);
                        interfaceC35699a = this.f13784k.mutex;
                        function2 = this.f13785l;
                        Object obj3 = this.f13786m;
                        c2659w0 = this.f13784k;
                        this.f13782i = aVar;
                        this.f13777d = interfaceC35699a;
                        this.f13778e = function2;
                        this.f13779f = obj3;
                        this.f13780g = c2659w0;
                        this.f13781h = 1;
                        if (interfaceC35699a.mo106785d(null, this) != objM68194g) {
                            obj2 = obj3;
                        }
                        return objM68194g;
                    }
                    if (r14 != 1) {
                        if (r14 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2659w02 = (C2659w0) this.f13778e;
                        interfaceC35699a2 = (InterfaceC35699a) this.f13777d;
                        aVar2 = (a) this.f13782i;
                        try {
                            ResultKt.m122984b(obj);
                            C76896e1.m240924a(c2659w02.currentMutator, aVar2, null);
                            interfaceC35699a2.mo106786e(null);
                            return obj;
                        } catch (Throwable th5) {
                            th4 = th5;
                            C76896e1.m240924a(c2659w02.currentMutator, aVar2, null);
                            throw th4;
                        }
                    }
                    C2659w0 c2659w03 = (C2659w0) this.f13780g;
                    obj2 = this.f13779f;
                    function2 = (Function2) this.f13778e;
                    InterfaceC35699a interfaceC35699a3 = (InterfaceC35699a) this.f13777d;
                    a aVar3 = (a) this.f13782i;
                    ResultKt.m122984b(obj);
                    c2659w0 = c2659w03;
                    aVar = aVar3;
                    interfaceC35699a = interfaceC35699a3;
                    this.f13782i = aVar;
                    this.f13777d = interfaceC35699a;
                    this.f13778e = c2659w0;
                    this.f13779f = null;
                    this.f13780g = null;
                    this.f13781h = 2;
                    Object objInvoke = function2.invoke(obj2, this);
                    if (objInvoke != objM68194g) {
                        InterfaceC35699a interfaceC35699a4 = interfaceC35699a;
                        obj = objInvoke;
                        aVar2 = aVar;
                        interfaceC35699a2 = interfaceC35699a4;
                        c2659w02 = c2659w0;
                        C76896e1.m240924a(c2659w02.currentMutator, aVar2, null);
                        interfaceC35699a2.mo106786e(null);
                        return obj;
                    }
                    return objM68194g;
                } catch (Throwable th6) {
                    th4 = th6;
                    aVar2 = aVar;
                    c2659w02 = c2659w0;
                    C76896e1.m240924a(c2659w02.currentMutator, aVar2, null);
                    throw th4;
                }
            } catch (Throwable th7) {
                r14.mo106786e(null);
                throw th7;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super R> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ Object m10490e(C2659w0 c2659w0, EnumC2657v0 enumC2657v0, Function1 function1, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC2657v0 = EnumC2657v0.Default;
        }
        return c2659w0.m10491d(enumC2657v0, function1, continuation);
    }

    /* renamed from: d */
    public final <R> Object m10491d(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        return C84107p0.m264718e(new b(enumC2657v0, this, function1, null), continuation);
    }

    /* renamed from: f */
    public final <T, R> Object m10492f(T t14, @NotNull EnumC2657v0 enumC2657v0, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        return C84107p0.m264718e(new c(enumC2657v0, this, function2, t14, null), continuation);
    }

    /* renamed from: g */
    public final void m10493g(a mutator) {
        a aVar;
        do {
            aVar = this.currentMutator.get();
            if (aVar != null && !mutator.m10494a(aVar)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!C76896e1.m240924a(this.currentMutator, aVar, mutator));
        if (aVar != null) {
            aVar.m10495b();
        }
    }
}
