package com.expedia.bookings.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.AbstractC1559a;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.p063eg.android.p064ui.components.TextView;
import jr3.C37921a;

/* loaded from: classes3.dex */
public class RestrictedProfileActivity extends AbstractAppCompatActivity {
    public static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) RestrictedProfileActivity.class);
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C9869R.layout.activity_restricted_profile);
        AbstractC1559a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mo5020u(true);
            supportActionBar.mo5019t(true);
        }
        ((TextView) C10637Ui.findView(this, C9869R.id.restricted_profile_message)).setText(C37921a.m113651c(this, C9869R.string.restricted_profile_sign_in_message_TEMPLATE).m113662l("brand", getString(C9869R.string.brand_name)).m113657b());
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }
}
