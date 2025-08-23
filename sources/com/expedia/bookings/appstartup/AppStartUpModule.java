package com.expedia.bookings.appstartup;

import com.expedia.analytics.appsflyer.AppsFlyerInitializer;
import com.expedia.bookings.account.FacebookAppLinkDataCompletionHandler;
import com.expedia.bookings.account.FacebookInitializer;
import com.expedia.bookings.androidcommon.util.Initializer;
import com.expedia.bookings.engagement.google.GoogleEngagePublishManager;
import com.expedia.bookings.marketing.salesforce.SalesforceSDKInitializer;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import com.expedia.bookings.utils.ShortcutUtils;
import kotlin.Metadata;
import li3.C44051a;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppStartUpModule.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0016H'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0019H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u001cH'¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u001fH'¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\"H'¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020%H'¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/appstartup/AppStartUpModule;", "", "Lcom/expedia/bookings/appstartup/AppInitializerImpl;", "impl", "Lcom/expedia/bookings/appstartup/AppInitializer;", "bindsAppInitializer", "(Lcom/expedia/bookings/appstartup/AppInitializerImpl;)Lcom/expedia/bookings/appstartup/AppInitializer;", "Lcom/expedia/bookings/account/FacebookAppLinkDataCompletionHandler;", "Lli3/a$b;", "bindsAppLinkCompletionHandler", "(Lcom/expedia/bookings/account/FacebookAppLinkDataCompletionHandler;)Lli3/a$b;", "Lcom/expedia/bookings/appstartup/AppStartupTelemetryImpl;", "Lcom/expedia/bookings/appstartup/AppStartupTelemetry;", "bindsAppStartupTelemetry", "(Lcom/expedia/bookings/appstartup/AppStartupTelemetryImpl;)Lcom/expedia/bookings/appstartup/AppStartupTelemetry;", "Lcom/expedia/bookings/account/FacebookInitializer;", "Lcom/expedia/bookings/androidcommon/util/Initializer;", "bindsFbInitializer", "(Lcom/expedia/bookings/account/FacebookInitializer;)Lcom/expedia/bookings/androidcommon/util/Initializer;", "Lcom/expedia/bookings/utils/ShortcutUtils;", "bindsShortcutInitializer", "(Lcom/expedia/bookings/utils/ShortcutUtils;)Lcom/expedia/bookings/androidcommon/util/Initializer;", "Lcom/expedia/bookings/marketing/salesforce/SalesforceSDKInitializer;", "bindsSalesforceInitializer", "(Lcom/expedia/bookings/marketing/salesforce/SalesforceSDKInitializer;)Lcom/expedia/bookings/androidcommon/util/Initializer;", "Lcom/expedia/bookings/appstartup/BexWorkManagerInitializer;", "bindsWorkManagerInitializer", "(Lcom/expedia/bookings/appstartup/BexWorkManagerInitializer;)Lcom/expedia/bookings/androidcommon/util/Initializer;", "Lcom/expedia/bookings/appstartup/JodaInitializer;", "bindsJodaInitializer", "(Lcom/expedia/bookings/appstartup/JodaInitializer;)Lcom/expedia/bookings/androidcommon/util/Initializer;", "Lcom/expedia/bookings/engagement/google/GoogleEngagePublishManager;", "bindsGoogleEngageInitializer", "(Lcom/expedia/bookings/engagement/google/GoogleEngagePublishManager;)Lcom/expedia/bookings/androidcommon/util/Initializer;", "Lcom/expedia/bookings/appstartup/AppLaunchTypeEvaluatorInitializer;", "bindsAppLaunchTypeEvaluatorInitializer", "(Lcom/expedia/bookings/appstartup/AppLaunchTypeEvaluatorInitializer;)Lcom/expedia/bookings/androidcommon/util/Initializer;", "Lcom/expedia/analytics/appsflyer/AppsFlyerInitializer;", "bindsAppsFlyerInitializer", "(Lcom/expedia/analytics/appsflyer/AppsFlyerInitializer;)Lcom/expedia/bookings/androidcommon/util/Initializer;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface AppStartUpModule {
    @NotNull
    AppInitializer bindsAppInitializer(@NotNull AppInitializerImpl impl);

    @BexDispatcher(BexDispatchers.DEFAULT)
    @NotNull
    Initializer bindsAppLaunchTypeEvaluatorInitializer(@NotNull AppLaunchTypeEvaluatorInitializer impl);

    @NotNull
    C44051a.b bindsAppLinkCompletionHandler(@NotNull FacebookAppLinkDataCompletionHandler impl);

    @NotNull
    AppStartupTelemetry bindsAppStartupTelemetry(@NotNull AppStartupTelemetryImpl impl);

    @BexDispatcher(BexDispatchers.DEFAULT)
    @NotNull
    Initializer bindsAppsFlyerInitializer(@NotNull AppsFlyerInitializer impl);

    @BexDispatcher(BexDispatchers.DEFAULT)
    @NotNull
    Initializer bindsFbInitializer(@NotNull FacebookInitializer impl);

    @BexDispatcher(BexDispatchers.DEFAULT)
    @NotNull
    Initializer bindsGoogleEngageInitializer(@NotNull GoogleEngagePublishManager impl);

    @BexDispatcher(BexDispatchers.DEFAULT)
    @NotNull
    Initializer bindsJodaInitializer(@NotNull JodaInitializer impl);

    @BexDispatcher(BexDispatchers.DEFAULT)
    @NotNull
    Initializer bindsSalesforceInitializer(@NotNull SalesforceSDKInitializer impl);

    @BexDispatcher(BexDispatchers.DEFAULT)
    @NotNull
    Initializer bindsShortcutInitializer(@NotNull ShortcutUtils impl);

    @BexDispatcher(BexDispatchers.DEFAULT)
    @NotNull
    Initializer bindsWorkManagerInitializer(@NotNull BexWorkManagerInitializer impl);
}
