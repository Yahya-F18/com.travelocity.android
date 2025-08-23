package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import du3.C23268a;
import iw3.InterfaceC35699a;
import kotlin.C53423d0;
import kotlin.C76960v1;
import kotlin.C76960v1.a;
import kotlin.C76960v1.d;
import kotlin.C90423g0;
import kotlin.Deprecated;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p760y0.C84471z;
import xv3.InterfaceC84098n;
import xv3.InterfaceC84103o0;

/* compiled from: Transition.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001ac\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0013R\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aC\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0001\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001ao\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u001e\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u0000\"\b\b\u0002\u0010\u0010*\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u001a\u001a\u00028\u00012\u0006\u0010\u001b\u001a\u00028\u00012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001c2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001f\u0010 \"$\u0010&\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\"\u0012\u0004\u0012\u00020#0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\"\u001b\u0010+\u001a\u00020'8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"T", "targetState", "", PillElement.JSON_PROPERTY_LABEL, "Lv/v1;", "g", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/a;II)Lv/v1;", "Lv/x1;", "transitionState", PhoneLaunchActivity.TAG, "(Lv/x1;Ljava/lang/String;Landroidx/compose/runtime/a;II)Lv/v1;", "Lv/c1;", "h", "(Lv/c1;Ljava/lang/String;Landroidx/compose/runtime/a;II)Lv/v1;", "S", "Lv/q;", "V", "Lv/z1;", "typeConverter", "Lv/v1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lv/v1;Lv/z1;Ljava/lang/String;Landroidx/compose/runtime/a;II)Lv/v1$a;", "initialState", "childLabel", "b", "(Lv/v1;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/a;I)Lv/v1;", "initialValue", "targetValue", "Lv/n0;", "animationSpec", "Ln0/d3;", "d", "(Lv/v1;Ljava/lang/Object;Ljava/lang/Object;Lv/n0;Lv/z1;Ljava/lang/String;Landroidx/compose/runtime/a;I)Ln0/d3;", "Lkotlin/Function1;", "Lv/j1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "SeekableTransitionStateTotalDurationChanged", "Ly0/z;", "Lkotlin/Lazy;", "e", "()Ly0/z;", "SeekableStateObserver", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.w1 */
/* loaded from: classes.dex */
public final class C76963w1 {

    /* renamed from: a */
    @NotNull
    public static final Function1<C76916j1<?>, Unit> f312482a = b.f312486d;

