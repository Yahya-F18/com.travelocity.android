package com.expedia.bookings.platformfeatures.pos;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: SupportPhoneNumber.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/pos/SupportPhoneNumber;", "", "jsonData", "Lorg/json/JSONObject;", "<init>", "(Lorg/json/JSONObject;)V", "supportNumberPhone", "", "supportNumberTablet", "getPhoneNumberForTabletDevice", "getPhoneNumberForPhoneDevice", "getPhoneNumberForDevice", "isTablet", "", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SupportPhoneNumber {

    @NotNull
    private final String supportNumberPhone;

    @NotNull
    private final String supportNumberTablet;

    public SupportPhoneNumber(JSONObject jSONObject) {
        if (jSONObject == null) {
            this.supportNumberPhone = "";
            this.supportNumberTablet = "";
            return;
        }
        String strOptString = jSONObject.optString("Android", "");
        String strOptString2 = jSONObject.optString("AndroidTablet", "");
        String strOptString3 = jSONObject.optString("*", "");
        Intrinsics.m123812g(strOptString);
        this.supportNumberPhone = strOptString.length() <= 0 ? strOptString3 : strOptString;
        Intrinsics.m123812g(strOptString2);
        this.supportNumberTablet = strOptString2.length() <= 0 ? strOptString3 : strOptString2;
    }

    @NotNull
    public final String getPhoneNumberForDevice(boolean isTablet) {
        return isTablet ? this.supportNumberTablet : this.supportNumberPhone;
    }

    @NotNull
    /* renamed from: getPhoneNumberForPhoneDevice, reason: from getter */
    public final String getSupportNumberPhone() {
        return this.supportNumberPhone;
    }

    @NotNull
    /* renamed from: getPhoneNumberForTabletDevice, reason: from getter */
    public final String getSupportNumberTablet() {
        return this.supportNumberTablet;
    }
}
