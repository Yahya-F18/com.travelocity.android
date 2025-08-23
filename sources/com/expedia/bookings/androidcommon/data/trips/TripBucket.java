package com.expedia.bookings.androidcommon.data.trips;

import com.expedia.bookings.androidcommon.data.AirAttach;
import com.expedia.bookings.androidcommon.data.TripBucketItemFlightV2;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.json.JSONUtils;
import com.expedia.bookings.platformfeatures.json.JSONable;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TripBucket implements JSONable {
    private AirAttach mAirAttach;
    private List<TripBucketItem> mItems = new LinkedList();
    private int mRefreshCount;

    private void addBucket(TripBucketItem tripBucketItem) {
        this.mRefreshCount++;
        this.mItems.add(tripBucketItem);
    }

    private int getIndexOf(LineOfBusiness lineOfBusiness) {
        for (int i14 = 0; i14 < this.mItems.size(); i14++) {
            if (this.mItems.get(i14).getLineOfBusiness() == lineOfBusiness) {
                return i14;
            }
        }
        return -1;
    }

    public void add(TripBucketItemFlightV2 tripBucketItemFlightV2) {
        addBucket(tripBucketItemFlightV2);
    }

    public void clear() {
        this.mRefreshCount = 0;
        this.mItems.clear();
    }

    public void clearAirAttach() {
        this.mAirAttach = null;
    }

    public void clearFlight() {
        clear(LineOfBusiness.FLIGHTS);
    }

    public void clearLX() {
        clear(LineOfBusiness.f48938LX);
    }

    public void clearPackages() {
        clear(LineOfBusiness.PACKAGES);
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public boolean fromJson(JSONObject jSONObject) {
        this.mAirAttach = (AirAttach) JSONUtils.getJSONable(jSONObject, "airAttach", AirAttach.class);
        return true;
    }

    public AirAttach getAirAttach() {
        return this.mAirAttach;
    }

    public TripBucketItemFlightV2 getFlightV2() {
        int indexOf = getIndexOf(LineOfBusiness.FLIGHTS);
        if (indexOf == -1) {
            return null;
        }
        return (TripBucketItemFlightV2) this.mItems.get(indexOf);
    }

    public TripBucketItem getItem(LineOfBusiness lineOfBusiness) {
        int indexOf = getIndexOf(lineOfBusiness);
        if (indexOf == -1) {
            return null;
        }
        return this.mItems.get(indexOf);
    }

    public boolean isEmpty() {
        return this.mItems.size() < 1;
    }

    public void remove(int i14) {
        if (i14 < 0 || i14 >= this.mItems.size()) {
            return;
        }
        this.mItems.remove(i14);
        int i15 = this.mRefreshCount;
        if (i15 > 0) {
            this.mRefreshCount = i15 - 1;
        }
    }

    public boolean setAirAttach(AirAttach airAttach) {
        AirAttach airAttach2 = this.mAirAttach;
        if (airAttach2 != null && airAttach2.isAirAttachQualified() && !this.mAirAttach.getExpirationDate().isBefore(airAttach.getExpirationDate())) {
            return false;
        }
        this.mAirAttach = airAttach;
        return true;
    }

    public int size() {
        return this.mItems.size();
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public JSONObject toJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONUtils.putJSONable(jSONObject, "airAttach", this.mAirAttach);
            return jSONObject;
        } catch (JSONException e14) {
            Log.m40558e("TripBucket toJson() failed", e14);
            return null;
        }
    }

    public void clear(LineOfBusiness lineOfBusiness) {
        for (int i14 = 0; i14 < this.mItems.size(); i14++) {
            while (i14 < this.mItems.size() && this.mItems.get(i14).getLineOfBusiness() == lineOfBusiness) {
                remove(i14);
            }
        }
    }
}
