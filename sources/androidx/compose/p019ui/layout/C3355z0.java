package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.node.InterfaceC3387m;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;

/* compiled from: Placeable.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/layout/z0;", "Landroidx/compose/ui/layout/c1$a;", "Landroidx/compose/ui/node/m;", "owner", "<init>", "(Landroidx/compose/ui/node/m;)V", "b", "Landroidx/compose/ui/node/m;", "getOwner", "()Landroidx/compose/ui/node/m;", "", PhoneLaunchActivity.TAG, "()I", "parentWidth", "Ll2/t;", "e", "()Ll2/t;", "parentLayoutDirection", "Landroidx/compose/ui/layout/w;", "d", "()Landroidx/compose/ui/layout/w;", "coordinates", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.z0 */
/* loaded from: classes.dex */
public final class C3355z0 extends AbstractC3298c1.a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3387m owner;

    public C3355z0(@NotNull InterfaceC3387m interfaceC3387m) {
        this.owner = interfaceC3387m;
    }

    @Override // androidx.compose.p019ui.layout.AbstractC3298c1.a
    @NotNull
    /* renamed from: d */
    public InterfaceC3348w mo14014d() {
        return this.owner.getRoot().m14297o0();
    }

    @Override // androidx.compose.p019ui.layout.AbstractC3298c1.a
    @NotNull
    /* renamed from: e */
    public EnumC42771t getParentLayoutDirection() {
        return this.owner.getLayoutDirection();
    }

    @Override // androidx.compose.p019ui.layout.AbstractC3298c1.a
    /* renamed from: f */
    public int getParentWidth() {
        return this.owner.getRoot().m14314v0();
    }
}
