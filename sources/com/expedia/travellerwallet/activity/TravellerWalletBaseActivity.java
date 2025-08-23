package com.expedia.travellerwallet.activity;

import android.os.Bundle;
import com.expedia.travellerwallet.C17998R;
import kotlin.Metadata;

/* compiled from: TravellerWalletBaseActivity.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, m122960d2 = {"Lcom/expedia/travellerwallet/activity/TravellerWalletBaseActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "traveller-wallet_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TravellerWalletBaseActivity extends Hilt_TravellerWalletBaseActivity {
    public static final int $stable = 0;

    @Override // com.expedia.travellerwallet.activity.Hilt_TravellerWalletBaseActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C17998R.layout.traveller_wallet_base_page_activity_layout);
    }
}
