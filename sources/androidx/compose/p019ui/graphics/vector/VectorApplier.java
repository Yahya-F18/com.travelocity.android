package androidx.compose.p019ui.graphics.vector;

import androidx.compose.runtime.AbstractApplier;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: VectorCompose.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/ui/graphics/vector/VectorApplier;", "Landroidx/compose/runtime/AbstractApplier;", "Landroidx/compose/ui/graphics/vector/c;", "root", "<init>", "(Landroidx/compose/ui/graphics/vector/c;)V", "Landroidx/compose/ui/graphics/vector/a;", "asGroup", "(Landroidx/compose/ui/graphics/vector/c;)Landroidx/compose/ui/graphics/vector/a;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "instance", "", "insertTopDown", "(ILandroidx/compose/ui/graphics/vector/c;)V", "insertBottomUp", "count", "remove", "(II)V", "onClear", "()V", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "move", "(III)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class VectorApplier extends AbstractApplier<AbstractC3236c> {
    public static final int $stable = 0;

    public VectorApplier(@NotNull AbstractC3236c abstractC3236c) {
        super(abstractC3236c);
    }

    private final C3234a asGroup(AbstractC3236c abstractC3236c) {
        if (abstractC3236c instanceof C3234a) {
            return (C3234a) abstractC3236c;
        }
        throw new IllegalStateException("Cannot only insert VNode into Group");
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void insertTopDown(int index, @NotNull AbstractC3236c instance) {
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void move(int from, int to4, int count) {
        asGroup(getCurrent()).m13656o(from, to4, count);
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public /* bridge */ /* synthetic */ void onBeginChanges() {
        super.onBeginChanges();
    }

    @Override // androidx.compose.runtime.AbstractApplier
    public void onClear() {
        C3234a c3234aAsGroup = asGroup(getRoot());
        c3234aAsGroup.m13657p(0, c3234aAsGroup.m13647f());
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public /* bridge */ /* synthetic */ void onEndChanges() {
        super.onEndChanges();
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void remove(int index, int count) {
        asGroup(getCurrent()).m13657p(index, count);
    }

    @Override // androidx.compose.runtime.AbstractApplier, kotlin.InterfaceC53427e
    public void insertBottomUp(int index, @NotNull AbstractC3236c instance) {
        asGroup(getCurrent()).m13650i(index, instance);
    }
}
