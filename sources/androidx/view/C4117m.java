package androidx.view;

import androidx.view.C4117m;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p393l.C42536c;
import p799z4.C86770b;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.C84097m2;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import zv3.InterfaceC88761t;

/* compiled from: FlowLiveData.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"T", "Law3/i;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "timeoutInMs", "Landroidx/lifecycle/e0;", "b", "(Law3/i;Lkotlin/coroutines/CoroutineContext;J)Landroidx/lifecycle/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/e0;)Law3/i;", "lifecycle-livedata_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: androidx.lifecycle.m */
/* loaded from: classes.dex */
public final class C4117m {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: FlowLiveData.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lzv3/t;", "", "<anonymous>", "(Lzv3/t;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", m123675f = "FlowLiveData.kt", m123676l = {107, 112, 114}, m123677m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.m$a */
    public static final class a<T> extends SuspendLambda implements Function2<InterfaceC88761t<? super T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f22552d;

        /* renamed from: e */
        public /* synthetic */ Object f22553e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC4088e0<T> f22554f;

        /* compiled from: FlowLiveData.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", m123675f = "FlowLiveData.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: androidx.lifecycle.m$a$a, reason: collision with other inner class name */
        public static final class C89257a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f22555d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC4088e0<T> f22556e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC4106k0<T> f22557f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89257a(AbstractC4088e0<T> abstractC4088e0, InterfaceC4106k0<T> interfaceC4106k0, Continuation<? super C89257a> continuation) {
                super(2, continuation);
                this.f22556e = abstractC4088e0;
                this.f22557f = interfaceC4106k0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89257a(this.f22556e, this.f22557f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f22555d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f22556e.m18670k(this.f22557f);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89257a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: FlowLiveData.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2", m123675f = "FlowLiveData.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: androidx.lifecycle.m$a$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f22558d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC4088e0<T> f22559e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC4106k0<T> f22560f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AbstractC4088e0<T> abstractC4088e0, InterfaceC4106k0<T> interfaceC4106k0, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f22559e = abstractC4088e0;
                this.f22560f = interfaceC4106k0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f22559e, this.f22560f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f22558d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f22559e.mo18674o(this.f22560f);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC4088e0<T> abstractC4088e0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22554f = abstractC4088e0;
        }

        /* renamed from: n */
        public static final void m18721n(InterfaceC88761t interfaceC88761t, Object obj) {
            interfaceC88761t.mo136338j(obj);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f22554f, continuation);
            aVar.f22553e = obj;
            return aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.k0] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            InterfaceC4106k0 interfaceC4106k0;
            Object objM68194g = C23268a.m68194g();
            ?? r14 = this.f22552d;
            try {
            } catch (Throwable th4) {
                CoroutineContext coroutineContextPlus = C84060e1.m264496c().mo270681K0().plus(C84097m2.f346790d);
                b bVar = new b(this.f22554f, r14, null);
                this.f22553e = th4;
                this.f22552d = 3;
                if (C84078i.m264606g(coroutineContextPlus, bVar, this) != objM68194g) {
                    throw th4;
                }
            }
            if (r14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC88761t interfaceC88761t = (InterfaceC88761t) this.f22553e;
                InterfaceC4106k0 interfaceC4106k02 = new InterfaceC4106k0() { // from class: androidx.lifecycle.l
                    @Override // androidx.view.InterfaceC4106k0
                    public final void onChanged(Object obj2) {
                        C4117m.a.m18721n(interfaceC88761t, obj2);
                    }
                };
                AbstractC84089k2 abstractC84089k2Mo264643E0 = C84060e1.m264496c().mo270681K0();
                C89257a c89257a = new C89257a(this.f22554f, interfaceC4106k02, null);
                this.f22553e = interfaceC4106k02;
                this.f22552d = 1;
                interfaceC4106k0 = interfaceC4106k02;
                if (C84078i.m264606g(abstractC84089k2Mo264643E0, c89257a, this) != objM68194g) {
                }
                return objM68194g;
            }
            if (r14 != 1) {
                if (r14 == 2) {
                    InterfaceC4106k0 interfaceC4106k03 = (InterfaceC4106k0) this.f22553e;
                    ResultKt.m122984b(obj);
                    r14 = interfaceC4106k03;
                    throw new KotlinNothingValueException();
                }
                if (r14 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Throwable th5 = (Throwable) this.f22553e;
                ResultKt.m122984b(obj);
                throw th5;
            }
            InterfaceC4106k0 interfaceC4106k04 = (InterfaceC4106k0) this.f22553e;
            ResultKt.m122984b(obj);
            interfaceC4106k0 = interfaceC4106k04;
            this.f22553e = interfaceC4106k0;
            this.f22552d = 2;
            r14 = interfaceC4106k0;
            if (C84143y0.m264759a(this) == objM68194g) {
                return objM68194g;
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC88761t<? super T> interfaceC88761t, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC88761t, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: FlowLiveData.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Landroidx/lifecycle/f0;", "", "<anonymous>", "(Landroidx/lifecycle/f0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", m123675f = "FlowLiveData.kt", m123676l = {78}, m123677m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.m$b */
    public static final class b<T> extends SuspendLambda implements Function2<InterfaceC4091f0<T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f22561d;

        /* renamed from: e */
        public /* synthetic */ Object f22562e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5604i<T> f22563f;

        /* compiled from: FlowLiveData.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "T", "it", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.lifecycle.m$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC4091f0<T> f22564d;

            public a(InterfaceC4091f0<T> interfaceC4091f0) {
                this.f22564d = interfaceC4091f0;
            }

            @Override // aw3.InterfaceC5606j
            public final Object emit(T t14, @NotNull Continuation<? super Unit> continuation) {
                Object objEmit = this.f22564d.emit(t14, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC5604i<? extends T> interfaceC5604i, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f22563f = interfaceC5604i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f22563f, continuation);
            bVar.f22562e = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC4091f0<T> interfaceC4091f0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4091f0, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f22561d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC4091f0 interfaceC4091f0 = (InterfaceC4091f0) this.f22562e;
                InterfaceC5604i<T> interfaceC5604i = this.f22563f;
                a aVar = new a(interfaceC4091f0);
                this.f22561d = 1;
                if (interfaceC5604i.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC5604i<T> m18717a(@NotNull AbstractC4088e0<T> abstractC4088e0) {
        Intrinsics.checkNotNullParameter(abstractC4088e0, "<this>");
        return C5608k.m25703p(C5608k.m25684e(new a(abstractC4088e0, null)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    @NotNull
    /* renamed from: b */
    public static final <T> AbstractC4088e0<T> m18718b(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull CoroutineContext context, long j14) {
        Intrinsics.checkNotNullParameter(interfaceC5604i, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        C86770b.a aVar = (AbstractC4088e0<T>) C4093g.m18684a(context, j14, new b(interfaceC5604i, null));
        if (interfaceC5604i instanceof InterfaceC5625s0) {
            if (C42536c.m133906h().mo133908c()) {
                aVar.mo18675p(((InterfaceC5625s0) interfaceC5604i).getValue());
                return aVar;
            }
            aVar.mo18673n(((InterfaceC5625s0) interfaceC5604i).getValue());
        }
        return aVar;
    }

    /* renamed from: c */
    public static /* synthetic */ AbstractC4088e0 m18719c(InterfaceC5604i interfaceC5604i, CoroutineContext coroutineContext, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f160155d;
        }
        if ((i14 & 2) != 0) {
            j14 = 5000;
        }
        return m18718b(interfaceC5604i, coroutineContext, j14);
    }
}
