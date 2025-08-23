package com.expedia.bookings.platformfeatures.user;

import com.expedia.bookings.platformfeatures.json.JSONExtensionsKt;
import com.expedia.bookings.platformfeatures.json.JSONable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LoyaltyTierCreditsInfo.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\b\u0010\u0014\u001a\u00020\u0003H\u0016J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/user/LoyaltyTierCreditsInfo;", "Lcom/expedia/bookings/platformfeatures/json/JSONable;", "obj", "Lorg/json/JSONObject;", "<init>", "(Lorg/json/JSONObject;)V", "hotelNights", "", "tierName", "", "(ILjava/lang/String;)V", "getHotelNights", "()Ljava/lang/Integer;", "setHotelNights", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTierName", "()Ljava/lang/String;", "setTierName", "(Ljava/lang/String;)V", "toJson", "fromJson", "", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LoyaltyTierCreditsInfo implements JSONable {
    private Integer hotelNights;
    private String tierName;

    public LoyaltyTierCreditsInfo(@NotNull JSONObject obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        fromJson(obj);
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public boolean fromJson(JSONObject obj) {
        if (obj == null) {
            return false;
        }
        this.hotelNights = Integer.valueOf(obj.optInt("hotelNights", 0));
        this.tierName = JSONExtensionsKt.optStringNullFallback(obj, "tierName");
        return true;
    }

    public final Integer getHotelNights() {
        return this.hotelNights;
    }

    public final String getTierName() {
        return this.tierName;
    }

    public final void setHotelNights(Integer num) {
        this.hotelNights = num;
    }

    public final void setTierName(String str) {
        this.tierName = str;
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    @NotNull
    public JSONObject toJson() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("hotelNights", this.hotelNights);
            jSONObject.putOpt("tierName", this.tierName);
            return jSONObject;
        } catch (JSONException e14) {
            throw new RuntimeException(e14);
        }
    }

    public LoyaltyTierCreditsInfo(int i14, String str) {
        this.hotelNights = Integer.valueOf(i14);
        this.tierName = str;
    }
}
