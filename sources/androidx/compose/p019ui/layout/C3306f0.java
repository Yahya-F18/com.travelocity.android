package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.node.AbstractC3382h;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;

/* compiled from: Placeable.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/layout/f0;", "Landroidx/compose/ui/layout/c1$a;", "Landroidx/compose/ui/node/h;", "within", "<init>", "(Landroidx/compose/ui/node/h;)V", "b", "Landroidx/compose/ui/node/h;", "", PhoneLaunchActivity.TAG, "()I", "parentWidth", "Ll2/t;", "e", "()Ll2/t;", "parentLayoutDirection", "Landroidx/compose/ui/layout/w;", "d", "()Landroidx/compose/ui/layout/w;", "coordinates", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.f0 */
/* loaded from: classes.dex */
public final class C3306f0 extends AbstractC3298c1.a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3382h within;

    public C3306f0(@NotNull AbstractC3382h abstractC3382h) {
        this.within = abstractC3382h;
    }

    @Override // androidx.compose.p019ui.layout.AbstractC3298c1.a
    /* renamed from: d */
    public InterfaceC3348w mo14014d() {
        InterfaceC3348w interfaceC3348wMo14535L1 = this.within.getIsPlacingForAlignment() ? null : this.within.mo14535L1();
        if (interfaceC3348wMo14535L1 == null) {
            this.within.getLayoutNode().getLayoutDelegate().m14426S();
        }
        return interfaceC3348wMo14535L1;
    }

    @Override // androidx.compose.p019ui.layout.AbstractC3298c1.a
    @NotNull
    /* renamed from: e */
    public EnumC42771t getParentLayoutDirection() {
        return this.within.getLayoutDirection();
    }

    @Override // androidx.compose.p019ui.layout.AbstractC3298c1.a
    /* renamed from: f */
    public int getParentWidth() {
        return this.within.mo13993o1();
    }
}
