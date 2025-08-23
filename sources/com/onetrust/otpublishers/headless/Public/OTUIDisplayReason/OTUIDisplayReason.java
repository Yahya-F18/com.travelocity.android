package com.onetrust.otpublishers.headless.Public.OTUIDisplayReason;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;

/* loaded from: classes11.dex */
public class OTUIDisplayReason {

    /* renamed from: a */
    public final String f65061a;

    /* renamed from: b */
    public final int f65062b;

    /* renamed from: c */
    public final String f65063c;

    public OTUIDisplayReason(int i14, @NonNull String str) {
        this.f65062b = i14;
        this.f65063c = str;
        this.f65061a = i14 + " - " + str;
    }

    public int getResponseCode() {
        return this.f65062b;
    }

    @NonNull
    public String getResponseMessage() {
        return this.f65063c;
    }

    @NonNull
    public String logReason() {
        return this.f65061a;
    }

    @NonNull
    public String toString() {
        return "OTUIDisplayReason{logMessage='" + this.f65061a + "', responseCode=" + this.f65062b + ", responseMessage='" + this.f65063c + "'}";
    }

    @NonNull
    public static String getResponseMessage(int i14) {
        switch (i14) {
            case 101:
                break;
            case 102:
                break;
            case 103:
                break;
            case 104:
                break;
            case 105:
                break;
            case 106:
                break;
            case 107:
                break;
            case 108:
                break;
            case 109:
                break;
            case 110:
                break;
            case OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED /* 111 */:
                break;
            default:
                switch (i14) {
                }
        }
        return "Displaying OT Banner because new category or purpose addition is detected.";
    }
}
