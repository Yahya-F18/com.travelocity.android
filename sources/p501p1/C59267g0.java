package p501p1;

import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.node.AbstractC3383i;
import androidx.compose.p019ui.node.AbstractC3386l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42765n;

/* compiled from: LayoutNodeAlignmentLines.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u000e\u001a\u00020\f*\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0014ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0010*\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m122960d2 = {"Lp1/g0;", "Lp1/a;", "Lp1/b;", "alignmentLinesOwner", "<init>", "(Lp1/b;)V", "Landroidx/compose/ui/node/l;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "i", "(Landroidx/compose/ui/node/l;Landroidx/compose/ui/layout/a;)I", "Ld1/g;", "position", "d", "(Landroidx/compose/ui/node/l;J)J", "", "e", "(Landroidx/compose/ui/node/l;)Ljava/util/Map;", "alignmentLinesMap", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.g0 */
/* loaded from: classes.dex */
public final class C59267g0 extends AbstractC59248a {
    public C59267g0(@NotNull InterfaceC59251b interfaceC59251b) {
        super(interfaceC59251b, null);
    }

    @Override // p501p1.AbstractC59248a
    /* renamed from: d */
    public long mo185219d(@NotNull AbstractC3386l abstractC3386l, long j14) {
        AbstractC3383i lookaheadDelegate = abstractC3386l.getLookaheadDelegate();
        Intrinsics.m123812g(lookaheadDelegate);
        long position = lookaheadDelegate.getPosition();
        return C21061g.m61901r(C21062h.m61909a(C42765n.m134810j(position), C42765n.m134811k(position)), j14);
    }

    @Override // p501p1.AbstractC59248a
    @NotNull
    /* renamed from: e */
    public Map<AbstractC3290a, Integer> mo185220e(@NotNull AbstractC3386l abstractC3386l) {
        AbstractC3383i lookaheadDelegate = abstractC3386l.getLookaheadDelegate();
        Intrinsics.m123812g(lookaheadDelegate);
        return lookaheadDelegate.mo14537N1().mo7684v();
    }

    @Override // p501p1.AbstractC59248a
    /* renamed from: i */
    public int mo185224i(@NotNull AbstractC3386l abstractC3386l, @NotNull AbstractC3290a abstractC3290a) {
        AbstractC3383i lookaheadDelegate = abstractC3386l.getLookaheadDelegate();
        Intrinsics.m123812g(lookaheadDelegate);
        return lookaheadDelegate.mo14137Z0(abstractC3290a);
    }
}
