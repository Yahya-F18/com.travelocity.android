package com.expedia.bookings.data;

import com.expedia.bookings.androidcommon.flights.data.FlightRoutes;
import com.expedia.bookings.platformfeatures.json.JSONUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RoutesResponse extends Response {
    private FlightRoutes mFlightRoutes;
    private boolean mLoadedFromDisk;

    public RoutesResponse() {
    }

    @Override // com.expedia.bookings.data.Response, com.expedia.bookings.platformfeatures.json.JSONable
    public boolean fromJson(JSONObject jSONObject) {
        super.fromJson(jSONObject);
        this.mFlightRoutes = (FlightRoutes) JSONUtils.getJSONable(jSONObject, "flightRoutes", FlightRoutes.class);
        return true;
    }

    public FlightRoutes getFlightRoutes() {
        return this.mFlightRoutes;
    }

    public void setFlightRoutes(FlightRoutes flightRoutes) {
        this.mFlightRoutes = flightRoutes;
    }

    @Override // com.expedia.bookings.data.Response, com.expedia.bookings.platformfeatures.json.JSONable
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        if (json == null) {
            return null;
        }
        try {
            JSONUtils.putJSONable(json, "flightRoutes", this.mFlightRoutes);
            return json;
        } catch (JSONException e14) {
            throw new RuntimeException(e14);
        }
    }

    public boolean wasLoadedFromDisk() {
        return this.mLoadedFromDisk;
    }

    public RoutesResponse(FlightRoutes flightRoutes) {
        this.mFlightRoutes = flightRoutes;
        this.mLoadedFromDisk = true;
    }
}
