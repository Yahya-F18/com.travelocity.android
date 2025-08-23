package androidx.compose.foundation;

import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.gestures.InterfaceC1908d0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p421m1.InterfaceC45853e0;
import p501p1.C59271h1;
import p501p1.InterfaceC59256c1;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: Clickable.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002Bo\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010\u0016\u001a\u00020\u0004*\u00020\u0015H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017Jz\u0010\u0018\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0004*\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m122960d2 = {"Landroidx/compose/foundation/t;", "", "Landroidx/compose/foundation/a;", "Lkotlin/Function0;", "", "onClick", "", "onLongClickLabel", "onLongClick", "onDoubleClick", "La0/l;", "interactionSource", "Landroidx/compose/foundation/p0;", "indicationNodeFactory", "", "enabled", "onClickLabel", "Lv1/i;", "role", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;La0/l;Landroidx/compose/foundation/p0;ZLjava/lang/String;Lv1/i;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lm1/e0;", "O1", "(Lm1/e0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c2", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;La0/l;Landroidx/compose/foundation/p0;ZLjava/lang/String;Lv1/i;)V", "Lv1/w;", "N1", "(Lv1/w;)V", "x", "Ljava/lang/String;", "y", "Lkotlin/jvm/functions/Function0;", "z", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.t */
/* loaded from: classes.dex */
public final class C2330t extends AbstractC1865a implements InterfaceC59256c1 {

    /* renamed from: x, reason: from kotlin metadata */
    public String onLongClickLabel;

    /* renamed from: y, reason: from kotlin metadata */
    public Function0<Unit> onLongClick;

    /* renamed from: z, reason: from kotlin metadata */
    public Function0<Unit> onDoubleClick;

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.t$a */
    public static final class a extends Lambda implements Function0<Boolean> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            Function0 function0 = C2330t.this.onLongClick;
            if (function0 != null) {
                function0.invoke();
            }
            return Boolean.TRUE;
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.t$b */
    public static final class b extends Lambda implements Function1<C21061g, Unit> {
        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m8727a(long j14) {
            Function0 function0 = C2330t.this.onDoubleClick;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
            m8727a(c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.t$c */
    public static final class c extends Lambda implements Function1<C21061g, Unit> {
        public c() {
            super(1);
        }

        /* renamed from: a */
        public final void m8728a(long j14) {
            Function0 function0 = C2330t.this.onLongClick;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
            m8728a(c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/gestures/d0;", "Ld1/g;", "offset", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d0;Ld1/g;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$4", m123675f = "Clickable.kt", m123676l = {787}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.t$d */
    public static final class d extends SuspendLambda implements Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f11746d;

        /* renamed from: e */
        public /* synthetic */ Object f11747e;

        /* renamed from: f */
        public /* synthetic */ long f11748f;

        public d(Continuation<? super d> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1908d0 interfaceC1908d0, C21061g c21061g, Continuation<? super Unit> continuation) {
            return m279750invoked4ec7I(interfaceC1908d0, c21061g.getPackedValue(), continuation);
        }

        /* renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m279750invoked4ec7I(@NotNull InterfaceC1908d0 interfaceC1908d0, long j14, Continuation<? super Unit> continuation) {
            d dVar = C2330t.this.new d(continuation);
            dVar.f11747e = interfaceC1908d0;
            dVar.f11748f = j14;
            return dVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f11746d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC1908d0 interfaceC1908d0 = (InterfaceC1908d0) this.f11747e;
                long j14 = this.f11748f;
                if (C2330t.this.getEnabled()) {
                    C2330t c2330t = C2330t.this;
                    this.f11746d = 1;
                    if (c2330t.m6703V1(interfaceC1908d0, j14, this) == objM68194g) {
                        return objM68194g;
                    }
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

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.t$e */
    public static final class e extends Lambda implements Function1<C21061g, Unit> {
        public e() {
            super(1);
        }

        /* renamed from: a */
        public final void m8729a(long j14) {
            if (C2330t.this.getEnabled()) {
                C2330t.this.m6702U1().invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
            m8729a(c21061g.getPackedValue());
            return Unit.f159932a;
        }
    }

    public /* synthetic */ C2330t(Function0 function0, String str, Function0 function02, Function0 function03, InterfaceC0016l interfaceC0016l, InterfaceC2265p0 interfaceC2265p0, boolean z14, String str2, C77024i c77024i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, str, function02, function03, interfaceC0016l, interfaceC2265p0, z14, str2, c77024i);
    }

    @Override // androidx.compose.foundation.AbstractC1865a
    /* renamed from: N1 */
    public void mo6694N1(@NotNull InterfaceC77038w interfaceC77038w) {
        if (this.onLongClick != null) {
            C77035t.m241599E(interfaceC77038w, this.onLongClickLabel, new a());
        }
    }

    @Override // androidx.compose.foundation.AbstractC1865a
    /* renamed from: O1 */
    public Object mo6695O1(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull Continuation<? super Unit> continuation) {
        Object objM7068i = C1934q0.m7068i(interfaceC45853e0, (!getEnabled() || this.onDoubleClick == null) ? null : new b(), (!getEnabled() || this.onLongClick == null) ? null : new c(), new d(null), new e(), continuation);
        return objM7068i == C23268a.m68194g() ? objM7068i : Unit.f159932a;
    }

    /* renamed from: c2 */
    public void m8726c2(@NotNull Function0<Unit> onClick, String onLongClickLabel, Function0<Unit> onLongClick, Function0<Unit> onDoubleClick, InterfaceC0016l interactionSource, InterfaceC2265p0 indicationNodeFactory, boolean enabled, String onClickLabel, C77024i role) {
        boolean z14;
        if (!Intrinsics.m123810e(this.onLongClickLabel, onLongClickLabel)) {
            this.onLongClickLabel = onLongClickLabel;
            C59271h1.m185274b(this);
        }
        if ((this.onLongClick == null) != (onLongClick == null)) {
            m6697Q1();
            C59271h1.m185274b(this);
            z14 = true;
        } else {
            z14 = false;
        }
        this.onLongClick = onLongClick;
        if ((this.onDoubleClick == null) != (onDoubleClick == null)) {
            z14 = true;
        }
        this.onDoubleClick = onDoubleClick;
        boolean z15 = getEnabled() == enabled ? z14 : true;
        m6708Z1(interactionSource, indicationNodeFactory, enabled, onClickLabel, role, onClick);
        if (z15) {
            m6705X1();
        }
    }

    public C2330t(Function0<Unit> function0, String str, Function0<Unit> function02, Function0<Unit> function03, InterfaceC0016l interfaceC0016l, InterfaceC2265p0 interfaceC2265p0, boolean z14, String str2, C77024i c77024i) {
        super(interfaceC0016l, interfaceC2265p0, z14, str2, c77024i, function0, null);
        this.onLongClickLabel = str;
        this.onLongClick = function02;
        this.onDoubleClick = function03;
    }
}
