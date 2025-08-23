package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.InterfaceC2169k;
import androidx.compose.p019ui.layout.InterfaceC3304e1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyGridBeyondBoundsModifier.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/g;", "Landroidx/compose/foundation/lazy/layout/k;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "state", "<init>", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "getState", "()Landroidx/compose/foundation/lazy/grid/LazyGridState;", "", "getItemCount", "()I", "itemCount", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "hasVisibleItems", "b", "firstPlacedIndex", "d", "lastPlacedIndex", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.grid.g */
/* loaded from: classes.dex */
public final class C2107g implements InterfaceC2169k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LazyGridState state;

    public C2107g(@NotNull LazyGridState lazyGridState) {
        this.state = lazyGridState;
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
        return this.state.m7788l();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2169k
    /* renamed from: c */
    public boolean mo7847c() {
        return !this.state.m7792p().mo7916h().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2169k
    /* renamed from: d */
    public int mo7848d() {
        return ((InterfaceC2115k) CollectionsKt.m123304G0(this.state.m7792p().mo7916h())).getIndex();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2169k
    public int getItemCount() {
        return this.state.m7792p().getTotalItemsCount();
    }
}
