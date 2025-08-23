package p501p1;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;

/* compiled from: NodeCoordinator.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a0\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0007"}, m122960d2 = {"Lp1/g;", "Lp1/p0;", "type", "stopType", "Landroidx/compose/ui/Modifier$a;", "b", "(Lp1/g;II)Landroidx/compose/ui/Modifier$a;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: p1.o0 */
/* loaded from: classes.dex */
public final class C59291o0 {
    /* renamed from: b */
    public static final Modifier.AbstractC3066a m185385b(InterfaceC59266g interfaceC59266g, int i14, int i15) {
        Modifier.AbstractC3066a child = interfaceC59266g.getNode().getChild();
        if (child == null || (child.getAggregateChildKindSet() & i14) == 0) {
            return null;
        }
        while (child != null) {
            int kindSet = child.getKindSet();
            if ((kindSet & i15) != 0) {
                return null;
            }
            if ((kindSet & i14) != 0) {
                return child;
            }
            child = child.getChild();
        }
        return null;
    }
}
