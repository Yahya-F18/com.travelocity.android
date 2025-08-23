package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.InterfaceC2169k;
import androidx.compose.p019ui.layout.InterfaceC3304e1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: PagerBeyondBoundsModifier.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000fR\u0014\u0010\u0017\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000f¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/foundation/pager/h;", "Landroidx/compose/foundation/lazy/layout/k;", "Landroidx/compose/foundation/pager/PagerState;", "state", "", "beyondViewportPageCount", "<init>", "(Landroidx/compose/foundation/pager/PagerState;I)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "Landroidx/compose/foundation/pager/PagerState;", "b", "I", "getItemCount", "()I", "itemCount", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "hasVisibleItems", "firstPlacedIndex", "d", "lastPlacedIndex", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.pager.h */
/* loaded from: classes.dex */
public final class C2283h implements InterfaceC2169k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final PagerState state;

    /* renamed from: b, reason: from kotlin metadata */
    public final int beyondViewportPageCount;

    public C2283h(@NotNull PagerState pagerState, int i14) {
        this.state = pagerState;
        this.beyondViewportPageCount = i14;
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2169k
    /* renamed from: a */
    public void mo7845a() {
        InterfaceC3304e1 remeasurement$foundation_release = this.state.getRemeasurement$foundation_release();
        if (remeasurement$foundation_release != null) {
            remeasurement$foundation_release.mo14042f();
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2169k
    /* renamed from: b */
    public int mo7846b() {
        return Math.max(0, this.state.getFirstVisiblePage() - this.beyondViewportPageCount);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2169k
    /* renamed from: c */
    public boolean mo7847c() {
        return !this.state.getLayoutInfo().mo8583j().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2169k
    /* renamed from: d */
    public int mo7848d() {
        return Math.min(getItemCount() - 1, ((InterfaceC2280e) CollectionsKt.m123304G0(this.state.getLayoutInfo().mo8583j())).getIndex() + this.beyondViewportPageCount);
    }

    @Override // androidx.compose.foundation.lazy.layout.InterfaceC2169k
    public int getItemCount() {
        return this.state.getPageCount();
    }
}
