package com.onetrust.otpublishers.headless.Public.Response;

import androidx.annotation.NonNull;

/* loaded from: classes11.dex */
public class OTResponse {

    /* renamed from: a */
    public final String f65064a;

    /* renamed from: b */
    public final int f65065b;

    /* renamed from: c */
    public final String f65066c;

    /* renamed from: d */
    public final String f65067d;

    public OTResponse(@NonNull String str, int i14, @NonNull String str2, String str3) {
        this.f65064a = str;
        this.f65065b = i14;
        this.f65066c = str2;
        this.f65067d = str3;
    }

    public int getResponseCode() {
        return this.f65065b;
    }

    public String getResponseData() {
        return this.f65067d;
    }

    @NonNull
    public String getResponseMessage() {
        return this.f65066c;
    }

    @NonNull
    public String getResponseType() {
        return this.f65064a;
    }

    @NonNull
    public String toString() {
        return "OTResponse{responseType='" + this.f65064a + "', responseCode=" + this.f65065b + ", responseMessage='" + this.f65066c + "', responseData='" + this.f65067d + "'}";
    }
}
