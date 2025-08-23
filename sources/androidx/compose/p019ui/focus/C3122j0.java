package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.node.AbstractC3386l;
import androidx.compose.p019ui.node.InterfaceC3387m;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p501p1.C59269h;

/* compiled from: FocusTargetNode.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u001a\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/k0;", "d", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/k0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "b", "focusTransactionManager", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.focus.j0 */
/* loaded from: classes.dex */
public final class C3122j0 {
    /* renamed from: b */
    public static final C3124k0 m12983b(FocusTargetNode focusTargetNode) {
        LayoutNode layoutNode;
        InterfaceC3387m owner;
        InterfaceC3133p focusOwner;
        AbstractC3386l coordinator = focusTargetNode.getNode().getCoordinator();
        if (coordinator == null || (layoutNode = coordinator.getLayoutNode()) == null || (owner = layoutNode.getOwner()) == null || (focusOwner = owner.getFocusOwner()) == null) {
            return null;
        }
        return focusOwner.getFocusTransactionManager();
    }

    /* renamed from: c */
    public static final void m12984c(@NotNull FocusTargetNode focusTargetNode) {
        C59269h.m185272n(focusTargetNode).getFocusOwner().mo12895j(focusTargetNode);
    }

    @NotNull
    /* renamed from: d */
    public static final C3124k0 m12985d(@NotNull FocusTargetNode focusTargetNode) {
        return C59269h.m185272n(focusTargetNode).getFocusOwner().getFocusTransactionManager();
    }
}
