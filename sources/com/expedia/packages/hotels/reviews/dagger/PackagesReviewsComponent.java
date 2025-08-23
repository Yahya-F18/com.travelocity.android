package com.expedia.packages.hotels.reviews.dagger;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment;
import com.expedia.bookings.reviews.dagger.scopes.ReviewsScope;
import com.expedia.bookings.reviews.view.ReviewsActivity;
import com.expedia.hotels.reviews.util.ReviewsTrackingLobProviderUtil;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesReviewsComponent.kt */
@ReviewsScope
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/hotels/reviews/dagger/PackagesReviewsComponent;", "", "inject", "", "sortAndFilterFragment", "Lcom/expedia/bookings/androidcommon/filters/activity/SortAndFilterFragment;", "activity", "Lcom/expedia/bookings/reviews/view/ReviewsActivity;", "Factory", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesReviewsComponent {

    /* compiled from: PackagesReviewsComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/packages/hotels/reviews/dagger/PackagesReviewsComponent$Factory;", "", "create", "Lcom/expedia/packages/hotels/reviews/dagger/PackagesReviewsComponent;", "appCompatActivity", "Landroidx/appcompat/app/AppCompatActivity;", "reviewsTrackingLobProviderUtil", "Lcom/expedia/hotels/reviews/util/ReviewsTrackingLobProviderUtil;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        PackagesReviewsComponent create(@NotNull AppCompatActivity appCompatActivity, @NotNull ReviewsTrackingLobProviderUtil reviewsTrackingLobProviderUtil);
    }

    void inject(@NotNull SortAndFilterFragment sortAndFilterFragment);

    void inject(@NotNull ReviewsActivity activity);
}
