package com.expedia.bookings.privacy.gdpr.settings.activity;

import com.expedia.analytics.legacy.branch.BranchTrackingProvider;
import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.privacy.gdpr.GdprTracking;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.server.OipCookieManager;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.salesforce.marketingcloud.config.C20116a;
import fw3.C28469j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: GdprPrivacySettingsViewModel.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\"R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#R%\u0010&\u001a\u0010\u0012\f\u0012\n %*\u0004\u0018\u00010\u00120\u00120$8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R%\u0010+\u001a\u0010\u0012\f\u0012\n %*\u0004\u0018\u00010\u00120\u00120*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R%\u0010/\u001a\u0010\u0012\f\u0012\n %*\u0004\u0018\u00010\u00140\u00140*8\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/settings/activity/GdprPrivacySettingsViewModel;", "", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "gdprConsentManager", "Lcom/expedia/bookings/server/OipCookieManager;", "oipCookieManager", "Lcom/expedia/bookings/server/EndpointProviderInterface;", C20116a.f68531i, "Lcom/expedia/bookings/privacy/gdpr/GdprTracking;", "gdprTracking", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/analytics/legacy/branch/BranchTrackingProvider;", "branchTrackingProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;Lcom/expedia/bookings/server/OipCookieManager;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/privacy/gdpr/GdprTracking;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/analytics/legacy/branch/BranchTrackingProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "isAllowed", "", "trackingPrefix", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", "onAcceptClicked", "(ZLjava/lang/String;Ljava/lang/String;)V", "onLearnMoreClicked", "onReturnedFromCookiesPolicy", "()V", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "Lcom/expedia/bookings/server/OipCookieManager;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/privacy/gdpr/GdprTracking;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/analytics/legacy/branch/BranchTrackingProvider;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lvt3/a;", "kotlin.jvm.PlatformType", "advertisingAllowed", "Lvt3/a;", "getAdvertisingAllowed", "()Lvt3/a;", "Lvt3/b;", "finishWithResult", "Lvt3/b;", "getFinishWithResult", "()Lvt3/b;", "showCookiesPolicy", "getShowCookiesPolicy", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class GdprPrivacySettingsViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78331a<Boolean> advertisingAllowed;

    @NotNull
    private final BranchTrackingProvider branchTrackingProvider;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final EndpointProviderInterface endpoint;

    @NotNull
    private final C78332b<Boolean> finishWithResult;

    @NotNull
    private final GdprConsentManager gdprConsentManager;

    @NotNull
    private final GdprTracking gdprTracking;

    @NotNull
    private final OipCookieManager oipCookieManager;

    @NotNull
    private final C78332b<String> showCookiesPolicy;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public GdprPrivacySettingsViewModel(@NotNull GdprConsentManager gdprConsentManager, @NotNull OipCookieManager oipCookieManager, @NotNull EndpointProviderInterface endpoint, @NotNull GdprTracking gdprTracking, @NotNull BuildConfigProvider buildConfigProvider, @NotNull BranchTrackingProvider branchTrackingProvider, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(gdprConsentManager, "gdprConsentManager");
        Intrinsics.checkNotNullParameter(oipCookieManager, "oipCookieManager");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(gdprTracking, "gdprTracking");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(branchTrackingProvider, "branchTrackingProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.gdprConsentManager = gdprConsentManager;
        this.oipCookieManager = oipCookieManager;
        this.endpoint = endpoint;
        this.gdprTracking = gdprTracking;
        this.buildConfigProvider = buildConfigProvider;
        this.branchTrackingProvider = branchTrackingProvider;
        this.tnLEvaluator = tnLEvaluator;
        C78331a<Boolean> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.advertisingAllowed = c78331aM246046c;
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.finishWithResult = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.showCookiesPolicy = c78332bM246056c2;
        C28469j.m84803e(gdprConsentManager.isLegacyAdvertisingAllowed(), null, 1, null).subscribe(c78331aM246046c);
    }

    @NotNull
    public final C78331a<Boolean> getAdvertisingAllowed() {
        return this.advertisingAllowed;
    }

    @NotNull
    public final C78332b<Boolean> getFinishWithResult() {
        return this.finishWithResult;
    }

    @NotNull
    public final C78332b<String> getShowCookiesPolicy() {
        return this.showCookiesPolicy;
    }

    public final void onAcceptClicked(boolean isAllowed, @NotNull String trackingPrefix, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(trackingPrefix, "trackingPrefix");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        this.gdprConsentManager.setLegacyAdvertisingAllowed(isAllowed);
        this.gdprTracking.trackPrivacySave(trackingPrefix, linkName);
        this.gdprTracking.trackAdvertisingAllowed(trackingPrefix, linkName, isAllowed);
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ENABLE_BRANCH_DISABLE_TRACKING, false, 2, null) && !isAllowed) {
            this.branchTrackingProvider.setAdTrackingEnabled(isAllowed);
        }
        this.finishWithResult.onNext(Boolean.TRUE);
    }

    public final void onLearnMoreClicked(boolean isAllowed, @NotNull String trackingPrefix, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(trackingPrefix, "trackingPrefix");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        this.oipCookieManager.setGdpr(Boolean.valueOf(isAllowed));
        this.gdprTracking.trackPrivacyLearnMore(trackingPrefix, linkName);
        String str = Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "hcom") ? "customer_care/cookie_policy.html" : "/lp/b/support/cookies?webview=1";
        this.showCookiesPolicy.onNext(this.endpoint.getE3EndpointUrl() + str);
    }

    public final void onReturnedFromCookiesPolicy() {
        Boolean gdpr = this.oipCookieManager.getGdpr();
        if (gdpr != null) {
            this.gdprConsentManager.setLegacyAdvertisingAllowed(gdpr.booleanValue());
        }
    }
}
