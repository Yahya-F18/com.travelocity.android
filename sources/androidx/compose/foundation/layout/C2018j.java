package androidx.compose.foundation.layout;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import p501p1.InterfaceC59313z0;

/* compiled from: Box.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u0000*\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/foundation/layout/j;", "Lp1/z0;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/ui/c;", "alignment", "", "matchParentSize", "<init>", "(Landroidx/compose/ui/c;Z)V", "Ll2/d;", "", "parentData", "J1", "(Ll2/d;Ljava/lang/Object;)Landroidx/compose/foundation/layout/j;", "d", "Landroidx/compose/ui/c;", "H1", "()Landroidx/compose/ui/c;", "K1", "(Landroidx/compose/ui/c;)V", "e", "Z", "I1", "()Z", "L1", "(Z)V", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.j */
/* loaded from: classes.dex */
public final class C2018j extends Modifier.AbstractC3066a implements InterfaceC59313z0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3070c alignment;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean matchParentSize;

    public C2018j(@NotNull InterfaceC3070c interfaceC3070c, boolean z14) {
        this.alignment = interfaceC3070c;
        this.matchParentSize = z14;
    }

    @NotNull
    /* renamed from: H1, reason: from getter */
    public final InterfaceC3070c getAlignment() {
        return this.alignment;
    }

    /* renamed from: I1, reason: from getter */
    public final boolean getMatchParentSize() {
        return this.matchParentSize;
    }

    /* renamed from: K1 */
    public final void m7498K1(@NotNull InterfaceC3070c interfaceC3070c) {
        this.alignment = interfaceC3070c;
    }

    /* renamed from: L1 */
    public final void m7499L1(boolean z14) {
        this.matchParentSize = z14;
    }

    @Override // p501p1.InterfaceC59313z0
    @NotNull
    /* renamed from: J1, reason: merged with bridge method [inline-methods] */
    public C2018j modifyParentData(@NotNull InterfaceC42755d interfaceC42755d, Object obj) {
        return this;
    }
}
