package androidx.compose.p019ui.node;

import androidx.compose.p019ui.graphics.C3189k;
import androidx.compose.p019ui.graphics.C3191k1;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.node.AbstractC3386l;
import androidx.compose.p019ui.node.C3380f;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p257g1.C28691c;
import p500p0.C59138b;
import p501p1.C59261e0;
import p501p1.C59277j1;
import p501p1.C59296r;

/* compiled from: InnerNodeCoordinator.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 I2\u00020\u0001:\u0002JKB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0011J*\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0014ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010\"\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0019\u0010!\u001a\u0015\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001e¢\u0006\u0002\b H\u0014ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J!\u0010+\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b+\u0010,J:\u00106\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u000203H\u0016ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u0010\bR \u0010?\u001a\u0002098\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b:\u0010;\u0012\u0004\b>\u0010\b\u001a\u0004\b<\u0010=R.\u0010H\u001a\u0004\u0018\u00010@2\b\u0010A\u001a\u0004\u0018\u00010@8\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006L"}, m122960d2 = {"Landroidx/compose/ui/node/d;", "Landroidx/compose/ui/node/l;", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "", "w2", "()V", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/c1;", "Y0", "(J)Landroidx/compose/ui/layout/c1;", "", OTUXParamsKeys.OT_UX_HEIGHT, "R0", "(I)I", OTUXParamsKeys.OT_UX_WIDTH, "I0", "W0", "o0", "Ll2/n;", "position", "", "zIndex", "Lg1/c;", "layer", "x1", "(JFLg1/c;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "z1", "(JFLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "G1", "(Landroidx/compose/ui/layout/a;)I", "Landroidx/compose/ui/graphics/d0;", "canvas", "graphicsLayer", "g3", "(Landroidx/compose/ui/graphics/d0;Lg1/c;)V", "Landroidx/compose/ui/node/l$f;", "hitTestSource", "Ld1/g;", "pointerPosition", "Lp1/r;", "hitTestResult", "", "isTouchEvent", "isInLayer", "U2", "(Landroidx/compose/ui/node/l$f;JLp1/r;ZZ)V", "G3", "Lp1/j1;", "W", "Lp1/j1;", "F3", "()Lp1/j1;", "getTail$annotations", "tail", "Landroidx/compose/ui/node/i;", "<set-?>", "X", "Landroidx/compose/ui/node/i;", "G2", "()Landroidx/compose/ui/node/i;", "H3", "(Landroidx/compose/ui/node/i;)V", "lookaheadDelegate", "Y", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.node.d */
/* loaded from: classes.dex */
public final class C3378d extends AbstractC3386l {

    /* renamed from: Z */
    @NotNull
    public static final InterfaceC3187j1 f19021Z;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public final C59277j1 tail;

    /* renamed from: X, reason: from kotlin metadata */
    public AbstractC3383i lookaheadDelegate;

    /* compiled from: InnerNodeCoordinator.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/node/d$b;", "Landroidx/compose/ui/node/i;", "<init>", "(Landroidx/compose/ui/node/d;)V", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/c1;", "Y0", "(J)Landroidx/compose/ui/layout/c1;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "G1", "(Landroidx/compose/ui/layout/a;)I", "", "k2", "()V", OTUXParamsKeys.OT_UX_HEIGHT, "R0", "(I)I", OTUXParamsKeys.OT_UX_WIDTH, "I0", "W0", "o0", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.node.d$b */
    public final class b extends AbstractC3383i {
        public b() {
            super(C3378d.this);
        }

        @Override // androidx.compose.p019ui.node.AbstractC3382h
        /* renamed from: G1 */
        public int mo14375G1(@NotNull AbstractC3290a alignmentLine) {
            Integer num = m14555d2().mo14456L().get(alignmentLine);
            int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
            m14557f2().put(alignmentLine, Integer.valueOf(iIntValue));
            return iIntValue;
        }

        @Override // androidx.compose.p019ui.node.AbstractC3383i, androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: I0 */
        public int mo14132I0(int width) {
            return getLayoutNode().m14274e1(width);
        }

        @Override // androidx.compose.p019ui.node.AbstractC3383i, androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: R0 */
        public int mo14133R0(int height) {
            return getLayoutNode().m14276f1(height);
        }

