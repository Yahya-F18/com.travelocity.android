package vj0;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;
import xv3.C84060e1;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zv3.EnumC88742a;

/* compiled from: DefaultSignalProvider.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\n\u001a\u00020\t\"\u0010\b\u0000\u0010\u0007*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJi\u0010\u0017\u001a\u00020\u0016\"\u0010\b\u0000\u0010\u0007*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00130\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR)\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00060\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006 "}, m122960d2 = {"Lvj0/b;", "Lvj0/d;", "Lkotlin/coroutines/CoroutineContext;", "dispatcher", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "Lvj0/c;", "S", "signal", "", "publish", "(Lvj0/c;)Z", "Lkotlin/reflect/KClass;", "expectedSignalKlass", "Lxv3/o0;", "scope", "signalDispatcher", "Lkotlin/Function1;", "", "", "onError", "onSignal", "Lxv3/b2;", "subscribe", "(Lkotlin/reflect/KClass;Lxv3/o0;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lxv3/b2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/coroutines/CoroutineContext;", "Law3/d0;", "b", "Lkotlin/Lazy;", "()Law3/d0;", "signalFlow", "signals_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vj0.b */
/* loaded from: classes17.dex */
public class C77833b implements InterfaceC77835d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext dispatcher;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy signalFlow;

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vj0.b$a */
    public static final class a implements InterfaceC5604i<InterfaceC77834c<?, ?>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f318860d;

        /* renamed from: e */
        public final /* synthetic */ KClass f318861e;

        /* compiled from: Emitters.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        @SourceDebugExtension
        /* renamed from: vj0.b$a$a, reason: collision with other inner class name */
        public static final class C90252a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f318862d;

            /* renamed from: e */
            public final /* synthetic */ KClass f318863e;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.android.core.signals.DefaultSignalProvider$subscribe$$inlined$filter$1$2", m123675f = "DefaultSignalProvider.kt", m123676l = {PhoneLaunchActivity.RequestCodeConstants.LOYALTY_HISTORY_REQUEST_CODE}, m123677m = "emit")
            /* renamed from: vj0.b$a$a$a, reason: collision with other inner class name */
            public static final class C90253a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f318864d;

                /* renamed from: e */
                public int f318865e;

                public C90253a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f318864d = obj;
                    this.f318865e |= Integer.MIN_VALUE;
                    return C90252a.this.emit(null, this);
                }
            }

            public C90252a(InterfaceC5606j interfaceC5606j, KClass kClass) {
                this.f318862d = interfaceC5606j;
                this.f318863e = kClass;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof vj0.C77833b.a.C90252a.C90253a
                    if (r0 == 0) goto L13
                    r0 = r6
                    vj0.b$a$a$a r0 = (vj0.C77833b.a.C90252a.C90253a) r0
                    int r1 = r0.f318865e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f318865e = r1
                    goto L18
                L13:
                    vj0.b$a$a$a r0 = new vj0.b$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f318864d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f318865e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L52
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r6 = r4.f318862d
                    r2 = r5
                    vj0.c r2 = (vj0.InterfaceC77834c) r2
                    kotlin.reflect.KClass r4 = r4.f318863e
                    java.lang.Class r2 = r2.getClass()
                    kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.m123839c(r2)
                    boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r2)
                    if (r4 == 0) goto L52
                    r0.f318865e = r3
                    java.lang.Object r4 = r6.emit(r5, r0)
                    if (r4 != r1) goto L52
                    return r1
                L52:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: vj0.C77833b.a.C90252a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i, KClass kClass) {
            this.f318860d = interfaceC5604i;
            this.f318861e = kClass;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(@NotNull InterfaceC5606j<? super InterfaceC77834c<?, ?>> interfaceC5606j, @NotNull Continuation continuation) {
            Object objCollect = this.f318860d.collect(new C90252a(interfaceC5606j, this.f318861e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: DefaultSignalProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0001\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lvj0/c;", "it", "", "<anonymous>", "(Lvj0/c;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.DefaultSignalProvider$subscribe$2", m123675f = "DefaultSignalProvider.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vj0.b$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC77834c<?, ?>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f318867d;

        /* renamed from: e */
        public /* synthetic */ Object f318868e;

        /* renamed from: f */
        public final /* synthetic */ Function1<S, Unit> f318869f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Throwable, Unit> f318870g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super S, Unit> function1, Function1<? super Throwable, Unit> function12, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f318869f = function1;
            this.f318870g = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f318869f, this.f318870g, continuation);
            bVar.f318868e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f318867d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC77834c interfaceC77834c = (InterfaceC77834c) this.f318868e;
            C78546a.INSTANCE.mo246636a("Emitting signal of topic `%s` with payload %s", interfaceC77834c.getTopic(), interfaceC77834c.getPayload());
            try {
                Function1<S, Unit> function1 = this.f318869f;
                Intrinsics.m123813h(interfaceC77834c, "null cannot be cast to non-null type S of com.eg.android.core.signals.DefaultSignalProvider.subscribe");
                function1.invoke(interfaceC77834c);
            } catch (Exception e14) {
                Function1<Throwable, Unit> function12 = this.f318870g;
                if (function12 != null) {
                    function12.invoke(e14);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC77834c<?, ?> interfaceC77834c, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC77834c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C77833b() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: c */
    public static final InterfaceC5595d0 m244736c() {
        return C5609k0.m25715b(0, 100, EnumC88742a.f367005e, 1, null);
    }

    /* renamed from: b */
    public final InterfaceC5595d0<InterfaceC77834c<?, ?>> m244737b() {
        return (InterfaceC5595d0) this.signalFlow.getValue();
    }

    @Override // vj0.InterfaceC77835d
    public <S extends InterfaceC77834c<?, ?>> boolean publish(@NotNull S signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        C78546a.INSTANCE.mo246636a("Publishing signal `%s` of topic `%s` and with payload %s", Reflection.m123839c(signal.getClass()).mo123794y(), signal.getTopic(), signal.getPayload());
        return m244737b().mo25601h(signal);
    }

    @Override // vj0.InterfaceC77835d
    @NotNull
    public <S extends InterfaceC77834c<?, ?>> InterfaceC84046b2 subscribe(@NotNull KClass<S> expectedSignalKlass, @NotNull InterfaceC84103o0 scope, @NotNull CoroutineContext signalDispatcher, Function1<? super Throwable, Unit> onError, @NotNull Function1<? super S, Unit> onSignal) {
        Intrinsics.checkNotNullParameter(expectedSignalKlass, "expectedSignalKlass");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(signalDispatcher, "signalDispatcher");
        Intrinsics.checkNotNullParameter(onSignal, "onSignal");
        return C5608k.m25664O(C5608k.m25663N(C5608k.m25669T(C5608k.m25663N(new a(C5608k.m25676a(m244737b()), expectedSignalKlass), this.dispatcher), new b(onSignal, onError, null)), signalDispatcher), scope);
    }

    public C77833b(@NotNull CoroutineContext dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
        this.signalFlow = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: vj0.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C77833b.m244736c();
            }
        });
    }

    public /* synthetic */ C77833b(CoroutineContext coroutineContext, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C84060e1.m264494a() : coroutineContext);
    }
}
