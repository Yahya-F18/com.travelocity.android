package androidx.constraintlayout.compose;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p660v2.C77131e;
import p690w2.C78682b;

/* compiled from: ConstraintLayout.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aG\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a5\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001c\u001a\u00020\u001b*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0019ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010\u001f\u001a\u00020\u001e*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0019ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 \u001a&\u0010%\u001a\u00020\u00112\u0017\u0010$\u001a\u0013\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\f0!¢\u0006\u0002\b#¢\u0006\u0004\b%\u0010&\u001a%\u0010,\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0000¢\u0006\u0004\b,\u0010-\u001a\u0013\u00100\u001a\u00020/*\u00020.H\u0002¢\u0006\u0004\b0\u00101\u001a\u0013\u00103\u001a\u00020/*\u000202H\u0002¢\u0006\u0004\b3\u00104\"\u0014\u00106\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u00105*\f\b\u0000\u00108\"\u0002072\u000207*\f\b\u0000\u0010:\"\u0002092\u000209*\f\b\u0000\u0010<\"\u00020;2\u00020;*\f\b\u0000\u0010>\"\u00020=2\u00020=\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006?"}, m122960d2 = {"", "optimizationLevel", "Landroidx/constraintlayout/compose/ConstraintLayoutScope;", "scope", "Ln0/i1;", "", "remeasureRequesterState", "Landroidx/constraintlayout/compose/l0;", "measurer", "Lkotlin/Pair;", "Landroidx/compose/ui/layout/k0;", "Lkotlin/Function0;", "", "j", "(ILandroidx/constraintlayout/compose/ConstraintLayoutScope;Ln0/i1;Landroidx/constraintlayout/compose/l0;Landroidx/compose/runtime/a;I)Lkotlin/Pair;", "", "needsUpdate", "Landroidx/constraintlayout/compose/n;", "constraintSet", "i", "(ILn0/i1;Landroidx/constraintlayout/compose/n;Landroidx/constraintlayout/compose/l0;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/layout/k0;", "", "h", "()Ljava/lang/Object;", "Landroidx/constraintlayout/compose/y$a;", "Ll2/h;", "dp", "Landroidx/constraintlayout/compose/y$c;", "e", "(Landroidx/constraintlayout/compose/y$a;F)Landroidx/constraintlayout/compose/y$c;", "Landroidx/constraintlayout/compose/y$d;", PhoneLaunchActivity.TAG, "(Landroidx/constraintlayout/compose/y$a;F)Landroidx/constraintlayout/compose/y$d;", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/s;", "Lkotlin/ExtensionFunctionType;", "description", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/compose/n;", "Landroidx/constraintlayout/compose/n0;", "state", "", "Landroidx/compose/ui/layout/j0;", "measurables", "g", "(Landroidx/constraintlayout/compose/n0;Ljava/util/List;)V", "Lv2/e;", "", "k", "(Lv2/e;)Ljava/lang/String;", "Lw2/b$a;", "l", "(Lw2/b$a;)Ljava/lang/String;", "Z", "DEBUG", "Lt2/e$b;", "SolverChain", "Lt2/b;", "SolverDimension", "Lt2/e$d;", "SolverDirection", "Lt2/e;", "SolverState", "compose_release"}, m122961k = 2, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes.dex */
public final class ConstraintLayoutKt {

    /* renamed from: a */
    public static final boolean f20177a = false;

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"androidx/constraintlayout/compose/ConstraintLayoutKt$a", "", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.ConstraintLayoutKt$a */
    public static final class C3643a {
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.ConstraintLayoutKt$b */
    public static final class C3644b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f20178d;

