package com.expedia.bookings.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.AbstractC4020m0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.WebViewConfirmationUtilsSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.fragment.WebViewFragment;
import com.expedia.bookings.utils.C12889Ui;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import java.util.HashMap;
import jr3.C37921a;
import okhttp3.HttpUrl;
import xs3.C83961b;
import zs3.InterfaceC88517g;

/* loaded from: classes3.dex */
public class WebViewActivity extends AbstractAppCompatActivity implements WebViewFragment.WebViewFragmentListener {
    private static final String ARG_ALLOW_DOM_STORAGE = "ARG_ALLOW_DOM_STORAGE";
    private static final String ARG_ALLOW_MOBILE_REDIRECTS = "ARG_ALLOW_MOBILE_REDIRECTS";
    protected static final String ARG_ANCHOR = "ARG_ANCHOR";
    private static final String ARG_CUSTOM_JS = "ARG_CUSTOM_JS";
    private static final String ARG_HANDLE_BACK = "ARG_HANDLE_BACK";
    private static final String ARG_HANDLE_RETRY_ON_ERROR = "ARG_HANDLE_RETRY_ON_ERROR";
    private static final String ARG_HIDE_TOOLBAR = "ARG_HIDE_TOOLBAR";
    private static final String ARG_HIDE_UITK_WEBPAGE_HEADER = "ARG_HIDE_UITK_WEBPAGE_HEADER";
    private static final String ARG_HIDE_WEBPAGE_HEADER = "ARG_HIDE_WEBPAGE_HEADER";
    private static final String ARG_HIDE_WEBPAGE_LOADER = "ARG_HIDE_WEBPAGE_LOADER";
    private static final String ARG_HTML_DATA = "ARG_HTML_DATA";
    protected static final String ARG_REFERRER = "ARG_REFERRER";
    private static final String ARG_RETURN_FROM_ITIN_WEBVIEW = "ARG_RETURN_FROM_ITIN_WEBVIEW";
    private static final String ARG_SHOW_WEB_VIEW_DARK_MOE = "ARG_SHOW_WEB_VIEW_DARK_MOE";
    private static final String ARG_TITLE = "ARG_TITLE";
    protected static final String ARG_TRACKING_NAME = "ARG_TRACKING_NAME";
    protected static final String ARG_URL = "ARG_URL";
    protected static final String ARG_USE_WEB_VIEW_TITLE = "ARG_USE_WEB_VIEW_TITLE";
    private static final String ARG_USE_WIDE_VIEW_PORT = "ARG_USE_WIDE_VIEW_PORT";
    private C83961b compositeDisposable = new C83961b();
    private String customJs;
    private boolean handleBack;
    private boolean hideToolbar;
    public NavUtilsWrapper navUtilsWrapper;
    private boolean shouldHideUitkWebPageHeader;
    private boolean shouldHideWebPageHeader;
    private boolean shouldHideWebPageLoader;
    private boolean shouldShowDarkMode;
    private UDSToolbar toolbar;
    private UDSLoader udsLoader;
    protected boolean useOriginalTitle;
    private IUserStateManager userStateManager;
    public WebViewConfirmationUtilsSource webViewConfirmationUtils;
    protected WebViewFragment webViewFragment;

    public static class IntentBuilder {
        private Context mContext;
        private Intent mIntent;

        public IntentBuilder(Context context) {
            this.mContext = context;
            this.mIntent = new Intent(context, (Class<?>) WebViewActivity.class);
        }

        public Intent getIntent() {
            return this.mIntent;
        }

        public IntentBuilder setAllowMobileRedirects(boolean z14) {
            this.mIntent.putExtra(WebViewActivity.ARG_ALLOW_MOBILE_REDIRECTS, z14);
            return this;
        }

        public IntentBuilder setCustomJs(String str) {
            this.mIntent.putExtra(WebViewActivity.ARG_CUSTOM_JS, str);
            return this;
        }

        public IntentBuilder setDarkMode(boolean z14) {
            this.mIntent.putExtra(WebViewActivity.ARG_SHOW_WEB_VIEW_DARK_MOE, z14);
            return this;
        }

