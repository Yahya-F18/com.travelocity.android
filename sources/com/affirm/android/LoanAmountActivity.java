package com.affirm.android;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.affirm.android.model.Checkout;
import com.affirm.android.widget.MoneyFormattedEditText;
import com.affirm.android.widget.NumericKeyboardView;
import org.joda.money.Money;

/* loaded from: classes12.dex */
public class LoanAmountActivity extends AppCompatActivity {
    private String caas;
    private int cardAuthWindow;
    private Checkout checkout;
    private MoneyFormattedEditText loanAmountEditText;

    private static Intent buildIntent(@NonNull Activity activity, @NonNull Checkout checkout, String str, int i14) {
        Intent intent = new Intent(activity, (Class<?>) LoanAmountActivity.class);
        intent.putExtra("checkout_extra", checkout);
        intent.putExtra("checkout_caas_extra", str);
        intent.putExtra("checkout_card_auth_window", i14);
        return intent;
    }

    public static void startActivity(@NonNull Activity activity, int i14, @NonNull Checkout checkout, String str, int i15) {
        activity.startActivityForResult(buildIntent(activity, checkout, str, i15), i14);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i14, int i15, Intent intent) {
        super.onActivityResult(i14, i15, intent);
        setResult(i15, intent);
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (bundle != null) {
            this.checkout = (Checkout) bundle.getParcelable("checkout_extra");
            this.caas = bundle.getString("checkout_caas_extra");
            this.cardAuthWindow = bundle.getInt("checkout_card_auth_window", -1);
        } else {
            this.checkout = (Checkout) getIntent().getParcelableExtra("checkout_extra");
            this.caas = getIntent().getStringExtra("checkout_caas_extra");
            this.cardAuthWindow = getIntent().getIntExtra("checkout_card_auth_window", -1);
        }
        super.onCreate(bundle);
        setContentView(C8555R.layout.activity_loan_amount);
        setSupportActionBar((Toolbar) findViewById(C8555R.id.toolbar));
        getSupportActionBar().mo5023x(C8555R.drawable.affirm_ic_baseline_close_black);
        getSupportActionBar().mo5019t(true);
        getSupportActionBar().mo5021v(false);
        NumericKeyboardView numericKeyboardView = (NumericKeyboardView) findViewById(C8555R.id.keyboard);
        MoneyFormattedEditText moneyFormattedEditText = (MoneyFormattedEditText) findViewById(C8555R.id.loanAmountEditText);
        this.loanAmountEditText = moneyFormattedEditText;
        moneyFormattedEditText.setText(String.valueOf(this.checkout.total().intValue() / 100));
        numericKeyboardView.setTarget(this.loanAmountEditText);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C8555R.menu.menu_loan_amount, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
            return true;
        }
        if (menuItem.getItemId() == C8555R.id.menu_next) {
            Money raw = this.loanAmountEditText.getRaw();
            if (!raw.m182436l()) {
                Affirm.startVcnCheckout(this, this.checkout, this.caas, raw, true, this.cardAuthWindow);
                return true;
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("checkout_extra", this.checkout);
        bundle.putString("checkout_caas_extra", this.caas);
        bundle.putInt("checkout_card_auth_window", this.cardAuthWindow);
    }

    public static void startActivity(@NonNull Fragment fragment, int i14, @NonNull Checkout checkout, String str, int i15) {
        fragment.startActivityForResult(buildIntent(fragment.requireActivity(), checkout, str, i15), i14);
    }
}
