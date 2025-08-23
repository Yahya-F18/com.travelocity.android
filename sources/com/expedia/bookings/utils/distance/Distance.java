package com.expedia.bookings.utils.distance;

import com.expedia.bookings.androidcommon.map.utils.MapUtils;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.platformfeatures.json.JSONable;
import com.expedia.p125lx.common.MapConstants;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class Distance implements JSONable, Comparable<Distance> {
    private double mDistance;
    private DistanceUnit mUnit;

    public enum DistanceUnit {
        MILES,
        KILOMETERS
    }

    public Distance() {
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public boolean fromJson(JSONObject jSONObject) {
        this.mDistance = jSONObject.optDouble("distance", MapConstants.DEFAULT_COORDINATE);
        if (!jSONObject.has("unit")) {
            return true;
        }
        this.mUnit = DistanceUnit.valueOf(jSONObject.optString("unit"));
        return true;
    }

    public double getDistance() {
        return this.mDistance;
    }

    public DistanceUnit getUnit() {
        return this.mUnit;
    }

    public void setDistance(double d14) {
        this.mDistance = d14;
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public JSONObject toJson() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("distance", Double.valueOf(this.mDistance));
            jSONObject.putOpt("unit", this.mUnit);
            return jSONObject;
        } catch (JSONException e14) {
            Log.m40558e("Could not convert Distance object to JSON.", e14);
            return null;
        }
    }

    public Distance(double d14, DistanceUnit distanceUnit) {
        this.mDistance = d14;
        this.mUnit = distanceUnit;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull Distance distance) {
        DistanceUnit distanceUnit = DistanceUnit.MILES;
        double distance2 = getDistance(distanceUnit);
        double distance3 = distance.getDistance(distanceUnit);
        if (distance2 > distance3) {
            return 1;
        }
        return distance2 == distance3 ? 0 : -1;
    }

    public double getDistance(DistanceUnit distanceUnit) {
        return distanceUnit != this.mUnit ? distanceUnit == DistanceUnit.MILES ? MapUtils.kilometersToMiles(this.mDistance) : MapUtils.milesToKilometers(this.mDistance) : this.mDistance;
    }

    public Distance(JSONObject jSONObject) {
        fromJson(jSONObject);
    }
}
