package com.expedia.hotels.searchresults.splitview;

import androidx.compose.foundation.EnumC2657v0;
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

/* compiled from: SwipableStateV2.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ>\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u001c\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011JW\u0010\u0016\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\n2\u0006\u0010\u0013\u001a\u00028\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2'\u0010\u000f\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014¢\u0006\u0002\b\u0015H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001a\u001a\u00020\u00192\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/splitview/InternalMutatorMutex;", "", "<init>", "()V", "Lcom/expedia/hotels/searchresults/splitview/InternalMutatorMutex$Mutator;", "mutator", "", "tryMutateOrCancel$hotels_release", "(Lcom/expedia/hotels/searchresults/splitview/InternalMutatorMutex$Mutator;)V", "tryMutateOrCancel", "R", "Landroidx/compose/foundation/v0;", "priority", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "mutate", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "receiver", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "mutateWith", "(Ljava/lang/Object;Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "", "tryMutate", "(Lkotlin/jvm/functions/Function0;)Z", "Ljava/util/concurrent/atomic/AtomicReference;", "currentMutator", "Ljava/util/concurrent/atomic/AtomicReference;", "getCurrentMutator$hotels_release", "()Ljava/util/concurrent/atomic/AtomicReference;", "Liw3/a;", "mutex", "Liw3/a;", "getMutex$hotels_release", "()Liw3/a;", "setMutex$hotels_release", "(Liw3/a;)V", "Mutator", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class InternalMutatorMutex {
    public static final int $stable = 0;

    @NotNull
    private final AtomicReference<Mutator> currentMutator = new AtomicReference<>(null);

    @NotNull
    private InterfaceC35699a mutex = C35705g.m106817b(false, 1, null);

    /* compiled from: SwipableStateV2.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/splitview/InternalMutatorMutex$Mutator;", "", "Landroidx/compose/foundation/v0;", "priority", "Lxv3/b2;", "job", "<init>", "(Landroidx/compose/foundation/v0;Lxv3/b2;)V", "other", "", "canInterrupt", "(Lcom/expedia/hotels/searchresults/splitview/InternalMutatorMutex$Mutator;)Z", "", "cancel", "()V", "Landroidx/compose/foundation/v0;", "getPriority", "()Landroidx/compose/foundation/v0;", "Lxv3/b2;", "getJob", "()Lxv3/b2;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Mutator {
        public static final int $stable = 8;

        @NotNull
        private final InterfaceC84046b2 job;

        @NotNull
        private final EnumC2657v0 priority;

        public Mutator(@NotNull EnumC2657v0 priority, @NotNull InterfaceC84046b2 job) {
            Intrinsics.checkNotNullParameter(priority, "priority");
            Intrinsics.checkNotNullParameter(job, "job");
            this.priority = priority;
            this.job = job;
        }

        public final boolean canInterrupt(@NotNull Mutator other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return this.priority.compareTo(other.priority) >= 0;
        }

        public final void cancel() {
            InterfaceC84046b2.a.m264439a(this.job, null, 1, null);
        }

        @NotNull
        public final InterfaceC84046b2 getJob() {
            return this.job;
        }

        @NotNull
        public final EnumC2657v0 getPriority() {
            return this.priority;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: SwipableStateV2.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m122960d2 = {"R", "Lxv3/o0;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.splitview.InternalMutatorMutex$mutate$2", m123675f = "SwipableStateV2.kt", m123676l = {740, 614}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.hotels.searchresults.splitview.InternalMutatorMutex$mutate$2 */
    public static final class C157642<R> extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super R>, Object> {
        final /* synthetic */ Function1<Continuation<? super R>, Object> $block;
        final /* synthetic */ EnumC2657v0 $priority;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ InternalMutatorMutex this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C157642(EnumC2657v0 enumC2657v0, InternalMutatorMutex internalMutatorMutex, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super C157642> continuation) {
            super(2, continuation);
            this.$priority = enumC2657v0;
            this.this$0 = internalMutatorMutex;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C157642 c157642 = new C157642(this.$priority, this.this$0, this.$block, continuation);
            c157642.L$0 = obj;
            return c157642;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, iw3.a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutator mutator;
            InterfaceC35699a mutex;
            InternalMutatorMutex internalMutatorMutex;
            Function1<Continuation<? super R>, Object> function1;
            Throwable th4;
            Mutator mutator2;
            InternalMutatorMutex internalMutatorMutex2;
            InterfaceC35699a interfaceC35699a;
            Object objM68194g = C23268a.m68194g();
            ?? r14 = this.label;
            try {
                try {
                    if (r14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
                        EnumC2657v0 enumC2657v0 = this.$priority;
                        CoroutineContext.Element element = interfaceC84103o0.getCoroutineContext().get(InterfaceC84046b2.INSTANCE);
                        Intrinsics.m123812g(element);
                        mutator = new Mutator(enumC2657v0, (InterfaceC84046b2) element);
                        this.this$0.tryMutateOrCancel$hotels_release(mutator);
                        mutex = this.this$0.getMutex();
                        Function1<Continuation<? super R>, Object> function12 = this.$block;
                        internalMutatorMutex = this.this$0;
                        this.L$0 = mutator;
                        this.L$1 = mutex;
                        this.L$2 = function12;
                        this.L$3 = internalMutatorMutex;
                        this.label = 1;
                        if (mutex.mo106785d(null, this) != objM68194g) {
                            function1 = function12;
                        }
                        return objM68194g;
                    }
                    if (r14 != 1) {
                        if (r14 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        internalMutatorMutex2 = (InternalMutatorMutex) this.L$2;
                        interfaceC35699a = (InterfaceC35699a) this.L$1;
                        mutator2 = (Mutator) this.L$0;
                        try {
                            ResultKt.m122984b(obj);
                            C76896e1.m240924a(internalMutatorMutex2.getCurrentMutator$hotels_release(), mutator2, null);
                            interfaceC35699a.mo106786e(null);
                            return obj;
                        } catch (Throwable th5) {
                            th4 = th5;
                            C76896e1.m240924a(internalMutatorMutex2.getCurrentMutator$hotels_release(), mutator2, null);
                            throw th4;
                        }
                    }
                    InternalMutatorMutex internalMutatorMutex3 = (InternalMutatorMutex) this.L$3;
                    function1 = (Function1) this.L$2;
                    InterfaceC35699a interfaceC35699a2 = (InterfaceC35699a) this.L$1;
                    Mutator mutator3 = (Mutator) this.L$0;
                    ResultKt.m122984b(obj);
                    internalMutatorMutex = internalMutatorMutex3;
                    mutator = mutator3;
                    mutex = interfaceC35699a2;
                    this.L$0 = mutator;
                    this.L$1 = mutex;
                    this.L$2 = internalMutatorMutex;
                    this.L$3 = null;
                    this.label = 2;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke != objM68194g) {
                        InterfaceC35699a interfaceC35699a3 = mutex;
                        obj = objInvoke;
                        mutator2 = mutator;
                        interfaceC35699a = interfaceC35699a3;
                        internalMutatorMutex2 = internalMutatorMutex;
                        C76896e1.m240924a(internalMutatorMutex2.getCurrentMutator$hotels_release(), mutator2, null);
                        interfaceC35699a.mo106786e(null);
                        return obj;
                    }
                    return objM68194g;
                } catch (Throwable th6) {
                    th4 = th6;
                    mutator2 = mutator;
                    internalMutatorMutex2 = internalMutatorMutex;
                    C76896e1.m240924a(internalMutatorMutex2.getCurrentMutator$hotels_release(), mutator2, null);
                    throw th4;
                }
            } catch (Throwable th7) {
                r14.mo106786e(null);
                throw th7;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super R> continuation) {
            return ((C157642) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: SwipableStateV2.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m122960d2 = {"R", "Lxv3/o0;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.hotels.searchresults.splitview.InternalMutatorMutex$mutateWith$2", m123675f = "SwipableStateV2.kt", m123676l = {740, 653}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.hotels.searchresults.splitview.InternalMutatorMutex$mutateWith$2 */
    public static final class C157652<R> extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super R>, Object> {
        final /* synthetic */ Function2<T, Continuation<? super R>, Object> $block;
        final /* synthetic */ EnumC2657v0 $priority;
        final /* synthetic */ T $receiver;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ InternalMutatorMutex this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C157652(EnumC2657v0 enumC2657v0, InternalMutatorMutex internalMutatorMutex, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, T t14, Continuation<? super C157652> continuation) {
            super(2, continuation);
            this.$priority = enumC2657v0;
            this.this$0 = internalMutatorMutex;
            this.$block = function2;
            this.$receiver = t14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C157652 c157652 = new C157652(this.$priority, this.this$0, this.$block, this.$receiver, continuation);
            c157652.L$0 = obj;
            return c157652;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, iw3.a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutator mutator;
            InterfaceC35699a mutex;
            Function2 function2;
            InternalMutatorMutex internalMutatorMutex;
            Object obj2;
            Throwable th4;
            Mutator mutator2;
            InternalMutatorMutex internalMutatorMutex2;
            InterfaceC35699a interfaceC35699a;
            Object objM68194g = C23268a.m68194g();
            ?? r14 = this.label;
            try {
                try {
                    if (r14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
                        EnumC2657v0 enumC2657v0 = this.$priority;
                        CoroutineContext.Element element = interfaceC84103o0.getCoroutineContext().get(InterfaceC84046b2.INSTANCE);
                        Intrinsics.m123812g(element);
                        mutator = new Mutator(enumC2657v0, (InterfaceC84046b2) element);
                        this.this$0.tryMutateOrCancel$hotels_release(mutator);
                        mutex = this.this$0.getMutex();
                        function2 = this.$block;
                        Object obj3 = this.$receiver;
                        internalMutatorMutex = this.this$0;
                        this.L$0 = mutator;
                        this.L$1 = mutex;
                        this.L$2 = function2;
                        this.L$3 = obj3;
                        this.L$4 = internalMutatorMutex;
                        this.label = 1;
                        if (mutex.mo106785d(null, this) != objM68194g) {
                            obj2 = obj3;
                        }
                        return objM68194g;
                    }
                    if (r14 != 1) {
                        if (r14 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        internalMutatorMutex2 = (InternalMutatorMutex) this.L$2;
                        interfaceC35699a = (InterfaceC35699a) this.L$1;
                        mutator2 = (Mutator) this.L$0;
                        try {
                            ResultKt.m122984b(obj);
                            C76896e1.m240924a(internalMutatorMutex2.getCurrentMutator$hotels_release(), mutator2, null);
                            interfaceC35699a.mo106786e(null);
                            return obj;
                        } catch (Throwable th5) {
                            th4 = th5;
                            C76896e1.m240924a(internalMutatorMutex2.getCurrentMutator$hotels_release(), mutator2, null);
                            throw th4;
                        }
                    }
                    InternalMutatorMutex internalMutatorMutex3 = (InternalMutatorMutex) this.L$4;
                    obj2 = this.L$3;
                    function2 = (Function2) this.L$2;
                    InterfaceC35699a interfaceC35699a2 = (InterfaceC35699a) this.L$1;
                    Mutator mutator3 = (Mutator) this.L$0;
                    ResultKt.m122984b(obj);
                    internalMutatorMutex = internalMutatorMutex3;
                    mutator = mutator3;
                    mutex = interfaceC35699a2;
                    this.L$0 = mutator;
                    this.L$1 = mutex;
                    this.L$2 = internalMutatorMutex;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 2;
                    Object objInvoke = function2.invoke(obj2, this);
                    if (objInvoke != objM68194g) {
                        InterfaceC35699a interfaceC35699a3 = mutex;
                        obj = objInvoke;
                        mutator2 = mutator;
                        interfaceC35699a = interfaceC35699a3;
                        internalMutatorMutex2 = internalMutatorMutex;
                        C76896e1.m240924a(internalMutatorMutex2.getCurrentMutator$hotels_release(), mutator2, null);
                        interfaceC35699a.mo106786e(null);
                        return obj;
                    }
                    return objM68194g;
                } catch (Throwable th6) {
                    th4 = th6;
                    mutator2 = mutator;
                    internalMutatorMutex2 = internalMutatorMutex;
                    C76896e1.m240924a(internalMutatorMutex2.getCurrentMutator$hotels_release(), mutator2, null);
                    throw th4;
                }
            } catch (Throwable th7) {
                r14.mo106786e(null);
                throw th7;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super R> continuation) {
            return ((C157652) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public static /* synthetic */ Object mutate$default(InternalMutatorMutex internalMutatorMutex, EnumC2657v0 enumC2657v0, Function1 function1, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC2657v0 = EnumC2657v0.Default;
        }
        return internalMutatorMutex.mutate(enumC2657v0, function1, continuation);
    }

    public static /* synthetic */ Object mutateWith$default(InternalMutatorMutex internalMutatorMutex, Object obj, EnumC2657v0 enumC2657v0, Function2 function2, Continuation continuation, int i14, Object obj2) {
        if ((i14 & 2) != 0) {
            enumC2657v0 = EnumC2657v0.Default;
        }
        return internalMutatorMutex.mutateWith(obj, enumC2657v0, function2, continuation);
    }

    @NotNull
    public final AtomicReference<Mutator> getCurrentMutator$hotels_release() {
        return this.currentMutator;
    }

    @NotNull
    /* renamed from: getMutex$hotels_release, reason: from getter */
    public final InterfaceC35699a getMutex() {
        return this.mutex;
    }

    public final <R> Object mutate(@NotNull EnumC2657v0 enumC2657v0, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        return C84107p0.m264718e(new C157642(enumC2657v0, this, function1, null), continuation);
    }

    public final <T, R> Object mutateWith(T t14, @NotNull EnumC2657v0 enumC2657v0, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        return C84107p0.m264718e(new C157652(enumC2657v0, this, function2, t14, null), continuation);
    }

    public final void setMutex$hotels_release(@NotNull InterfaceC35699a interfaceC35699a) {
        Intrinsics.checkNotNullParameter(interfaceC35699a, "<set-?>");
        this.mutex = interfaceC35699a;
    }

    public final boolean tryMutate(@NotNull Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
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

    public final void tryMutateOrCancel$hotels_release(@NotNull Mutator mutator) {
        Mutator mutator2;
        Intrinsics.checkNotNullParameter(mutator, "mutator");
        do {
            mutator2 = this.currentMutator.get();
            if (mutator2 != null && !mutator.canInterrupt(mutator2)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!C76896e1.m240924a(this.currentMutator, mutator2, mutator));
        if (mutator2 != null) {
            mutator2.cancel();
        }
    }
}
