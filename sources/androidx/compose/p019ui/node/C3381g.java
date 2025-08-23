package androidx.compose.p019ui.node;

import androidx.compose.p019ui.node.C3384j;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p501p1.C59281l;

/* compiled from: LayoutTreeConsistencyChecker.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u000f*\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/ui/node/g;", "", "Landroidx/compose/ui/node/LayoutNode;", "root", "Lp1/l;", "relayoutNodes", "", "Landroidx/compose/ui/node/j$a;", "postponedMeasureRequests", "<init>", "(Landroidx/compose/ui/node/LayoutNode;Lp1/l;Ljava/util/List;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "node", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)Z", "b", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/String;", "d", "()Ljava/lang/String;", "Landroidx/compose/ui/node/LayoutNode;", "Lp1/l;", "Ljava/util/List;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.node.g */
/* loaded from: classes.dex */
public final class C3381g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LayoutNode root;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C59281l relayoutNodes;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<C3384j.a> postponedMeasureRequests;

    public C3381g(@NotNull LayoutNode layoutNode, @NotNull C59281l c59281l, @NotNull List<C3384j.a> list) {
        this.root = layoutNode;
        this.relayoutNodes = c59281l;
        this.postponedMeasureRequests = list;
    }

    /* renamed from: e */
    public static final void m14524e(C3381g c3381g, StringBuilder sb4, LayoutNode layoutNode, int i14) {
        String strM14529f = c3381g.m14529f(layoutNode);
        if (strM14529f.length() > 0) {
            for (int i15 = 0; i15 < i14; i15++) {
                sb4.append(TypeaheadConstants.TWO_DOT_VALUE);
            }
            sb4.append(strM14529f);
            Intrinsics.checkNotNullExpressionValue(sb4, "append(value)");
            sb4.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb4, "append('\\n')");
            i14++;
        }
        List<LayoutNode> listM14215F = layoutNode.m14215F();
        int size = listM14215F.size();
        for (int i16 = 0; i16 < size; i16++) {
            m14524e(c3381g, sb4, listM14215F.get(i16), i14);
        }
    }

    /* renamed from: a */
    public final void m14525a() {
        if (m14527c(this.root)) {
            return;
        }
        System.out.println((Object) m14528d());
        throw new IllegalStateException("Inconsistency found!");
    }

    /* renamed from: b */
    public final boolean m14526b(LayoutNode layoutNode) {
        C3384j.a aVar;
        LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0();
        C3384j.a aVar2 = null;
        LayoutNode.EnumC3370d enumC3370dM14256X = layoutNodeM14301q0 != null ? layoutNodeM14301q0.m14256X() : null;
        if (layoutNode.mo13974G() || (layoutNode.m14304r0() != Integer.MAX_VALUE && layoutNodeM14301q0 != null && layoutNodeM14301q0.mo13974G())) {
            if (layoutNode.m14275f0()) {
                List<C3384j.a> list = this.postponedMeasureRequests;
                int size = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size) {
                        aVar = null;
                        break;
                    }
                    aVar = list.get(i14);
                    C3384j.a aVar3 = aVar;
                    if (Intrinsics.m123810e(aVar3.getNode(), layoutNode) && !aVar3.getIsLookahead()) {
                        break;
                    }
                    i14++;
                }
                if (aVar != null) {
                    return true;
                }
            }
            if (layoutNode.m14275f0()) {
                return this.relayoutNodes.m185316d(layoutNode) || layoutNode.m14256X() == LayoutNode.EnumC3370d.LookaheadMeasuring || (layoutNodeM14301q0 != null && layoutNodeM14301q0.m14275f0()) || ((layoutNodeM14301q0 != null && layoutNodeM14301q0.m14260Z()) || enumC3370dM14256X == LayoutNode.EnumC3370d.Measuring);
            }
            if (layoutNode.m14254W()) {
                return this.relayoutNodes.m185316d(layoutNode) || layoutNodeM14301q0 == null || layoutNodeM14301q0.m14275f0() || layoutNodeM14301q0.m14254W() || enumC3370dM14256X == LayoutNode.EnumC3370d.Measuring || enumC3370dM14256X == LayoutNode.EnumC3370d.LayingOut;
            }
        }
        if (Intrinsics.m123810e(layoutNode.m14242P0(), Boolean.TRUE)) {
            if (layoutNode.m14260Z()) {
                List<C3384j.a> list2 = this.postponedMeasureRequests;
                int size2 = list2.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size2) {
                        break;
                    }
                    C3384j.a aVar4 = list2.get(i15);
                    C3384j.a aVar5 = aVar4;
                    if (Intrinsics.m123810e(aVar5.getNode(), layoutNode) && aVar5.getIsLookahead()) {
                        aVar2 = aVar4;
                        break;
                    }
                    i15++;
                }
                if (aVar2 != null) {
                    return true;
                }
            }
            if (layoutNode.m14260Z()) {
                return this.relayoutNodes.m185317e(layoutNode, true) || (layoutNodeM14301q0 != null && layoutNodeM14301q0.m14260Z()) || enumC3370dM14256X == LayoutNode.EnumC3370d.LookaheadMeasuring || (layoutNodeM14301q0 != null && layoutNodeM14301q0.m14275f0() && Intrinsics.m123810e(layoutNode.getLookaheadRoot(), layoutNode));
            }
            if (layoutNode.m14258Y() && !this.relayoutNodes.m185317e(layoutNode, true) && layoutNodeM14301q0 != null && !layoutNodeM14301q0.m14260Z() && !layoutNodeM14301q0.m14258Y() && enumC3370dM14256X != LayoutNode.EnumC3370d.LookaheadMeasuring && enumC3370dM14256X != LayoutNode.EnumC3370d.LookaheadLayingOut && (!layoutNodeM14301q0.m14254W() || !Intrinsics.m123810e(layoutNode.getLookaheadRoot(), layoutNode))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public final boolean m14527c(LayoutNode node) {
        if (!m14526b(node)) {
            return false;
        }
        List<LayoutNode> listM14215F = node.m14215F();
        int size = listM14215F.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (!m14527c(listM14215F.get(i14))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public final String m14528d() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Tree state:");
        Intrinsics.checkNotNullExpressionValue(sb4, "append(value)");
        sb4.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb4, "append('\\n')");
        m14524e(this, sb4, this.root, 0);
        return sb4.toString();
    }

    /* renamed from: f */
    public final String m14529f(LayoutNode node) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(node);
        StringBuilder sb5 = new StringBuilder();
        sb5.append('[');
        sb5.append(node.m14256X());
        sb5.append(']');
        sb4.append(sb5.toString());
        if (!node.mo13974G()) {
            sb4.append("[!isPlaced]");
        }
        sb4.append("[measuredByParent=" + node.m14281h0() + ']');
        if (!m14526b(node)) {
            sb4.append("[INCONSISTENT]");
        }
        return sb4.toString();
    }
}
