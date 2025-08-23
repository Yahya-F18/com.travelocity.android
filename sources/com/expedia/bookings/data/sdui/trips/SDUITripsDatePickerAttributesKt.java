package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIDate;
import com.expedia.bookings.data.sdui.SDUIDateRange;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsOpenChangeDatesDatePickerAction;

/* compiled from: SDUITripsDatePickerAttributes.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ls30/eg$a;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDatePickerAttributes;", "toSDUITripsDatePickerAttributes", "(Ls30/eg$a;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsDatePickerAttributes;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsDatePickerAttributesKt {
    @NotNull
    public static final SDUITripsDatePickerAttributes toSDUITripsDatePickerAttributes(@NotNull TripsOpenChangeDatesDatePickerAction.Attributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "<this>");
        TripsOpenChangeDatesDatePickerAction.ItemDates itemDates = attributes.getOnTripsDatePickerAttributes().getItemDates();
        return new SDUITripsDatePickerAttributes(itemDates.getStart().getYear() == 1970 ? null : new SDUIDateRange(new SDUIDate(itemDates.getStart().getDay(), itemDates.getStart().getMonth(), itemDates.getStart().getYear()), new SDUIDate(itemDates.getEnd().getDay(), itemDates.getEnd().getMonth(), itemDates.getEnd().getYear())), attributes.getOnTripsDatePickerAttributes().getButtonText(), attributes.getOnTripsDatePickerAttributes().getDaysBookableInAdvance(), attributes.getOnTripsDatePickerAttributes().getMidnightBookingOffset(), attributes.getOnTripsDatePickerAttributes().getMaxDateRange(), attributes.getOnTripsDatePickerAttributes().getMinDateRange());
    }
}
