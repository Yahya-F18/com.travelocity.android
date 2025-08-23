package com.expedia.hotels.reviews.dagger;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment;
import com.expedia.bookings.reviews.dagger.scopes.ReviewsScope;
import com.expedia.bookings.reviews.view.ReviewsActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelReviewsComponent.kt */
@ReviewsScope
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/hotels/reviews/dagger/HotelReviewsComponent;", "", "inject", "", "sortAndFilterFragment", "Lcom/expedia/bookings/androidcommon/filters/activity/SortAndFilterFragment;", "activity", "Lcom/expedia/bookings/reviews/view/ReviewsActivity;", "Factory", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface HotelReviewsComponent {

    /* compiled from: HotelReviewsComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/hotels/reviews/dagger/HotelReviewsComponent$Factory;", "", "create", "Lcom/expedia/hotels/reviews/dagger/HotelReviewsComponent;", "appCompatActivity", "Landroidx/appcompat/app/AppCompatActivity;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        HotelReviewsComponent create(@NotNull AppCompatActivity appCompatActivity);
    }

    void inject(@NotNull SortAndFilterFragment sortAndFilterFragment);

    void inject(@NotNull ReviewsActivity activity);
}
