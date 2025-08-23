package com.expedia.p147ui;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.fragment.WebViewFragment;
import com.expedia.bookings.interfaces.LOBWebViewConfigurator;
import com.expedia.bookings.interfaces.helpers.CarWebViewConfiguration;
import com.expedia.bookings.interfaces.helpers.PackageWebViewConfiguration;
import com.expedia.bookings.utils.C12889Ui;
import com.expediagroup.egds.tokens.C18515R;
import xs3.C83961b;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* loaded from: classes6.dex */
public class LOBWebViewActivity extends WebViewActivity {
    private C83961b compositeDisposable = new C83961b();
    private LOBWebViewConfigurator mLOBWebViewConfigurator;
    private IUserStateManager userStateManager;

    public static class IntentBuilder extends WebViewActivity.IntentBuilder {
        public IntentBuilder(Context context) {
            super(context);
            getIntent().setClass(context, LOBWebViewActivity.class);
            setDomStorage(true);
        }
    }

    private void addUserAccountToAccountManager() {
        this.userStateManager.addUserToAccountManager(this.userStateManager.getUserSource().getUser());
    }

    private LOBWebViewConfigurator getLOBWebViewConfigurator(String str) {
        return WebViewFragment.TrackingName.CarWebView.toString().equals(str) ? new CarWebViewConfiguration() : WebViewFragment.TrackingName.PackageSearch.toString().equals(str) ? new PackageWebViewConfiguration() : new NoOpWebViewConfiguration();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$0(Boolean bool) throws Throwable {
        return bool.booleanValue() && this.userStateManager.isUserAuthenticated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(Boolean bool) throws Throwable {
        this.webViewFragment.refresh();
    }

    @Override // com.expedia.bookings.activity.WebViewActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.mLOBWebViewConfigurator.trackAppWebViewBack();
        super.onBackPressed();
    }

    @Override // com.expedia.bookings.activity.WebViewActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mLOBWebViewConfigurator = getLOBWebViewConfigurator(getIntent().getStringExtra("ARG_TRACKING_NAME"));
        this.userStateManager = C12889Ui.getApplication(this).appComponent().userStateManager();
        if (this.mLOBWebViewConfigurator.toolbarShouldHavBackButton(this)) {
            mo279859getToolbar().setNavIcon(getDrawable(C18515R.drawable.icon__arrow_back));
            Integer numOverrideToolbarBackNavContentDescription = this.mLOBWebViewConfigurator.overrideToolbarBackNavContentDescription();
            if (numOverrideToolbarBackNavContentDescription != null) {
                mo279859getToolbar().setNavigationContentDescription(numOverrideToolbarBackNavContentDescription.intValue());
            }
        }
        this.compositeDisposable.mo25118a(C12889Ui.getApplication(this).appComponent().userLoginStateChangedModel().getUserLoginStateChanged().distinctUntilChanged().filter(new InterfaceC88527q() { // from class: f93.a
            @Override // zs3.InterfaceC88527q
            public final boolean test(Object obj) {
                return this.f97151d.lambda$onCreate$0((Boolean) obj);
            }
        }).subscribe(new InterfaceC88517g() { // from class: f93.b
            @Override // zs3.InterfaceC88517g
            public final void accept(Object obj) throws Throwable {
                this.f97152d.lambda$onCreate$1((Boolean) obj);
            }
        }));
    }

    @Override // com.expedia.bookings.activity.WebViewActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.compositeDisposable.dispose();
        super.onDestroy();
    }

    @Override // com.expedia.bookings.activity.WebViewActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        this.mLOBWebViewConfigurator.trackAppWebViewClose();
        finish();
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        addUserAccountToAccountManager();
    }
}
