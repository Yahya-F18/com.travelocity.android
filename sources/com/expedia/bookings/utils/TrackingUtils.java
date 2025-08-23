package com.expedia.bookings.utils;

import android.app.Application;
import com.expedia.analytics.legacy.branch.BranchEventSource;
import com.expedia.analytics.legacy.branch.BranchEventTrackingUtils;
import com.expedia.analytics.legacy.branch.BranchProxy;
import com.expedia.analytics.legacy.branch.BranchTrackingProvider;
import com.expedia.analytics.legacy.branch.data.BranchSessionInitData;
import com.expedia.analytics.legacy.facebook.FacebookEvents;
import com.expedia.analytics.legacy.facebook.IFacebookTracking;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.activity.BaseExpediaBookingApp;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.featureconfig.ProductFlavorFeatureConfiguration;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import io.branch.referral.C35122c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yh3.C85472o;

/* compiled from: TrackingUtils.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001Bk\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b#\u0010 J\r\u0010$\u001a\u00020\u001e¢\u0006\u0004\b$\u0010\"J\u0015\u0010%\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b%\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010+R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010,R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010-R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010.R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010/R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00100R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00101¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/utils/TrackingUtils;", "", "Landroid/app/Application;", "app", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "defaultPrefs", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringProvider", "Lcom/expedia/bookings/utils/NotifyTrackingInitialized;", "notifyTrackingInitialized", "Lcom/expedia/analytics/legacy/branch/BranchProxy;", "branchProxy", "Lcom/expedia/analytics/legacy/branch/BranchEventSource;", "branchEventSource", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "productFlavorFeatureConfiguration", "Lio/branch/referral/c;", "branch", "Lcom/expedia/analytics/legacy/branch/BranchTrackingProvider;", "branchTrackingProvider", "Lyh3/o;", "facebookAppEventsLogger", "Lcom/expedia/analytics/legacy/facebook/IFacebookTracking;", "facebookTracking", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "<init>", "(Landroid/app/Application;Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/utils/NotifyTrackingInitialized;Lcom/expedia/analytics/legacy/branch/BranchProxy;Lcom/expedia/analytics/legacy/branch/BranchEventSource;Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;Lio/branch/referral/c;Lcom/expedia/analytics/legacy/branch/BranchTrackingProvider;Lyh3/o;Lcom/expedia/analytics/legacy/facebook/IFacebookTracking;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitData;", "branchSessionInitData", "", "initializeBranchTrackingInternal", "(Lcom/expedia/analytics/legacy/branch/data/BranchSessionInitData;)V", "checkIfEnableBranchDebugging", "()V", "initializeTracking", "initializeFacebookTracking", "initializeBranchTracking", "Landroid/app/Application;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/utils/NotifyTrackingInitialized;", "Lcom/expedia/analytics/legacy/branch/BranchProxy;", "Lcom/expedia/analytics/legacy/branch/BranchEventSource;", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "Lio/branch/referral/c;", "Lcom/expedia/analytics/legacy/branch/BranchTrackingProvider;", "Lyh3/o;", "Lcom/expedia/analytics/legacy/facebook/IFacebookTracking;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TrackingUtils {
    public static final int $stable = 8;

    @NotNull
    private final Application app;

    @NotNull
    private final C35122c branch;

    @NotNull
    private final BranchEventSource branchEventSource;

    @NotNull
    private final BranchProxy branchProxy;

    @NotNull
    private final BranchTrackingProvider branchTrackingProvider;

    @NotNull
    private final PersistenceProvider defaultPrefs;

    @NotNull
    private final C85472o facebookAppEventsLogger;

    @NotNull
    private final IFacebookTracking facebookTracking;

    @NotNull
    private final NotifyTrackingInitialized notifyTrackingInitialized;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final BaseFeatureConfigurationInterface productFlavorFeatureConfiguration;

    @NotNull
    private final StringSource stringProvider;

    public TrackingUtils(@NotNull Application app2, @NotNull PersistenceProvider defaultPrefs, @NotNull StringSource stringProvider, @NotNull NotifyTrackingInitialized notifyTrackingInitialized, @NotNull BranchProxy branchProxy, @NotNull BranchEventSource branchEventSource, @NotNull BaseFeatureConfigurationInterface productFlavorFeatureConfiguration, @NotNull C35122c branch, @NotNull BranchTrackingProvider branchTrackingProvider, @NotNull C85472o facebookAppEventsLogger, @NotNull IFacebookTracking facebookTracking, @NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(defaultPrefs, "defaultPrefs");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(notifyTrackingInitialized, "notifyTrackingInitialized");
        Intrinsics.checkNotNullParameter(branchProxy, "branchProxy");
        Intrinsics.checkNotNullParameter(branchEventSource, "branchEventSource");
        Intrinsics.checkNotNullParameter(productFlavorFeatureConfiguration, "productFlavorFeatureConfiguration");
        Intrinsics.checkNotNullParameter(branch, "branch");
        Intrinsics.checkNotNullParameter(branchTrackingProvider, "branchTrackingProvider");
        Intrinsics.checkNotNullParameter(facebookAppEventsLogger, "facebookAppEventsLogger");
        Intrinsics.checkNotNullParameter(facebookTracking, "facebookTracking");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.app = app2;
        this.defaultPrefs = defaultPrefs;
        this.stringProvider = stringProvider;
        this.notifyTrackingInitialized = notifyTrackingInitialized;
        this.branchProxy = branchProxy;
        this.branchEventSource = branchEventSource;
        this.productFlavorFeatureConfiguration = productFlavorFeatureConfiguration;
        this.branch = branch;
        this.branchTrackingProvider = branchTrackingProvider;
        this.facebookAppEventsLogger = facebookAppEventsLogger;
        this.facebookTracking = facebookTracking;
        this.pointOfSaleSource = pointOfSaleSource;
    }

    private final void checkIfEnableBranchDebugging() {
        this.defaultPrefs.getBoolean(this.stringProvider.fetch(C9869R.string.preference_enable_branch), false);
    }

    private final void initializeBranchTrackingInternal(BranchSessionInitData branchSessionInitData) {
        C35122c.m104897w0(this.stringProvider.fetch(C9869R.string.facebook_app_id_branch));
        checkIfEnableBranchDebugging();
        this.branchProxy.branchSessionInit(this.branch, branchSessionInitData);
        BranchEventTrackingUtils.init(this.branchTrackingProvider, this.pointOfSaleSource, ProductFlavorFeatureConfiguration.getInstance(), this.branchEventSource);
    }

    public final void initializeBranchTracking(@NotNull BranchSessionInitData branchSessionInitData) {
        Intrinsics.checkNotNullParameter(branchSessionInitData, "branchSessionInitData");
        initializeBranchTrackingInternal(branchSessionInitData);
        this.notifyTrackingInitialized.onTrackingInitialized();
    }

    public final void initializeFacebookTracking() {
        if (this.productFlavorFeatureConfiguration.shouldSendAppLaunchFacebookEvent()) {
            this.facebookAppEventsLogger.m268569c("fb_mobile_activate_app");
        }
        FacebookEvents.init(this.app, this.facebookTracking);
    }

    public final void initializeTracking(@NotNull BranchSessionInitData branchSessionInitData) {
        Intrinsics.checkNotNullParameter(branchSessionInitData, "branchSessionInitData");
        if (!BaseExpediaBookingApp.isAutomation()) {
            initializeFacebookTracking();
            initializeBranchTrackingInternal(branchSessionInitData);
        }
        this.notifyTrackingInitialized.onTrackingInitialized();
    }
}
