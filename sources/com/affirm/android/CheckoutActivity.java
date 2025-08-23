package com.affirm.android;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.affirm.android.Affirm;
import com.affirm.android.model.Checkout;

/* loaded from: classes12.dex */
public class CheckoutActivity extends CheckoutBaseActivity implements Affirm.CheckoutCallbacks {
    private static Intent buildIntent(@NonNull Activity activity, @NonNull Checkout checkout, String str, int i14) {
        Intent intent = new Intent(activity, (Class<?>) CheckoutActivity.class);
        intent.putExtra("checkout_extra", checkout);
        intent.putExtra("checkout_caas_extra", str);
        intent.putExtra("checkout_card_auth_window", i14);
        return intent;
    }

    public static void startActivity(@NonNull Activity activity, int i14, @NonNull Checkout checkout, String str, int i15) {
        AffirmActivity.startForResult(activity, buildIntent(activity, checkout, str, i15), i14);
    }

    @Override // com.affirm.android.Affirm.CheckoutCallbacks
    public void onAffirmCheckoutCancelled() {
        finishWithCancellation();
    }

    @Override // com.affirm.android.Affirm.CheckoutCallbacks
    public void onAffirmCheckoutError(String str) {
        finishWithError(str);
    }

    @Override // com.affirm.android.Affirm.CheckoutCallbacks
    public void onAffirmCheckoutSuccess(@NonNull String str) {
        finishWithToken(str);
    }

    @Override // com.affirm.android.CheckoutBaseActivity
    public boolean useVCN() {
        return false;
    }

    public static void startActivity(@NonNull Fragment fragment, int i14, @NonNull Checkout checkout, String str, int i15) {
        AffirmActivity.startForResult(fragment, buildIntent(fragment.requireActivity(), checkout, str, i15), i14);
    }
}
