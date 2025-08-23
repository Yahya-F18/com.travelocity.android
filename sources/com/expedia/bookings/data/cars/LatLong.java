package com.expedia.bookings.data.cars;

import com.expedia.bookings.utils.NumberUtils;

/* loaded from: classes4.dex */
public class LatLong {
    public double lat;
    public double lng;

    public LatLong(double d14, double d15) {
        this.lat = d14;
        this.lng = d15;
    }

    public static LatLong fromLatLngStrings(String str, String str2) {
        Double doubleSafe = NumberUtils.parseDoubleSafe(str);
        Double doubleSafe2 = NumberUtils.parseDoubleSafe(str2);
        if (isValid(doubleSafe, doubleSafe2)) {
            return new LatLong(doubleSafe.doubleValue(), doubleSafe2.doubleValue());
        }
        return null;
    }

    public static boolean isValid(Double d14, Double d15) {
        return d14 != null && d14.doubleValue() >= -90.0d && d14.doubleValue() <= 90.0d && d15 != null && d15.doubleValue() >= -180.0d && d15.doubleValue() <= 180.0d;
    }

    public double getLatitude() {
        return this.lat;
    }

    public double getLongitude() {
        return this.lng;
    }
}
