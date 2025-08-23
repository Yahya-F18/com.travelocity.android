package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import p501p1.InterfaceC59313z0;

/* compiled from: FlowLayout.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n*\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/foundation/layout/x;", "Lp1/z0;", "Landroidx/compose/ui/Modifier$a;", "", "fraction", "<init>", "(F)V", "Ll2/d;", "", "parentData", "Landroidx/compose/foundation/layout/m1;", "I1", "(Ll2/d;Ljava/lang/Object;)Landroidx/compose/foundation/layout/m1;", "d", "F", "H1", "()F", "J1", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.x */
/* loaded from: classes.dex */
public final class C2059x extends Modifier.AbstractC3066a implements InterfaceC59313z0 {

    /* renamed from: d, reason: from kotlin metadata */
    public float fraction;

    public C2059x(float f14) {
        this.fraction = f14;
    }

    /* renamed from: H1, reason: from getter */
    public final float getFraction() {
        return this.fraction;
    }

    @Override // p501p1.InterfaceC59313z0
    @NotNull
    /* renamed from: I1, reason: merged with bridge method [inline-methods] */
    public RowColumnParentData modifyParentData(@NotNull InterfaceC42755d interfaceC42755d, Object obj) {
        RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
        if (rowColumnParentData == null) {
            rowColumnParentData = new RowColumnParentData(0.0f, false, null, null, 15, null);
        }
        FlowLayoutData flowLayoutData = rowColumnParentData.getFlowLayoutData();
        if (flowLayoutData == null) {
            flowLayoutData = new FlowLayoutData(this.fraction);
        }
        rowColumnParentData.m7527g(flowLayoutData);
        FlowLayoutData flowLayoutData2 = rowColumnParentData.getFlowLayoutData();
        Intrinsics.m123812g(flowLayoutData2);
        flowLayoutData2.m7296b(this.fraction);
        return rowColumnParentData;
    }

    /* renamed from: J1 */
    public final void m7631J1(float f14) {
        this.fraction = f14;
    }
}
