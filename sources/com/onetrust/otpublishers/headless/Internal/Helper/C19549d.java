package com.onetrust.otpublishers.headless.Internal.Helper;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Network.C19584g;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.d */
/* loaded from: classes11.dex */
public class C19549d implements OTCallback {

    /* renamed from: a */
    public final /* synthetic */ OTCallback f64791a;

    /* renamed from: b */
    public final /* synthetic */ C19584g f64792b;

    /* renamed from: c */
    public final /* synthetic */ String f64793c;

    /* renamed from: d */
    public final /* synthetic */ OTResponse f64794d;

    public C19549d(C19551e c19551e, OTCallback oTCallback, C19584g c19584g, String str, OTResponse oTResponse) {
        this.f64791a = oTCallback;
        this.f64792b = c19584g;
        this.f64793c = str;
        this.f64794d = oTResponse;
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTCallback
    public void onFailure(@NonNull OTResponse oTResponse) {
        this.f64792b.m55367i(this.f64793c, this.f64791a, this.f64794d);
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTCallback
    public void onSuccess(@NonNull OTResponse oTResponse) {
        OTCallback oTCallback = this.f64791a;
        if (oTCallback != null) {
            oTCallback.onSuccess(oTResponse);
        }
    }
}
