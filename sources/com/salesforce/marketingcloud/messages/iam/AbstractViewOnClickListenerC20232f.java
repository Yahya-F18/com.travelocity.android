package com.salesforce.marketingcloud.messages.iam;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.app.C3731a;
import androidx.fragment.app.FragmentActivity;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.messages.RegionMessageManager;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import com.salesforce.marketingcloud.messages.iam.SwipeDismissConstraintLayout;
import com.salesforce.marketingcloud.util.C20350f;

/* renamed from: com.salesforce.marketingcloud.messages.iam.f */
/* loaded from: classes11.dex */
abstract class AbstractViewOnClickListenerC20232f extends FragmentActivity implements View.OnClickListener, SwipeDismissConstraintLayout.SwipeDismissListener {

    /* renamed from: c */
    private static final int f69119c = 123;

    /* renamed from: d */
    private static final String f69120d = "completedEvent";

    /* renamed from: e */
    private static final String f69121e = C20144g.m57918a("IamBaseActivity");

    /* renamed from: a */
    private C20237k f69122a;

    /* renamed from: b */
    private C20236j f69123b;

    /* renamed from: com.salesforce.marketingcloud.messages.iam.f$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f69124a;

        static {
            int[] iArr = new int[InAppMessage.Button.ActionType.values().length];
            f69124a = iArr;
            try {
                iArr[InAppMessage.Button.ActionType.url.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69124a[InAppMessage.Button.ActionType.pushSettings.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69124a[InAppMessage.Button.ActionType.locationSettings.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: d */
    private void m58464d() {
        if (C20350f.m59057b(this) && MarketingCloudSdk.isReady()) {
            RegionMessageManager regionMessageManager = MarketingCloudSdk.getInstance().getRegionMessageManager();
            try {
                if (regionMessageManager.enableGeofenceMessaging()) {
                    C20144g.m57923a(f69121e, "Geofence messaging enabled from IAM action", new Object[0]);
                }
                if (regionMessageManager.enableProximityMessaging()) {
                    C20144g.m57923a(f69121e, "Proximity messaging enabled from IAM action", new Object[0]);
                }
            } catch (Exception e14) {
                C20144g.m57928b(f69121e, e14, "Unable to enable region messaging", new Object[0]);
            }
        }
    }

    /* renamed from: e */
    private void m58465e() {
        if (C20350f.m59057b(this)) {
            C20144g.m57923a(f69121e, "Location permission already allowed.  Skipping action from button click.", new Object[0]);
            m58464d();
            finish();
        } else {
            if (C3731a.m16212j(this, "android.permission.ACCESS_FINE_LOCATION")) {
                C3731a.m16208f(this, C20350f.f69686b, f69119c);
                return;
            }
            try {
                startActivityForResult(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", getPackageName(), null)), f69119c);
            } catch (ActivityNotFoundException e14) {
                C20144g.m57928b(f69121e, e14, "Unable to launch application settings page for location permission request.", new Object[0]);
                finish();
            }
        }
    }

    /* renamed from: f */
    private void m58466f() {
        Intent intentPutExtra = new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", getPackageName());
        if (intentPutExtra != null) {
            try {
                startActivity(intentPutExtra);
            } catch (ActivityNotFoundException e14) {
                C20144g.m57928b(f69121e, e14, "Unable to handle push settings button action.", new Object[0]);
            }
        } else {
            C20144g.m57923a(f69121e, "Unable to launch notification settings for this device.", new Object[0]);
        }
        finish();
    }

    /* renamed from: g */
    private void m58467g() {
        try {
            int iM58500i = m58471c().m58500i();
            if (iM58500i != 0) {
                getWindow().setStatusBarColor(iM58500i);
            }
        } catch (Exception e14) {
            C20144g.m57924a(f69121e, e14, "Failed to find status bar color from meta-data", new Object[0]);
        }
    }

    /* renamed from: a */
    public long m58468a() {
        C20237k c20237kM58471c = m58471c();
        c20237kM58471c.m58501j();
        return c20237kM58471c.m58494b();
    }

    /* renamed from: b */
    public InAppMessage m58470b() {
        return this.f69122a.m58496d();
    }

    /* renamed from: c */
    public C20237k m58471c() {
        return this.f69122a;
    }

    @Override // android.app.Activity
    public void finish() {
        C20237k c20237k = this.f69122a;
        if (c20237k != null) {
            c20237k.m58492a(this.f69123b);
        }
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i14, int i15, Intent intent) {
        super.onActivityResult(i14, i15, intent);
        if (i14 == f69119c) {
            m58464d();
        }
        finish();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f69123b = C20236j.m58482b(this.f69122a.m58495c(), m58468a());
        super.onBackPressed();
    }

    public void onClick(View view) throws PendingIntent.CanceledException {
        if (view.getTag() != null) {
            boolean z14 = view.getTag() instanceof InAppMessage.Button;
            Object tag = view.getTag();
            if (z14) {
                mo58410b((InAppMessage.Button) tag);
            } else if (tag instanceof InAppMessage.CloseButton) {
                this.f69123b = C20236j.m58482b(this.f69122a.m58495c(), m58468a());
                finish();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() != null) {
            this.f69122a = (C20237k) getIntent().getParcelableExtra("messageHandler");
        }
        C20237k c20237k = this.f69122a;
        if (c20237k == null || !c20237k.m58493a()) {
            finish();
            return;
        }
        m58467g();
        if (bundle != null) {
            this.f69123b = (C20236j) bundle.getParcelable(f69120d);
        }
    }

    public void onDismissed() {
        this.f69123b = C20236j.m58482b(this.f69122a.m58495c(), m58468a());
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m58471c().m58498f();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i14, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i14, strArr, iArr);
        m58464d();
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m58471c().m58499g();
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable(f69120d, this.f69123b);
    }

    /* renamed from: a */
    private void m58463a(InAppMessage.Button button) throws PendingIntent.CanceledException {
        PendingIntent pendingIntentM58491a = m58471c().m58491a(this, button);
        if (pendingIntentM58491a != null) {
            try {
                pendingIntentM58491a.send();
            } catch (PendingIntent.CanceledException e14) {
                C20144g.m57928b(f69121e, e14, "Unable to launch url for button click", new Object[0]);
            }
        } else {
            C20144g.m57923a(f69121e, "No PendingIntent returned for button click.", new Object[0]);
        }
        finish();
    }

    /* renamed from: b */
    public void mo58410b(InAppMessage.Button button) throws PendingIntent.CanceledException {
        if (button != null) {
            this.f69123b = C20236j.m58481a(this.f69122a.m58495c(), m58468a(), button);
            int i14 = a.f69124a[button.actionType().ordinal()];
            if (i14 == 1) {
                m58463a(button);
                return;
            }
            if (i14 == 2) {
                m58466f();
            } else if (i14 != 3) {
                finish();
            } else {
                m58465e();
            }
        }
    }

    /* renamed from: a */
    public void m58469a(C20236j c20236j) {
        this.f69123b = c20236j;
    }

    public void onSwipeStarted() {
    }

    public void onViewSettled() {
    }
}
