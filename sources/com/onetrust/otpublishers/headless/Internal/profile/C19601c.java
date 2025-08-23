package com.onetrust.otpublishers.headless.Internal.profile;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;

/* renamed from: com.onetrust.otpublishers.headless.Internal.profile.c */
/* loaded from: classes11.dex */
public class C19601c implements OTCallback {

    /* renamed from: a */
    public final /* synthetic */ OTCallback f64939a;

    /* renamed from: b */
    public final /* synthetic */ String f64940b;

    /* renamed from: c */
    public final /* synthetic */ OTPublishersHeadlessSDK f64941c;

    /* renamed from: d */
    public final /* synthetic */ C19602d f64942d;

    public C19601c(C19602d c19602d, OTCallback oTCallback, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        this.f64942d = c19602d;
        this.f64939a = oTCallback;
        this.f64940b = str;
        this.f64941c = oTPublishersHeadlessSDK;
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTCallback
    public void onFailure(@NonNull OTResponse oTResponse) {
        this.f64942d.m55483d(this.f64940b, this.f64941c, this.f64939a);
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTCallback
    public void onSuccess(@NonNull OTResponse oTResponse) {
        OTLogger.m55341a(3, "MultiprofileConsent", "Switch profile with data download successful, returning app callback.");
        OTCallback oTCallback = this.f64939a;
        if (oTCallback != null) {
            oTCallback.onSuccess(oTResponse);
        }
    }
}
