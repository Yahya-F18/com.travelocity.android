package com.expedia.bookings.mia;

import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSToolbar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingToolBarOnScrollListener.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/mia/MerchandisingToolBarOnScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$u;", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "", "scrollOffsetLimit", "<init>", "(Lcom/expedia/android/design/component/UDSToolbar;I)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "Lcom/expedia/android/design/component/UDSToolbar;", "I", "", "scrolledDistance", "F", "maxElevation", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MerchandisingToolBarOnScrollListener extends RecyclerView.AbstractC4683u {
    public static final int $stable = 8;
    private final float maxElevation;
    private final int scrollOffsetLimit;
    private float scrolledDistance;

    @NotNull
    private final UDSToolbar toolbar;

    public MerchandisingToolBarOnScrollListener(@NotNull UDSToolbar toolbar, int i14) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        this.toolbar = toolbar;
        this.scrollOffsetLimit = i14;
        this.maxElevation = toolbar.getElevation();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
    public void onScrolled(@NotNull RecyclerView recyclerView, int dx4, int dy3) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        float f14 = this.scrolledDistance + dy3;
        this.scrolledDistance = f14;
        if (f14 < this.scrollOffsetLimit) {
            this.toolbar.getToolbarTitle().setAlpha(this.scrolledDistance / this.scrollOffsetLimit);
            this.toolbar.setElevation(this.maxElevation * (this.scrolledDistance / this.scrollOffsetLimit));
        } else {
            this.toolbar.getToolbarTitle().setAlpha(1.0f);
            this.toolbar.setElevation(this.maxElevation);
        }
    }
}
