package p501p1;

import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.C3336q;
import androidx.compose.p019ui.node.AbstractC3382h;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42765n;
import p461o1.C56809a;

/* compiled from: LayoutModifierNodeCoordinator.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "b", "(Landroidx/compose/ui/node/h;Landroidx/compose/ui/layout/a;)I", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.y */
/* loaded from: classes.dex */
public final class C59310y {
    /* renamed from: b */
    public static final int m185474b(AbstractC3382h abstractC3382h, AbstractC3290a abstractC3290a) {
        AbstractC3382h abstractC3382hMo14534K1 = abstractC3382h.mo14534K1();
        if (!(abstractC3382hMo14534K1 != null)) {
            C56809a.m177183b("Child of " + abstractC3382h + " cannot be null when calculating alignment line");
        }
        if (abstractC3382h.mo14537N1().mo7684v().containsKey(abstractC3290a)) {
            Integer num = abstractC3382h.mo14537N1().mo7684v().get(abstractC3290a);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iMo14137Z0 = abstractC3382hMo14534K1.mo14137Z0(abstractC3290a);
        if (iMo14137Z0 == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        abstractC3382hMo14534K1.m14550a2(true);
        abstractC3382h.m14549Z1(true);
        abstractC3382h.mo14548Y1();
        abstractC3382hMo14534K1.m14550a2(false);
        abstractC3382h.m14549Z1(false);
        return iMo14137Z0 + (abstractC3290a instanceof C3336q ? C42765n.m134811k(abstractC3382hMo14534K1.getPosition()) : C42765n.m134810j(abstractC3382hMo14534K1.getPosition()));
    }
}
