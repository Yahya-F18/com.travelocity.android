package androidx.compose.p019ui.node;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3189k;
import androidx.compose.p019ui.graphics.C3191k1;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3311h;
import androidx.compose.p019ui.layout.InterfaceC3302e;
import androidx.compose.p019ui.layout.InterfaceC3310g1;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p257g1.C28691c;
import p396l2.C42753b;
import p501p1.C59261e0;
import p501p1.C59293p0;
import p501p1.C59310y;
import p501p1.InterfaceC59308x;

/* compiled from: LayoutModifierNodeCoordinator.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 S2\u00020\u0001:\u0002TUB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001a\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J*\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0014ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J=\u0010%\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0019\u0010$\u001a\u0015\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\b\u0018\u00010!¢\u0006\u0002\b#H\u0014ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J!\u0010.\u001a\u00020\b2\u0006\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b.\u0010/R*\u00107\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00048\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u0010>\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R.\u0010G\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010?8\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0011\u0010R\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\bP\u0010Q\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006V"}, m122960d2 = {"Landroidx/compose/ui/node/e;", "Landroidx/compose/ui/node/l;", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Lp1/x;", "measureNode", "<init>", "(Landroidx/compose/ui/node/LayoutNode;Lp1/x;)V", "", "J3", "()V", "w2", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/c1;", "Y0", "(J)Landroidx/compose/ui/layout/c1;", "", OTUXParamsKeys.OT_UX_HEIGHT, "R0", "(I)I", "W0", OTUXParamsKeys.OT_UX_WIDTH, "I0", "o0", "Ll2/n;", "position", "", "zIndex", "Lg1/c;", "layer", "x1", "(JFLg1/c;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "z1", "(JFLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "G1", "(Landroidx/compose/ui/layout/a;)I", "Landroidx/compose/ui/graphics/d0;", "canvas", "graphicsLayer", "g3", "(Landroidx/compose/ui/graphics/d0;Lg1/c;)V", "value", "W", "Lp1/x;", "G3", "()Lp1/x;", "K3", "(Lp1/x;)V", "layoutModifierNode", "X", "Ll2/b;", "H3", "()Ll2/b;", "L3", "(Ll2/b;)V", "lookaheadConstraints", "Landroidx/compose/ui/node/i;", "<set-?>", "Y", "Landroidx/compose/ui/node/i;", "G2", "()Landroidx/compose/ui/node/i;", "M3", "(Landroidx/compose/ui/node/i;)V", "lookaheadDelegate", "Landroidx/compose/ui/layout/h;", "Z", "Landroidx/compose/ui/layout/h;", "approachMeasureScope", "Landroidx/compose/ui/Modifier$a;", "K2", "()Landroidx/compose/ui/Modifier$a;", "tail", "I3", "()Landroidx/compose/ui/node/l;", "wrappedNonNull", "u0", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.node.e */
/* loaded from: classes.dex */
public final class C3379e extends AbstractC3386l {

    /* renamed from: v0 */
    @NotNull
    public static final InterfaceC3187j1 f19026v0;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public InterfaceC59308x layoutModifierNode;

    /* renamed from: X, reason: from kotlin metadata */
    public C42753b lookaheadConstraints;

    /* renamed from: Y, reason: from kotlin metadata */
    public AbstractC3383i lookaheadDelegate;

    /* renamed from: Z, reason: from kotlin metadata */
    public C3311h approachMeasureScope;

    /* compiled from: LayoutModifierNodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/node/e$b;", "Landroidx/compose/ui/node/i;", "<init>", "(Landroidx/compose/ui/node/e;)V", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/c1;", "Y0", "(J)Landroidx/compose/ui/layout/c1;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "G1", "(Landroidx/compose/ui/layout/a;)I", OTUXParamsKeys.OT_UX_HEIGHT, "R0", "(I)I", "W0", OTUXParamsKeys.OT_UX_WIDTH, "I0", "o0", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.node.e$b */
    public final class b extends AbstractC3383i {
        public b() {
            super(C3379e.this);
        }

