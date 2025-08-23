package p659v1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3294b0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.AbstractC3386l;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;
import p396l2.C42769r;
import p500p0.C59138b;
import p501p1.C59269h;
import p501p1.C59271h1;
import p501p1.C59293p0;
import p501p1.InterfaceC59266g;
import p501p1.InterfaceC59268g1;

/* compiled from: SemanticsNode.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\r*\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u00102\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00000\u00152\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00000\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010!\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\r0\u001d¢\u0006\u0002\b\u001fH\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J)\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00000\u00152\b\b\u0002\u0010#\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0004H\u0000¢\u0006\u0004\b$\u0010%J3\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00000\u00152\b\b\u0002\u0010&\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0004H\u0000¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0000H\u0000¢\u0006\u0004\b,\u0010-R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u00104\u001a\u0004\b5\u00106R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u00107\u001a\u0004\b8\u00109R\"\u0010=\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u00101\u001a\u0004\b:\u00103\"\u0004\b;\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010>R\u0017\u0010E\u001a\u00020@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u00103R\u0014\u0010I\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bH\u00103R\u0011\u0010M\u001a\u00020J8F¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0011\u0010Q\u001a\u00020N8F¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0017\u0010U\u001a\u00020R8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0011\u0010W\u001a\u00020N8F¢\u0006\u0006\u001a\u0004\bV\u0010PR\u0017\u0010Z\u001a\u00020X8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bY\u0010TR\u0011\u0010\\\u001a\u00020N8F¢\u0006\u0006\u001a\u0004\b[\u0010PR\u0014\u0010^\u001a\u00020N8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b]\u0010PR\u0014\u0010`\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b_\u00103R\u0011\u0010b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\ba\u00109R\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00000\u00158F¢\u0006\u0006\u001a\u0004\bc\u0010dR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00000\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bf\u0010dR\u0013\u0010i\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\bh\u0010-\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006j"}, m122960d2 = {"Lv1/n;", "", "Landroidx/compose/ui/Modifier$a;", "outerSemanticsNode", "", "mergingEnabled", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Lv1/k;", "unmergedConfig", "<init>", "(Landroidx/compose/ui/Modifier$a;ZLandroidx/compose/ui/node/LayoutNode;Lv1/k;)V", "mergedConfig", "", "B", "(Lv1/k;)V", "", "list", "includeDeactivatedNodes", "d", "(Landroidx/compose/ui/node/LayoutNode;Ljava/util/List;Z)V", "", PhoneLaunchActivity.TAG, "(Ljava/util/List;)Ljava/util/List;", "unmergedChildren", "b", "(Ljava/util/List;)V", "Lv1/i;", "role", "Lkotlin/Function1;", "Lv1/w;", "Lkotlin/ExtensionFunctionType;", "properties", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lv1/i;Lkotlin/jvm/functions/Function1;)Lv1/n;", "includeFakeNodes", "C", "(ZZ)Ljava/util/List;", "includeReplacedSemantics", "l", "(ZZZ)Ljava/util/List;", "Landroidx/compose/ui/node/l;", "e", "()Landroidx/compose/ui/node/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv1/n;", "Landroidx/compose/ui/Modifier$a;", "getOuterSemanticsNode$ui_release", "()Landroidx/compose/ui/Modifier$a;", "Z", "getMergingEnabled", "()Z", "Landroidx/compose/ui/node/LayoutNode;", "q", "()Landroidx/compose/ui/node/LayoutNode;", "Lv1/k;", "w", "()Lv1/k;", "x", "setFake$ui_release", "(Z)V", "isFake", "Lv1/n;", "fakeNodeParent", "", "g", "I", "o", "()I", "id", "y", "isMergingSemanticsOfDescendants", "A", "isUnmergedLeafNode", "Landroidx/compose/ui/layout/b0;", "p", "()Landroidx/compose/ui/layout/b0;", "layoutInfo", "Ld1/i;", Defaults.ABLY_VERSION_PARAM, "()Ld1/i;", "touchBoundsInRoot", "Ll2/r;", "u", "()J", "size", "i", "boundsInRoot", "Ld1/g;", "s", "positionInRoot", "j", "boundsInWindow", "h", "boundsInParent", "z", "isTransparent", "n", "config", "k", "()Ljava/util/List;", "children", "t", "replacedChildren", "r", LocalState.JSON_PROPERTY_PARENT, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v1.n */
/* loaded from: classes.dex */
public final class C77029n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Modifier.AbstractC3066a outerSemanticsNode;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean mergingEnabled;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final LayoutNode layoutNode;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C77026k unmergedConfig;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isFake;

    /* renamed from: f, reason: from kotlin metadata */
    public C77029n fakeNodeParent;

    /* renamed from: g, reason: from kotlin metadata */
    public final int id;

    /* compiled from: SemanticsNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v1.n$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C77024i f312870d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C77024i c77024i) {
            super(1);
            this.f312870d = c77024i;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241654o0(interfaceC77038w, this.f312870d.getValue());
        }
    }

    /* compiled from: SemanticsNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v1.n$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f312871d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.f312871d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241632d0(interfaceC77038w, this.f312871d);
        }
    }

    /* compiled from: SemanticsNode.kt */
    @Metadata(m122959d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"v1/n$c", "Lp1/g1;", "Landroidx/compose/ui/Modifier$a;", "Lv1/w;", "", "applySemantics", "(Lv1/w;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v1.n$c */
    public static final class c extends Modifier.AbstractC3066a implements InterfaceC59268g1 {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC77038w, Unit> f312872d;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super InterfaceC77038w, Unit> function1) {
            this.f312872d = function1;
        }

        @Override // p501p1.InterfaceC59268g1
        public void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
            this.f312872d.invoke(interfaceC77038w);
        }
    }

    /* compiled from: SemanticsNode.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v1.n$d */
    public static final class d extends Lambda implements Function1<LayoutNode, Boolean> {

        /* renamed from: d */
        public static final d f312873d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull LayoutNode layoutNode) {
            C77026k c77026kM14222I = layoutNode.m14222I();
            boolean z14 = false;
            if (c77026kM14222I != null && c77026kM14222I.getIsMergingSemanticsOfDescendants()) {
                z14 = true;
            }
            return Boolean.valueOf(z14);
        }
    }

    /* compiled from: SemanticsNode.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v1.n$e */
    public static final class e extends Lambda implements Function1<LayoutNode, Boolean> {

        /* renamed from: d */
        public static final e f312874d = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull LayoutNode layoutNode) {
            C77026k c77026kM14222I = layoutNode.m14222I();
            boolean z14 = false;
            if (c77026kM14222I != null && c77026kM14222I.getIsMergingSemanticsOfDescendants()) {
                z14 = true;
            }
            return Boolean.valueOf(z14);
        }
    }

    /* compiled from: SemanticsNode.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v1.n$f */
    public static final class f extends Lambda implements Function1<LayoutNode, Boolean> {

        /* renamed from: d */
        public static final f f312875d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull LayoutNode layoutNode) {
            return Boolean.valueOf(layoutNode.getNodes().m185352r(C59293p0.m185387a(8)));
        }
    }

    public C77029n(@NotNull Modifier.AbstractC3066a abstractC3066a, boolean z14, @NotNull LayoutNode layoutNode, @NotNull C77026k c77026k) {
        this.outerSemanticsNode = abstractC3066a;
        this.mergingEnabled = z14;
        this.layoutNode = layoutNode;
        this.unmergedConfig = c77026k;
        this.id = layoutNode.getSemanticsId();
    }

    /* renamed from: D */
    public static /* synthetic */ List m241499D(C77029n c77029n, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        if ((i14 & 2) != 0) {
            z15 = false;
        }
        return c77029n.m241504C(z14, z15);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static /* synthetic */ List m241500g(C77029n c77029n, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = new ArrayList();
        }
        return c77029n.m241510f(list);
    }

    /* renamed from: m */
    public static /* synthetic */ List m241501m(C77029n c77029n, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = !c77029n.mergingEnabled;
        }
        if ((i14 & 2) != 0) {
            z15 = false;
        }
        if ((i14 & 4) != 0) {
            z16 = false;
        }
        return c77029n.m241515l(z14, z15, z16);
    }

    /* renamed from: A */
    public final boolean m241502A() {
        return !this.isFake && m241522t().isEmpty() && C77030o.m241537f(this.layoutNode, d.f312873d) == null;
    }

    /* renamed from: B */
    public final void m241503B(C77026k mergedConfig) {
        if (this.unmergedConfig.getIsClearingSemantics()) {
            return;
        }
        List listM241499D = m241499D(this, false, false, 3, null);
        int size = listM241499D.size();
        for (int i14 = 0; i14 < size; i14++) {
            C77029n c77029n = (C77029n) listM241499D.get(i14);
            if (!c77029n.m241527y()) {
                mergedConfig.m241489v(c77029n.unmergedConfig);
                c77029n.m241503B(mergedConfig);
            }
        }
    }

    @NotNull
    /* renamed from: C */
    public final List<C77029n> m241504C(boolean includeFakeNodes, boolean includeDeactivatedNodes) {
        if (this.isFake) {
            return C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        m241508d(this.layoutNode, arrayList, includeDeactivatedNodes);
        if (includeFakeNodes) {
            m241506b(arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: a */
    public final C77029n m241505a() {
        return new C77029n(this.outerSemanticsNode, true, this.layoutNode, this.unmergedConfig);
    }

    /* renamed from: b */
    public final void m241506b(List<C77029n> unmergedChildren) {
        C77024i c77024iM241539h = C77030o.m241539h(this);
        if (c77024iM241539h != null && this.unmergedConfig.getIsMergingSemanticsOfDescendants() && !unmergedChildren.isEmpty()) {
            unmergedChildren.add(m241507c(c77024iM241539h, new a(c77024iM241539h)));
        }
        C77026k c77026k = this.unmergedConfig;
        C77032q c77032q = C77032q.f312889a;
        if (c77026k.m241481k(c77032q.m241554d()) && !unmergedChildren.isEmpty() && this.unmergedConfig.getIsMergingSemanticsOfDescendants()) {
            List list = (List) C77027l.m241492a(this.unmergedConfig, c77032q.m241554d());
            String str = list != null ? (String) CollectionsKt.firstOrNull(list) : null;
            if (str != null) {
                unmergedChildren.add(0, m241507c(null, new b(str)));
            }
        }
    }

    /* renamed from: c */
    public final C77029n m241507c(C77024i role, Function1<? super InterfaceC77038w, Unit> properties) {
        C77026k c77026k = new C77026k();
        c77026k.m241491y(false);
        c77026k.m241490w(false);
        properties.invoke(c77026k);
        C77029n c77029n = new C77029n(new c(properties), false, new LayoutNode(true, role != null ? C77030o.m241540i(this) : C77030o.m241536e(this)), c77026k);
        c77029n.isFake = true;
        c77029n.fakeNodeParent = this;
        return c77029n;
    }

    /* renamed from: d */
    public final void m241508d(LayoutNode layoutNode, List<C77029n> list, boolean z14) {
        C59138b<LayoutNode> c59138bM14317x0 = layoutNode.m14317x0();
        int size = c59138bM14317x0.getSize();
        if (size > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138bM14317x0.m185078p();
            int i14 = 0;
            do {
                LayoutNode layoutNode2 = layoutNodeArrM185078p[i14];
                if (layoutNode2.m14235M0() && (z14 || !layoutNode2.getIsDeactivated())) {
                    if (layoutNode2.getNodes().m185352r(C59293p0.m185387a(8))) {
                        list.add(C77030o.m241532a(layoutNode2, this.mergingEnabled));
                    } else {
                        m241508d(layoutNode2, list, z14);
                    }
                }
                i14++;
            } while (i14 < size);
        }
    }

    /* renamed from: e */
    public final AbstractC3386l m241509e() {
        if (this.isFake) {
            C77029n c77029nM241520r = m241520r();
            if (c77029nM241520r != null) {
                return c77029nM241520r.m241509e();
            }
            return null;
        }
        InterfaceC59266g interfaceC59266gM241538g = C77030o.m241538g(this.layoutNode);
        if (interfaceC59266gM241538g == null) {
            interfaceC59266gM241538g = this.outerSemanticsNode;
        }
        return C59269h.m185266h(interfaceC59266gM241538g, C59293p0.m185387a(8));
    }

    /* renamed from: f */
    public final List<C77029n> m241510f(List<C77029n> list) {
        List listM241499D = m241499D(this, false, false, 3, null);
        int size = listM241499D.size();
        for (int i14 = 0; i14 < size; i14++) {
            C77029n c77029n = (C77029n) listM241499D.get(i14);
            if (c77029n.m241527y()) {
                list.add(c77029n);
            } else if (!c77029n.unmergedConfig.getIsClearingSemantics()) {
                c77029n.m241510f(list);
            }
        }
        return list;
    }

    @NotNull
    /* renamed from: h */
    public final C21063i m241511h() {
        InterfaceC3348w interfaceC3348wMo14535L1;
        C77029n c77029nM241520r = m241520r();
        if (c77029nM241520r == null) {
            return C21063i.INSTANCE.m61942a();
        }
        AbstractC3386l abstractC3386lM241509e = m241509e();
        if (abstractC3386lM241509e != null) {
            if (!abstractC3386lM241509e.isAttached()) {
                abstractC3386lM241509e = null;
            }
            if (abstractC3386lM241509e != null && (interfaceC3348wMo14535L1 = abstractC3386lM241509e.mo14535L1()) != null) {
                return InterfaceC3348w.m14154O(C59269h.m185266h(c77029nM241520r.outerSemanticsNode, C59293p0.m185387a(8)), interfaceC3348wMo14535L1, false, 2, null);
            }
        }
        return C21063i.INSTANCE.m61942a();
    }

    @NotNull
    /* renamed from: i */
    public final C21063i m241512i() {
        C21063i c21063iM14157b;
        AbstractC3386l abstractC3386lM241509e = m241509e();
        if (abstractC3386lM241509e != null) {
            if (!abstractC3386lM241509e.isAttached()) {
                abstractC3386lM241509e = null;
            }
            if (abstractC3386lM241509e != null && (c21063iM14157b = C3350x.m14157b(abstractC3386lM241509e)) != null) {
                return c21063iM14157b;
            }
        }
        return C21063i.INSTANCE.m61942a();
    }

    @NotNull
    /* renamed from: j */
    public final C21063i m241513j() {
        C21063i c21063iM14158c;
        AbstractC3386l abstractC3386lM241509e = m241509e();
        if (abstractC3386lM241509e != null) {
            if (!abstractC3386lM241509e.isAttached()) {
                abstractC3386lM241509e = null;
            }
            if (abstractC3386lM241509e != null && (c21063iM14158c = C3350x.m14158c(abstractC3386lM241509e)) != null) {
                return c21063iM14158c;
            }
        }
        return C21063i.INSTANCE.m61942a();
    }

    @NotNull
    /* renamed from: k */
    public final List<C77029n> m241514k() {
        return m241501m(this, false, false, false, 7, null);
    }

    @NotNull
    /* renamed from: l */
    public final List<C77029n> m241515l(boolean includeReplacedSemantics, boolean includeFakeNodes, boolean includeDeactivatedNodes) {
        return (includeReplacedSemantics || !this.unmergedConfig.getIsClearingSemantics()) ? m241527y() ? m241500g(this, null, 1, null) : m241504C(includeFakeNodes, includeDeactivatedNodes) : C41063f.m123527n();
    }

    @NotNull
    /* renamed from: n */
    public final C77026k m241516n() {
        if (!m241527y()) {
            return this.unmergedConfig;
        }
        C77026k c77026kM241483o = this.unmergedConfig.m241483o();
        m241503B(c77026kM241483o);
        return c77026kM241483o;
    }

    /* renamed from: o, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: p */
    public final InterfaceC3294b0 m241518p() {
        return this.layoutNode;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final LayoutNode getLayoutNode() {
        return this.layoutNode;
    }

    /* renamed from: r */
    public final C77029n m241520r() {
        C77029n c77029n = this.fakeNodeParent;
        if (c77029n != null) {
            return c77029n;
        }
        LayoutNode layoutNodeM241537f = this.mergingEnabled ? C77030o.m241537f(this.layoutNode, e.f312874d) : null;
        if (layoutNodeM241537f == null) {
            layoutNodeM241537f = C77030o.m241537f(this.layoutNode, f.f312875d);
        }
        if (layoutNodeM241537f == null) {
            return null;
        }
        return C77030o.m241532a(layoutNodeM241537f, this.mergingEnabled);
    }

    /* renamed from: s */
    public final long m241521s() {
        AbstractC3386l abstractC3386lM241509e = m241509e();
        if (abstractC3386lM241509e != null) {
            if (!abstractC3386lM241509e.isAttached()) {
                abstractC3386lM241509e = null;
            }
            if (abstractC3386lM241509e != null) {
                return C3350x.m14161f(abstractC3386lM241509e);
            }
        }
        return C21061g.INSTANCE.m61908c();
    }

    @NotNull
    /* renamed from: t */
    public final List<C77029n> m241522t() {
        return m241501m(this, false, true, false, 4, null);
    }

    /* renamed from: u */
    public final long m241523u() {
        AbstractC3386l abstractC3386lM241509e = m241509e();
        return abstractC3386lM241509e != null ? abstractC3386lM241509e.mo14052b() : C42769r.INSTANCE.m134850a();
    }

    @NotNull
    /* renamed from: v */
    public final C21063i m241524v() {
        InterfaceC59266g interfaceC59266gM241538g;
        if (!this.unmergedConfig.getIsMergingSemanticsOfDescendants() || (interfaceC59266gM241538g = C77030o.m241538g(this.layoutNode)) == null) {
            interfaceC59266gM241538g = this.outerSemanticsNode;
        }
        return C59271h1.m185275c(interfaceC59266gM241538g.getNode(), C59271h1.m185273a(this.unmergedConfig));
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final C77026k getUnmergedConfig() {
        return this.unmergedConfig;
    }

    /* renamed from: x, reason: from getter */
    public final boolean getIsFake() {
        return this.isFake;
    }

    /* renamed from: y */
    public final boolean m241527y() {
        return this.mergingEnabled && this.unmergedConfig.getIsMergingSemanticsOfDescendants();
    }

    /* renamed from: z */
    public final boolean m241528z() {
        AbstractC3386l abstractC3386lM241509e = m241509e();
        if (abstractC3386lM241509e != null) {
            return abstractC3386lM241509e.m14649X2();
        }
        return false;
    }
}
