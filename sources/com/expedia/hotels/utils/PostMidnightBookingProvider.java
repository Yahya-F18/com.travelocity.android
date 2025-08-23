package com.expedia.hotels.utils;

import com.expedia.bookings.utils.LocalDateTimeSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: PostMidnightBookingProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/hotels/utils/PostMidnightBookingProvider;", "Lcom/expedia/hotels/utils/PostMidnightBookingSource;", "localDateTimeSource", "Lcom/expedia/bookings/utils/LocalDateTimeSource;", "<init>", "(Lcom/expedia/bookings/utils/LocalDateTimeSource;)V", "isCurrentlyPostMidnight", "", "getPostMidnightFirstAvailableDate", "Lorg/joda/time/LocalDate;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PostMidnightBookingProvider implements PostMidnightBookingSource {
    public static final int $stable = 8;

    @NotNull
    private final LocalDateTimeSource localDateTimeSource;

    public PostMidnightBookingProvider(@NotNull LocalDateTimeSource localDateTimeSource) {
        Intrinsics.checkNotNullParameter(localDateTimeSource, "localDateTimeSource");
        this.localDateTimeSource = localDateTimeSource;
    }

    @Override // com.expedia.hotels.utils.PostMidnightBookingSource
    @NotNull
    public LocalDate getPostMidnightFirstAvailableDate() {
        LocalDate localDateMinusDays = this.localDateTimeSource.nowDate().minusDays(1);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        return localDateMinusDays;
    }

    @Override // com.expedia.hotels.utils.PostMidnightBookingSource
    public boolean isCurrentlyPostMidnight() {
        return this.localDateTimeSource.nowDateTime().getHourOfDay() < 4;
    }
}
