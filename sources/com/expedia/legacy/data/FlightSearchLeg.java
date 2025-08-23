package com.expedia.legacy.data;

import com.expedia.bookings.data.Location;
import com.expedia.bookings.platformfeatures.json.JSONUtils;
import com.expedia.bookings.platformfeatures.json.JSONable;
import com.expedia.bookings.utils.time.JodaUtils;
import org.joda.time.LocalDate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class FlightSearchLeg implements JSONable {
    private Location mArrivalLocation;
    private LocalDate mDepartureDate;
    private Location mDepartureLocation;

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof FlightSearchLeg)) {
            FlightSearchLeg flightSearchLeg = (FlightSearchLeg) obj;
            LocalDate localDate = this.mDepartureDate;
            boolean z14 = localDate == null;
            LocalDate localDate2 = flightSearchLeg.mDepartureDate;
            if (z14 == (localDate2 == null) && (localDate == null || localDate.equals(localDate2))) {
                Location location = this.mDepartureLocation;
                boolean z15 = location == null;
                Location location2 = flightSearchLeg.mDepartureLocation;
                if (z15 == (location2 == null) && (location == null || location.equals(location2))) {
                    Location location3 = this.mArrivalLocation;
                    boolean z16 = location3 == null;
                    Location location4 = flightSearchLeg.mArrivalLocation;
                    if (z16 == (location4 == null) && (location3 == null || location3.equals(location4))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public boolean fromJson(JSONObject jSONObject) {
        this.mDepartureDate = JodaUtils.getLocalDateFromJson(jSONObject, "departureLocalDate");
        this.mDepartureLocation = (Location) JSONUtils.getJSONable(jSONObject, "departureLocation", Location.class);
        this.mArrivalLocation = (Location) JSONUtils.getJSONable(jSONObject, "arrivalLocation", Location.class);
        return true;
    }

    public Location getArrivalLocation() {
        return this.mArrivalLocation;
    }

    public LocalDate getDepartureDate() {
        return this.mDepartureDate;
    }

    public Location getDepartureLocation() {
        return this.mDepartureLocation;
    }

    public Location getLocation(boolean z14) {
        return z14 ? this.mDepartureLocation : this.mArrivalLocation;
    }

    public void setArrivalLocation(Location location) {
        this.mArrivalLocation = location;
    }

    public void setDepartureDate(LocalDate localDate) {
        this.mDepartureDate = localDate;
    }

    public void setDepartureLocation(Location location) {
        this.mDepartureLocation = location;
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public JSONObject toJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            JodaUtils.putLocalDateInJson(jSONObject, "departureLocalDate", this.mDepartureDate);
            JSONUtils.putJSONable(jSONObject, "departureLocation", this.mDepartureLocation);
            JSONUtils.putJSONable(jSONObject, "arrivalLocation", this.mArrivalLocation);
            return jSONObject;
        } catch (JSONException e14) {
            throw new RuntimeException(e14);
        }
    }
}
