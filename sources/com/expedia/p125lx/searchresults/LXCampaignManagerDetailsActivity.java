package com.expedia.p125lx.searchresults;

import android.os.Bundle;
import android.widget.TextView;
import com.expedia.bookings.androidcommon.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.p125lx.C16007R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LXCampaignManagerDetailsActivity.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, m122960d2 = {"Lcom/expedia/lx/searchresults/LXCampaignManagerDetailsActivity;", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LXCampaignManagerDetailsActivity extends UDSFullScreenDialogActivity {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C16007R.layout.lx_campaign_manager_details);
        String stringExtra = getIntent().getStringExtra("TITLE");
        TextView textView = (TextView) findViewById(C16007R.id.campaign_details);
        Intrinsics.m123812g(textView);
        HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
        String stringExtra2 = getIntent().getStringExtra("TEXT");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        TextViewExtensionsKt.setTextAndVisibility(textView, htmlCompat.fromHtml(stringExtra2));
        if (stringExtra != null) {
            setToolbarTitle(stringExtra);
        }
    }
}
