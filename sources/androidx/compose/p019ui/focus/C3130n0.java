package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;
import p501p1.C59269h;

/* compiled from: OneDimensionalFocusSearch.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u0006\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\tJ\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0007\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/focus/n0;", "Ljava/util/Comparator;", "Landroidx/compose/ui/focus/FocusTargetNode;", "Lkotlin/Comparator;", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/FocusTargetNode;)I", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Lp0/b;", "(Landroidx/compose/ui/node/LayoutNode;)Lp0/b;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.focus.n0 */
/* loaded from: classes.dex */
public final class C3130n0 implements Comparator<FocusTargetNode> {

    /* renamed from: d */
    @NotNull
    public static final C3130n0 f18001d = new C3130n0();

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(@NotNull FocusTargetNode a14, @NotNull FocusTargetNode b14) {
        int i14 = 0;
        if (!C3128m0.m13030g(a14) || !C3128m0.m13030g(b14)) {
            if (C3128m0.m13030g(a14)) {
                return -1;
            }
            return C3128m0.m13030g(b14) ? 1 : 0;
        }
        LayoutNode layoutNodeM185271m = C59269h.m185271m(a14);
        LayoutNode layoutNodeM185271m2 = C59269h.m185271m(b14);
        if (Intrinsics.m123810e(layoutNodeM185271m, layoutNodeM185271m2)) {
            return 0;
        }
        C59138b<LayoutNode> c59138bM13033b = m13033b(layoutNodeM185271m);
        C59138b<LayoutNode> c59138bM13033b2 = m13033b(layoutNodeM185271m2);
        int iMin = Math.min(c59138bM13033b.getSize() - 1, c59138bM13033b2.getSize() - 1);
        if (iMin >= 0) {
            while (Intrinsics.m123810e(c59138bM13033b.m185078p()[i14], c59138bM13033b2.m185078p()[i14])) {
                if (i14 != iMin) {
                    i14++;
                }
            }
            return Intrinsics.m123814i(c59138bM13033b.m185078p()[i14].m14304r0(), c59138bM13033b2.m185078p()[i14].m14304r0());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
    }

    /* renamed from: b */
    public final C59138b<LayoutNode> m13033b(LayoutNode layoutNode) {
        C59138b<LayoutNode> c59138b = new C59138b<>(new LayoutNode[16], 0);
        while (layoutNode != null) {
            c59138b.m185066b(0, layoutNode);
            layoutNode = layoutNode.m14301q0();
        }
        return c59138b;
    }
}
