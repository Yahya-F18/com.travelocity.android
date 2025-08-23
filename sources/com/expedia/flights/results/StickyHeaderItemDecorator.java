package com.expedia.flights.results;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expedia.flights.results.recyclerView.FlightsResultsAdapter;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: StickyHeaderItemDecorator.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0016\u0010 \u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/flights/results/StickyHeaderItemDecorator;", "Landroidx/recyclerview/widget/RecyclerView$o;", "Lcom/expedia/flights/results/recyclerView/FlightsResultsAdapter;", "adapter", "Lkotlin/Function1;", "", "", "shouldShowHeaderCallback", "<init>", "(Lcom/expedia/flights/results/recyclerView/FlightsResultsAdapter;Lkotlin/jvm/functions/Function1;)V", "", "topChildPosition", "updateStickyHeader", "(I)V", "Landroidx/recyclerview/widget/RecyclerView;", LocalState.JSON_PROPERTY_PARENT, "contactPoint", "Landroid/view/View;", "getChildInContact", "(Landroidx/recyclerview/widget/RecyclerView;I)Landroid/view/View;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "newHolder", "updateCurrentStickyHolder", "(Landroidx/recyclerview/widget/RecyclerView$e0;)V", "Landroid/graphics/Canvas;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/recyclerview/widget/RecyclerView$a0;", "state", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V", "Lcom/expedia/flights/results/recyclerView/FlightsResultsAdapter;", "Lkotlin/jvm/functions/Function1;", "currentStickyPosition", "I", "currentStickyHolder", "Landroidx/recyclerview/widget/RecyclerView$e0;", "lastViewOverlappedByHeader", "Landroid/view/View;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class StickyHeaderItemDecorator extends RecyclerView.AbstractC4677o {
    public static final int $stable = 8;

    @NotNull
    private final FlightsResultsAdapter adapter;
    private RecyclerView.AbstractC4667e0 currentStickyHolder;
    private int currentStickyPosition;
    private View lastViewOverlappedByHeader;

    @NotNull
    private final Function1<Boolean, Unit> shouldShowHeaderCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public StickyHeaderItemDecorator(@NotNull FlightsResultsAdapter adapter, @NotNull Function1<? super Boolean, Unit> shouldShowHeaderCallback) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(shouldShowHeaderCallback, "shouldShowHeaderCallback");
        this.adapter = adapter;
        this.shouldShowHeaderCallback = shouldShowHeaderCallback;
        this.currentStickyPosition = -1;
    }

    @NoTestCoverageGenerated
    private final View getChildInContact(RecyclerView parent, int contactPoint) {
        int childCount = parent.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = parent.getChildAt(i14);
            if (childAt.getBottom() > contactPoint && childAt.getTop() <= contactPoint) {
                return childAt;
            }
        }
        return null;
    }

    @NoTestCoverageGenerated
    private final void updateStickyHeader(int topChildPosition) {
        int headerPositionForItem = this.adapter.getHeaderPositionForItem(topChildPosition);
        if (headerPositionForItem == this.currentStickyPosition || headerPositionForItem == -1) {
            return;
        }
        this.currentStickyPosition = headerPositionForItem;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
    @NoTestCoverageGenerated
    public void onDrawOver(@NotNull Canvas c14, @NotNull RecyclerView parent, @NotNull RecyclerView.C4659a0 state) {
        int childAdapterPosition;
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDrawOver(c14, parent, state);
        RecyclerView.AbstractC4678p layoutManager = parent.getLayoutManager();
        if (layoutManager == null) {
            return;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            childAdapterPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        } else {
            View childAt = parent.getChildAt(0);
            childAdapterPosition = childAt != null ? parent.getChildAdapterPosition(childAt) : -1;
        }
        if (childAdapterPosition == -1) {
            return;
        }
        RecyclerView.AbstractC4667e0 abstractC4667e0 = this.currentStickyHolder;
        View childInContact = abstractC4667e0 != null ? getChildInContact(parent, abstractC4667e0.itemView.getBottom()) : null;
        if (childInContact == null && (childInContact = this.lastViewOverlappedByHeader) == null) {
            childInContact = parent.getChildAt(childAdapterPosition);
        }
        this.lastViewOverlappedByHeader = childInContact;
        updateStickyHeader(childAdapterPosition);
        if (this.adapter.getItemCount() > 0) {
            this.shouldShowHeaderCallback.invoke(Boolean.valueOf(this.currentStickyPosition != 0));
        }
    }

    @NoTestCoverageGenerated
    public final void updateCurrentStickyHolder(RecyclerView.AbstractC4667e0 newHolder) {
        this.currentStickyHolder = newHolder;
    }
}
