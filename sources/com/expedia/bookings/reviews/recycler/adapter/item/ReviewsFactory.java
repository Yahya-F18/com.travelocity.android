package com.expedia.bookings.reviews.recycler.adapter.item;

import android.view.View;
import android.view.ViewGroup;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.recycler.viewHolder.EGViewHolder;
import com.expedia.bookings.reviews.recycler.adapter.LoaderViewHolder;
import com.expedia.bookings.reviews.recycler.adapter.ReviewRowViewModel;
import com.expedia.bookings.reviews.recycler.adapter.ReviewsEmptyViewHolder;
import com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewHolder;
import com.expedia.bookings.reviews.recycler.adapter.ReviewsHeaderViewModel;
import com.expedia.bookings.reviews.recycler.adapter.item.filter.ReviewsFilterViewHolder;
import com.expedia.bookings.reviews.recycler.adapter.item.p086vm.RowViewHolder;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewsFactory.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001a\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/reviews/recycler/adapter/item/ReviewsFactory;", "", "layoutInflater", "Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;", "rowViewModel", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewRowViewModel;", "headerViewModel", "Lcom/expedia/bookings/reviews/recycler/adapter/ReviewsHeaderViewModel;", "<init>", "(Lcom/expedia/bookings/utils/inflater/EGLayoutInflater;Lcom/expedia/bookings/reviews/recycler/adapter/ReviewRowViewModel;Lcom/expedia/bookings/reviews/recycler/adapter/ReviewsHeaderViewModel;)V", "getReviewViewHolder", "Lcom/expedia/bookings/androidcommon/recycler/viewHolder/EGViewHolder;", "viewType", "", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/ViewGroup;", "createView", "Landroid/view/View;", "resId", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final class ReviewsFactory {
    public static final int $stable = 0;

    @NotNull
    private final ReviewsHeaderViewModel headerViewModel;

    @NotNull
    private final EGLayoutInflater layoutInflater;

    @NotNull
    private final ReviewRowViewModel rowViewModel;

    public ReviewsFactory(@NotNull EGLayoutInflater layoutInflater, @NotNull ReviewRowViewModel rowViewModel, @NotNull ReviewsHeaderViewModel headerViewModel) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(rowViewModel, "rowViewModel");
        Intrinsics.checkNotNullParameter(headerViewModel, "headerViewModel");
        this.layoutInflater = layoutInflater;
        this.rowViewModel = rowViewModel;
        this.headerViewModel = headerViewModel;
    }

    private final View createView(int resId, ViewGroup parent) {
        return this.layoutInflater.inflate(resId, parent, false);
    }

    @NotNull
    public final EGViewHolder getReviewViewHolder(int viewType, @NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (viewType) {
            case 1:
                return new ReviewsHeaderViewHolder(createView(C10001R.layout.reviews_header_view_holder, parent), this.headerViewModel);
            case 2:
                return new ReviewsFilterViewHolder(createView(C10001R.layout.reviews_filter_view_holder, parent));
            case 3:
                return new RowViewHolder(createView(C10001R.layout.adapter_review_row, parent), this.rowViewModel);
            case 4:
                return new LoaderViewHolder(createView(C10001R.layout.loader_small_light_holder, parent));
            case 5:
                return new ReviewsEmptyViewHolder(createView(C10001R.layout.empty_state_view_holder, parent));
            case 6:
                return new ReviewsEmptyViewHolder(createView(C10001R.layout.screen_empty_state_view_holder, parent));
            case 7:
                return new RowViewHolder(createView(C10001R.layout.adapter_review_row, parent), this.rowViewModel);
            case 8:
                return new ReviewsFilterViewHolder(createView(C10001R.layout.reviews_filter_view_holder, parent));
            default:
                throw new UnsupportedOperationException("Did not recognise the viewType");
        }
    }
}