        @Override // androidx.compose.p019ui.node.AbstractC3382h
        /* renamed from: G1 */
        public int mo14375G1(@NotNull AbstractC3290a alignmentLine) {
            int iM185474b = C59310y.m185474b(this, alignmentLine);
            m14557f2().put(alignmentLine, Integer.valueOf(iM185474b));
            return iM185474b;
        }

        @Override // androidx.compose.p019ui.node.AbstractC3383i, androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: I0 */
        public int mo14132I0(int width) {
            InterfaceC59308x layoutModifierNode = C3379e.this.getLayoutModifierNode();
            AbstractC3383i lookaheadDelegate = C3379e.this.m14388I3().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            return layoutModifierNode.minIntrinsicHeight(this, lookaheadDelegate, width);
        }

        @Override // androidx.compose.p019ui.node.AbstractC3383i, androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: R0 */
        public int mo14133R0(int height) {
            InterfaceC59308x layoutModifierNode = C3379e.this.getLayoutModifierNode();
            AbstractC3383i lookaheadDelegate = C3379e.this.m14388I3().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            return layoutModifierNode.minIntrinsicWidth(this, lookaheadDelegate, height);
        }

        @Override // androidx.compose.p019ui.node.AbstractC3383i, androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: W0 */
        public int mo14134W0(int height) {
            InterfaceC59308x layoutModifierNode = C3379e.this.getLayoutModifierNode();
            AbstractC3383i lookaheadDelegate = C3379e.this.m14388I3().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            return layoutModifierNode.maxIntrinsicWidth(this, lookaheadDelegate, height);
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3318j0
        @NotNull
        /* renamed from: Y0 */
        public AbstractC3298c1 mo14089Y0(long constraints) {
            C3379e c3379e = C3379e.this;
            m13989E1(constraints);
            c3379e.m14390L3(C42753b.m134716a(constraints));
            InterfaceC59308x layoutModifierNode = c3379e.getLayoutModifierNode();
            AbstractC3383i lookaheadDelegate = c3379e.m14388I3().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            m14566p2(layoutModifierNode.mo279706measure3p2s80s(this, lookaheadDelegate, constraints));
            return this;
        }

        @Override // androidx.compose.p019ui.node.AbstractC3383i, androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: o0 */
        public int mo14136o0(int width) {
            InterfaceC59308x layoutModifierNode = C3379e.this.getLayoutModifierNode();
            AbstractC3383i lookaheadDelegate = C3379e.this.m14388I3().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            return layoutModifierNode.maxIntrinsicHeight(this, lookaheadDelegate, width);
        }
    }

    /* compiled from: LayoutModifierNodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R'\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0013¢\u0006\u0002\b\u00158VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"androidx/compose/ui/node/e$c", "Landroidx/compose/ui/layout/l0;", "", "x", "()V", "", "b", "I", "getWidth", "()I", OTUXParamsKeys.OT_UX_WIDTH, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "w", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.e$c */
    public static final class c implements InterfaceC3324l0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC3324l0 f19032a;

        /* renamed from: b, reason: from kotlin metadata */
        public final int width;

        /* renamed from: c, reason: from kotlin metadata */
        public final int height;

