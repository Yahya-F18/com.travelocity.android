package androidx.compose.p019ui.node;

import androidx.compose.p019ui.node.InterfaceC3387m;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p461o1.C56809a;
import p500p0.C59138b;
import p501p1.AbstractC59248a;
import p501p1.C59264f0;
import p501p1.C59281l;
import p501p1.C59305v0;
import p501p1.InterfaceC59251b;

/* compiled from: MeasureAndLayoutDelegate.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001:\u00016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u001f\u0010\u0016\u001a\u00020\f2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\f¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\f¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0002¢\u0006\u0004\b'\u0010\u0005J$\u0010(\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010)J$\u0010*\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b*\u0010)J\u0017\u0010+\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b+\u0010\u0005J\u0017\u0010,\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b,\u0010\u0005J\u000f\u0010-\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010\u0019J+\u0010/\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\f2\b\b\u0002\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH\u0002¢\u0006\u0004\b1\u0010\u0019J\u001f\u00102\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b2\u0010\"J\u001f\u00103\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b3\u0010\"J\u001f\u00104\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b4\u0010\"J\u001b\u00105\u001a\u00020\f*\u00020\u00022\u0006\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b5\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00109R\u0016\u0010<\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010;R\u0016\u0010>\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010A\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001c0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010CR$\u0010J\u001a\u00020E2\u0006\u0010F\u001a\u00020E8F@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u0010G\u001a\u0004\bH\u0010IR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020K0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010CR\u001e\u0010N\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b!\u0010MR\u0016\u0010Q\u001a\u0004\u0018\u00010O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010PR\u0011\u0010T\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0011\u0010V\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bU\u0010SR\u0018\u0010Y\u001a\u00020\f*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0018\u0010[\u001a\u00020\f*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010XR\u0018\u0010]\u001a\u00020\f*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010XR\u0018\u0010_\u001a\u00020\f*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010X\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006`"}, m122960d2 = {"Landroidx/compose/ui/node/j;", "", "Landroidx/compose/ui/node/LayoutNode;", "root", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "Ll2/b;", "constraints", "", "I", "(J)V", "layoutNode", "", "forced", "D", "(Landroidx/compose/ui/node/LayoutNode;Z)Z", "G", "C", "F", "E", "Lkotlin/Function0;", "onLayout", "r", "(Lkotlin/jvm/functions/Function0;)Z", "t", "()V", "s", "(Landroidx/compose/ui/node/LayoutNode;J)V", "Landroidx/compose/ui/node/m$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "x", "(Landroidx/compose/ui/node/m$b;)V", "affectsLookahead", "i", "(Landroidx/compose/ui/node/LayoutNode;Z)V", "forceDispatch", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)V", "node", Defaults.ABLY_VERSION_PARAM, "e", "(Landroidx/compose/ui/node/LayoutNode;Ll2/b;)Z", PhoneLaunchActivity.TAG, "A", "h", "b", "relayoutNeeded", "y", "(Landroidx/compose/ui/node/LayoutNode;ZZ)Z", "g", "B", "w", "j", "u", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/node/LayoutNode;", "Lp1/l;", "Lp1/l;", "relayoutNodes", "Z", "duringMeasureLayout", "d", "duringFullMeasureLayoutPass", "Lp1/v0;", "Lp1/v0;", "onPositionedDispatcher", "Lp0/b;", "Lp0/b;", "onLayoutCompletedListeners", "", "<set-?>", "J", "q", "()J", "measureIteration", "Landroidx/compose/ui/node/j$a;", "postponedMeasureRequests", "Ll2/b;", "rootConstraints", "Landroidx/compose/ui/node/g;", "Landroidx/compose/ui/node/g;", "consistencyChecker", "m", "()Z", "hasPendingMeasureOrLayout", "n", "hasPendingOnPositionedCallbacks", "o", "(Landroidx/compose/ui/node/LayoutNode;)Z", "measureAffectsParent", "k", "canAffectParent", "l", "canAffectParentInLookahead", "p", "measureAffectsParentLookahead", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.node.j */
/* loaded from: classes.dex */
public final class C3384j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LayoutNode root;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C59281l relayoutNodes;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean duringMeasureLayout;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean duringFullMeasureLayoutPass;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C59305v0 onPositionedDispatcher;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C59138b<InterfaceC3387m.b> onLayoutCompletedListeners;

    /* renamed from: g, reason: from kotlin metadata */
    public long measureIteration;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C59138b<a> postponedMeasureRequests;

    /* renamed from: i, reason: from kotlin metadata */
    public C42753b rootConstraints;

    /* renamed from: j, reason: from kotlin metadata */
    public final C3381g consistencyChecker;

    /* compiled from: MeasureAndLayoutDelegate.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/node/j$a;", "", "Landroidx/compose/ui/node/LayoutNode;", "node", "", "isLookahead", "isForced", "<init>", "(Landroidx/compose/ui/node/LayoutNode;ZZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/node/LayoutNode;", "()Landroidx/compose/ui/node/LayoutNode;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.j$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final LayoutNode node;

        /* renamed from: b, reason: from kotlin metadata */
        public final boolean isLookahead;

        /* renamed from: c, reason: from kotlin metadata */
        public final boolean isForced;

        public a(@NotNull LayoutNode layoutNode, boolean z14, boolean z15) {
            this.node = layoutNode;
            this.isLookahead = z14;
            this.isForced = z15;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LayoutNode getNode() {
            return this.node;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsForced() {
            return this.isForced;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getIsLookahead() {
            return this.isLookahead;
        }
    }

    /* compiled from: MeasureAndLayoutDelegate.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.j$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19172a;

        static {
            int[] iArr = new int[LayoutNode.EnumC3370d.values().length];
            try {
                iArr[LayoutNode.EnumC3370d.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutNode.EnumC3370d.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LayoutNode.EnumC3370d.LookaheadLayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LayoutNode.EnumC3370d.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LayoutNode.EnumC3370d.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f19172a = iArr;
        }
    }

    public C3384j(@NotNull LayoutNode layoutNode) {
        this.root = layoutNode;
        InterfaceC3387m.Companion companion = InterfaceC3387m.INSTANCE;
        C59281l c59281l = new C59281l(companion.m14716a());
        this.relayoutNodes = c59281l;
        this.onPositionedDispatcher = new C59305v0();
        this.onLayoutCompletedListeners = new C59138b<>(new InterfaceC3387m.b[16], 0);
        this.measureIteration = 1L;
        C59138b<a> c59138b = new C59138b<>(new a[16], 0);
        this.postponedMeasureRequests = c59138b;
        this.consistencyChecker = companion.m14716a() ? new C3381g(layoutNode, c59281l, c59138b.m185072j()) : null;
    }

    /* renamed from: H */
    public static /* synthetic */ boolean m14567H(C3384j c3384j, LayoutNode layoutNode, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return c3384j.m14577G(layoutNode, z14);
    }

    /* renamed from: d */
    public static /* synthetic */ void m14569d(C3384j c3384j, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        c3384j.m14580c(z14);
    }

    /* renamed from: z */
    public static /* synthetic */ boolean m14570z(C3384j c3384j, LayoutNode layoutNode, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        if ((i14 & 4) != 0) {
            z15 = true;
        }
        return c3384j.m14601y(layoutNode, z14, z15);
    }

    /* renamed from: A */
    public final void m14571A(LayoutNode layoutNode) {
        C59138b<LayoutNode> c59138bM14320y0 = layoutNode.m14320y0();
        int iM185079q = c59138bM14320y0.getSize();
        if (iM185079q > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
            int i14 = 0;
            do {
                LayoutNode layoutNode2 = layoutNodeArrM185078p[i14];
                if (m14591o(layoutNode2)) {
                    if (C59264f0.m185258a(layoutNode2)) {
                        m14572B(layoutNode2, true);
                    } else {
                        m14571A(layoutNode2);
                    }
                }
                i14++;
            } while (i14 < iM185079q);
        }
    }

    /* renamed from: B */
    public final void m14572B(LayoutNode layoutNode, boolean affectsLookahead) {
        C42753b c42753b;
        if (layoutNode.getIsDeactivated()) {
            return;
        }
        if (layoutNode == this.root) {
            c42753b = this.rootConstraints;
            Intrinsics.m123812g(c42753b);
        } else {
            c42753b = null;
        }
        if (affectsLookahead) {
            m14581e(layoutNode, c42753b);
        } else {
            m14582f(layoutNode, c42753b);
        }
    }

    /* renamed from: C */
    public final boolean m14573C(@NotNull LayoutNode layoutNode, boolean forced) {
        int i14 = b.f19172a[layoutNode.m14256X().ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                if (i14 != 3) {
                    if (i14 != 4 && i14 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            if ((layoutNode.m14260Z() || layoutNode.m14258Y()) && !forced) {
                C3381g c3381g = this.consistencyChecker;
                if (c3381g != null) {
                    c3381g.m14525a();
                }
                return false;
            }
            layoutNode.m14253V0();
            layoutNode.m14251U0();
            if (layoutNode.getIsDeactivated()) {
                return false;
            }
            LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0();
            if (Intrinsics.m123810e(layoutNode.m14242P0(), Boolean.TRUE) && ((layoutNodeM14301q0 == null || !layoutNodeM14301q0.m14260Z()) && (layoutNodeM14301q0 == null || !layoutNodeM14301q0.m14258Y()))) {
                this.relayoutNodes.m185315c(layoutNode, true);
            } else if (layoutNode.mo13974G() && ((layoutNodeM14301q0 == null || !layoutNodeM14301q0.m14254W()) && (layoutNodeM14301q0 == null || !layoutNodeM14301q0.m14275f0()))) {
                this.relayoutNodes.m185315c(layoutNode, false);
            }
            return !this.duringFullMeasureLayoutPass;
        }
        C3381g c3381g2 = this.consistencyChecker;
        if (c3381g2 != null) {
            c3381g2.m14525a();
        }
        return false;
    }

    /* renamed from: D */
    public final boolean m14574D(@NotNull LayoutNode layoutNode, boolean forced) {
        LayoutNode layoutNodeM14301q0;
        LayoutNode layoutNodeM14301q02;
        if (!(layoutNode.getLookaheadRoot() != null)) {
            C56809a.m177183b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int i14 = b.f19172a[layoutNode.m14256X().ordinal()];
        if (i14 != 1) {
            if (i14 != 2 && i14 != 3 && i14 != 4) {
                if (i14 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (layoutNode.m14260Z() && !forced) {
                    return false;
                }
                layoutNode.m14255W0();
                layoutNode.m14257X0();
                if (layoutNode.getIsDeactivated()) {
                    return false;
                }
                if ((Intrinsics.m123810e(layoutNode.m14242P0(), Boolean.TRUE) || m14588l(layoutNode)) && ((layoutNodeM14301q0 = layoutNode.m14301q0()) == null || !layoutNodeM14301q0.m14260Z())) {
                    this.relayoutNodes.m185315c(layoutNode, true);
                } else if ((layoutNode.mo13974G() || m14587k(layoutNode)) && ((layoutNodeM14301q02 = layoutNode.m14301q0()) == null || !layoutNodeM14301q02.m14275f0())) {
                    this.relayoutNodes.m185315c(layoutNode, false);
                }
                return !this.duringFullMeasureLayoutPass;
            }
            this.postponedMeasureRequests.m185067c(new a(layoutNode, true, forced));
            C3381g c3381g = this.consistencyChecker;
            if (c3381g != null) {
                c3381g.m14525a();
            }
        }
        return false;
    }

    /* renamed from: E */
    public final void m14575E(@NotNull LayoutNode layoutNode) {
        this.onPositionedDispatcher.m185469d(layoutNode);
    }

    /* renamed from: F */
    public final boolean m14576F(@NotNull LayoutNode layoutNode, boolean forced) {
        int i14 = b.f19172a[layoutNode.m14256X().ordinal()];
        if (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4) {
            C3381g c3381g = this.consistencyChecker;
            if (c3381g != null) {
                c3381g.m14525a();
            }
            return false;
        }
        if (i14 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        if (!forced && layoutNode.mo13974G() == layoutNode.m14240O0() && (layoutNode.m14275f0() || layoutNode.m14254W())) {
            C3381g c3381g2 = this.consistencyChecker;
            if (c3381g2 != null) {
                c3381g2.m14525a();
            }
            return false;
        }
        layoutNode.m14251U0();
        if (!layoutNode.getIsDeactivated() && layoutNode.m14240O0()) {
            LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0();
            if ((layoutNodeM14301q0 == null || !layoutNodeM14301q0.m14254W()) && (layoutNodeM14301q0 == null || !layoutNodeM14301q0.m14275f0())) {
                this.relayoutNodes.m185315c(layoutNode, false);
            }
            if (!this.duringFullMeasureLayoutPass) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: G */
    public final boolean m14577G(@NotNull LayoutNode layoutNode, boolean forced) {
        int i14 = b.f19172a[layoutNode.m14256X().ordinal()];
        if (i14 != 1 && i14 != 2) {
            if (i14 != 3 && i14 != 4) {
                if (i14 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (layoutNode.m14275f0() && !forced) {
                    return false;
                }
                layoutNode.m14257X0();
                if (layoutNode.getIsDeactivated()) {
                    return false;
                }
                if (!layoutNode.mo13974G() && !m14587k(layoutNode)) {
                    return false;
                }
                LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0();
                if (layoutNodeM14301q0 == null || !layoutNodeM14301q0.m14275f0()) {
                    this.relayoutNodes.m185315c(layoutNode, false);
                }
                return !this.duringFullMeasureLayoutPass;
            }
            this.postponedMeasureRequests.m185067c(new a(layoutNode, false, forced));
            C3381g c3381g = this.consistencyChecker;
            if (c3381g != null) {
                c3381g.m14525a();
            }
        }
        return false;
    }

    /* renamed from: I */
    public final void m14578I(long constraints) {
        C42753b c42753b = this.rootConstraints;
        if (c42753b == null ? false : C42753b.m134721f(c42753b.getValue(), constraints)) {
            return;
        }
        if (this.duringMeasureLayout) {
            C56809a.m177182a("updateRootConstraints called while measuring");
        }
        this.rootConstraints = C42753b.m134716a(constraints);
        if (this.root.getLookaheadRoot() != null) {
            this.root.m14255W0();
        }
        this.root.m14257X0();
        C59281l c59281l = this.relayoutNodes;
        LayoutNode layoutNode = this.root;
        c59281l.m185315c(layoutNode, layoutNode.getLookaheadRoot() != null);
    }

    /* renamed from: b */
    public final void m14579b() {
        C59138b<InterfaceC3387m.b> c59138b = this.onLayoutCompletedListeners;
        int iM185079q = c59138b.getSize();
        if (iM185079q > 0) {
            InterfaceC3387m.b[] bVarArrM185078p = c59138b.m185078p();
            int i14 = 0;
            do {
                bVarArrM185078p[i14].mo14291l();
                i14++;
            } while (i14 < iM185079q);
        }
        this.onLayoutCompletedListeners.m185073k();
    }

    /* renamed from: c */
    public final void m14580c(boolean forceDispatch) {
        if (forceDispatch) {
            this.onPositionedDispatcher.m185470e(this.root);
        }
        this.onPositionedDispatcher.m185466a();
    }

    /* renamed from: e */
    public final boolean m14581e(LayoutNode layoutNode, C42753b constraints) {
        if (layoutNode.getLookaheadRoot() == null) {
            return false;
        }
        boolean zM14246R0 = constraints != null ? layoutNode.m14246R0(constraints) : LayoutNode.m14189S0(layoutNode, null, 1, null);
        LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0();
        if (zM14246R0 && layoutNodeM14301q0 != null) {
            if (layoutNodeM14301q0.getLookaheadRoot() == null) {
                LayoutNode.m14201y1(layoutNodeM14301q0, false, false, false, 3, null);
                return zM14246R0;
            }
            if (layoutNode.m14284i0() == LayoutNode.EnumC3371e.InMeasureBlock) {
                LayoutNode.m14197u1(layoutNodeM14301q0, false, false, false, 3, null);
                return zM14246R0;
            }
            if (layoutNode.m14284i0() == LayoutNode.EnumC3371e.InLayoutBlock) {
                LayoutNode.m14196s1(layoutNodeM14301q0, false, 1, null);
            }
        }
        return zM14246R0;
    }

    /* renamed from: f */
    public final boolean m14582f(LayoutNode layoutNode, C42753b constraints) {
        boolean zM14295m1 = constraints != null ? layoutNode.m14295m1(constraints) : LayoutNode.m14192n1(layoutNode, null, 1, null);
        LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0();
        if (zM14295m1 && layoutNodeM14301q0 != null) {
            if (layoutNode.m14281h0() == LayoutNode.EnumC3371e.InMeasureBlock) {
                LayoutNode.m14201y1(layoutNodeM14301q0, false, false, false, 3, null);
                return zM14295m1;
            }
            if (layoutNode.m14281h0() == LayoutNode.EnumC3371e.InLayoutBlock) {
                LayoutNode.m14200w1(layoutNodeM14301q0, false, 1, null);
            }
        }
        return zM14295m1;
    }

    /* renamed from: g */
    public final void m14583g() {
        if (this.postponedMeasureRequests.m185082t()) {
            C59138b<a> c59138b = this.postponedMeasureRequests;
            int iM185079q = c59138b.getSize();
            if (iM185079q > 0) {
                a[] aVarArrM185078p = c59138b.m185078p();
                int i14 = 0;
                do {
                    a aVar = aVarArrM185078p[i14];
                    if (aVar.getNode().m14235M0()) {
                        if (aVar.getIsLookahead()) {
                            LayoutNode.m14197u1(aVar.getNode(), aVar.getIsForced(), false, false, 2, null);
                        } else {
                            LayoutNode.m14201y1(aVar.getNode(), aVar.getIsForced(), false, false, 2, null);
                        }
                    }
                    i14++;
                } while (i14 < iM185079q);
            }
            this.postponedMeasureRequests.m185073k();
        }
    }

    /* renamed from: h */
    public final void m14584h(LayoutNode layoutNode) {
        C59138b<LayoutNode> c59138bM14320y0 = layoutNode.m14320y0();
        int iM185079q = c59138bM14320y0.getSize();
        if (iM185079q > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
            int i14 = 0;
            do {
                LayoutNode layoutNode2 = layoutNodeArrM185078p[i14];
                if (Intrinsics.m123810e(layoutNode2.m14242P0(), Boolean.TRUE) && !layoutNode2.getIsDeactivated()) {
                    if (this.relayoutNodes.m185317e(layoutNode2, true)) {
                        layoutNode2.m14249T0();
                    }
                    m14584h(layoutNode2);
                }
                i14++;
            } while (i14 < iM185079q);
        }
    }

    /* renamed from: i */
    public final void m14585i(@NotNull LayoutNode layoutNode, boolean affectsLookahead) {
        if (this.relayoutNodes.m185319g(affectsLookahead)) {
            return;
        }
        if (!this.duringMeasureLayout) {
            C56809a.m177183b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (m14597u(layoutNode, affectsLookahead)) {
            C56809a.m177182a("node not yet measured");
        }
        m14586j(layoutNode, affectsLookahead);
    }

    /* renamed from: j */
    public final void m14586j(LayoutNode layoutNode, boolean affectsLookahead) {
        C59138b<LayoutNode> c59138bM14320y0 = layoutNode.m14320y0();
        int iM185079q = c59138bM14320y0.getSize();
        if (iM185079q > 0) {
            LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
            int i14 = 0;
            do {
                LayoutNode layoutNode2 = layoutNodeArrM185078p[i14];
                if ((!affectsLookahead && m14591o(layoutNode2)) || (affectsLookahead && m14592p(layoutNode2))) {
                    if (C59264f0.m185258a(layoutNode2) && !affectsLookahead) {
                        if (layoutNode2.m14260Z() && this.relayoutNodes.m185317e(layoutNode2, true)) {
                            m14601y(layoutNode2, true, false);
                        } else {
                            m14585i(layoutNode2, true);
                        }
                    }
                    m14599w(layoutNode2, affectsLookahead);
                    if (!m14597u(layoutNode2, affectsLookahead)) {
                        m14586j(layoutNode2, affectsLookahead);
                    }
                }
                i14++;
            } while (i14 < iM185079q);
        }
        m14599w(layoutNode, affectsLookahead);
    }

    /* renamed from: k */
    public final boolean m14587k(LayoutNode layoutNode) {
        return layoutNode.m14275f0() && m14591o(layoutNode);
    }

    /* renamed from: l */
    public final boolean m14588l(LayoutNode layoutNode) {
        return layoutNode.m14260Z() && m14592p(layoutNode);
    }

    /* renamed from: m */
    public final boolean m14589m() {
        return this.relayoutNodes.m185320h();
    }

    /* renamed from: n */
    public final boolean m14590n() {
        return this.onPositionedDispatcher.m185468c();
    }

    /* renamed from: o */
    public final boolean m14591o(LayoutNode layoutNode) {
        return layoutNode.m14281h0() == LayoutNode.EnumC3371e.InMeasureBlock || layoutNode.getLayoutDelegate().m14438r().getAlignmentLines().m185226k();
    }

    /* renamed from: p */
    public final boolean m14592p(LayoutNode layoutNode) {
        InterfaceC59251b interfaceC59251bM14410C;
        AbstractC59248a abstractC59248aMo14482v;
        return layoutNode.m14284i0() == LayoutNode.EnumC3371e.InMeasureBlock || !((interfaceC59251bM14410C = layoutNode.getLayoutDelegate().m14410C()) == null || (abstractC59248aMo14482v = interfaceC59251bM14410C.getAlignmentLines()) == null || !abstractC59248aMo14482v.m185226k());
    }

    /* renamed from: q */
    public final long m14593q() {
        if (!this.duringMeasureLayout) {
            C56809a.m177182a("measureIteration should be only used during the measure/layout pass");
        }
        return this.measureIteration;
    }

    /* renamed from: r */
    public final boolean m14594r(Function0<Unit> onLayout) throws Throwable {
        C3384j c3384j;
        Throwable th4;
        boolean z14;
        LayoutNode layoutNodeM185299e;
        if (!this.root.m14235M0()) {
            C56809a.m177182a("performMeasureAndLayout called with unattached root");
        }
        if (!this.root.mo13974G()) {
            C56809a.m177182a("performMeasureAndLayout called with unplaced root");
        }
        if (this.duringMeasureLayout) {
            C56809a.m177182a("performMeasureAndLayout called during measure layout");
        }
        boolean z15 = false;
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            this.duringFullMeasureLayoutPass = true;
            try {
                if (this.relayoutNodes.m185320h()) {
                    C59281l c59281l = this.relayoutNodes;
                    z14 = false;
                    while (c59281l.m185320h()) {
                        boolean zM185298d = c59281l.lookaheadSet.m185298d();
                        boolean z16 = !zM185298d;
                        if (zM185298d) {
                            layoutNodeM185299e = c59281l.set.m185299e();
                        } else {
                            try {
                                layoutNodeM185299e = c59281l.lookaheadSet.m185299e();
                            } catch (Throwable th5) {
                                th4 = th5;
                                c3384j = this;
                                c3384j.duringMeasureLayout = false;
                                c3384j.duringFullMeasureLayoutPass = false;
                                throw th4;
                            }
                        }
                        LayoutNode layoutNode = layoutNodeM185299e;
                        c3384j = this;
                        try {
                            boolean zM14570z = m14570z(c3384j, layoutNode, z16, false, 4, null);
                            if (layoutNode == c3384j.root && zM14570z) {
                                z14 = true;
                            }
                            this = c3384j;
                        } catch (Throwable th6) {
                            th = th6;
                            th4 = th;
                            c3384j.duringMeasureLayout = false;
                            c3384j.duringFullMeasureLayoutPass = false;
                            throw th4;
                        }
                    }
                    c3384j = this;
                    if (onLayout != null) {
                        onLayout.invoke();
                    }
                } else {
                    c3384j = this;
                    z14 = false;
                }
                c3384j.duringMeasureLayout = false;
                c3384j.duringFullMeasureLayoutPass = false;
                C3381g c3381g = c3384j.consistencyChecker;
                if (c3381g != null) {
                    c3381g.m14525a();
                }
                z15 = z14;
            } catch (Throwable th7) {
                th = th7;
                c3384j = this;
            }
        } else {
            c3384j = this;
        }
        c3384j.m14579b();
        return z15;
    }

    /* renamed from: s */
    public final void m14595s(@NotNull LayoutNode layoutNode, long constraints) {
        if (layoutNode.getIsDeactivated()) {
            return;
        }
        if (Intrinsics.m123810e(layoutNode, this.root)) {
            C56809a.m177182a("measureAndLayout called on root");
        }
        if (!this.root.m14235M0()) {
            C56809a.m177182a("performMeasureAndLayout called with unattached root");
        }
        if (!this.root.mo13974G()) {
            C56809a.m177182a("performMeasureAndLayout called with unplaced root");
        }
        if (this.duringMeasureLayout) {
            C56809a.m177182a("performMeasureAndLayout called during measure layout");
        }
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            this.duringFullMeasureLayoutPass = false;
            try {
                this.relayoutNodes.m185321i(layoutNode);
                if (m14581e(layoutNode, C42753b.m134716a(constraints)) || layoutNode.m14258Y()) {
                    if (Intrinsics.m123810e(layoutNode.m14242P0(), Boolean.TRUE)) {
                        layoutNode.m14249T0();
                    }
                }
                m14584h(layoutNode);
                m14582f(layoutNode, C42753b.m134716a(constraints));
                if (layoutNode.m14254W() && layoutNode.mo13974G()) {
                    layoutNode.m14302q1();
                    this.onPositionedDispatcher.m185469d(layoutNode);
                }
                m14583g();
                this.duringMeasureLayout = false;
                this.duringFullMeasureLayoutPass = false;
                C3381g c3381g = this.consistencyChecker;
                if (c3381g != null) {
                    c3381g.m14525a();
                }
            } catch (Throwable th4) {
                this.duringMeasureLayout = false;
                this.duringFullMeasureLayoutPass = false;
                throw th4;
            }
        }
        m14579b();
    }

    /* renamed from: t */
    public final void m14596t() {
        if (this.relayoutNodes.m185320h()) {
            if (!this.root.m14235M0()) {
                C56809a.m177182a("performMeasureAndLayout called with unattached root");
            }
            if (!this.root.mo13974G()) {
                C56809a.m177182a("performMeasureAndLayout called with unplaced root");
            }
            if (this.duringMeasureLayout) {
                C56809a.m177182a("performMeasureAndLayout called during measure layout");
            }
            if (this.rootConstraints != null) {
                this.duringMeasureLayout = true;
                this.duringFullMeasureLayoutPass = false;
                try {
                    if (!this.relayoutNodes.m185319g(true)) {
                        if (this.root.getLookaheadRoot() != null) {
                            m14572B(this.root, true);
                        } else {
                            m14571A(this.root);
                        }
                    }
                    m14572B(this.root, false);
                    this.duringMeasureLayout = false;
                    this.duringFullMeasureLayoutPass = false;
                    C3381g c3381g = this.consistencyChecker;
                    if (c3381g != null) {
                        c3381g.m14525a();
                    }
                } catch (Throwable th4) {
                    this.duringMeasureLayout = false;
                    this.duringFullMeasureLayoutPass = false;
                    throw th4;
                }
            }
        }
    }

    /* renamed from: u */
    public final boolean m14597u(LayoutNode layoutNode, boolean z14) {
        return z14 ? layoutNode.m14260Z() : layoutNode.m14275f0();
    }

    /* renamed from: v */
    public final void m14598v(@NotNull LayoutNode node) {
        this.relayoutNodes.m185321i(node);
        this.onPositionedDispatcher.m185471f(node);
    }

    /* renamed from: w */
    public final void m14599w(LayoutNode node, boolean affectsLookahead) {
        if (m14597u(node, affectsLookahead) && this.relayoutNodes.m185317e(node, affectsLookahead)) {
            m14601y(node, affectsLookahead, false);
        }
    }

    /* renamed from: x */
    public final void m14600x(@NotNull InterfaceC3387m.b listener) {
        this.onLayoutCompletedListeners.m185067c(listener);
    }

    /* renamed from: y */
    public final boolean m14601y(LayoutNode layoutNode, boolean affectsLookahead, boolean relayoutNeeded) {
        C42753b c42753b;
        boolean zM14581e;
        LayoutNode layoutNodeM14301q0;
        if (layoutNode.getIsDeactivated()) {
            return false;
        }
        if (!layoutNode.mo13974G() && !layoutNode.m14240O0() && !m14587k(layoutNode) && !Intrinsics.m123810e(layoutNode.m14242P0(), Boolean.TRUE) && !m14588l(layoutNode) && !layoutNode.m14202A()) {
            return false;
        }
        if (layoutNode == this.root) {
            c42753b = this.rootConstraints;
            Intrinsics.m123812g(c42753b);
        } else {
            c42753b = null;
        }
        if (affectsLookahead) {
            zM14581e = layoutNode.m14260Z() ? m14581e(layoutNode, c42753b) : false;
            if (relayoutNeeded && ((zM14581e || layoutNode.m14258Y()) && Intrinsics.m123810e(layoutNode.m14242P0(), Boolean.TRUE))) {
                layoutNode.m14249T0();
            }
        } else {
            boolean zM14582f = layoutNode.m14275f0() ? m14582f(layoutNode, c42753b) : false;
            if (relayoutNeeded && layoutNode.m14254W() && (layoutNode == this.root || ((layoutNodeM14301q0 = layoutNode.m14301q0()) != null && layoutNodeM14301q0.mo13974G() && layoutNode.m14240O0()))) {
                if (layoutNode == this.root) {
                    layoutNode.m14290k1(0, 0);
                } else {
                    layoutNode.m14302q1();
                }
                this.onPositionedDispatcher.m185469d(layoutNode);
                C3381g c3381g = this.consistencyChecker;
                if (c3381g != null) {
                    c3381g.m14525a();
                }
            }
            zM14581e = zM14582f;
        }
        m14583g();
        return zM14581e;
    }
}
