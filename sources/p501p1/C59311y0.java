package p501p1;

import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p760y0.C84471z;

/* compiled from: OwnerSnapshotObserver.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B0\u0012'\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0011J/\u0010\u0013\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0013\u0010\u0011J%\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u001a\u001a\u00020\u0004\"\b\b\u0000\u0010\u0017*\u00020\u00162\u0006\u0010\u0018\u001a\u00028\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0000¢\u0006\u0004\b \u0010\u001dJ\u000f\u0010!\u001a\u00020\u0004H\u0000¢\u0006\u0004\b!\u0010\u001dR\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010#R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010%R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010%R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010%R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010%R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010%¨\u00060"}, m122960d2 = {"Lp1/y0;", "", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", "name", "callback", "onChangedExecutor", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/node/LayoutNode;", "node", "", "affectsLookahead", "block", "e", "(Landroidx/compose/ui/node/LayoutNode;ZLkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "j", "(Landroidx/compose/ui/node/LayoutNode;Lkotlin/jvm/functions/Function0;)V", "Lp1/x0;", "T", "target", "onChanged", "i", "(Lp1/x0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "b", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V", "k", "l", "Ly0/z;", "Ly0/z;", "observer", "Lkotlin/jvm/functions/Function1;", "onCommitAffectingLookaheadMeasure", "onCommitAffectingMeasure", "d", "onCommitAffectingSemantics", "onCommitAffectingLayout", PhoneLaunchActivity.TAG, "onCommitAffectingLayoutModifier", "onCommitAffectingLayoutModifierInLookahead", "h", "onCommitAffectingLookahead", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: p1.y0 */
/* loaded from: classes.dex */
public final class C59311y0 {

    /* renamed from: i */
    public static final int f235634i = C84471z.f348094k;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C84471z observer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<LayoutNode, Unit> onCommitAffectingLookaheadMeasure = f.f235648d;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<LayoutNode, Unit> onCommitAffectingMeasure = g.f235649d;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<LayoutNode, Unit> onCommitAffectingSemantics = h.f235650d;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<LayoutNode, Unit> onCommitAffectingLayout = b.f235644d;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<LayoutNode, Unit> onCommitAffectingLayoutModifier = c.f235645d;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function1<LayoutNode, Unit> onCommitAffectingLayoutModifierInLookahead = d.f235646d;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<LayoutNode, Unit> onCommitAffectingLookahead = e.f235647d;

    /* compiled from: OwnerSnapshotObserver.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p1.y0$a */
    public static final class a extends Lambda implements Function1<Object, Boolean> {

        /* renamed from: d */
        public static final a f235643d = new a();

