package com.expedia.bookings.data;

import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.data.user.User;
import com.expedia.bookings.platformfeatures.json.JSONUtils;
import com.expedia.bookings.platformfeatures.json.JSONable;
import com.expedia.bookings.platformfeatures.user.Traveler;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SignInResponse extends Response implements JSONable {
    private boolean mSuccess;
    private User mUser;

    @Override // com.expedia.bookings.data.Response, com.expedia.bookings.platformfeatures.json.JSONable
    public boolean fromJson(JSONObject jSONObject) {
        super.fromJson(jSONObject);
        this.mSuccess = jSONObject.optBoolean("success", false);
        this.mUser = (User) JSONUtils.getJSONable(jSONObject, RewardsTrackingProviderFactoryKt.USER, User.class);
        return true;
    }

    public Traveler getTraveler() {
        User user = this.mUser;
        if (user != null) {
            return user.getPrimaryTraveler();
        }
        return null;
    }

    public User getUser() {
        return this.mUser;
    }

    @Override // com.expedia.bookings.data.Response
    public boolean isSuccess() {
        return !hasErrors() && this.mSuccess;
    }

    public void setSuccess(boolean z14) {
        this.mSuccess = z14;
    }

    public void setUser(User user) {
        this.mUser = user;
    }

    @Override // com.expedia.bookings.data.Response, com.expedia.bookings.platformfeatures.json.JSONable
    public JSONObject toJson() throws JSONException {
        JSONObject json = super.toJson();
        if (json == null) {
            return null;
        }
        try {
            json.putOpt("success", Boolean.valueOf(this.mSuccess));
            JSONUtils.putJSONable(json, RewardsTrackingProviderFactoryKt.USER, this.mUser);
            return json;
        } catch (JSONException e14) {
            Log.m40558e("Could not convert SignInResponse to JSON", e14);
            return null;
        }
    }
}
