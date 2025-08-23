package p501p1;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LayoutNodeDrawScope.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lp1/g;", "Landroidx/compose/ui/Modifier$a;", "b", "(Lp1/g;)Landroidx/compose/ui/Modifier$a;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.d0 */
/* loaded from: classes.dex */
public final class C59258d0 {
    /* renamed from: b */
    public static final Modifier.AbstractC3066a m185251b(InterfaceC59266g interfaceC59266g) {
        int iM185387a = C59293p0.m185387a(4);
        int iM185387a2 = C59293p0.m185387a(2);
        Modifier.AbstractC3066a child = interfaceC59266g.getNode().getChild();
        if (child == null || (child.getAggregateChildKindSet() & iM185387a) == 0) {
            return null;
        }
        while (child != null && (child.getKindSet() & iM185387a2) == 0) {
            if ((child.getKindSet() & iM185387a) != 0) {
                return child;
            }
            child = child.getChild();
        }
        return null;
    }
}