        public a() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final Boolean invoke(@NotNull Object obj) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
            return Boolean.valueOf(!((InterfaceC59309x0) obj).mo14271d0());
        }
    }

    /* compiled from: OwnerSnapshotObserver.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: p1.y0$b */
    public static final class b extends Lambda implements Function1<LayoutNode, Unit> {

        /* renamed from: d */
        public static final b f235644d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m185487a(@NotNull LayoutNode layoutNode) {
            if (layoutNode.mo14271d0()) {
                LayoutNode.m14200w1(layoutNode, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            m185487a(layoutNode);
            return Unit.f159932a;
        }
    }

    /* compiled from: OwnerSnapshotObserver.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: p1.y0$c */
    public static final class c extends Lambda implements Function1<LayoutNode, Unit> {

        /* renamed from: d */
        public static final c f235645d = new c();

        public c() {
            super(1);
        }

        /* renamed from: a */
        public final void m185488a(@NotNull LayoutNode layoutNode) {
            if (layoutNode.mo14271d0()) {
                LayoutNode.m14200w1(layoutNode, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            m185488a(layoutNode);
            return Unit.f159932a;
        }
    }

    /* compiled from: OwnerSnapshotObserver.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: p1.y0$d */
    public static final class d extends Lambda implements Function1<LayoutNode, Unit> {

        /* renamed from: d */
        public static final d f235646d = new d();

        public d() {
            super(1);
        }

        /* renamed from: a */
        public final void m185489a(@NotNull LayoutNode layoutNode) {
            if (layoutNode.mo14271d0()) {
                LayoutNode.m14196s1(layoutNode, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            m185489a(layoutNode);
            return Unit.f159932a;
        }
    }

    /* compiled from: OwnerSnapshotObserver.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: p1.y0$e */
    public static final class e extends Lambda implements Function1<LayoutNode, Unit> {

        /* renamed from: d */
        public static final e f235647d = new e();

        public e() {
            super(1);
        }

        /* renamed from: a */
        public final void m185490a(@NotNull LayoutNode layoutNode) {
            if (layoutNode.mo14271d0()) {
                LayoutNode.m14196s1(layoutNode, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            m185490a(layoutNode);
            return Unit.f159932a;
        }
    }

    /* compiled from: OwnerSnapshotObserver.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: p1.y0$f */
    public static final class f extends Lambda implements Function1<LayoutNode, Unit> {

        /* renamed from: d */
        public static final f f235648d = new f();

        public f() {
            super(1);
        }

        /* renamed from: a */
        public final void m185491a(@NotNull LayoutNode layoutNode) {
            if (layoutNode.mo14271d0()) {
                LayoutNode.m14197u1(layoutNode, false, false, false, 7, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            m185491a(layoutNode);
            return Unit.f159932a;
        }
    }

    /* compiled from: OwnerSnapshotObserver.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: p1.y0$g */
    public static final class g extends Lambda implements Function1<LayoutNode, Unit> {

        /* renamed from: d */
        public static final g f235649d = new g();

        public g() {
            super(1);
        }

        /* renamed from: a */
        public final void m185492a(@NotNull LayoutNode layoutNode) {
            if (layoutNode.mo14271d0()) {
                LayoutNode.m14201y1(layoutNode, false, false, false, 7, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            m185492a(layoutNode);
            return Unit.f159932a;
        }
    }

    /* compiled from: OwnerSnapshotObserver.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: p1.y0$h */
    public static final class h extends Lambda implements Function1<LayoutNode, Unit> {

        /* renamed from: d */
        public static final h f235650d = new h();

        public h() {
            super(1);
        }

        /* renamed from: a */
        public final void m185493a(@NotNull LayoutNode layoutNode) {
            if (layoutNode.mo14271d0()) {
                layoutNode.m14229K0();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode) {
            m185493a(layoutNode);
            return Unit.f159932a;
        }
    }

    public C59311y0(@NotNull Function1<? super Function0<Unit>, Unit> function1) {
        this.observer = new C84471z(function1);
    }

    /* renamed from: d */
    public static /* synthetic */ void m185475d(C59311y0 c59311y0, LayoutNode layoutNode, boolean z14, Function0 function0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        c59311y0.m185480c(layoutNode, z14, function0);
    }

    /* renamed from: f */
    public static /* synthetic */ void m185476f(C59311y0 c59311y0, LayoutNode layoutNode, boolean z14, Function0 function0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        c59311y0.m185481e(layoutNode, z14, function0);
    }

    /* renamed from: h */
    public static /* synthetic */ void m185477h(C59311y0 c59311y0, LayoutNode layoutNode, boolean z14, Function0 function0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        c59311y0.m185482g(layoutNode, z14, function0);
    }

    /* renamed from: a */
    public final void m185478a(@NotNull Object target) {
        this.observer.m265936k(target);
    }

    /* renamed from: b */
    public final void m185479b() {
        this.observer.m265937l(a.f235643d);
    }

    /* renamed from: c */
    public final void m185480c(@NotNull LayoutNode node, boolean affectsLookahead, @NotNull Function0<Unit> block) {
        if (!affectsLookahead || node.getLookaheadRoot() == null) {
            m185483i(node, this.onCommitAffectingLayoutModifier, block);
        } else {
            m185483i(node, this.onCommitAffectingLayoutModifierInLookahead, block);
        }
    }

    /* renamed from: e */
    public final void m185481e(@NotNull LayoutNode node, boolean affectsLookahead, @NotNull Function0<Unit> block) {
        if (!affectsLookahead || node.getLookaheadRoot() == null) {
            m185483i(node, this.onCommitAffectingLayout, block);
        } else {
            m185483i(node, this.onCommitAffectingLookahead, block);
        }
    }

    /* renamed from: g */
    public final void m185482g(@NotNull LayoutNode node, boolean affectsLookahead, @NotNull Function0<Unit> block) {
        if (!affectsLookahead || node.getLookaheadRoot() == null) {
            m185483i(node, this.onCommitAffectingMeasure, block);
        } else {
            m185483i(node, this.onCommitAffectingLookaheadMeasure, block);
        }
    }

    /* renamed from: i */
    public final <T extends InterfaceC59309x0> void m185483i(@NotNull T target, @NotNull Function1<? super T, Unit> onChanged, @NotNull Function0<Unit> block) {
        this.observer.m265940o(target, onChanged, block);
    }

    /* renamed from: j */
    public final void m185484j(@NotNull LayoutNode node, @NotNull Function0<Unit> block) {
        m185483i(node, this.onCommitAffectingSemantics, block);
    }

    /* renamed from: k */
    public final void m185485k() {
        this.observer.m265944s();
    }

    /* renamed from: l */
    public final void m185486l() {
        this.observer.m265945t();
        this.observer.m265935j();
    }
}