        public c(InterfaceC3324l0 interfaceC3324l0, C3379e c3379e) {
            this.f19032a = interfaceC3324l0;
            AbstractC3383i lookaheadDelegate = c3379e.getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            this.width = lookaheadDelegate.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            AbstractC3383i lookaheadDelegate2 = c3379e.getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate2);
            this.height = lookaheadDelegate2.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        public int getHeight() {
            return this.height;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        public int getWidth() {
            return this.width;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        @NotNull
        /* renamed from: v */
        public Map<AbstractC3290a, Integer> mo7684v() {
            return this.f19032a.mo7684v();
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: w */
        public Function1<InterfaceC3310g1, Unit> mo7685w() {
            return this.f19032a.mo7685w();
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: x */
        public void mo7686x() {
            this.f19032a.mo7686x();
        }
    }

    static {
        InterfaceC3187j1 interfaceC3187j1M13418a = C3189k.m13418a();
        interfaceC3187j1M13418a.mo13406s(Color.INSTANCE.m13132b());
        interfaceC3187j1M13418a.mo13413z(1.0f);
        interfaceC3187j1M13418a.mo13412y(C3191k1.INSTANCE.m13451b());
        f19026v0 = interfaceC3187j1M13418a;
    }

    public C3379e(@NotNull LayoutNode layoutNode, @NotNull InterfaceC59308x interfaceC59308x) {
        super(layoutNode);
        this.layoutModifierNode = interfaceC59308x;
        C3311h c3311h = null;
        this.lookaheadDelegate = layoutNode.getLookaheadRoot() != null ? new b() : null;
        if ((interfaceC59308x.getNode().getKindSet() & C59293p0.m185387a(512)) != 0) {
            Intrinsics.m123813h(interfaceC59308x, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
            c3311h = new C3311h(this, (InterfaceC3302e) interfaceC59308x);
        }
        this.approachMeasureScope = c3311h;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* renamed from: J3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void m14385J3() {
        /*
            r7 = this;
            boolean r0 = r7.getIsShallowPlacing()
            if (r0 == 0) goto L7
            return
        L7:
            r7.m14656e3()
            androidx.compose.ui.layout.h r0 = r7.approachMeasureScope
            r1 = 0
            if (r0 == 0) goto L73
            androidx.compose.ui.layout.e r2 = r0.getApproachNode()
            androidx.compose.ui.layout.c1$a r3 = r7.getPlacementScope()
            androidx.compose.ui.node.i r4 = r7.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.m123812g(r4)
            androidx.compose.ui.layout.g0 r4 = r4.getLookaheadLayoutCoordinates()
            boolean r2 = r2.mo14034F1(r3, r4)
            if (r2 != 0) goto L6b
            boolean r0 = r0.getApproachMeasureRequired()
            if (r0 != 0) goto L6b
            long r2 = r7.mo14052b()
            androidx.compose.ui.node.i r0 = r7.getLookaheadDelegate()
            r4 = 0
            if (r0 == 0) goto L42
            long r5 = r0.m14561j2()
            l2.r r0 = p396l2.C42769r.m134841b(r5)
            goto L43
        L42:
            r0 = r4
        L43:
            boolean r0 = p396l2.C42769r.m134843d(r2, r0)
            if (r0 == 0) goto L6b
            androidx.compose.ui.node.l r0 = r7.m14388I3()
            long r2 = r0.mo14052b()
            androidx.compose.ui.node.l r0 = r7.m14388I3()
            androidx.compose.ui.node.i r0 = r0.getLookaheadDelegate()
            if (r0 == 0) goto L63
            long r4 = r0.m14561j2()
            l2.r r4 = p396l2.C42769r.m134841b(r4)
        L63:
            boolean r0 = p396l2.C42769r.m134843d(r2, r4)
            if (r0 == 0) goto L6b
            r0 = 1
            goto L6c
        L6b:
            r0 = r1
        L6c:
            androidx.compose.ui.node.l r2 = r7.m14388I3()
            r2.m14663n3(r0)
        L73:
            androidx.compose.ui.layout.l0 r0 = r7.mo14537N1()
            r0.mo7686x()
            androidx.compose.ui.node.l r7 = r7.m14388I3()
            r7.m14663n3(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.node.C3379e.m14385J3():void");
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    /* renamed from: G1 */
    public int mo14375G1(@NotNull AbstractC3290a alignmentLine) {
        AbstractC3383i lookaheadDelegate = getLookaheadDelegate();
        return lookaheadDelegate != null ? lookaheadDelegate.m14556e2(alignmentLine) : C59310y.m185474b(this, alignmentLine);
    }

    @Override // androidx.compose.p019ui.node.AbstractC3386l
    /* renamed from: G2, reason: from getter */
    public AbstractC3383i getLookaheadDelegate() {
        return this.lookaheadDelegate;
    }

    @NotNull
    /* renamed from: G3, reason: from getter */
    public final InterfaceC59308x getLayoutModifierNode() {
        return this.layoutModifierNode;
    }

    /* renamed from: H3, reason: from getter */
    public final C42753b getLookaheadConstraints() {
        return this.lookaheadConstraints;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: I0 */
    public int mo14132I0(int width) {
        C3311h c3311h = this.approachMeasureScope;
        return c3311h != null ? c3311h.getApproachNode().m14038p0(c3311h, m14388I3(), width) : this.layoutModifierNode.minIntrinsicHeight(this, m14388I3(), width);
    }

    @NotNull
    /* renamed from: I3 */
    public final AbstractC3386l m14388I3() {
        AbstractC3386l wrapped = getWrapped();
        Intrinsics.m123812g(wrapped);
        return wrapped;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3386l
    @NotNull
    /* renamed from: K2 */
    public Modifier.AbstractC3066a mo14379K2() {
        return this.layoutModifierNode.getNode();
    }

    /* renamed from: K3 */
    public final void m14389K3(@NotNull InterfaceC59308x interfaceC59308x) {
        if (!Intrinsics.m123810e(interfaceC59308x, this.layoutModifierNode)) {
            Modifier.AbstractC3066a node = interfaceC59308x.getNode();
            if ((node.getKindSet() & C59293p0.m185387a(512)) != 0) {
                Intrinsics.m123813h(interfaceC59308x, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
                InterfaceC3302e interfaceC3302e = (InterfaceC3302e) interfaceC59308x;
                C3311h c3311h = this.approachMeasureScope;
                if (c3311h != null) {
                    c3311h.m14061M(interfaceC3302e);
                } else {
                    c3311h = new C3311h(this, interfaceC3302e);
                }
                this.approachMeasureScope = c3311h;
            } else {
                this.approachMeasureScope = null;
            }
        }
        this.layoutModifierNode = interfaceC59308x;
    }

    /* renamed from: L3 */
    public final void m14390L3(C42753b c42753b) {
        this.lookaheadConstraints = c42753b;
    }

    /* renamed from: M3 */
    public void m14391M3(AbstractC3383i abstractC3383i) {
        this.lookaheadDelegate = abstractC3383i;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: R0 */
    public int mo14133R0(int height) {
        C3311h c3311h = this.approachMeasureScope;
        return c3311h != null ? c3311h.getApproachNode().m14035W0(c3311h, m14388I3(), height) : this.layoutModifierNode.minIntrinsicWidth(this, m14388I3(), height);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: W0 */
    public int mo14134W0(int height) {
        C3311h c3311h = this.approachMeasureScope;
        return c3311h != null ? c3311h.getApproachNode().m14036i0(c3311h, m14388I3(), height) : this.layoutModifierNode.maxIntrinsicWidth(this, m14388I3(), height);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    @Override // androidx.compose.p019ui.layout.InterfaceC3318j0
    @org.jetbrains.annotations.NotNull
    /* renamed from: Y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.p019ui.layout.AbstractC3298c1 mo14089Y0(long r7) {
        /*
            r6 = this;
            boolean r0 = r6.getForceMeasureWithLookaheadConstraints()
            if (r0 == 0) goto L17
            l2.b r7 = r6.lookaheadConstraints
            if (r7 == 0) goto Lf
            long r7 = r7.getValue()
            goto L17
        Lf:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Lookahead constraints cannot be null in approach pass."
            r6.<init>(r7)
            throw r6
        L17:
            androidx.compose.p019ui.node.AbstractC3386l.m14623n2(r6, r7)
            androidx.compose.ui.layout.h r0 = m14384F3(r6)
            if (r0 == 0) goto Lb2
            androidx.compose.ui.layout.e r1 = r0.getApproachNode()
            long r2 = r0.m14059G()
            boolean r2 = r1.mo6407Z0(r2)
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L3d
            l2.b r2 = r6.getLookaheadConstraints()
            boolean r2 = p396l2.C42753b.m134720e(r7, r2)
            if (r2 != 0) goto L3b
            goto L3d
        L3b:
            r2 = r4
            goto L3e
        L3d:
            r2 = r3
        L3e:
            r0.m14060L(r2)
            boolean r2 = r0.getApproachMeasureRequired()
            if (r2 != 0) goto L4e
            androidx.compose.ui.node.l r2 = r6.m14388I3()
            r2.m14662m3(r3)
        L4e:
            androidx.compose.ui.node.l r2 = r6.m14388I3()
            androidx.compose.ui.layout.l0 r7 = r1.mo6399O(r0, r2, r7)
            androidx.compose.ui.node.l r8 = r6.m14388I3()
            r8.m14662m3(r4)
            int r8 = r7.getWidth()
            androidx.compose.ui.node.i r1 = r6.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.m123812g(r1)
            int r1 = r1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()
            if (r8 != r1) goto L80
            int r8 = r7.getHeight()
            androidx.compose.ui.node.i r1 = r6.getLookaheadDelegate()
            kotlin.jvm.internal.Intrinsics.m123812g(r1)
            int r1 = r1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()
            if (r8 != r1) goto L80
            goto L81
        L80:
            r3 = r4
        L81:
            boolean r8 = r0.getApproachMeasureRequired()
            if (r8 != 0) goto Lbe
            androidx.compose.ui.node.l r8 = r6.m14388I3()
            long r0 = r8.mo14052b()
            androidx.compose.ui.node.l r8 = r6.m14388I3()
            androidx.compose.ui.node.i r8 = r8.getLookaheadDelegate()
            if (r8 == 0) goto La2
            long r4 = r8.m14561j2()
            l2.r r8 = p396l2.C42769r.m134841b(r4)
            goto La3
        La2:
            r8 = 0
        La3:
            boolean r8 = p396l2.C42769r.m134843d(r0, r8)
            if (r8 == 0) goto Lbe
            if (r3 != 0) goto Lbe
            androidx.compose.ui.node.e$c r8 = new androidx.compose.ui.node.e$c
            r8.<init>(r7, r6)
            r7 = r8
            goto Lbe
        Lb2:
            p1.x r0 = r6.getLayoutModifierNode()
            androidx.compose.ui.node.l r1 = r6.m14388I3()
            androidx.compose.ui.layout.l0 r7 = r0.mo279706measure3p2s80s(r6, r1, r7)
        Lbe:
            r6.m14664o3(r7)
            r6.m14655d3()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.node.C3379e.mo14089Y0(long):androidx.compose.ui.layout.c1");
    }

    @Override // androidx.compose.p019ui.node.AbstractC3386l
    /* renamed from: g3 */
    public void mo14381g3(@NotNull InterfaceC3162d0 canvas, C28691c graphicsLayer) {
        m14388I3().m14673t2(canvas, graphicsLayer);
        if (C59261e0.m185254b(getLayoutNode()).getShowLayoutBounds()) {
            m14675u2(canvas, f19026v0);
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: o0 */
    public int mo14136o0(int width) {
        C3311h c3311h = this.approachMeasureScope;
        return c3311h != null ? c3311h.getApproachNode().m14037k0(c3311h, m14388I3(), width) : this.layoutModifierNode.maxIntrinsicHeight(this, m14388I3(), width);
    }

    @Override // androidx.compose.p019ui.node.AbstractC3386l
    /* renamed from: w2 */
    public void mo14382w2() {
        if (getLookaheadDelegate() == null) {
            m14391M3(new b());
        }
    }

    @Override // androidx.compose.p019ui.node.AbstractC3386l, androidx.compose.p019ui.layout.AbstractC3298c1
    /* renamed from: x1 */
    public void mo13998x1(long position, float zIndex, @NotNull C28691c layer) {
        super.mo13998x1(position, zIndex, layer);
        m14385J3();
    }

    @Override // androidx.compose.p019ui.node.AbstractC3386l, androidx.compose.p019ui.layout.AbstractC3298c1
    /* renamed from: z1 */
    public void mo13999z1(long position, float zIndex, Function1<? super InterfaceC3247z0, Unit> layerBlock) {
        super.mo13999z1(position, zIndex, layerBlock);
        m14385J3();
    }
}
