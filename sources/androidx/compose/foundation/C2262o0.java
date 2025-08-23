package androidx.compose.foundation;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p501p1.AbstractC59275j;
import p501p1.InterfaceC59266g;

/* compiled from: Indication.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/foundation/o0;", "Lp1/j;", "Lp1/g;", "indicationNode", "<init>", "(Lp1/g;)V", "", "H1", "d", "Lp1/g;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.o0 */
/* loaded from: classes.dex */
public final class C2262o0 extends AbstractC59275j {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC59266g indicationNode;

    public C2262o0(@NotNull InterfaceC59266g interfaceC59266g) {
        this.indicationNode = interfaceC59266g;
        delegate(interfaceC59266g);
    }

    /* renamed from: H1 */
    public final void m8490H1(@NotNull InterfaceC59266g indicationNode) {
        undelegate(this.indicationNode);
        this.indicationNode = indicationNode;
        delegate(indicationNode);
    }
}
