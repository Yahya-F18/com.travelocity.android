package com.expedia.bookings.androidcommon.flights.data;

import com.expedia.bookings.androidcommon.calendar.calendarpicker.CalendarUtils;
import com.expedia.bookings.platformfeatures.json.JSONUtils;
import com.expedia.bookings.platformfeatures.json.JSONable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.joda.time.DateTime;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class FlightRoutes implements JSONable {
    private static final long STALE_TIMEOUT = TimeUnit.DAYS.toMillis(1);
    private Map<String, Airport> mAirports = new HashMap();
    private Map<String, List<String>> mRoutes = new HashMap();
    private long mTimestamp;

    public void addAirport(Airport airport) {
        this.mAirports.put(airport.mAirportCode, airport);
    }

    public void addRoutes(String str, List<String> list) {
        this.mRoutes.put(str, list);
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public boolean fromJson(JSONObject jSONObject) {
        Iterator it = JSONUtils.getJSONableList(jSONObject, "airports", Airport.class).iterator();
        while (it.hasNext()) {
            addAirport((Airport) it.next());
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("routes");
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            addRoutes(next, JSONUtils.getStringList(jSONObjectOptJSONObject, next));
        }
        this.mTimestamp = jSONObject.optLong("timestamp");
        return true;
    }

    public Airport getAirport(String str) {
        return this.mAirports.get(str);
    }

    public Collection<Airport> getAirports(Collection<String> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(this.mAirports.get(it.next()));
        }
        return arrayList;
    }

    public Collection<Airport> getAllDestinations() {
        HashSet hashSet = new HashSet();
        Iterator<String> it = this.mRoutes.keySet().iterator();
        while (it.hasNext()) {
            hashSet.addAll(getDestinations(it.next()));
        }
        return hashSet;
    }

    public Collection<Airport> getDestinations(String str) {
        return getAirports(this.mRoutes.get(str));
    }

    public Collection<Airport> getOrigins() {
        return getAirports(this.mRoutes.keySet());
    }

    public boolean isExpired() {
        return CalendarUtils.isExpired(this.mTimestamp, STALE_TIMEOUT);
    }

    public void markCreationTime() {
        this.mTimestamp = DateTime.now().getMillis();
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public JSONObject toJson() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            com.expedia.bookings.androidcommon.json.JSONUtils.putJSONableList(jSONObject, "airports", this.mAirports.values());
            JSONObject jSONObject2 = new JSONObject();
            for (String str : this.mRoutes.keySet()) {
                JSONUtils.putStringList(jSONObject2, str, this.mRoutes.get(str));
            }
            jSONObject.put("routes", jSONObject2);
            jSONObject.put("timestamp", this.mTimestamp);
            return jSONObject;
        } catch (JSONException e14) {
            throw new RuntimeException(e14);
        }
    }
}
