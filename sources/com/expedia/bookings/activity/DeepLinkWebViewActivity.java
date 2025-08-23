package com.expedia.bookings.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebResourceRequest;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.p148vm.launch.DeepLinkWebViewActivityViewModel;
import com.expediagroup.egds.tokens.C18515R;
import cr3.C20574q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41082y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkWebViewActivity.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u00162\u00020\u0001:\u0005\u0016\u0017\u0018\u0019\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\fH\u0002R$\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/activity/DeepLinkWebViewActivity;", "Lcom/expedia/bookings/activity/WebViewActivity;", "<init>", "()V", "value", "Lcom/expedia/vm/launch/DeepLinkWebViewActivityViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/vm/launch/DeepLinkWebViewActivityViewModel;", "setViewModel", "(Lcom/expedia/vm/launch/DeepLinkWebViewActivityViewModel;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "shouldOverrideUrlLoading", "", "url", "", ReqResponseLog.KEY_REQUEST, "Landroid/webkit/WebResourceRequest;", "checkForInterceptAndExit", "Companion", "StaticWebViewIntentBuilder", "InterceptWebViewIntentBuilder", "WebViewIntentBuilderWithCloseAfterIntercept", "PartiallyInterceptWebViewIntentBuilder", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class DeepLinkWebViewActivity extends WebViewActivity {

    @NotNull
    private static final String SHOULD_FORCE_INTERCEPT_AND_EXIT = "SHOULD_FORCE_INTERCEPT_AND_EXIT";

    @NotNull
    private static final String SHOULD_INTERCEPT_TO_NATIVE = "SHOULD_INTERCEPT_TO_NATIVE";

    @NotNull
    private static final String SHOULD_INTERCEPT_TO_NATIVE_WITH_WHITELIST = "SHOULD_INTERCEPT_TO_NATIVE_WITH_WHITELIST";

    @NotNull
    private static final String SHOULD_SHOW_CLOSE_BUTTON = "SHOULD_SHOW_CLOSE_BUTTON";
    public DeepLinkWebViewActivityViewModel viewModel;
    public static final int $stable = 8;

    /* compiled from: DeepLinkWebViewActivity.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/activity/DeepLinkWebViewActivity$InterceptWebViewIntentBuilder;", "Lcom/expedia/bookings/activity/WebViewActivity$IntentBuilder;", "context", "Landroid/content/Context;", FlightsConstants.SHOW_CLOSE_BUTTON, "", "url", "", "<init>", "(Landroid/content/Context;ZLjava/lang/String;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class InterceptWebViewIntentBuilder extends WebViewActivity.IntentBuilder {
        public static final int $stable = 0;

        public /* synthetic */ InterceptWebViewIntentBuilder(Context context, boolean z14, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i14 & 2) != 0 ? false : z14, str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InterceptWebViewIntentBuilder(@NotNull Context context, boolean z14, @NotNull String url) {
            Set<String> setM60195D;
            Object next;
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            getIntent().setClass(context, DeepLinkWebViewActivity.class);
            LinkedHashSet<String> DEEP_LINK_AFFILIATE_ID_KEYS = Constants.DEEP_LINK_AFFILIATE_ID_KEYS;
            Intrinsics.checkNotNullExpressionValue(DEEP_LINK_AFFILIATE_ID_KEYS, "DEEP_LINK_AFFILIATE_ID_KEYS");
            LinkedHashSet<String> DEEP_LINK_AFFILIATE_VANITY_URL_KEYS = Constants.DEEP_LINK_AFFILIATE_VANITY_URL_KEYS;
            Intrinsics.checkNotNullExpressionValue(DEEP_LINK_AFFILIATE_VANITY_URL_KEYS, "DEEP_LINK_AFFILIATE_VANITY_URL_KEYS");
            Pair pairD0 = StringsKt.m130319d0(url, C41082y.m123637m(DEEP_LINK_AFFILIATE_ID_KEYS, DEEP_LINK_AFFILIATE_VANITY_URL_KEYS), 0, true, 2, null);
            boolean z15 = false;
            if (pairD0 == null) {
                C20574q c20574qM60187u = C20574q.m60187u(url);
                String strM60194C = null;
                if (c20574qM60187u != null && (setM60195D = c20574qM60187u.m60195D()) != null) {
                    Iterator<T> it = setM60195D.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (C41405k.m130398A((String) next, Constants.AFFILIATE_MDPCID_PARAM, true)) {
                                break;
                            }
                        }
                    }
                    String str = (String) next;
                    if (str != null) {
                        strM60194C = c20574qM60187u.m60194C(str);
                    }
                }
                if (strM60194C == null || StringsKt.m130297S(strM60194C, "direct", true)) {
                    z15 = true;
                }
            }
            getIntent().putExtra(DeepLinkWebViewActivity.SHOULD_INTERCEPT_TO_NATIVE, z15);
            getIntent().putExtra(DeepLinkWebViewActivity.SHOULD_SHOW_CLOSE_BUTTON, z14);
        }
    }

    /* compiled from: DeepLinkWebViewActivity.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/activity/DeepLinkWebViewActivity$PartiallyInterceptWebViewIntentBuilder;", "Lcom/expedia/bookings/activity/WebViewActivity$IntentBuilder;", "context", "Landroid/content/Context;", "whitelistDeepLinks", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", FlightsConstants.SHOW_CLOSE_BUTTON, "", "<init>", "(Landroid/content/Context;Ljava/util/ArrayList;Z)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PartiallyInterceptWebViewIntentBuilder extends WebViewActivity.IntentBuilder {
        public static final int $stable = 0;

        public /* synthetic */ PartiallyInterceptWebViewIntentBuilder(Context context, ArrayList arrayList, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, arrayList, (i14 & 4) != 0 ? false : z14);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PartiallyInterceptWebViewIntentBuilder(@NotNull Context context, @NotNull ArrayList<String> whitelistDeepLinks, boolean z14) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(whitelistDeepLinks, "whitelistDeepLinks");
            getIntent().setClass(context, DeepLinkWebViewActivity.class);
            getIntent().putExtra(DeepLinkWebViewActivity.SHOULD_INTERCEPT_TO_NATIVE, false);
            getIntent().putStringArrayListExtra(DeepLinkWebViewActivity.SHOULD_INTERCEPT_TO_NATIVE_WITH_WHITELIST, whitelistDeepLinks);
            getIntent().putExtra(DeepLinkWebViewActivity.SHOULD_SHOW_CLOSE_BUTTON, z14);
        }
    }

    /* compiled from: DeepLinkWebViewActivity.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/activity/DeepLinkWebViewActivity$StaticWebViewIntentBuilder;", "Lcom/expedia/bookings/activity/WebViewActivity$IntentBuilder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class StaticWebViewIntentBuilder extends WebViewActivity.IntentBuilder {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StaticWebViewIntentBuilder(@NotNull Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            getIntent().setClass(context, DeepLinkWebViewActivity.class);
            getIntent().putExtra(DeepLinkWebViewActivity.SHOULD_INTERCEPT_TO_NATIVE, false);
        }
    }

    /* compiled from: DeepLinkWebViewActivity.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/activity/DeepLinkWebViewActivity$WebViewIntentBuilderWithCloseAfterIntercept;", "Lcom/expedia/bookings/activity/WebViewActivity$IntentBuilder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class WebViewIntentBuilderWithCloseAfterIntercept extends WebViewActivity.IntentBuilder {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WebViewIntentBuilderWithCloseAfterIntercept(@NotNull Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            getIntent().setClass(context, DeepLinkWebViewActivity.class);
            getIntent().putExtra(DeepLinkWebViewActivity.SHOULD_INTERCEPT_TO_NATIVE, true);
            getIntent().putExtra(DeepLinkWebViewActivity.SHOULD_FORCE_INTERCEPT_AND_EXIT, true);
        }
    }

    private final void checkForInterceptAndExit() {
        String stringExtra = getIntent().getStringExtra(Constants.ARG_URL);
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (getIntent().getBooleanExtra(SHOULD_FORCE_INTERCEPT_AND_EXIT, false) && shouldOverrideUrlLoading(stringExtra, null)) {
            finish();
        }
    }

    @NotNull
    public final DeepLinkWebViewActivityViewModel getViewModel() {
        DeepLinkWebViewActivityViewModel deepLinkWebViewActivityViewModel = this.viewModel;
        if (deepLinkWebViewActivityViewModel != null) {
            return deepLinkWebViewActivityViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @Override // com.expedia.bookings.activity.WebViewActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getIntent().getBooleanExtra(SHOULD_SHOW_CLOSE_BUTTON, false)) {
            mo279859getToolbar().setNavIcon(getDrawable(C18515R.drawable.icon__close));
            mo279859getToolbar().setNavigationContentDescription(C9869R.string.toolbar_nav_icon_close_cont_desc);
            mo279859getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.activity.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f47318d.finish();
                }
            });
        } else {
            mo279859getToolbar().setNavIcon(getDrawable(C18515R.drawable.icon__arrow_back));
            mo279859getToolbar().setNavigationContentDescription(C9869R.string.toolbar_nav_icon_cont_desc);
        }
        getViewModel().setShouldInterceptToNative(getIntent().getBooleanExtra(SHOULD_INTERCEPT_TO_NATIVE, false));
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra(SHOULD_INTERCEPT_TO_NATIVE_WITH_WHITELIST);
        if (stringArrayListExtra != null) {
            getViewModel().setInterceptWhitelist(stringArrayListExtra);
        }
        checkForInterceptAndExit();
    }

    public final void setViewModel(@NotNull DeepLinkWebViewActivityViewModel deepLinkWebViewActivityViewModel) {
        Intrinsics.checkNotNullParameter(deepLinkWebViewActivityViewModel, "<set-?>");
        this.viewModel = deepLinkWebViewActivityViewModel;
    }

    @Override // com.expedia.bookings.activity.WebViewActivity, com.expedia.bookings.fragment.WebViewFragment.WebViewFragmentListener
    public boolean shouldOverrideUrlLoading(@NotNull String url, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (isFinishing() || isDestroyed()) {
            return false;
        }
        parseForConfirmation(url);
        return getViewModel().shouldOverrideUrlLoading(url);
    }
}
