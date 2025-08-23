package com.expedia.bookings.data;

import android.content.Context;
import android.text.format.DateUtils;
import com.expedia.bookings.platformfeatures.json.JSONable;
import com.expedia.bookings.utils.time.BaseJodaUtils;
import com.expedia.flights.shared.FlightsConstants;
import java.util.Calendar;
import java.util.SimpleTimeZone;
import okio.Segment;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class DateTime implements JSONable, Comparable<DateTime> {
    private Calendar mCal;
    private long mMillisFromEpoch;
    private int mTzOffsetMillis;

    @Deprecated
    public DateTime() {
    }

    public static DateTime fromJodaDateTime(org.joda.time.DateTime dateTime) {
        if (dateTime != null) {
            return new DateTime(dateTime.getMillis(), dateTime.getZone().getStandardOffset(0L));
        }
        return null;
    }

    public static DateTime fromLocalDate(LocalDate localDate) {
        return new DateTime(localDate.toDateTimeAtStartOfDay(DateTimeZone.UTC).getMillis(), 0);
    }

    @Deprecated
    public static DateTime newInstance(Calendar calendar) {
        return new DateTime(calendar.getTimeInMillis(), calendar.getTimeZone().getOffset(calendar.getTimeInMillis()));
    }

    public static org.joda.time.DateTime toJodaDateTime(DateTime dateTime) {
        if (dateTime != null) {
            return BaseJodaUtils.fromMillisAndOffset(dateTime.mMillisFromEpoch, dateTime.mTzOffsetMillis);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DateTime)) {
            return false;
        }
        DateTime dateTime = (DateTime) obj;
        return this.mMillisFromEpoch == dateTime.mMillisFromEpoch && this.mTzOffsetMillis == dateTime.mTzOffsetMillis;
    }

    public String formatTime(Context context, int i14) {
        return DateUtils.formatDateTime(context, this.mMillisFromEpoch + this.mTzOffsetMillis, i14 | Segment.SIZE);
    }

    public String formatTimeZone() {
        int i14 = this.mTzOffsetMillis / 1000;
        int iAbs = Math.abs(i14 / 60);
        int i15 = iAbs / 60;
        int i16 = iAbs - (i15 * 60);
        if (i15 <= 0 && i16 <= 0) {
            return "GMT";
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("GMT");
        sb4.append(i14 > 0 ? FlightsConstants.PLUS_OPERATOR : FlightsConstants.MINUS_OPERATOR);
        sb4.append(i15);
        String string = sb4.toString();
        if (i16 <= 0) {
            return string;
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append(string);
        sb5.append(":");
        sb5.append(i16 < 10 ? "0" : "");
        sb5.append(i16);
        return sb5.toString();
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public boolean fromJson(JSONObject jSONObject) {
        this.mMillisFromEpoch = jSONObject.optLong("millisFromEpoch");
        this.mTzOffsetMillis = jSONObject.optInt("tzOffsetMillis");
        return true;
    }

    public Calendar getCalendar() {
        if (this.mCal == null) {
            Calendar calendar = Calendar.getInstance();
            this.mCal = calendar;
            calendar.setTimeInMillis(this.mMillisFromEpoch);
            this.mCal.setTimeZone(new SimpleTimeZone(this.mTzOffsetMillis, "GMT"));
        }
        return this.mCal;
    }

    public long getMillisFromEpoch() {
        return this.mMillisFromEpoch;
    }

    public int getTzOffsetMillis() {
        return this.mTzOffsetMillis;
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public JSONObject toJson() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("millisFromEpoch", Long.valueOf(this.mMillisFromEpoch));
            jSONObject.putOpt("tzOffsetMillis", Integer.valueOf(this.mTzOffsetMillis));
            return jSONObject;
        } catch (JSONException e14) {
            throw new RuntimeException(e14);
        }
    }

    @Deprecated
    public DateTime(long j14, int i14) {
        this.mMillisFromEpoch = j14;
        this.mTzOffsetMillis = i14;
    }

    @Override // java.lang.Comparable
    public int compareTo(DateTime dateTime) {
        long j14 = this.mMillisFromEpoch;
        long j15 = dateTime.mMillisFromEpoch;
        if (j14 < j15) {
            return -1;
        }
        if (j14 > j15) {
            return 1;
        }
        int i14 = this.mTzOffsetMillis;
        int i15 = dateTime.mTzOffsetMillis;
        if (i14 < i15) {
            return -1;
        }
        return i14 > i15 ? 1 : 0;
    }
}
