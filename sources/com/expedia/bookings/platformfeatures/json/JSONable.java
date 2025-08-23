package com.expedia.bookings.platformfeatures.json;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface JSONable {
    boolean fromJson(JSONObject jSONObject);

    JSONObject toJson();
}