        /* renamed from: e */
        public final /* synthetic */ C3678o f20179e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3644b(InterfaceC53449i1<Boolean> interfaceC53449i1, C3678o c3678o) {
            super(0);
            this.f20178d = interfaceC53449i1;
            this.f20179e = c3678o;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f20178d.setValue(Boolean.valueOf(!r0.getValue().booleanValue()));
            this.f20179e.m15747k(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: a */
    public static final InterfaceC3676n m15565a(@NotNull Function1<? super C3685s, Unit> description) {
        Intrinsics.checkNotNullParameter(description, "description");
        return new C3651a0(description, null, 2, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: e */
    public static final InterfaceC3691y.c m15569e(@NotNull InterfaceC3691y.a atLeast, float f14) {
        Intrinsics.checkNotNullParameter(atLeast, "$this$atLeast");
        C3692z c3692z = (C3692z) atLeast;
        c3692z.m15802f(C42759h.m134760k(f14));
        return c3692z;
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC3691y.d m15570f(@NotNull InterfaceC3691y.a atMost, float f14) {
        Intrinsics.checkNotNullParameter(atMost, "$this$atMost");
        C3692z c3692z = (C3692z) atMost;
        c3692z.m15801e(C42759h.m134760k(f14));
        return c3692z;
    }

    /* renamed from: g */
    public static final void m15571g(@NotNull C3677n0 state, @NotNull List<? extends InterfaceC3318j0> measurables) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        int size = measurables.size() - 1;
        if (size < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            int i15 = i14 + 1;
            InterfaceC3318j0 interfaceC3318j0 = measurables.get(i14);
            Object objM14164a = C3352y.m14164a(interfaceC3318j0);
            if (objM14164a == null && (objM14164a = C3672l.m15704a(interfaceC3318j0)) == null) {
                objM14164a = m15572h();
            }
            state.m223242m(objM14164a, interfaceC3318j0);
            Object objM15705b = C3672l.m15705b(interfaceC3318j0);
            if (objM15705b != null && (objM15705b instanceof String) && (objM14164a instanceof String)) {
                state.m223245q((String) objM14164a, (String) objM15705b);
            }
            if (i15 > size) {
                return;
            } else {
                i14 = i15;
            }
        }
    }

    @NotNull
    /* renamed from: h */
    public static final Object m15572h() {
        return new C3643a();
    }

    @PublishedApi
    @NotNull
    /* renamed from: i */
    public static final InterfaceC3321k0 m15573i(final int i14, @NotNull InterfaceC53449i1<Long> needsUpdate, @NotNull final InterfaceC3676n constraintSet, @NotNull final C3673l0 measurer, InterfaceC3048a interfaceC3048a, int i15) {
        Intrinsics.checkNotNullParameter(needsUpdate, "needsUpdate");
        Intrinsics.checkNotNullParameter(constraintSet, "constraintSet");
        Intrinsics.checkNotNullParameter(measurer, "measurer");
        interfaceC3048a.mo12197N(-441904452);
        Integer numValueOf = Integer.valueOf(i14);
        Long value = needsUpdate.getValue();
        interfaceC3048a.mo12197N(-3686095);
        boolean zMo12268t = interfaceC3048a.mo12268t(value) | interfaceC3048a.mo12268t(numValueOf) | interfaceC3048a.mo12268t(constraintSet);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            measurer.m15727t(constraintSet);
            objMo12199O = new InterfaceC3321k0() { // from class: androidx.constraintlayout.compose.ConstraintLayoutKt$rememberConstraintLayoutMeasurePolicy$2$1

                /* compiled from: ConstraintLayout.kt */
                @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
                /* renamed from: androidx.constraintlayout.compose.ConstraintLayoutKt$rememberConstraintLayoutMeasurePolicy$2$1$a */
                public static final class C3646a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ C3673l0 f20189d;

                    /* renamed from: e */
                    public final /* synthetic */ List<InterfaceC3318j0> f20190e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C3646a(C3673l0 c3673l0, List<? extends InterfaceC3318j0> list) {
                        super(1);
                        this.f20189d = c3673l0;
                        this.f20190e = list;
                    }

                    /* renamed from: a */
                    public final void m15578a(@NotNull AbstractC3298c1.a layout) {
                        Intrinsics.checkNotNullParameter(layout, "$this$layout");
                        this.f20189d.m15728u(layout, this.f20190e);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                        m15578a(aVar);
                        return Unit.f159932a;
                    }
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                @NotNull
                /* renamed from: c */
                public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 MeasurePolicy, @NotNull List<? extends InterfaceC3318j0> measurables, long j14) {
                    Intrinsics.checkNotNullParameter(MeasurePolicy, "$this$MeasurePolicy");
                    Intrinsics.checkNotNullParameter(measurables, "measurables");
                    long jM15729v = measurer.m15729v(j14, MeasurePolicy.getLayoutDirection(), constraintSet, measurables, i14, MeasurePolicy);
                    return InterfaceC3327m0.m14130T0(MeasurePolicy, C42769r.m134846g(jM15729v), C42769r.m134845f(jM15729v), null, new C3646a(measurer, measurables), 4, null);
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                /* renamed from: d */
                public int mo6307d(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i16) {
                    return InterfaceC3321k0.a.m14097c(this, interfaceC3340s, list, i16);
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                /* renamed from: e */
                public int mo6308e(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i16) {
                    return InterfaceC3321k0.a.m14098d(this, interfaceC3340s, list, i16);
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                /* renamed from: f */
                public int mo6309f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i16) {
                    return InterfaceC3321k0.a.m14095a(this, interfaceC3340s, list, i16);
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                /* renamed from: h */
                public int mo6310h(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i16) {
                    return InterfaceC3321k0.a.m14096b(this, interfaceC3340s, list, i16);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        InterfaceC3321k0 interfaceC3321k0 = (InterfaceC3321k0) objMo12199O;
        interfaceC3048a.mo12221Z();
        return interfaceC3321k0;
    }

    @PublishedApi
    @NotNull
    /* renamed from: j */
    public static final Pair<InterfaceC3321k0, Function0<Unit>> m15574j(final int i14, @NotNull ConstraintLayoutScope scope, @NotNull final InterfaceC53449i1<Boolean> remeasureRequesterState, @NotNull final C3673l0 measurer, InterfaceC3048a interfaceC3048a, int i15) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(remeasureRequesterState, "remeasureRequesterState");
        Intrinsics.checkNotNullParameter(measurer, "measurer");
        interfaceC3048a.mo12197N(-441911751);
        interfaceC3048a.mo12197N(-3687241);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new C3678o(scope);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        final C3678o c3678o = (C3678o) objMo12199O;
        Integer numValueOf = Integer.valueOf(i14);
        interfaceC3048a.mo12197N(-3686930);
        boolean zMo12268t = interfaceC3048a.mo12268t(numValueOf);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = TuplesKt.m122991a(new InterfaceC3321k0() { // from class: androidx.constraintlayout.compose.ConstraintLayoutKt$rememberConstraintLayoutMeasurePolicy$1$measurePolicy$1

                /* compiled from: ConstraintLayout.kt */
                @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
                /* renamed from: androidx.constraintlayout.compose.ConstraintLayoutKt$rememberConstraintLayoutMeasurePolicy$1$measurePolicy$1$a */
                public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ C3673l0 f20184d;

                    /* renamed from: e */
                    public final /* synthetic */ List<InterfaceC3318j0> f20185e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public a(C3673l0 c3673l0, List<? extends InterfaceC3318j0> list) {
                        super(1);
                        this.f20184d = c3673l0;
                        this.f20185e = list;
                    }

                    /* renamed from: a */
                    public final void m15577a(@NotNull AbstractC3298c1.a layout) {
                        Intrinsics.checkNotNullParameter(layout, "$this$layout");
                        this.f20184d.m15728u(layout, this.f20185e);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                        m15577a(aVar);
                        return Unit.f159932a;
                    }
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                @NotNull
                /* renamed from: c */
                public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 MeasurePolicy, @NotNull List<? extends InterfaceC3318j0> measurables, long j14) {
                    Intrinsics.checkNotNullParameter(MeasurePolicy, "$this$MeasurePolicy");
                    Intrinsics.checkNotNullParameter(measurables, "measurables");
                    long jM15729v = measurer.m15729v(j14, MeasurePolicy.getLayoutDirection(), c3678o, measurables, i14, MeasurePolicy);
                    remeasureRequesterState.getValue();
                    return InterfaceC3327m0.m14130T0(MeasurePolicy, C42769r.m134846g(jM15729v), C42769r.m134845f(jM15729v), null, new a(measurer, measurables), 4, null);
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                /* renamed from: d */
                public int mo6307d(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i16) {
                    return InterfaceC3321k0.a.m14097c(this, interfaceC3340s, list, i16);
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                /* renamed from: e */
                public int mo6308e(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i16) {
                    return InterfaceC3321k0.a.m14098d(this, interfaceC3340s, list, i16);
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                /* renamed from: f */
                public int mo6309f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i16) {
                    return InterfaceC3321k0.a.m14095a(this, interfaceC3340s, list, i16);
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                /* renamed from: h */
                public int mo6310h(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i16) {
                    return InterfaceC3321k0.a.m14096b(this, interfaceC3340s, list, i16);
                }
            }, new C3644b(remeasureRequesterState, c3678o));
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12221Z();
        Pair<InterfaceC3321k0, Function0<Unit>> pair = (Pair) objMo12199O2;
        interfaceC3048a.mo12221Z();
        return pair;
    }

    /* renamed from: k */
    public static final String m15575k(C77131e c77131e) {
        return ((Object) c77131e.m242045t()) + " width " + c77131e.m241991Y() + " minWidth " + c77131e.m241961J() + " maxWidth " + c77131e.m241957H() + " height " + c77131e.m242053x() + " minHeight " + c77131e.m241959I() + " maxHeight " + c77131e.m241955G() + " HDB " + c77131e.m241943A() + " VDB " + c77131e.m241985V() + " MCW " + c77131e.f313365w + " MCH " + c77131e.f313367x + " percentW " + c77131e.f313287B + " percentH " + c77131e.f313293E;
    }

    /* renamed from: l */
    public static final String m15576l(C78682b.a aVar) {
        return "measure strategy is ";
    }
}