        public IntentBuilder setDomStorage(boolean z14) {
            this.mIntent.putExtra(WebViewActivity.ARG_ALLOW_DOM_STORAGE, z14);
            return this;
        }

        public IntentBuilder setHandleBack(boolean z14) {
            this.mIntent.putExtra(WebViewActivity.ARG_HANDLE_BACK, z14);
            return this;
        }

        public IntentBuilder setHideToolbar(boolean z14) {
            this.mIntent.putExtra(WebViewActivity.ARG_HIDE_TOOLBAR, z14);
            return this;
        }

        public IntentBuilder setHtmlData(String str) {
            this.mIntent.putExtra(WebViewActivity.ARG_HTML_DATA, str);
            return this;
        }

        public IntentBuilder setItinRefreshOnExit() {
            this.mIntent.putExtra(WebViewActivity.ARG_RETURN_FROM_ITIN_WEBVIEW, true);
            return this;
        }

        public IntentBuilder setOriginalWebViewTitle(Boolean bool) {
            this.mIntent.putExtra("ARG_USE_WEB_VIEW_TITLE", bool);
            return this;
        }

        public IntentBuilder setReferrer(String str) {
            if (str != null) {
                this.mIntent.putExtra(WebViewActivity.ARG_REFERRER, str);
            }
            return this;
        }

        public IntentBuilder setRetryOnFailure(boolean z14) {
            this.mIntent.putExtra(WebViewActivity.ARG_HANDLE_RETRY_ON_ERROR, z14);
            return this;
        }

        public IntentBuilder setTitle(String str) {
            this.mIntent.putExtra(WebViewActivity.ARG_TITLE, str);
            return this;
        }

        public IntentBuilder setTrackingName(String str) {
            this.mIntent.putExtra(WebViewActivity.ARG_TRACKING_NAME, str);
            return this;
        }

        public IntentBuilder setUitkWebPageHeader(boolean z14) {
            this.mIntent.putExtra(WebViewActivity.ARG_HIDE_UITK_WEBPAGE_HEADER, z14);
            return this;
        }

        public IntentBuilder setUrl(String str) {
            if (str != null) {
                this.mIntent.putExtra("ARG_URL", str);
            }
            return this;
        }

        public IntentBuilder setUrlWithAnchor(String str, String str2) {
            setUrl(str);
            if (str2 != null) {
                this.mIntent.putExtra(WebViewActivity.ARG_ANCHOR, str2);
            }
            return this;
        }

        public IntentBuilder setUseWideViewPort(boolean z14) {
            this.mIntent.putExtra(WebViewActivity.ARG_USE_WIDE_VIEW_PORT, z14);
            return this;
        }

        public IntentBuilder setWebPageHeader(boolean z14) {
            this.mIntent.putExtra(WebViewActivity.ARG_HIDE_WEBPAGE_HEADER, z14);
            return this;
        }

        public IntentBuilder setWebPageLoader(boolean z14) {
            this.mIntent.putExtra(WebViewActivity.ARG_HIDE_WEBPAGE_LOADER, z14);
            return this;
        }

