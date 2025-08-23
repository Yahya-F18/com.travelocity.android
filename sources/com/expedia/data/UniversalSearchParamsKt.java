package com.expedia.data;

import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.cars.CarUniversalSearchParams;
import com.expedia.data.lodging.LodgingSearchParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.DateInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.LocalTime;

/* compiled from: UniversalSearchParams.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\f¢\u0006\u0004\b\n\u0010\r\u001a\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\"\u0017\u0010\u0012\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/data/UniversalSearchParams;", "Lcom/expedia/data/UniversalFilterParams;", "newFilterParams", "updateFilterParams", "(Lcom/expedia/data/UniversalSearchParams;Lcom/expedia/data/UniversalFilterParams;)Lcom/expedia/data/UniversalSearchParams;", "", "isDatelessSearch", "(Lcom/expedia/data/UniversalSearchParams;)Z", "Lmd0/fc0;", "Lorg/joda/time/LocalDate;", "toLocalDate", "(Lmd0/fc0;)Lorg/joda/time/LocalDate;", "Ljava/time/LocalDate;", "(Ljava/time/LocalDate;)Lorg/joda/time/LocalDate;", "Ljava/time/LocalTime;", "Lorg/joda/time/LocalTime;", "toLocalTime", "(Ljava/time/LocalTime;)Lorg/joda/time/LocalTime;", "defaultSearchParams", "Lcom/expedia/data/UniversalSearchParams;", "getDefaultSearchParams", "()Lcom/expedia/data/UniversalSearchParams;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UniversalSearchParamsKt {

    @NotNull
    private static final UniversalSearchParams defaultSearchParams = new UniversalSearchParams.Builder(LocalDate.now(), LocalDate.now().plusDays(4)).build();

    @NotNull
    public static final UniversalSearchParams getDefaultSearchParams() {
        return defaultSearchParams;
    }

    public static final boolean isDatelessSearch(@NotNull UniversalSearchParams universalSearchParams) {
        Intrinsics.checkNotNullParameter(universalSearchParams, "<this>");
        return universalSearchParams.getEndDate() == null && universalSearchParams.getStartDate() == null;
    }

    @NotNull
    public static final LocalDate toLocalDate(@NotNull DateInput dateInput) {
        Intrinsics.checkNotNullParameter(dateInput, "<this>");
        return new LocalDate(dateInput.getYear(), dateInput.getMonth(), dateInput.getDay());
    }

    public static final LocalTime toLocalTime(@NotNull java.time.LocalTime localTime) {
        Intrinsics.checkNotNullParameter(localTime, "<this>");
        try {
            return new LocalTime(localTime.getHour(), localTime.getMinute(), localTime.getSecond());
        } catch (IllegalArgumentException e14) {
            Log.m40556e(localTime.getClass().getSimpleName(), e14.getMessage());
            return null;
        }
    }

    @NotNull
    public static final UniversalSearchParams updateFilterParams(@NotNull UniversalSearchParams universalSearchParams, @NotNull UniversalFilterParams newFilterParams) {
        Intrinsics.checkNotNullParameter(universalSearchParams, "<this>");
        Intrinsics.checkNotNullParameter(newFilterParams, "newFilterParams");
        if (!(universalSearchParams instanceof CarUniversalSearchParams)) {
            return universalSearchParams instanceof LodgingSearchParams ? LodgingSearchParams.copy$default((LodgingSearchParams) universalSearchParams, null, null, null, null, 0, null, false, newFilterParams, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388479, null) : universalSearchParams;
        }
        CarUniversalSearchParams carUniversalSearchParams = (CarUniversalSearchParams) universalSearchParams;
        return carUniversalSearchParams.copy((24575 & 1) != 0 ? carUniversalSearchParams.pickUpSearchTerm : null, (24575 & 2) != 0 ? carUniversalSearchParams.pickUpRegionId : null, (24575 & 4) != 0 ? carUniversalSearchParams.dropOffSearchTerm : null, (24575 & 8) != 0 ? carUniversalSearchParams.dropOffRegionId : null, (24575 & 16) != 0 ? carUniversalSearchParams.pickUpDate : null, (24575 & 32) != 0 ? carUniversalSearchParams.dropOffDate : null, (24575 & 64) != 0 ? carUniversalSearchParams.pickUpTime : null, (24575 & 128) != 0 ? carUniversalSearchParams.dropOffTime : null, (24575 & 256) != 0 ? carUniversalSearchParams.driverAge : null, (24575 & 512) != 0 ? carUniversalSearchParams.ageInRange : null, (24575 & 1024) != 0 ? carUniversalSearchParams.carOfferToken : null, (24575 & 2048) != 0 ? carUniversalSearchParams.adults : 0, (24575 & 4096) != 0 ? carUniversalSearchParams.children : null, (24575 & Segment.SIZE) != 0 ? carUniversalSearchParams.shopWithPoints : false, (24575 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? carUniversalSearchParams.filterParams : newFilterParams);
    }

    public static final LocalDate toLocalDate(@NotNull java.time.LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        try {
            return new LocalDate(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth());
        } catch (IllegalArgumentException e14) {
            Log.m40556e(localDate.getClass().getSimpleName(), e14.getMessage());
            return null;
        }
    }
}
