package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import p501p1.InterfaceC59313z0;

/* compiled from: RowColumnImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f*\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/foundation/layout/x0;", "Lp1/z0;", "Landroidx/compose/ui/Modifier$a;", "", TextElement.JSON_PROPERTY_WEIGHT, "", "fill", "<init>", "(FZ)V", "Ll2/d;", "", "parentData", "Landroidx/compose/foundation/layout/m1;", "H1", "(Ll2/d;Ljava/lang/Object;)Landroidx/compose/foundation/layout/m1;", "d", "F", "getWeight", "()F", "J1", "(F)V", "e", "Z", "getFill", "()Z", "I1", "(Z)V", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.x0 */
/* loaded from: classes.dex */
public final class C2060x0 extends Modifier.AbstractC3066a implements InterfaceC59313z0 {

    /* renamed from: d, reason: from kotlin metadata */
    public float weight;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean fill;

    public C2060x0(float f14, boolean z14) {
        this.weight = f14;
        this.fill = z14;
    }

    @Override // p501p1.InterfaceC59313z0
    @NotNull
    /* renamed from: H1, reason: merged with bridge method [inline-methods] */
    public RowColumnParentData modifyParentData(@NotNull InterfaceC42755d interfaceC42755d, Object obj) {
        RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
        if (rowColumnParentData == null) {
            rowColumnParentData = new RowColumnParentData(0.0f, false, null, null, 15, null);
        }
        rowColumnParentData.m7528h(this.weight);
        rowColumnParentData.m7526f(this.fill);
        return rowColumnParentData;
    }

    /* renamed from: I1 */
    public final void m7633I1(boolean z14) {
        this.fill = z14;
    }

    /* renamed from: J1 */
    public final void m7634J1(float f14) {
        this.weight = f14;
    }
}
