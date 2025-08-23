package com.expedia.bookings.data.insurance;

import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public class InsuranceTripParams {
    private String insuranceProductId;
    private String tripId;

    public InsuranceTripParams(@NotNull String str) {
        this(str, null);
    }

    @NotNull
    public Map<String, Object> toQueryMap() {
        HashMap map = new HashMap();
        String str = this.insuranceProductId;
        if (str != null) {
            map.put("insuranceProductId", str);
        }
        map.put("tripId", this.tripId);
        return map;
    }

    public InsuranceTripParams(@NotNull String str, String str2) {
        this.tripId = str;
        this.insuranceProductId = str2;
    }
}
