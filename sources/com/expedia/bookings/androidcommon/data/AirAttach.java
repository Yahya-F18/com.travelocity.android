package com.expedia.bookings.androidcommon.data;

import com.expedia.bookings.androidcommon.server.DateTimeParser;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.platformfeatures.json.JSONable;
import com.expedia.bookings.utils.time.JodaUtils;
import org.joda.time.DateTime;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AirAttach implements JSONable {
    private boolean mAirAttachQualified;
    private DateTime mExpirationDate;

    public AirAttach() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AirAttach airAttach = (AirAttach) obj;
            if (this.mAirAttachQualified != airAttach.mAirAttachQualified) {
                return false;
            }
            DateTime dateTime = this.mExpirationDate;
            if (dateTime != null) {
                return dateTime.equals(airAttach.mExpirationDate);
            }
            if (airAttach.mExpirationDate == null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public boolean fromJson(JSONObject jSONObject) {
        this.mAirAttachQualified = jSONObject.optBoolean("airAttachQualified", false);
        if (jSONObject.has("jodaOfferExpiresObj")) {
            this.mExpirationDate = JodaUtils.getDateTimeFromJsonBackCompat(jSONObject, "jodaOfferExpiresObj", "");
            return true;
        }
        if (!jSONObject.has("offerExpiresTime")) {
            return true;
        }
        this.mExpirationDate = DateTimeParser.parseDateTime(jSONObject.optJSONObject("offerExpiresTime"));
        return true;
    }

    public DateTime getExpirationDate() {
        return this.mExpirationDate;
    }

    public int hashCode() {
        int i14 = (this.mAirAttachQualified ? 1 : 0) * 31;
        DateTime dateTime = this.mExpirationDate;
        return i14 + (dateTime != null ? dateTime.hashCode() : 0);
    }

    public boolean isAirAttachQualified() {
        DateTime dateTime;
        return this.mAirAttachQualified && (dateTime = this.mExpirationDate) != null && dateTime.isAfterNow();
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public JSONObject toJson() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("airAttachQualified", this.mAirAttachQualified);
            JodaUtils.putDateTimeInJson(jSONObject, "jodaOfferExpiresObj", this.mExpirationDate);
            return jSONObject;
        } catch (JSONException e14) {
            Log.m40558e("AirAttach toJson() failed", e14);
            return null;
        }
    }

    public AirAttach(JSONObject jSONObject) {
        fromJson(jSONObject);
    }
}