        @Override // androidx.compose.p019ui.node.AbstractC3383i, androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: W0 */
        public int mo14134W0(int height) {
            return getLayoutNode().m14266b1(height);
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3318j0
        @NotNull
        /* renamed from: Y0 */
        public AbstractC3298c1 mo14089Y0(long constraints) {
            m13989E1(constraints);
            C59138b<LayoutNode> c59138bM14320y0 = getLayoutNode().m14320y0();
            int size = c59138bM14320y0.getSize();
            if (size > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                int i14 = 0;
                do {
                    C3380f.a aVarM14263a0 = layoutNodeArrM185078p[i14].m14263a0();
                    Intrinsics.m123812g(aVarM14263a0);
                    aVarM14263a0.m14475c2(LayoutNode.EnumC3371e.NotUsed);
                    i14++;
                } while (i14 < size);
            }
            m14566p2(getLayoutNode().getMeasurePolicy().mo6306c(this, getLayoutNode().m14209D(), constraints));
            return this;
        }

        @Override // androidx.compose.p019ui.node.AbstractC3383i
        /* renamed from: k2 */
        public void mo14383k2() {
            C3380f.a aVarM14263a0 = getLayoutNode().m14263a0();
            Intrinsics.m123812g(aVarM14263a0);
            aVarM14263a0.m14470X1();
        }

        @Override // androidx.compose.p019ui.node.AbstractC3383i, androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: o0 */
        public int mo14136o0(int width) {
            return getLayoutNode().m14264a1(width);
        }
    }

    static {
        InterfaceC3187j1 interfaceC3187j1M13418a = C3189k.m13418a();
        interfaceC3187j1M13418a.mo13406s(Color.INSTANCE.m13136f());
        interfaceC3187j1M13418a.mo13413z(1.0f);
        interfaceC3187j1M13418a.mo13412y(C3191k1.INSTANCE.m13451b());
        f19021Z = interfaceC3187j1M13418a;
    }

