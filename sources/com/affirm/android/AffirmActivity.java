package com.affirm.android;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.affirm.android.model.CardDetails;
import com.affirm.android.model.VcnReason;

/* loaded from: classes12.dex */
abstract class AffirmActivity extends AppCompatActivity {
    public static void startForResult(@NonNull Activity activity, @NonNull Intent intent, int i14) {
        activity.startActivityForResult(intent, i14);
    }

    public void finishWithCancellation() {
        setResult(0);
        finish();
    }

    public void finishWithCardDetail(@NonNull CardDetails cardDetails) {
        Intent intent = new Intent();
        intent.putExtra("credit_details", cardDetails);
        setResult(-1, intent);
        finish();
    }

    public void finishWithError(String str) {
        Intent intent = new Intent();
        intent.putExtra("checkout_error", str);
        setResult(-8575, intent);
        finish();
    }

    public void finishWithPrequalError(String str) {
        Intent intent = new Intent();
        intent.putExtra("prequal_error", str);
        setResult(-8575, intent);
        finish();
    }

    public void finishWithToken(String str) {
        Intent intent = new Intent();
        intent.putExtra("checkout_token", str);
        setResult(-1, intent);
        finish();
    }

    public void finishWithVcnReason(@NonNull VcnReason vcnReason) {
        Intent intent = new Intent();
        intent.putExtra("vcn_reason", vcnReason);
        setResult(0, intent);
        finish();
    }

    public static void startForResult(@NonNull Fragment fragment, @NonNull Intent intent, int i14) {
        fragment.startActivityForResult(intent, i14);
    }
}
