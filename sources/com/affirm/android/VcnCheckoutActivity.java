package com.affirm.android;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.affirm.android.Affirm;
import com.affirm.android.model.CardDetails;
import com.affirm.android.model.CardDetailsInner;
import com.affirm.android.model.Checkout;
import com.affirm.android.model.VcnReason;
import java.util.Calendar;
import org.joda.money.Money;

/* loaded from: classes12.dex */
public class VcnCheckoutActivity extends CheckoutBaseActivity implements Affirm.VcnCheckoutCallbacks {
    private static Intent buildIntent(@NonNull Activity activity, @NonNull Checkout checkout, String str, Money money, int i14, boolean z14) {
        Intent intent = new Intent(activity, (Class<?>) VcnCheckoutActivity.class);
        intent.putExtra("checkout_extra", checkout);
        intent.putExtra("checkout_caas_extra", str);
        intent.putExtra("checkout_money", money);
        intent.putExtra("new_flow", z14);
        intent.putExtra("checkout_card_auth_window", i14);
        return intent;
    }

    public static void startActivity(@NonNull Activity activity, int i14, @NonNull Checkout checkout, String str, Money money, int i15, boolean z14) {
        AffirmActivity.startForResult(activity, buildIntent(activity, checkout, str, money, i15, z14), i14);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i14, int i15, Intent intent) {
        super.onActivityResult(i14, i15, intent);
        setResult(i15, intent);
        finish();
    }

    @Override // com.affirm.android.Affirm.VcnCheckoutCallbacks
    public void onAffirmVcnCheckoutCancelled() {
        finishWithCancellation();
    }

    @Override // com.affirm.android.Affirm.VcnCheckoutCallbacks
    public void onAffirmVcnCheckoutCancelledReason(@NonNull VcnReason vcnReason) {
        finishWithVcnReason(vcnReason);
    }

    @Override // com.affirm.android.Affirm.VcnCheckoutCallbacks
    public void onAffirmVcnCheckoutError(String str) {
        finishWithError(str);
    }

    @Override // com.affirm.android.Affirm.VcnCheckoutCallbacks
    public void onAffirmVcnCheckoutSuccess(@NonNull CardDetails cardDetails) {
        if (!this.newFlow) {
            finishWithCardDetail(cardDetails);
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(10, 24);
        AffirmPlugins.get().setCacheCardDetails(new CardDetailsInner(cardDetails, calendar.getTime()));
        Affirm.startVcnDisplay(this, this.checkout, this.caas);
    }

    @Override // com.affirm.android.CheckoutBaseActivity
    public boolean useVCN() {
        return true;
    }

    public static void startActivity(@NonNull Fragment fragment, int i14, @NonNull Checkout checkout, String str, Money money, int i15, boolean z14) {
        AffirmActivity.startForResult(fragment, buildIntent(fragment.requireActivity(), checkout, str, money, i15, z14), i14);
    }
}
