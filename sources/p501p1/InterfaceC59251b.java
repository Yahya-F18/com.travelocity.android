package p501p1;

import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.node.AbstractC3386l;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: LayoutNodeLayoutDelegate.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00020\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, m122960d2 = {"Lp1/b;", "Landroidx/compose/ui/layout/j0;", "", "D0", "()V", "", "Landroidx/compose/ui/layout/a;", "", "L", "()Ljava/util/Map;", "Lkotlin/Function1;", "block", "c1", "(Lkotlin/jvm/functions/Function1;)V", "requestLayout", "m0", "", "G", "()Z", "isPlaced", "Landroidx/compose/ui/node/l;", "L0", "()Landroidx/compose/ui/node/l;", "innerCoordinator", "Lp1/a;", Defaults.ABLY_VERSION_PARAM, "()Lp1/a;", "alignmentLines", "y0", "()Lp1/b;", "parentAlignmentLinesOwner", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: p1.b */
/* loaded from: classes.dex */
public interface InterfaceC59251b extends InterfaceC3318j0 {
    /* renamed from: D0 */
    void mo14450D0();

    /* renamed from: G */
    boolean getIsPlaced();

    @NotNull
    /* renamed from: L */
    Map<AbstractC3290a, Integer> mo14456L();

    @NotNull
    /* renamed from: L0 */
    AbstractC3386l mo14457L0();

    /* renamed from: c1 */
    void mo14474c1(@NotNull Function1<? super InterfaceC59251b, Unit> block);

    /* renamed from: m0 */
    void mo14481m0();

    void requestLayout();

    @NotNull
    /* renamed from: v */
    AbstractC59248a getAlignmentLines();

    /* renamed from: y0 */
    InterfaceC59251b mo14483y0();
}
