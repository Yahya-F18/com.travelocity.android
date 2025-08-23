package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.InterfaceC2169k;
import androidx.compose.p019ui.layout.InterfaceC3304e1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyListBeyondBoundsModifier.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/foundation/lazy/h;", "Landroidx/compose/foundation/lazy/layout/k;", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "", "beyondBoundsItemCount", "<init>", "(Landroidx/compose/foundation/lazy/LazyListState;I)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Landroidx/compose/foundation/lazy/LazyListState;", "getState", "()Landroidx/compose/foundation/lazy/LazyListState;", "b", "I", "getBeyondBoundsItemCount", "()I", "getItemCount", "itemCount", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "hasVisibleItems", "firstPlacedIndex", "d", "lastPlacedIndex", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.h */
/* loaded from: classes.dex */
public final class C2131h implements InterfaceC2169k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LazyListState state;

    /* renamed from: b, reason: from kotlin metadata */
    public final int beyondBoundsItemCount;

    public C2131h(@NotNull LazyListState lazyListState, int i14) {
        this.state = lazyListState;
        this.beyondBoundsItemCount = i14;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2169k
    /* renamed from: a */
    public void mo7845a() {
        InterfaceC3304e1 remeasurement = this.state.getRemeasurement();
        if (remeasurement != null) {
            remeasurement.mo14042f();
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2169k
    /* renamed from: b */
    public int mo7846b() {
        return Math.max(0, this.state.m7712n() - this.beyondBoundsItemCount);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2169k
    /* renamed from: c */
    public boolean mo7847c() {
        return !this.state.m7718t().mo7673h().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2169k
    /* renamed from: d */
    public int mo7848d() {
        return Math.min(getItemCount() - 1, ((InterfaceC2135l) CollectionsKt.m123304G0(this.state.m7718t().mo7673h())).getIndex() + this.beyondBoundsItemCount);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2169k
    public int getItemCount() {
        return this.state.m7718t().getTotalItemsCount();
    }
}
