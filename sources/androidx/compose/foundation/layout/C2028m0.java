package androidx.compose.foundation.layout;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import p501p1.InterfaceC59313z0;

/* compiled from: RowColumnImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n*\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/foundation/layout/m0;", "Lp1/z0;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/ui/c$b;", "horizontal", "<init>", "(Landroidx/compose/ui/c$b;)V", "Ll2/d;", "", "parentData", "Landroidx/compose/foundation/layout/m1;", "H1", "(Ll2/d;Ljava/lang/Object;)Landroidx/compose/foundation/layout/m1;", "d", "Landroidx/compose/ui/c$b;", "getHorizontal", "()Landroidx/compose/ui/c$b;", "I1", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.m0 */
/* loaded from: classes.dex */
public final class C2028m0 extends Modifier.AbstractC3066a implements InterfaceC59313z0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3070c.b horizontal;

    public C2028m0(@NotNull InterfaceC3070c.b bVar) {
        this.horizontal = bVar;
    }

    @Override // p501p1.InterfaceC59313z0
    @NotNull
    /* renamed from: H1, reason: merged with bridge method [inline-methods] */
    public RowColumnParentData modifyParentData(@NotNull InterfaceC42755d interfaceC42755d, Object obj) {
        RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
        if (rowColumnParentData == null) {
            rowColumnParentData = new RowColumnParentData(0.0f, false, null, null, 15, null);
        }
        rowColumnParentData.m7525e(AbstractC2050u.INSTANCE.m7617b(this.horizontal));
        return rowColumnParentData;
    }

    /* renamed from: I1 */
    public final void m7520I1(@NotNull InterfaceC3070c.b bVar) {
        this.horizontal = bVar;
    }
}
