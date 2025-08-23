package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.node.AbstractC3383i;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LookaheadLayoutCoordinates.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0003\u001a\u00020\u0000*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, m122960d2 = {"Landroidx/compose/ui/node/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/i;)Landroidx/compose/ui/node/i;", "rootLookaheadDelegate", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.h0 */
/* loaded from: classes.dex */
public final class C3312h0 {
    @NotNull
    /* renamed from: a */
    public static final AbstractC3383i m14065a(@NotNull AbstractC3383i abstractC3383i) {
        LayoutNode layoutNode = abstractC3383i.getLayoutNode();
        while (true) {
            LayoutNode layoutNodeM14301q0 = layoutNode.m14301q0();
            if ((layoutNodeM14301q0 != null ? layoutNodeM14301q0.getLookaheadRoot() : null) == null) {
                AbstractC3383i lookaheadDelegate = layoutNode.m14297o0().getLookaheadDelegate();
                Intrinsics.m123812g(lookaheadDelegate);
                return lookaheadDelegate;
            }
            LayoutNode layoutNodeM14301q02 = layoutNode.m14301q0();
            LayoutNode lookaheadRoot = layoutNodeM14301q02 != null ? layoutNodeM14301q02.getLookaheadRoot() : null;
            Intrinsics.m123812g(lookaheadRoot);
            if (lookaheadRoot.getIsVirtualLookaheadRoot()) {
                layoutNode = layoutNode.m14301q0();
                Intrinsics.m123812g(layoutNode);
            } else {
                LayoutNode layoutNodeM14301q03 = layoutNode.m14301q0();
                Intrinsics.m123812g(layoutNodeM14301q03);
                layoutNode = layoutNodeM14301q03.getLookaheadRoot();
                Intrinsics.m123812g(layoutNode);
            }
        }
    }
}