        public IntentBuilder setTitle(int i14) {
            this.mIntent.putExtra(WebViewActivity.ARG_TITLE, this.mContext.getString(i14));
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUserStateManager$0(Boolean bool) throws Throwable {
        reload();
    }

    private void reload() {
        IUserStateManager iUserStateManager = this.userStateManager;
        if (iUserStateManager == null || this.webViewFragment == null) {
            return;
        }
        if (iUserStateManager.isUserAuthenticated()) {
            this.webViewFragment.reload();
        } else {
            this.webViewFragment.delayedReload();
            this.userStateManager.signIn(this, null);
        }
    }

    private void setToolbarNavigationContentDesc(CharSequence charSequence) {
        HashMap map = new HashMap();
        map.put("toolbar_title", charSequence);
        mo279859getToolbar().setNavIconContentDescription(new StringProvider(this).fetchWithPhrase(C9671R.string.toolbar_nav_icon_close_cont_desc_TEMPLATE, map));
    }

    @Override // com.expedia.bookings.fragment.WebViewFragment.WebViewFragmentListener
    public void addToolbarScrollListener(WebView webView) {
        if (this.hideToolbar) {
            return;
        }
        mo279859getToolbar().setOnScrollChangeElevationListener(webView);
    }

    public WebViewFragment createWebViewFragment(Bundle bundle, boolean z14, String str, boolean z15, boolean z16, boolean z17, boolean z18) {
        if (bundle.containsKey(ARG_HTML_DATA)) {
            String string = bundle.getString(ARG_HTML_DATA);
            Log.m40564v("WebView html data: " + string);
            return WebViewFragment.newInstance(string, bundle.getString(Constants.ARG_BASE_URL, null));
        }
        String string2 = bundle.getString("ARG_URL");
        Log.m40564v("WebView url: " + string2);
        if (TextUtils.isEmpty(string2)) {
            Toast.makeText(this, getString(C9869R.string.web_view_loading_error_TEMPLATE, getString(C9869R.string.web_view_no_url)), 0).show();
            return null;
        }
        String string3 = bundle.getString(ARG_ANCHOR);
        String string4 = bundle.getString(ARG_REFERRER);
        if (!TextUtils.isEmpty(string3)) {
            string2 = C37921a.m113651c(this, C9869R.string.itin_hotel_details_price_summary_url_TEMPLATE).m113662l("url", string2).m113662l("anchor", string3).m113657b().toString();
        }
        return WebViewFragment.newInstance(string2, string4, z14, str, z16, z17, z18);
    }

    /* renamed from: getToolbar */
    public UDSToolbar mo279859getToolbar() {
        return this.toolbar;
    }

    public void hideLoader() {
        this.udsLoader.setVisibility(8);
    }

    public void inflateView() {
        setContentView(C9869R.layout.web_view_activity);
    }

    @Override // com.expedia.bookings.fragment.WebViewFragment.WebViewFragmentListener
    public void newUrlLoaded(String str) {
        WebViewFragment webViewFragment = this.webViewFragment;
        if (webViewFragment != null) {
            if (this.shouldHideWebPageHeader) {
                webViewFragment.hideWebPageHeader();
            }
            if (!this.customJs.isEmpty()) {
                this.webViewFragment.executeCustomJs(this.customJs);
            }
            if (this.shouldHideUitkWebPageHeader) {
                this.webViewFragment.hideUitkHeader();
            }
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.webViewConfirmationUtils.getWebConfirmationShown()) {
            this.webViewConfirmationUtils.navigateToItin(this);
            finish();
            return;
        }
        WebViewFragment webViewFragment = this.webViewFragment;
        if (webViewFragment != null && webViewFragment.canGoBack() && this.handleBack) {
            this.webViewFragment.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        WebViewActivity webViewActivity;
        super.onCreate(bundle);
        Intent intent = getIntent();
        Bundle extras = intent.getExtras() != null ? intent.getExtras() : new Bundle();
        this.hideToolbar = extras.getBoolean(ARG_HIDE_TOOLBAR, false);
        this.shouldHideWebPageHeader = extras.getBoolean(ARG_HIDE_WEBPAGE_HEADER, false);
        this.shouldHideWebPageLoader = extras.getBoolean(ARG_HIDE_WEBPAGE_LOADER, false);
        this.shouldShowDarkMode = extras.getBoolean(ARG_SHOW_WEB_VIEW_DARK_MOE, false);
        this.shouldHideUitkWebPageHeader = extras.getBoolean(ARG_HIDE_UITK_WEBPAGE_HEADER, false);
        this.customJs = extras.getString(ARG_CUSTOM_JS, "");
        setTheme(C9869R.style.Material_WebView_Theme);
        inflateView();
        this.udsLoader = (UDSLoader) findViewById(C9869R.id.webview_progress_view);
        this.toolbar = (UDSToolbar) findViewById(C9869R.id.toolbar);
        if (extras.getBoolean(ARG_RETURN_FROM_ITIN_WEBVIEW)) {
            setResult(-1, new Intent(intent));
        }
        if (intent.hasExtra(ARG_TITLE)) {
            setTitle(extras.getString(ARG_TITLE));
        }
        this.useOriginalTitle = extras.getBoolean("ARG_USE_WEB_VIEW_TITLE", false);
        if (this.hideToolbar) {
            this.toolbar.setVisibility(8);
            findViewById(C9869R.id.root_content).setPadding(0, 0, 0, 0);
        } else {
            setToolBar();
            if (TextUtils.isEmpty(getTitle())) {
                mo279859getToolbar().setToolbarTitle(getString(C9869R.string.brand_name));
                setToolbarNavigationContentDesc(getString(C9869R.string.brand_name));
            } else {
                mo279859getToolbar().setToolbarTitle(getTitle());
                setToolbarNavigationContentDesc(getTitle());
            }
        }
        if (getActionBar() != null) {
            getActionBar().setDisplayHomeAsUpEnabled(true);
        }
        if (bundle == null) {
            boolean z14 = extras.getBoolean(ARG_ALLOW_MOBILE_REDIRECTS, true);
            String string = extras.getString(ARG_TRACKING_NAME);
            this.handleBack = extras.getBoolean(ARG_HANDLE_BACK, false);
            webViewActivity = this;
            WebViewFragment webViewFragmentCreateWebViewFragment = webViewActivity.createWebViewFragment(extras, z14, string, this.handleBack, extras.getBoolean(ARG_HANDLE_RETRY_ON_ERROR, false), extras.getBoolean(ARG_ALLOW_DOM_STORAGE, false), extras.getBoolean(ARG_USE_WIDE_VIEW_PORT, true));
            webViewActivity.webViewFragment = webViewFragmentCreateWebViewFragment;
            if (webViewFragmentCreateWebViewFragment == null) {
                webViewActivity.finish();
                return;
            } else {
                AbstractC4020m0 abstractC4020m0M18184r = webViewActivity.getSupportFragmentManager().m18184r();
                abstractC4020m0M18184r.m18388s(C9869R.id.root_content, webViewActivity.webViewFragment, WebViewFragment.TAG);
                abstractC4020m0M18184r.mo18250i();
            }
        } else {
            webViewActivity = this;
        }
        webViewActivity.setUserStateManager();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.compositeDisposable.dispose();
        super.onDestroy();
    }

    public void onDismiss() {
        onBackPressed();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        WebViewFragment webViewFragment;
        super.onResume();
        if (!this.shouldShowDarkMode || (webViewFragment = this.webViewFragment) == null) {
            return;
        }
        webViewFragment.enableDarkMode();
    }

    public void parseForConfirmation(@NonNull String str) {
        HttpUrl httpUrl = HttpUrl.parse(str);
        if (httpUrl != null) {
            this.webViewConfirmationUtils.parseConfirmation(httpUrl);
        }
    }

    public void setLoading(boolean z14) {
        if (!z14 || this.shouldHideWebPageLoader) {
            hideLoader();
        } else {
            this.udsLoader.setVisibility(0);
        }
    }

    @Override // com.expedia.bookings.fragment.WebViewFragment.WebViewFragmentListener
    public void setScrapedTitle(String str) {
        if (this.useOriginalTitle) {
            mo279859getToolbar().setToolbarTitle(str);
        }
    }

    public void setToolBar() {
        this.toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.activity.WebViewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WebViewActivity.this.onDismiss();
            }
        });
    }

    public void setUserStateManager() {
        this.userStateManager = C12889Ui.getApplication(this).appComponent().userStateManager();
        this.compositeDisposable.mo25118a(C12889Ui.getApplication(this).appComponent().userLoginStateChangedModel().getUserLoginStateChanged().distinctUntilChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.activity.b0
            @Override // zs3.InterfaceC88517g
            public final void accept(Object obj) throws Throwable {
                this.f47303d.lambda$setUserStateManager$0((Boolean) obj);
            }
        }));
    }

    public boolean shouldOverrideUrlLoading(@NonNull String str, WebResourceRequest webResourceRequest) {
        parseForConfirmation(str);
        return false;
    }

    @Override // com.expedia.bookings.fragment.WebViewFragment.WebViewFragmentListener
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z14) {
    }
}
