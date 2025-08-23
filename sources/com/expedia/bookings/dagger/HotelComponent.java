package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.dagger.ActivityScope;
import com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment;
import com.expedia.bookings.sdui.TripsModalActivity;
import com.expedia.bookings.sdui.triplist.AbstractTripsFragment;
import com.expedia.hotels.dagger.HotelScope;
import com.expedia.hotels.error.HotelErrorPresenter;
import com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryRepository;
import com.expedia.hotels.infosite.details.gallery.HotelDetailGalleryActivity;
import com.expedia.hotels.infosite.details.gallery.grid.HotelGalleryGridActivity;
import com.expedia.hotels.main.HotelActivity;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import com.expedia.hotels.search.sortAndFilter.HotelFilterActivity;
import com.expedia.hotels.searchresults.HotelPresenter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelComponent.kt */
@ActivityScope
@HotelScope
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0019J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0018H&¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/dagger/HotelComponent;", "", "inject", "", "activity", "Lcom/expedia/hotels/main/HotelActivity;", "presenter", "Lcom/expedia/hotels/searchresults/HotelPresenter;", "hotelDetailGalleryActivity", "Lcom/expedia/hotels/infosite/details/gallery/HotelDetailGalleryActivity;", "hotelErrorPresenter", "Lcom/expedia/hotels/error/HotelErrorPresenter;", "hotelGalleryGridActivity", "Lcom/expedia/hotels/infosite/details/gallery/grid/HotelGalleryGridActivity;", "sortAndFilterFragment", "Lcom/expedia/bookings/androidcommon/filters/activity/SortAndFilterFragment;", "filterActivity", "Lcom/expedia/hotels/search/sortAndFilter/HotelFilterActivity;", "fragment", "Lcom/expedia/bookings/sdui/triplist/AbstractTripsFragment;", "Lcom/expedia/bookings/sdui/TripsModalActivity;", "hotelsTracking", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "fullScreenGalleryRepository", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface HotelComponent {

    /* compiled from: HotelComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/dagger/HotelComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/HotelComponent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        HotelComponent create();
    }

    @NotNull
    FullScreenGalleryRepository fullScreenGalleryRepository();

    @NotNull
    IHotelTracking hotelsTracking();

    void inject(@NotNull SortAndFilterFragment sortAndFilterFragment);

    void inject(@NotNull TripsModalActivity activity);

    void inject(@NotNull AbstractTripsFragment fragment);

    void inject(@NotNull HotelErrorPresenter hotelErrorPresenter);

    void inject(@NotNull HotelDetailGalleryActivity hotelDetailGalleryActivity);

    void inject(@NotNull HotelGalleryGridActivity hotelGalleryGridActivity);

    void inject(@NotNull HotelActivity activity);

    void inject(@NotNull HotelFilterActivity filterActivity);

    void inject(@NotNull HotelPresenter presenter);
}
