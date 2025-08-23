package com.expedia.hotels.infosite.gallery.util;

import com.expedia.hotels.infosite.gallery.data.ImageDownloadStatus;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DetailGalleryTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/hotels/infosite/gallery/util/DetailGalleryTracking;", "", "track", "", "downloadStatus", "Lcom/expedia/hotels/infosite/gallery/data/ImageDownloadStatus;", "fromRoomDetails", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface DetailGalleryTracking {
    void track(@NotNull ImageDownloadStatus downloadStatus, boolean fromRoomDetails);
}
