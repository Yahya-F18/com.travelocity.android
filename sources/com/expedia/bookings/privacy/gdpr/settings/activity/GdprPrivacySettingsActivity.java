package com.expedia.bookings.privacy.gdpr.settings.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.databinding.GdprPrivacySettingsActivityBinding;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: GdprPrivacySettingsActivity.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0015¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0003R*\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118\u0006@GX\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/settings/activity/GdprPrivacySettingsActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "Lcom/expedia/bookings/privacy/gdpr/settings/activity/GdprPrivacySettingsViewModel;", "value", "viewModel", "Lcom/expedia/bookings/privacy/gdpr/settings/activity/GdprPrivacySettingsViewModel;", "getViewModel", "()Lcom/expedia/bookings/privacy/gdpr/settings/activity/GdprPrivacySettingsViewModel;", "setViewModel", "(Lcom/expedia/bookings/privacy/gdpr/settings/activity/GdprPrivacySettingsViewModel;)V", "Lxs3/b;", "disposable", "Lxs3/b;", "IntentFactory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GdprPrivacySettingsActivity extends AbstractAppCompatActivity {

    @NotNull
    private final C83961b disposable = new C83961b();
    public GdprPrivacySettingsViewModel viewModel;

    /* renamed from: IntentFactory, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: GdprPrivacySettingsActivity.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/settings/activity/GdprPrivacySettingsActivity$IntentFactory;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "saveButtonText", "", "trackingPrefix", "trackingLinkName", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.privacy.gdpr.settings.activity.GdprPrivacySettingsActivity$IntentFactory, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull String saveButtonText, @NotNull String trackingPrefix, @NotNull String trackingLinkName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(saveButtonText, "saveButtonText");
            Intrinsics.checkNotNullParameter(trackingPrefix, "trackingPrefix");
            Intrinsics.checkNotNullParameter(trackingLinkName, "trackingLinkName");
            Intent intentPutExtra = new Intent(context, (Class<?>) GdprPrivacySettingsActivity.class).putExtra("SAVE_BUTTON_TEXT", saveButtonText).putExtra("TRACKING_PREFIX", trackingPrefix).putExtra("TRACKING_LINK_NAME", trackingLinkName);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(GdprPrivacySettingsActivity gdprPrivacySettingsActivity, GdprPrivacySettingsActivityBinding gdprPrivacySettingsActivityBinding, String str, String str2, View view) {
        gdprPrivacySettingsActivity.getViewModel().onLearnMoreClicked(gdprPrivacySettingsActivityBinding.advertisingAllowedCheckBox.isChecked(), str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(GdprPrivacySettingsActivity gdprPrivacySettingsActivity, GdprPrivacySettingsActivityBinding gdprPrivacySettingsActivityBinding, String str, String str2, View view) {
        gdprPrivacySettingsActivity.getViewModel().onAcceptClicked(gdprPrivacySettingsActivityBinding.advertisingAllowedCheckBox.isChecked(), str, str2);
    }

    @NotNull
    public final GdprPrivacySettingsViewModel getViewModel() {
        GdprPrivacySettingsViewModel gdprPrivacySettingsViewModel = this.viewModel;
        if (gdprPrivacySettingsViewModel != null) {
            return gdprPrivacySettingsViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 444) {
            getViewModel().onReturnedFromCookiesPolicy();
        }
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        final GdprPrivacySettingsActivityBinding gdprPrivacySettingsActivityBindingInflate = GdprPrivacySettingsActivityBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(gdprPrivacySettingsActivityBindingInflate, "inflate(...)");
        setContentView(gdprPrivacySettingsActivityBindingInflate.getRoot());
        final String stringExtra = getIntent().getStringExtra("TRACKING_PREFIX");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("TRACKING_LINK_NAME");
        final String str = stringExtra2 != null ? stringExtra2 : "";
        gdprPrivacySettingsActivityBindingInflate.headerToolbar.setToolbarTitle(getString(C9869R.string.manage_privacy_settings_title));
        gdprPrivacySettingsActivityBindingInflate.headerToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.privacy.gdpr.settings.activity.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f48944d.onBackPressed();
            }
        });
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getAdvertisingAllowed().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.privacy.gdpr.settings.activity.GdprPrivacySettingsActivity.onCreate.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                gdprPrivacySettingsActivityBindingInflate.advertisingAllowedCheckBox.setChecked(bool.booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.disposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = getViewModel().getFinishWithResult().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.privacy.gdpr.settings.activity.GdprPrivacySettingsActivity.onCreate.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                GdprPrivacySettingsActivity.this.setResult(bool.booleanValue() ? -1 : 0);
                GdprPrivacySettingsActivity.this.finish();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.disposable);
        InterfaceC83962c interfaceC83962cSubscribe3 = getViewModel().getShowCookiesPolicy().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.privacy.gdpr.settings.activity.GdprPrivacySettingsActivity.onCreate.4
            @Override // zs3.InterfaceC88517g
            public final void accept(String str2) {
                GdprPrivacySettingsActivity gdprPrivacySettingsActivity = GdprPrivacySettingsActivity.this;
                gdprPrivacySettingsActivity.startActivityForResult(new WebViewActivity.IntentBuilder(gdprPrivacySettingsActivity).setTitle(GdprPrivacySettingsActivity.this.getString(C9869R.string.manage_privacy_cookie_policy_title)).setUrl(str2).getIntent(), 444);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.disposable);
        gdprPrivacySettingsActivityBindingInflate.privacyPolicyButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.privacy.gdpr.settings.activity.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GdprPrivacySettingsActivity.onCreate$lambda$1(this.f48945d, gdprPrivacySettingsActivityBindingInflate, stringExtra, str, view);
            }
        });
        gdprPrivacySettingsActivityBindingInflate.acceptButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.privacy.gdpr.settings.activity.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GdprPrivacySettingsActivity.onCreate$lambda$2(this.f48949d, gdprPrivacySettingsActivityBindingInflate, stringExtra, str, view);
            }
        });
        UDSButton uDSButton = gdprPrivacySettingsActivityBindingInflate.acceptButton;
        String stringExtra3 = getIntent().getStringExtra("SAVE_BUTTON_TEXT");
        if (stringExtra3 == null) {
            stringExtra3 = getString(C9869R.string.manage_privacy_save_accept);
            Intrinsics.checkNotNullExpressionValue(stringExtra3, "getString(...)");
        }
        uDSButton.setText(stringExtra3);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.disposable.dispose();
    }

    public final void setViewModel(@NotNull GdprPrivacySettingsViewModel gdprPrivacySettingsViewModel) {
        Intrinsics.checkNotNullParameter(gdprPrivacySettingsViewModel, "<set-?>");
        this.viewModel = gdprPrivacySettingsViewModel;
    }
}
