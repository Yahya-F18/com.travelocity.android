package com.expedia.trips.legacy;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import com.expedia.bookings.data.sdui.trips.SDUITripsAddToCalendarEventAttributes;
import com.expedia.bookings.utils.ApiDateUtils;
import com.expedia.bookings.utils.Constants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p385io.CloseableKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: AddToCalendarEventHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\b¨\u0006\t"}, m122960d2 = {"addToCalendar", "Landroid/net/Uri;", "context", "Landroid/content/Context;", C20314k.a.f69536h, "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAddToCalendarEventAttributes;", "getPrimaryCalendarId", "", "(Landroid/content/Context;)Ljava/lang/Long;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AddToCalendarEventHandlerKt {
    public static final Uri addToCalendar(@NotNull Context context, @NotNull SDUITripsAddToCalendarEventAttributes attributes) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        DateTime dateTimeDateyyyyMMddHHmmSSSZoneToDateTimeWithTimeZone = ApiDateUtils.dateyyyyMMddHHmmSSSZoneToDateTimeWithTimeZone(attributes.getStartDateTime());
        String endDateTime = attributes.getEndDateTime();
        long millis = (endDateTime == null || endDateTime.length() == 0) ? dateTimeDateyyyyMMddHHmmSSSZoneToDateTimeWithTimeZone.getMillis() + Constants.FIFTEEN_MINUTES : ApiDateUtils.dateyyyyMMddHHmmSSSZoneToDateTimeWithTimeZone(attributes.getEndDateTime()).getMillis();
        ContentValues contentValues = new ContentValues();
        Long primaryCalendarId = getPrimaryCalendarId(context);
        contentValues.put("calendar_id", Long.valueOf(primaryCalendarId != null ? primaryCalendarId.longValue() : 1L));
        contentValues.put("dtstart", Long.valueOf(dateTimeDateyyyyMMddHHmmSSSZoneToDateTimeWithTimeZone.getMillis()));
        contentValues.put("dtend", Long.valueOf(millis));
        contentValues.put("title", attributes.getTitle());
        contentValues.put("description", CollectionsKt.m123302E0(attributes.getDescription(), "\n", null, null, 0, null, null, 62, null));
        contentValues.put("eventTimezone", dateTimeDateyyyyMMddHHmmSSSZoneToDateTimeWithTimeZone.getZone().getID());
        contentValues.put("eventLocation", attributes.getAddress());
        return context.getContentResolver().insert(CalendarContract.Events.CONTENT_URI, contentValues);
    }

    public static final Long getPrimaryCalendarId(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Cursor cursorQuery = context.getContentResolver().query(CalendarContract.Calendars.CONTENT_URI, new String[]{"_id"}, "isPrimary = 1", null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    Long lValueOf = Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id")));
                    CloseableKt.m123703a(cursorQuery, null);
                    return lValueOf;
                }
                Unit unit = Unit.f159932a;
                CloseableKt.m123703a(cursorQuery, null);
            } finally {
            }
        }
        return null;
    }
}
