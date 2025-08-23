package com.expedia.hotels.infosite.gallery.util;

import com.expedia.bookings.androidcommon.bitmaps.HotelMedia;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelGalleryManager.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0012\u001a\u00020\fR\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\tRD\u0010\n\u001a*\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u000bj\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/hotels/infosite/gallery/util/HotelGalleryManager;", "", "<init>", "()V", "overviewImages", "Ljava/util/ArrayList;", "Lcom/expedia/bookings/androidcommon/bitmaps/HotelMedia;", "getOverviewImages$annotations", "getOverviewImages", "()Ljava/util/ArrayList;", "roomImages", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getRoomImages$annotations", "getRoomImages", "()Ljava/util/HashMap;", "fetchMediaList", "roomCode", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelGalleryManager {
    public static final int $stable = 8;

    @NotNull
    private final ArrayList<HotelMedia> overviewImages = new ArrayList<>();

    @NotNull
    private final HashMap<String, ArrayList<HotelMedia>> roomImages = new HashMap<>();

    @NotNull
    public final ArrayList<HotelMedia> fetchMediaList(@NotNull String roomCode) {
        Intrinsics.checkNotNullParameter(roomCode, "roomCode");
        if (Intrinsics.m123810e(roomCode, ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE)) {
            return this.overviewImages;
        }
        ArrayList<HotelMedia> arrayList = this.roomImages.get(roomCode);
        return arrayList == null ? new ArrayList<>() : arrayList;
    }

    @NotNull
    public final ArrayList<HotelMedia> getOverviewImages() {
        return this.overviewImages;
    }

    @NotNull
    public final HashMap<String, ArrayList<HotelMedia>> getRoomImages() {
        return this.roomImages;
    }

    public static /* synthetic */ void getOverviewImages$annotations() {
    }

    public static /* synthetic */ void getRoomImages$annotations() {
    }
}