    public C3378d(@NotNull LayoutNode layoutNode) {
        super(layoutNode);
        this.tail = new C59277j1();
        mo14379K2().updateCoordinator$ui_release(this);
        this.lookaheadDelegate = layoutNode.getLookaheadRoot() != null ? new b() : null;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3386l
    @NotNull
    /* renamed from: F3, reason: from getter and merged with bridge method [inline-methods] */
    public C59277j1 mo14379K2() {
        return this.tail;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    /* renamed from: G1 */
    public int mo14375G1(@NotNull AbstractC3290a alignmentLine) {
        AbstractC3383i lookaheadDelegate = getLookaheadDelegate();
        if (lookaheadDelegate != null) {
            return lookaheadDelegate.mo14375G1(alignmentLine);
        }
        Integer num = m14629B2().mo14456L().get(alignmentLine);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3386l
    /* renamed from: G2, reason: from getter */
    public AbstractC3383i getLookaheadDelegate() {
        return this.lookaheadDelegate;
    }

    /* renamed from: G3 */
    public final void m14377G3() {
        if (getIsShallowPlacing()) {
            return;
        }
        m14656e3();
        getLayoutNode().m14273e0().m14512d2();
    }

    /* renamed from: H3 */
    public void m14378H3(AbstractC3383i abstractC3383i) {
        this.lookaheadDelegate = abstractC3383i;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: I0 */
    public int mo14132I0(int width) {
        return getLayoutNode().m14269c1(width);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: R0 */
    public int mo14133R0(int height) {
        return getLayoutNode().m14272d1(height);
    }

    @Override // androidx.compose.p019ui.node.AbstractC3386l
    /* renamed from: U2 */
    public void mo14380U2(@NotNull AbstractC3386l.f hitTestSource, long pointerPosition, @NotNull C59296r hitTestResult, boolean isTouchEvent, boolean isInLayer) {
        AbstractC3386l.f fVar;
        boolean z14 = false;
        if (hitTestSource.mo14687d(getLayoutNode())) {
            if (m14634E3(pointerPosition)) {
                z14 = true;
            } else if (isTouchEvent) {
                float fM14671s2 = m14671s2(pointerPosition, m14636H2());
                if (!Float.isInfinite(fM14671s2) && !Float.isNaN(fM14671s2)) {
                    isInLayer = false;
                    z14 = true;
                }
            }
        }
        if (z14) {
            int i14 = hitTestResult.hitDepth;
            C59138b<LayoutNode> c59138bM14317x0 = getLayoutNode().m14317x0();
            int size = c59138bM14317x0.getSize();
            if (size > 0) {
                int i15 = size - 1;
                LayoutNode[] layoutNodeArrM185078p = c59138bM14317x0.m185078p();
                while (true) {
                    LayoutNode layoutNode = layoutNodeArrM185078p[i15];
                    if (layoutNode.mo13974G()) {
                        fVar = hitTestSource;
                        fVar.mo14686c(layoutNode, pointerPosition, hitTestResult, isTouchEvent, isInLayer);
                        if (hitTestResult.m185414v()) {
                            if (!hitTestResult.getShouldSharePointerInputWithSibling()) {
                                break;
                            } else {
                                hitTestResult.m185407b();
                            }
                        }
                    } else {
                        fVar = hitTestSource;
                    }
                    i15--;
                    if (i15 < 0) {
                        break;
                    } else {
                        hitTestSource = fVar;
                    }
                }
            }
            hitTestResult.hitDepth = i14;
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: W0 */
    public int mo14134W0(int height) {
        return getLayoutNode().m14261Z0(height);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3318j0
    @NotNull
    /* renamed from: Y0 */
    public AbstractC3298c1 mo14089Y0(long constraints) {
        if (getForceMeasureWithLookaheadConstraints()) {
            AbstractC3383i lookaheadDelegate = getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            constraints = lookaheadDelegate.m14558g2();
        }
        m13989E1(constraints);
        C59138b<LayoutNode> c59138bM14320y0 = getLayoutNode().m14320y0();
        int size = c59138bM14320y0.getSize();
        if (size > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
            int i14 = 0;
            do {
                layoutNodeArrM185078p[i14].m14273e0().m14517j2(LayoutNode.EnumC3371e.NotUsed);
                i14++;
            } while (i14 < size);
        }
        m14664o3(getLayoutNode().getMeasurePolicy().mo6306c(this, getLayoutNode().m14212E(), constraints));
        m14655d3();
        return this;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3386l
    /* renamed from: g3 */
    public void mo14381g3(@NotNull InterfaceC3162d0 canvas, C28691c graphicsLayer) {
        InterfaceC3387m interfaceC3387mM185254b = C59261e0.m185254b(getLayoutNode());
        C59138b<LayoutNode> c59138bM14317x0 = getLayoutNode().m14317x0();
        int size = c59138bM14317x0.getSize();
        if (size > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138bM14317x0.m185078p();
            int i14 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArrM185078p[i14];
                if (layoutNode.mo13974G()) {
                    layoutNode.m14321z(canvas, graphicsLayer);
                }
                i14++;
            } while (i14 < size);
        }
        if (interfaceC3387mM185254b.getShowLayoutBounds()) {
            m14675u2(canvas, f19021Z);
        }
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: o0 */
    public int mo14136o0(int width) {
        return getLayoutNode().m14259Y0(width);
    }

    @Override // androidx.compose.p019ui.node.AbstractC3386l
    /* renamed from: w2 */
    public void mo14382w2() {
        if (getLookaheadDelegate() == null) {
            m14378H3(new b());
        }
    }

    @Override // androidx.compose.p019ui.node.AbstractC3386l, androidx.compose.p019ui.layout.AbstractC3298c1
    /* renamed from: x1 */
    public void mo13998x1(long position, float zIndex, @NotNull C28691c layer) {
        super.mo13998x1(position, zIndex, layer);
        m14377G3();
    }

    @Override // androidx.compose.p019ui.node.AbstractC3386l, androidx.compose.p019ui.layout.AbstractC3298c1
    /* renamed from: z1 */
    public void mo13999z1(long position, float zIndex, Function1<? super InterfaceC3247z0, Unit> layerBlock) {
        super.mo13999z1(position, zIndex, layerBlock);
        m14377G3();
    }
}
