package androidx.compose.p019ui.node;

import androidx.compose.runtime.AbstractApplier;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UiApplier.android.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J \u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0014J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/node/UiApplier;", "Landroidx/compose/runtime/AbstractApplier;", "Landroidx/compose/ui/node/LayoutNode;", "root", "(Landroidx/compose/ui/node/LayoutNode;)V", "insertBottomUp", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "instance", "insertTopDown", "move", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "count", "onClear", "onEndChanges", "remove", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class UiApplier extends AbstractApplier<LayoutNode> {
    public static final int $stable = 0;

    public UiApplier(@NotNull LayoutNode layoutNode) {
        super(layoutNode);
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void insertTopDown(int index, @NotNull LayoutNode instance) {
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void move(int from, int to4, int count) {
        getCurrent().m14279g1(from, to4, count);
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public /* bridge */ /* synthetic */ void onBeginChanges() {
        super.onBeginChanges();
    }

    @Override // androidx.compose.runtime.AbstractApplier
    public void onClear() {
        getRoot().m14298o1();
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void onEndChanges() {
        super.onEndChanges();
        InterfaceC3387m owner = getRoot().getOwner();
        if (owner != null) {
            owner.mo14706l();
        }
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void remove(int index, int count) {
        getCurrent().m14300p1(index, count);
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void insertBottomUp(int index, @NotNull LayoutNode instance) {
        getCurrent().m14210D0(index, instance);
    }
}
