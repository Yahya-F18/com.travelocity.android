package com.affirm.android;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.affirm.android.Affirm;
import com.affirm.android.ModalFragment;
import java.math.BigDecimal;

/* loaded from: classes12.dex */
public class ModalActivity extends AffirmActivity implements Affirm.PrequalCallbacks {
    private BigDecimal amount;
    private String modalId;
    private String pageType;
    private String promoId;
    private ModalFragment.ModalType type;

    private static Intent buildIntent(@NonNull Activity activity, BigDecimal bigDecimal, ModalFragment.ModalType modalType, String str, String str2, String str3) {
        Intent intent = new Intent(activity, (Class<?>) ModalActivity.class);
        intent.putExtra("AMOUNT", bigDecimal);
        intent.putExtra("TYPE_EXTRA", modalType);
        if (str == null) {
            str = "";
        }
        intent.putExtra("MODAL_ID", str);
        if (str2 == null) {
            str2 = "";
        }
        intent.putExtra("PAGE_TYPE", str2);
        if (str3 == null) {
            str3 = "";
        }
        intent.putExtra("PROMO_ID", str3);
        return intent;
    }

    public static void startActivity(@NonNull Activity activity, int i14, BigDecimal bigDecimal, ModalFragment.ModalType modalType, String str, String str2, String str3) {
        AffirmActivity.startForResult(activity, buildIntent(activity, bigDecimal, modalType, str, str2, str3), i14);
    }

    @Override // com.affirm.android.Affirm.PrequalCallbacks
    public void onAffirmPrequalError(String str) {
        finishWithPrequalError(str);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.amount = (BigDecimal) bundle.getSerializable("AMOUNT");
            this.type = (ModalFragment.ModalType) bundle.getSerializable("TYPE_EXTRA");
            this.modalId = bundle.getString("MODAL_ID");
            this.pageType = bundle.getString("PAGE_TYPE");
            this.promoId = bundle.getString("PROMO_ID");
        } else {
            this.amount = (BigDecimal) getIntent().getSerializableExtra("AMOUNT");
            this.type = (ModalFragment.ModalType) getIntent().getSerializableExtra("TYPE_EXTRA");
            this.modalId = getIntent().getStringExtra("MODAL_ID");
            this.pageType = getIntent().getStringExtra("PAGE_TYPE");
            this.promoId = getIntent().getStringExtra("PROMO_ID");
        }
        ModalFragment.newInstance(this, android.R.id.content, this.amount, this.type, this.modalId, this.pageType, this.promoId);
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("AMOUNT", this.amount);
        bundle.putSerializable("TYPE_EXTRA", this.type);
        String str = this.modalId;
        if (str == null) {
            str = "";
        }
        bundle.putString("MODAL_ID", str);
        String str2 = this.pageType;
        if (str2 == null) {
            str2 = "";
        }
        bundle.putString("PAGE_TYPE", str2);
        String str3 = this.promoId;
        bundle.putString("PROMO_ID", str3 != null ? str3 : "");
    }

    public static void startActivity(@NonNull Fragment fragment, int i14, BigDecimal bigDecimal, ModalFragment.ModalType modalType, String str, String str2, String str3) {
        AffirmActivity.startForResult(fragment, buildIntent(fragment.requireActivity(), bigDecimal, modalType, str, str2, str3), i14);
    }
}
