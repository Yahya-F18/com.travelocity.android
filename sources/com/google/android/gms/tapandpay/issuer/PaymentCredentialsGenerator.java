package com.google.android.gms.tapandpay.issuer;

import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
/* loaded from: classes10.dex */
public interface PaymentCredentialsGenerator {
    @NonNull
    GetPaymentCredentialsResponse generate(@NonNull GetPaymentCredentialsRequest getPaymentCredentialsRequest);

    boolean getGoogleOpaquePaymentCardSupported();
}
