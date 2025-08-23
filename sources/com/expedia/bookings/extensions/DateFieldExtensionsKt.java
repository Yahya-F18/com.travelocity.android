package com.expedia.bookings.extensions;

import com.expedia.bookings.apollographql.fragment.DateFields;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: DateFieldExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"toLocalDate", "Lorg/joda/time/LocalDate;", "Lcom/expedia/bookings/apollographql/fragment/DateFields;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DateFieldExtensionsKt {
    @NotNull
    public static final LocalDate toLocalDate(@NotNull DateFields dateFields) {
        Intrinsics.checkNotNullParameter(dateFields, "<this>");
        return new LocalDate(dateFields.getYear(), dateFields.getMonth(), dateFields.getDay());
    }
}
