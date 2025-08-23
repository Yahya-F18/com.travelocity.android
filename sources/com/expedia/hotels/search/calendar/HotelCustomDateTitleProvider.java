package com.expedia.hotels.search.calendar;

import android.content.Context;
import com.expedia.android.design.component.datepicker.CustomDateTitleProvider;
import com.expedia.bookings.utils.LocalDateTimeSource;
import com.expedia.hotels.C15181R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;

/* compiled from: HotelCustomDateTitleProvider.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\nJ\u001f\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/hotels/search/calendar/HotelCustomDateTitleProvider;", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "localDateTimeSource", "Lcom/expedia/bookings/utils/LocalDateTimeSource;", "<init>", "(Lcom/expedia/bookings/utils/LocalDateTimeSource;)V", "shouldUseCustomDateTitle", "", "date", "", "(Ljava/lang/Long;)Z", "customDateTitle", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;Ljava/lang/Long;)Ljava/lang/CharSequence;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelCustomDateTitleProvider implements CustomDateTitleProvider {
    public static final int $stable = 8;

    @NotNull
    private final LocalDateTimeSource localDateTimeSource;

    public HotelCustomDateTitleProvider(@NotNull LocalDateTimeSource localDateTimeSource) {
        Intrinsics.checkNotNullParameter(localDateTimeSource, "localDateTimeSource");
        this.localDateTimeSource = localDateTimeSource;
    }

    @Override // com.expedia.android.design.component.datepicker.CustomDateTitleProvider
    @NotNull
    public CharSequence customDateTitle(@NotNull Context context, Long date) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (shouldUseCustomDateTitle(date)) {
            String string = context.getString(C15181R.string.calendar_date_now);
            Intrinsics.m123812g(string);
            return string;
        }
        throw new IllegalArgumentException("Not a date that shouldUseCustomDateTitle: " + date);
    }

    @Override // com.expedia.android.design.component.datepicker.CustomDateTitleProvider
    public boolean shouldUseCustomDateTitle(Long date) {
        if (date == null) {
            return false;
        }
        return Intrinsics.m123810e(new LocalDate(date.longValue(), DateTimeZone.UTC), this.localDateTimeSource.nowDate().minusDays(1));
    }
}
