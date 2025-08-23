package com.expedia.hotels.infosite.details.fullScreenGallery.dagger;

import com.expedia.hotels.infosite.details.fullScreenGallery.FullScreenGalleryActivity;
import com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryRepository;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FullScreenGalleryComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/fullScreenGallery/dagger/FullScreenGalleryComponent;", "", "inject", "", "activity", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/FullScreenGalleryActivity;", "Factory", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FullScreenGalleryComponent {

    /* compiled from: FullScreenGalleryComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/fullScreenGallery/dagger/FullScreenGalleryComponent$Factory;", "", "create", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/dagger/FullScreenGalleryComponent;", "repository", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryRepository;", "hotelTracking", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        FullScreenGalleryComponent create(@NotNull FullScreenGalleryRepository repository, @NotNull IHotelTracking hotelTracking);
    }

    void inject(@NotNull FullScreenGalleryActivity activity);
}
