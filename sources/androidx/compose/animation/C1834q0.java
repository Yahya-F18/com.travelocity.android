package androidx.compose.animation;

import androidx.collection.C1768n0;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76914j;
import kotlin.C76936o1;
import kotlin.C76945q2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p760y0.C84471z;

/* compiled from: SharedTransitionScope.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u001a\u0010\u000f\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u0012\u0004\b\r\u0010\u000e\"(\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u001b\u001a\u00020\u00178\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001a\u0010\u000e\"\u001b\u0010!\u001a\u00020\u001c8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"2\u0010)\u001a\u001a\u0012\u0004\u0012\u00020#\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0\"0\"8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b&\u0010'\u0012\u0004\b(\u0010\u000e¨\u0006*"}, m122960d2 = {"Lkotlin/Function0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function0;", "DefaultEnabled", "Lv/o1;", "Ld1/i;", "b", "Lv/o1;", "DefaultSpring", "Landroidx/compose/animation/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/animation/l0;", "getParentClip$annotations", "()V", "ParentClip", "Lkotlin/Function2;", "Ll2/t;", "Ll2/d;", "Landroidx/compose/ui/graphics/l1;", "d", "Lkotlin/jvm/functions/Function2;", "DefaultClipInOverlayDuringTransition", "Landroidx/compose/animation/k;", "e", "Landroidx/compose/animation/k;", "getDefaultBoundsTransform$annotations", "DefaultBoundsTransform", "Ly0/z;", PhoneLaunchActivity.TAG, "Lkotlin/Lazy;", "getSharedTransitionObserver", "()Ly0/z;", "SharedTransitionObserver", "Landroidx/collection/n0;", "Landroidx/compose/ui/layout/l;", "Landroidx/compose/ui/c;", "Landroidx/compose/animation/g0;", "g", "Landroidx/collection/n0;", "getCachedScaleToBoundsImplMap$annotations", "cachedScaleToBoundsImplMap", "animation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.q0 */
/* loaded from: classes.dex */
public final class C1834q0 {

    /* renamed from: a */
    @NotNull
    public static final Function0<Boolean> f8880a = b.f8888d;

    /* renamed from: b */
    @NotNull
    public static final C76936o1<C21063i> f8881b = C76914j.m240972l(0.0f, 400.0f, C76945q2.m241079g(C21063i.INSTANCE), 1, null);

    /* renamed from: c */
    @NotNull
    public static final InterfaceC1824l0 f8882c = new c();

    /* renamed from: d */
    @NotNull
    public static final Function2<EnumC42771t, InterfaceC42755d, InterfaceC3195l1> f8883d = a.f8887d;

    /* renamed from: e */
    @NotNull
    public static final InterfaceC1821k f8884e = new InterfaceC1821k() { // from class: androidx.compose.animation.p0
    };

    /* renamed from: f */
    @NotNull
    public static final Lazy f8885f = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, d.f8889d);

    /* renamed from: g */
    @NotNull
    public static final C1768n0<InterfaceC3323l, C1768n0<InterfaceC3070c, C1814g0>> f8886g = new C1768n0<>(0, 1, null);

    /* compiled from: SharedTransitionScope.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Ll2/t;", "<anonymous parameter 0>", "Ll2/d;", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/t;Ll2/d;)Ljava/lang/Void;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.q0$a */
    public static final class a extends Lambda implements Function2 {

        /* renamed from: d */
        public static final a f8887d = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(@NotNull EnumC42771t enumC42771t, @NotNull InterfaceC42755d interfaceC42755d) {
            return null;
        }
    }

    /* compiled from: SharedTransitionScope.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.q0$b */
    public static final class b extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public static final b f8888d = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* compiled from: SharedTransitionScope.kt */
    @Metadata(m122959d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"androidx/compose/animation/q0$c", "Landroidx/compose/animation/l0;", "Landroidx/compose/animation/n0;", "state", "Ld1/i;", "bounds", "Ll2/t;", "layoutDirection", "Ll2/d;", "density", "Landroidx/compose/ui/graphics/l1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/n0;Ld1/i;Ll2/t;Ll2/d;)Landroidx/compose/ui/graphics/l1;", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.q0$c */
    public static final class c implements InterfaceC1824l0 {
        @Override // androidx.compose.animation.InterfaceC1824l0
        /* renamed from: a */
        public InterfaceC3195l1 mo6458a(@NotNull C1828n0 state, @NotNull C21063i bounds, @NotNull EnumC42771t layoutDirection, @NotNull InterfaceC42755d density) {
            C1828n0 c1828n0M6472d = state.m6472d();
            if (c1828n0M6472d != null) {
                return c1828n0M6472d.m6469a();
            }
            return null;
        }
    }

    /* compiled from: SharedTransitionScope.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ly0/z;", "g", "()Ly0/z;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.animation.q0$d */
    public static final class d extends Lambda implements Function0<C84471z> {

        /* renamed from: d */
        public static final d f8889d = new d();

        /* compiled from: SharedTransitionScope.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/Function0;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.animation.q0$d$a */
        public static final class a extends Lambda implements Function1<Function0<? extends Unit>, Unit> {

            /* renamed from: d */
            public static final a f8890d = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final void m6484a(@NotNull Function0<Unit> function0) {
                function0.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
                m6484a(function0);
                return Unit.f159932a;
            }
        }

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C84471z invoke() {
            C84471z c84471z = new C84471z(a.f8890d);
            c84471z.m265944s();
            return c84471z;
        }
    }
}
