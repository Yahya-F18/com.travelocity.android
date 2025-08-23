package kotlin;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EndlessRecyclerViewScrollListener.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0017\b'\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010!R\u0016\u0010#\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\"\u0010&\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lc53/q;", "Landroidx/recyclerview/widget/RecyclerView$u;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "", "visibleThreshold", "<init>", "(Landroidx/recyclerview/widget/LinearLayoutManager;I)V", "lastVisibleItemPosition", "totalItemCount", "", "isNextPageAvailable", "(II)Z", "getTotalPages", "()I", "Landroidx/recyclerview/widget/RecyclerView;", "view", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "resetState", "()V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "previousTotal", "restoreState", "(II)V", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "totalItemsCount", "onLoadMore", "(IILandroidx/recyclerview/widget/RecyclerView;)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "I", "currentPage", "previousTotalItemCount", IdentifiersLandingPage.TEST_TAG_LOADING, "Z", "additionalItemsAddedCount", "getAdditionalItemsAddedCount", "setAdditionalItemsAddedCount", "(I)V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c53.q */
/* loaded from: classes3.dex */
public abstract class AbstractC7552q extends RecyclerView.AbstractC4683u {
    public static final int $stable = 8;
    private int additionalItemsAddedCount;
    private int currentPage;

    @NotNull
    private final LinearLayoutManager layoutManager;
    private boolean loading;
    private int previousTotalItemCount;
    private final int visibleThreshold;

    public /* synthetic */ AbstractC7552q(LinearLayoutManager linearLayoutManager, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(linearLayoutManager, (i15 & 2) != 0 ? 10 : i14);
    }

    private final boolean isNextPageAvailable(int lastVisibleItemPosition, int totalItemCount) {
        int i14 = this.visibleThreshold;
        return lastVisibleItemPosition + i14 > totalItemCount && totalItemCount >= i14;
    }

    public final int getAdditionalItemsAddedCount() {
        return this.additionalItemsAddedCount;
    }

    public abstract int getTotalPages();

    public abstract void onLoadMore(int page, int totalItemsCount, RecyclerView view);

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
    public void onScrolled(@NotNull RecyclerView view, int dx4, int dy3) {
        Intrinsics.checkNotNullParameter(view, "view");
        int iFindLastVisibleItemPosition = this.layoutManager.findLastVisibleItemPosition();
        int itemCount = this.layoutManager.getItemCount();
        if (this.loading && itemCount > this.previousTotalItemCount + this.additionalItemsAddedCount) {
            this.loading = false;
            this.previousTotalItemCount = itemCount;
        }
        if (this.loading || !isNextPageAvailable(iFindLastVisibleItemPosition, itemCount) || this.currentPage + 1 >= getTotalPages()) {
            return;
        }
        int i14 = this.currentPage + 1;
        this.currentPage = i14;
        this.loading = true;
        onLoadMore(i14, itemCount, view);
    }

    public final void resetState() {
        this.currentPage = 0;
        this.previousTotalItemCount = 5;
        this.loading = true;
    }

    public final void restoreState(int index, int previousTotal) {
        this.currentPage = index;
        this.previousTotalItemCount = previousTotal;
        this.loading = false;
    }

    public final void setAdditionalItemsAddedCount(int i14) {
        this.additionalItemsAddedCount = i14;
    }

    public AbstractC7552q(@NotNull LinearLayoutManager layoutManager, int i14) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        this.layoutManager = layoutManager;
        this.visibleThreshold = i14;
        this.previousTotalItemCount = 5;
        this.loading = true;
    }
}
