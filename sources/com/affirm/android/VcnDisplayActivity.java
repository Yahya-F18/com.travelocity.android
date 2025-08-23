package com.affirm.android;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.affirm.android.model.CardDetailsInner;
import com.affirm.android.model.Checkout;
import com.affirm.android.widget.CountDownTimerView;
import com.affirm.android.widget.VCNCardView;
import java.util.Locale;

/* loaded from: classes12.dex */
public class VcnDisplayActivity extends AppCompatActivity {
    private String caas;
    private Checkout checkout;

    private static Intent buildIntent(@NonNull Activity activity, @NonNull Checkout checkout, String str) {
        Intent intent = new Intent(activity, (Class<?>) VcnDisplayActivity.class);
        intent.putExtra("checkout_extra", checkout);
        intent.putExtra("checkout_caas_extra", str);
        return intent;
    }

    private void finishWithCardDetails() {
        Intent intent = new Intent();
        intent.putExtra("credit_details", AffirmPlugins.get().getCachedCardDetails().getCardDetails());
        setResult(-1, intent);
        finish();
    }

    /* renamed from: o */
    public static /* synthetic */ void m34706o(VcnDisplayActivity vcnDisplayActivity, CardDetailsInner cardDetailsInner, View view) {
        ((ClipboardManager) vcnDisplayActivity.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("", cardDetailsInner.getCardDetails().number()));
        vcnDisplayActivity.finishWithCardDetails();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCancelCard() {
        DialogInterfaceC1561c.a aVar = new DialogInterfaceC1561c.a(this);
        aVar.setTitle(C8555R.string.cancel_card);
        aVar.setMessage(getString(C8555R.string.cancel_card_message, AffirmPlugins.get().merchantName()));
        aVar.setPositiveButton(C8555R.string.cancel_card, new DialogInterface.OnClickListener() { // from class: com.affirm.android.l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                this.f43515d.onCancellation();
            }
        });
        aVar.setNegativeButton(C8555R.string.never_mind, new DialogInterface.OnClickListener() { // from class: com.affirm.android.m
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        aVar.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCancellation() {
        setResult(-8576);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEditCard() {
        DialogInterfaceC1561c.a aVar = new DialogInterfaceC1561c.a(this);
        aVar.setTitle(C8555R.string.edit_amount_card);
        aVar.setMessage(C8555R.string.edit_amount_card_message);
        aVar.setPositiveButton(C8555R.string.edit_amount, new DialogInterface.OnClickListener() { // from class: com.affirm.android.j
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                VcnDisplayActivity vcnDisplayActivity = this.f43514d;
                Affirm.startNewVcnCheckoutFlow(vcnDisplayActivity, vcnDisplayActivity.checkout, vcnDisplayActivity.caas);
            }
        });
        aVar.setNegativeButton(C8555R.string.never_mind, new DialogInterface.OnClickListener() { // from class: com.affirm.android.k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        aVar.show();
    }

    /* renamed from: s */
    public static /* synthetic */ void m34710s(final VcnDisplayActivity vcnDisplayActivity, View view) {
        vcnDisplayActivity.getClass();
        DialogInterfaceC1561c.a aVar = new DialogInterfaceC1561c.a(vcnDisplayActivity);
        aVar.setTitle(C8555R.string.edit_amount_or_cancel_card);
        aVar.setPositiveButton(C8555R.string.edit_amount, new DialogInterface.OnClickListener() { // from class: com.affirm.android.n
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                this.f43518d.onEditCard();
            }
        });
        aVar.setNegativeButton(C8555R.string.cancel_card, new DialogInterface.OnClickListener() { // from class: com.affirm.android.o
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                this.f43519d.onCancelCard();
            }
        });
        aVar.setNeutralButton(C8555R.string.never_mind, new DialogInterface.OnClickListener() { // from class: com.affirm.android.p
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        aVar.show();
    }

    private void showQuestionDialog() {
        DialogInterfaceC1561c.a aVar = new DialogInterfaceC1561c.a(this);
        View viewInflate = getLayoutInflater().inflate(C8555R.layout.vcn_how_use_dialog, (ViewGroup) null);
        aVar.setView(viewInflate);
        final DialogInterfaceC1561c dialogInterfaceC1561cCreate = aVar.create();
        viewInflate.findViewById(C8555R.id.how_use_got_it).setOnClickListener(new View.OnClickListener() { // from class: com.affirm.android.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialogInterfaceC1561cCreate.dismiss();
            }
        });
        dialogInterfaceC1561cCreate.show();
    }

    public static void startActivity(@NonNull Activity activity, int i14, @NonNull Checkout checkout, String str) {
        activity.startActivityForResult(buildIntent(activity, checkout, str), i14);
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
        } else {
            this.checkout = (Checkout) getIntent().getParcelableExtra("checkout_extra");
            this.caas = getIntent().getStringExtra("checkout_caas_extra");
        }
        super.onCreate(bundle);
        setContentView(C8555R.layout.activity_vcn_display);
        Toolbar toolbar = (Toolbar) findViewById(C8555R.id.toolbar);
        toolbar.setTitleTextColor(getResources().getColor(C8555R.color.affirm_color_primary));
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().mo5023x(C8555R.drawable.affirm_ic_baseline_close_black);
            getSupportActionBar().mo5019t(true);
            getSupportActionBar().mo5025z(AffirmPlugins.get().merchantName());
        }
        TextView textView = (TextView) findViewById(C8555R.id.vcnShowAmount);
        TextView textView2 = (TextView) findViewById(C8555R.id.vcnCardTip);
        VCNCardView vCNCardView = (VCNCardView) findViewById(C8555R.id.vcnCardView);
        AppCompatButton appCompatButton = (AppCompatButton) findViewById(C8555R.id.vcnCopyCardNumber);
        TextView textView3 = (TextView) findViewById(C8555R.id.vcnEditOrCancel);
        CountDownTimerView countDownTimerView = (CountDownTimerView) findViewById(C8555R.id.vcnCountdown);
        textView.setText(String.format(Locale.ROOT, "$%.2f", Float.valueOf(this.checkout.total().intValue() / 100.0f)));
        String strCardTip = AffirmPlugins.get().cardTip();
        if (TextUtils.isEmpty(strCardTip)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(strCardTip);
            textView2.setVisibility(0);
        }
        final CardDetailsInner cachedCardDetails = AffirmPlugins.get().getCachedCardDetails();
        vCNCardView.setVcn(cachedCardDetails.getCardDetails());
        countDownTimerView.start(cachedCardDetails.getExpirationDate());
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.affirm.android.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VcnDisplayActivity.m34710s(this.f43520d, view);
            }
        });
        appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: com.affirm.android.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VcnDisplayActivity.m34706o(this.f43521d, cachedCardDetails, view);
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C8555R.menu.menu_vcn_display, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onCancellation();
            return true;
        }
        if (menuItem.getItemId() != C8555R.id.menu_question) {
            return super.onOptionsItemSelected(menuItem);
        }
        showQuestionDialog();
        return true;
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("checkout_extra", this.checkout);
        bundle.putString("checkout_caas_extra", this.caas);
    }

    public static void startActivity(@NonNull Fragment fragment, int i14, @NonNull Checkout checkout, String str) {
        fragment.startActivityForResult(buildIntent(fragment.requireActivity(), checkout, str), i14);
    }
}
