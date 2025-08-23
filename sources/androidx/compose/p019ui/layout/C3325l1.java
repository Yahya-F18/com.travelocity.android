package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p501p1.EnumC59280k1;
import p501p1.InterfaceC59283l1;

/* compiled from: SubcomposeLayout.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J%\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R1\u0010\u001c\u001a\u0019\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\u0015¢\u0006\u0002\b\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR1\u0010\u001f\u001a\u0019\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\t0\u0015¢\u0006\u0002\b\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bRH\u0010$\u001a0\u0012\u0004\u0012\u00020\u0016\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u0015¢\u0006\u0002\b\u0017\u0012\u0004\u0012\u00020\t0\u0015¢\u0006\u0002\b\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b#\u0010\u001bR\u0014\u0010'\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Landroidx/compose/ui/layout/l1;", "", "Landroidx/compose/ui/layout/n1;", "slotReusePolicy", "<init>", "(Landroidx/compose/ui/layout/n1;)V", "()V", "slotId", "Lkotlin/Function0;", "", "content", "Landroidx/compose/ui/layout/l1$a;", "i", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/l1$a;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/layout/n1;", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "b", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "_state", "Lkotlin/Function2;", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/ExtensionFunctionType;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function2;", "g", "()Lkotlin/jvm/functions/Function2;", "setRoot", "Landroidx/compose/runtime/c;", "e", "setCompositionContext", "Landroidx/compose/ui/layout/m1;", "Ll2/b;", "Landroidx/compose/ui/layout/l0;", PhoneLaunchActivity.TAG, "setMeasurePolicy", "h", "()Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "state", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.l1 */
/* loaded from: classes.dex */
public final class C3325l1 {

    /* renamed from: f */
    public static final int f18863f = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3331n1 slotReusePolicy;

    /* renamed from: b, reason: from kotlin metadata */
    public LayoutNodeSubcompositionsState _state;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function2<LayoutNode, C3325l1, Unit> setRoot;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function2<LayoutNode, AbstractC3050c, Unit> setCompositionContext;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<LayoutNode, Function2<? super InterfaceC3328m1, ? super C42753b, ? extends InterfaceC3324l0>, Unit> setMeasurePolicy;

    /* compiled from: SubcomposeLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/runtime/c;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/runtime/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.layout.l1$b */
    public static final class b extends Lambda implements Function2<LayoutNode, AbstractC3050c, Unit> {
        public b() {
            super(2);
        }

        /* renamed from: a */
        public final void m14119a(@NotNull LayoutNode layoutNode, @NotNull AbstractC3050c abstractC3050c) {
            C3325l1.this.m14117h().m13921I(abstractC3050c);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, AbstractC3050c abstractC3050c) {
            m14119a(layoutNode, abstractC3050c);
            return Unit.f159932a;
        }
    }

    /* compiled from: SubcomposeLayout.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00020\u00002\u001d\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\u0002\b\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/m1;", "Ll2/b;", "Landroidx/compose/ui/layout/l0;", "Lkotlin/ExtensionFunctionType;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Lkotlin/jvm/functions/Function2;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.layout.l1$c */
    public static final class c extends Lambda implements Function2<LayoutNode, Function2<? super InterfaceC3328m1, ? super C42753b, ? extends InterfaceC3324l0>, Unit> {
        public c() {
            super(2);
        }

        /* renamed from: a */
        public final void m14120a(@NotNull LayoutNode layoutNode, @NotNull Function2<? super InterfaceC3328m1, ? super C42753b, ? extends InterfaceC3324l0> function2) {
            layoutNode.mo14277g(C3325l1.this.m14117h().m13931u(function2));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, Function2<? super InterfaceC3328m1, ? super C42753b, ? extends InterfaceC3324l0> function2) {
            m14120a(layoutNode, function2);
            return Unit.f159932a;
        }
    }

    /* compiled from: SubcomposeLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/layout/l1;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/layout/l1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.layout.l1$d */
    public static final class d extends Lambda implements Function2<LayoutNode, C3325l1, Unit> {
        public d() {
            super(2);
        }

        /* renamed from: a */
        public final void m14121a(@NotNull LayoutNode layoutNode, @NotNull C3325l1 c3325l1) {
            C3325l1 c3325l12 = C3325l1.this;
            LayoutNodeSubcompositionsState subcompositionsState = layoutNode.getSubcompositionsState();
            if (subcompositionsState == null) {
                subcompositionsState = new LayoutNodeSubcompositionsState(layoutNode, C3325l1.this.slotReusePolicy);
                layoutNode.m14233L1(subcompositionsState);
            }
            c3325l12._state = subcompositionsState;
            C3325l1.this.m14117h().m13915B();
            C3325l1.this.m14117h().m13922J(C3325l1.this.slotReusePolicy);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, C3325l1 c3325l1) {
            m14121a(layoutNode, c3325l1);
            return Unit.f159932a;
        }
    }

    public C3325l1(@NotNull InterfaceC3331n1 interfaceC3331n1) {
        this.slotReusePolicy = interfaceC3331n1;
        this.setRoot = new d();
        this.setCompositionContext = new b();
        this.setMeasurePolicy = new c();
    }

    /* renamed from: d */
    public final void m14113d() {
        m14117h().m13936z();
    }

    @NotNull
    /* renamed from: e */
    public final Function2<LayoutNode, AbstractC3050c, Unit> m14114e() {
        return this.setCompositionContext;
    }

    @NotNull
    /* renamed from: f */
    public final Function2<LayoutNode, Function2<? super InterfaceC3328m1, ? super C42753b, ? extends InterfaceC3324l0>, Unit> m14115f() {
        return this.setMeasurePolicy;
    }

    @NotNull
    /* renamed from: g */
    public final Function2<LayoutNode, C3325l1, Unit> m14116g() {
        return this.setRoot;
    }

    /* renamed from: h */
    public final LayoutNodeSubcompositionsState m14117h() {
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this._state;
        if (layoutNodeSubcompositionsState != null) {
            return layoutNodeSubcompositionsState;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }

    @NotNull
    /* renamed from: i */
    public final a m14118i(Object slotId, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        return m14117h().m13919G(slotId, content);
    }

    public C3325l1() {
        this(C3341s0.f18897a);
    }

    /* compiled from: SubcomposeLayout.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/layout/l1$a;", "", "", "dispose", "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ll2/b;", "constraints", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IJ)V", Element.JSON_PROPERTY_KEY, "Lkotlin/Function1;", "Lp1/l1;", "Lp1/k1;", "block", "b", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "placeablesCount", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.l1$a */
    public interface a {
        /* renamed from: a */
        default int mo13955a() {
            return 0;
        }

        void dispose();

        /* renamed from: b */
        default void mo13956b(Object key, @NotNull Function1<? super InterfaceC59283l1, ? extends EnumC59280k1> block) {
        }

        /* renamed from: c */
        default void mo13957c(int index, long constraints) {
        }
    }
}
