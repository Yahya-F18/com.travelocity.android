package com.affirm.android;

import androidx.annotation.NonNull;
import com.affirm.android.exception.AffirmException;
import com.affirm.android.model.CheckoutResponse;

/* loaded from: classes12.dex */
interface InnerCheckoutCallback {
    void onError(@NonNull AffirmException affirmException);

    void onSuccess(@NonNull CheckoutResponse checkoutResponse);
}
