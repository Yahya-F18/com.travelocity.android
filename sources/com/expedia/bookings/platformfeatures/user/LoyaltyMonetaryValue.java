package com.expedia.bookings.platformfeatures.user;

import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.platformfeatures.json.JSONable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LoyaltyMonetaryValue.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\bB!\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\rJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\nJ\n\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/user/LoyaltyMonetaryValue;", "Lcom/expedia/bookings/platformfeatures/Money;", "Lcom/expedia/bookings/platformfeatures/json/JSONable;", "obj", "Lorg/json/JSONObject;", "<init>", "(Lorg/json/JSONObject;)V", "money", "(Lcom/expedia/bookings/platformfeatures/Money;)V", "amount", "", "currencyCode", "formattedPrice", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "apiFormattedPrice", "setApiFormattedPrice", "", "getFormattedMoney", "toJson", "fromJson", "", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LoyaltyMonetaryValue extends Money implements JSONable {
    private String apiFormattedPrice;

    public LoyaltyMonetaryValue(@NotNull JSONObject obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        fromJson(obj);
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    public boolean fromJson(JSONObject obj) {
        if (obj == null) {
            return false;
        }
        setAmount(obj.optString("amount", ""));
        setCurrency(obj.optString("currencyCode", ""));
        this.apiFormattedPrice = obj.optString("formattedPrice", "");
        return true;
    }

    @Override // com.expedia.bookings.platformfeatures.Money
    /* renamed from: getFormattedMoney, reason: from getter */
    public String getApiFormattedPrice() {
        return this.apiFormattedPrice;
    }

    public final void setApiFormattedPrice(@NotNull String apiFormattedPrice) {
        Intrinsics.checkNotNullParameter(apiFormattedPrice, "apiFormattedPrice");
        this.apiFormattedPrice = apiFormattedPrice;
    }

    @Override // com.expedia.bookings.platformfeatures.json.JSONable
    @NotNull
    public JSONObject toJson() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("amount", getAmount());
            jSONObject.put("currencyCode", getCurrency());
            jSONObject.put("formattedPrice", this.apiFormattedPrice);
            return jSONObject;
        } catch (JSONException e14) {
            throw new RuntimeException(e14);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoyaltyMonetaryValue(@NotNull Money money) {
        super(money.amount, money.currencyCode);
        Intrinsics.checkNotNullParameter(money, "money");
    }

    public LoyaltyMonetaryValue(@NotNull String amount, @NotNull String currencyCode, @NotNull String formattedPrice) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(formattedPrice, "formattedPrice");
        setAmount(amount);
        setCurrency(currencyCode);
        setApiFormattedPrice(formattedPrice);
    }
}