    /* renamed from: b */
    @NotNull
    public static final Lazy f312483b = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, a.f312484d);

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ly0/z;", "g", "()Ly0/z;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v.w1$a */
    public static final class a extends Lambda implements kotlin.jvm.functions.Function0<C84471z> {

        /* renamed from: d */
        public static final a f312484d = new a();

        /* compiled from: Transition.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: v.w1$a$a, reason: from Kotlin metadata */
        public static final class Function0 extends Lambda implements Function1<kotlin.jvm.functions.Function0<? extends Unit>, Unit> {

            /* renamed from: d */
            public static final Function0 f312485d = new Function0();

            public Function0() {
                super(1);
            }

            /* renamed from: a */
            public final void m241265a(@NotNull kotlin.jvm.functions.Function0<Unit> function0) {
                function0.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(kotlin.jvm.functions.Function0<? extends Unit> function0) {
                m241265a(function0);
                return Unit.f159932a;
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C84471z invoke() {
            C84471z c84471z = new C84471z(Function0.f312485d);
            c84471z.m265944s();
            return c84471z;
        }
    }

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/j1;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/j1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v.w1$b */
    public static final class b extends Lambda implements Function1<C76916j1<?>, Unit> {

        /* renamed from: d */
        public static final b f312486d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m241266a(@NotNull C76916j1<?> c76916j1) {
            c76916j1.m240979l();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C76916j1<?> c76916j1) {
            m241266a(c76916j1);
            return Unit.f159932a;
        }
    }

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"S", "T", "Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v.w1$c */
    public static final class c extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C76960v1<S> f312487d;

        /* renamed from: e */
        public final /* synthetic */ C76960v1<T> f312488e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"v/w1$c$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: v.w1$c$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C76960v1 f312489a;

            /* renamed from: b */
            public final /* synthetic */ C76960v1 f312490b;

            public a(C76960v1 c76960v1, C76960v1 c76960v12) {
                this.f312489a = c76960v1;
                this.f312490b = c76960v12;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f312489a.m241181C(this.f312490b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C76960v1<S> c76960v1, C76960v1<T> c76960v12) {
            super(1);
            this.f312487d = c76960v1;
            this.f312488e = c76960v12;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            this.f312487d.m241194d(this.f312488e);
            return new a(this.f312487d, this.f312488e);
        }
    }

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\b\b\u0002\u0010\u0003*\u00020\u0002*\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"S", "T", "Lv/q;", "V", "Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v.w1$d */
    public static final class d extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C76960v1<S> f312491d;

        /* renamed from: e */
        public final /* synthetic */ C76960v1<S>.a<T, V> f312492e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"v/w1$d$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: v.w1$d$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C76960v1 f312493a;

            /* renamed from: b */
            public final /* synthetic */ C76960v1.a f312494b;

            public a(C76960v1 c76960v1, C76960v1.a aVar) {
                this.f312493a = c76960v1;
                this.f312494b = aVar;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f312493a.m241179A(this.f312494b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C76960v1<S> c76960v1, C76960v1<S>.a<T, V> aVar) {
            super(1);
            this.f312491d = c76960v1;
            this.f312492e = aVar;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            return new a(this.f312491d, this.f312492e);
        }
    }

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\b\b\u0002\u0010\u0003*\u00020\u0002*\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"S", "T", "Lv/q;", "V", "Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v.w1$e */
    public static final class e extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C76960v1<S> f312495d;

        /* renamed from: e */
        public final /* synthetic */ C76960v1<S>.d<T, V> f312496e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"v/w1$e$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: v.w1$e$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C76960v1 f312497a;

            /* renamed from: b */
            public final /* synthetic */ C76960v1.d f312498b;

            public a(C76960v1 c76960v1, C76960v1.d dVar) {
                this.f312497a = c76960v1;
                this.f312498b = dVar;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f312497a.m241180B(this.f312498b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C76960v1<S> c76960v1, C76960v1<S>.d<T, V> dVar) {
            super(1);
            this.f312495d = c76960v1;
            this.f312496e = dVar;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            this.f312495d.m241193c(this.f312496e);
            return new a(this.f312495d, this.f312496e);
        }
    }

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.animation.core.TransitionKt$rememberTransition$1$1", m123675f = "Transition.kt", m123676l = {2191}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: v.w1$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f312499d;

        /* renamed from: e */
        public Object f312500e;

        /* renamed from: f */
        public int f312501f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC76966x1<T> f312502g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC76966x1<T> abstractC76966x1, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f312502g = abstractC76966x1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new f(this.f312502g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            InterfaceC35699a interfaceC35699a;
            AbstractC76966x1 abstractC76966x1;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f312501f;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ((C76916j1) this.f312502g).m240978k();
                InterfaceC35699a compositionContinuationMutex = ((C76916j1) this.f312502g).getCompositionContinuationMutex();
                AbstractC76966x1 abstractC76966x12 = this.f312502g;
                this.f312499d = compositionContinuationMutex;
                this.f312500e = abstractC76966x12;
                this.f312501f = 1;
                if (compositionContinuationMutex.mo106785d(null, this) == objM68194g) {
                    return objM68194g;
                }
                interfaceC35699a = compositionContinuationMutex;
                abstractC76966x1 = abstractC76966x12;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                abstractC76966x1 = (AbstractC76966x1) this.f312500e;
                interfaceC35699a = (InterfaceC35699a) this.f312499d;
                ResultKt.m122984b(obj);
            }
            try {
                ((C76916j1) abstractC76966x1).m240981n(abstractC76966x1.mo240898b());
                InterfaceC84098n interfaceC84098nM240975h = ((C76916j1) abstractC76966x1).m240975h();
                if (interfaceC84098nM240975h != null) {
                    Result.Companion companion = Result.INSTANCE;
                    interfaceC84098nM240975h.resumeWith(Result.m122974b(abstractC76966x1.mo240898b()));
                }
                ((C76916j1) abstractC76966x1).m240982o(null);
                Unit unit = Unit.f159932a;
                interfaceC35699a.mo106786e(null);
                return Unit.f159932a;
            } catch (Throwable th4) {
                interfaceC35699a.mo106786e(null);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v.w1$g */
    public static final class g extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C76960v1<T> f312503d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"v/w1$g$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: v.w1$g$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C76960v1 f312504a;

            public a(C76960v1 c76960v1) {
                this.f312504a = c76960v1;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f312504a.m241212v();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C76960v1<T> c76960v1) {
            super(1);
            this.f312503d = c76960v1;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            return new a(this.f312503d);
        }
    }

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v.w1$h */
    public static final class h extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C76960v1<T> f312505d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"v/w1$h$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: v.w1$h$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C76960v1 f312506a;

            public a(C76960v1 c76960v1) {
                this.f312506a = c76960v1;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f312506a.m241212v();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C76960v1<T> c76960v1) {
            super(1);
            this.f312505d = c76960v1;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            return new a(this.f312505d);
        }
    }

    @PublishedApi
    @NotNull
    /* renamed from: b */
    public static final <S, T> C76960v1<T> m241257b(@NotNull C76960v1<S> c76960v1, T t14, T t15, @NotNull String str, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-198307638, i14, -1, "androidx.compose.animation.core.createChildTransitionInternal (Transition.kt:1825)");
        }
        int i15 = (i14 & 14) ^ 6;
        boolean z14 = true;
        boolean z15 = (i15 > 4 && interfaceC3048a.mo12268t(c76960v1)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C76960v1(new C76888c1(t14), c76960v1, c76960v1.getLabel() + " > " + str);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C76960v1<T> c76960v12 = (C76960v1) objMo12199O;
        if ((i15 <= 4 || !interfaceC3048a.mo12268t(c76960v1)) && (i14 & 6) != 4) {
            z14 = false;
        }
        boolean zMo12268t = interfaceC3048a.mo12268t(c76960v12) | z14;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new c(c76960v1, c76960v12);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        C90423g0.m167423c(c76960v12, (Function1) objMo12199O2, interfaceC3048a, 0);
        if (c76960v1.m241210t()) {
            c76960v12.m241183E(t14, t15, c76960v1.getLastSeekedTimeNanos());
        } else {
            c76960v12.m241192N(t15);
            c76960v12.m241186H(false);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c76960v12;
    }

    @NotNull
    /* renamed from: c */
    public static final <S, T, V extends AbstractC76942q> C76960v1<S>.a<T, V> m241258c(@NotNull C76960v1<S> c76960v1, @NotNull InterfaceC76972z1<T, V> interfaceC76972z1, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 2) != 0) {
            str = "DeferredAnimation";
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1714122528, i14, -1, "androidx.compose.animation.core.createDeferredAnimation (Transition.kt:1779)");
        }
        int i16 = (i14 & 14) ^ 6;
        boolean z14 = true;
        boolean z15 = (i16 > 4 && interfaceC3048a.mo12268t(c76960v1)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = c76960v1.new a(interfaceC76972z1, str);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C76960v1<S>.a<T, V> aVar = (C76960v1.a) objMo12199O;
        if ((i16 <= 4 || !interfaceC3048a.mo12268t(c76960v1)) && (i14 & 6) != 4) {
            z14 = false;
        }
        boolean zMo12203Q = interfaceC3048a.mo12203Q(aVar) | z14;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new d(c76960v1, aVar);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        C90423g0.m167423c(aVar, (Function1) objMo12199O2, interfaceC3048a, 0);
        if (c76960v1.m241210t()) {
            aVar.m241220d();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return aVar;
    }

    @PublishedApi
    @NotNull
    /* renamed from: d */
    public static final <S, T, V extends AbstractC76942q> InterfaceC53426d3<T> m241259d(@NotNull C76960v1<S> c76960v1, T t14, T t15, @NotNull InterfaceC76931n0<T> interfaceC76931n0, @NotNull InterfaceC76972z1<T, V> interfaceC76972z1, @NotNull String str, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-304821198, i14, -1, "androidx.compose.animation.core.createTransitionAnimation (Transition.kt:1900)");
        }
        int i15 = (i14 & 14) ^ 6;
        boolean z14 = true;
        boolean z15 = (i15 > 4 && interfaceC3048a.mo12268t(c76960v1)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Object dVar = c76960v1.new d(t14, C76922l.m241020i(interfaceC76972z1, t15), interfaceC76972z1, str);
            interfaceC3048a.mo12187I(dVar);
            objMo12199O = dVar;
        }
        C76960v1.d dVar2 = (C76960v1.d) objMo12199O;
        if (c76960v1.m241210t()) {
            dVar2.m241242O(t14, t15, interfaceC76931n0);
        } else {
            dVar2.m241243P(t15, interfaceC76931n0);
        }
        if ((i15 <= 4 || !interfaceC3048a.mo12268t(c76960v1)) && (i14 & 6) != 4) {
            z14 = false;
        }
        boolean zMo12268t = interfaceC3048a.mo12268t(dVar2) | z14;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new e(c76960v1, dVar2);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        C90423g0.m167423c(dVar2, (Function1) objMo12199O2, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return dVar2;
    }

    @NotNull
    /* renamed from: e */
    public static final C84471z m241260e() {
        return (C84471z) f312483b.getValue();
    }

    @NotNull
    /* renamed from: f */
    public static final <T> C76960v1<T> m241261f(@NotNull AbstractC76966x1<T> abstractC76966x1, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 2) != 0) {
            str = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1643203617, i14, -1, "androidx.compose.animation.core.rememberTransition (Transition.kt:820)");
        }
        int i16 = (i14 & 14) ^ 6;
        boolean z14 = true;
        boolean z15 = (i16 > 4 && interfaceC3048a.mo12268t(abstractC76966x1)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C76960v1((AbstractC76966x1) abstractC76966x1, str);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C76960v1<T> c76960v1 = (C76960v1) objMo12199O;
        if (abstractC76966x1 instanceof C76916j1) {
            interfaceC3048a.mo12271u(1030413636);
            T tMo240897a = abstractC76966x1.mo240897a();
            T tMo240898b = abstractC76966x1.mo240898b();
            if ((i16 <= 4 || !interfaceC3048a.mo12268t(abstractC76966x1)) && (i14 & 6) != 4) {
                z14 = false;
            }
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new f(abstractC76966x1, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            C90423g0.m167426f(tMo240897a, tMo240898b, (Function2) objMo12199O2, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1030875195);
            c76960v1.m241195e(abstractC76966x1.mo240898b(), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        boolean zMo12268t = interfaceC3048a.mo12268t(c76960v1);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new g(c76960v1);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        C90423g0.m167423c(c76960v1, (Function1) objMo12199O3, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c76960v1;
    }

    @NotNull
    /* renamed from: g */
    public static final <T> C76960v1<T> m241262g(T t14, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 2) != 0) {
            str = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(2029166765, i14, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:91)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new C76960v1(t14, str);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C76960v1<T> c76960v1 = (C76960v1) objMo12199O;
        c76960v1.m241195e(t14, interfaceC3048a, (i14 & 8) | 48 | (i14 & 14));
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new h(c76960v1);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        C90423g0.m167423c(c76960v1, (Function1) objMo12199O2, interfaceC3048a, 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c76960v1;
    }

    @Deprecated
    @NotNull
    /* renamed from: h */
    public static final <T> C76960v1<T> m241263h(@NotNull C76888c1<T> c76888c1, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 2) != 0) {
            str = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(882913843, i14, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:873)");
        }
        C76960v1<T> c76960v1M241261f = m241261f(c76888c1, str, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c76960v1M241261f;
    }
}
