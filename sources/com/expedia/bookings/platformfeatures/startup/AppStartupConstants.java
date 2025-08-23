package com.expedia.bookings.platformfeatures.startup;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppStartupConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/startup/AppStartupConstants;", "", "<init>", "()V", "METRIC_NAME", "", "DEEPLINK_METRIC_NAME", "TRACE_APPLICATION_CREATED", "TRACE_CONTENT_PROVIDERS_CREATED", "TRACE_APP_STARTUP_START", "TRACE_APP_STARTUP_END", "TRACE_SPLASH_SCREEN_PRESENTED", "TRACE_BRANCH_INIT", "TRACE_APPSFLYER_INIT", "TRACE_TNL_CACHE_INIT", "TRACE_TNL_NETWORK_INIT", "TRACE_SATELLITE_FEATURE_FETCH", "TRACE_VRBO_BRAND_MIGRATION", "TRACE_ONEKEY_FETCH", "TRACE_AUTH_REFRESH", "TRACE_ONE_TRUST_INIT", "TRACE_ONBOARDING", "TRACE_BPS_UPGRADE_FETCH", "TRACE_PRE_LOGIN_NAV", "TRACE_DEEPLINK_STARTED", "TRACE_DEEPLINK_ENDED", "TRACE_DEEPLINK_FAILURE", "KEY_FAILURE_DEEPLINK_MESSAGE", "KEY_FAILURE_DEEPLINK_URL", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AppStartupConstants {

    @NotNull
    public static final String DEEPLINK_METRIC_NAME = "AppDeeplinkStartupMeasurementEvent";

    @NotNull
    public static final AppStartupConstants INSTANCE = new AppStartupConstants();

    @NotNull
    public static final String KEY_FAILURE_DEEPLINK_MESSAGE = "failureDeeplinkMessage";

    @NotNull
    public static final String KEY_FAILURE_DEEPLINK_URL = "failureDeeplinkURL";

    @NotNull
    public static final String METRIC_NAME = "AppStartupMeasurementEvent";

    @NotNull
    public static final String TRACE_APPLICATION_CREATED = "app_startup_application_created";

    @NotNull
    public static final String TRACE_APPSFLYER_INIT = "app_startup_apps_flyer_initialization";

    @NotNull
    public static final String TRACE_APP_STARTUP_END = "app_startup_ended";

    @NotNull
    public static final String TRACE_APP_STARTUP_START = "app_startup_started";

    @NotNull
    public static final String TRACE_AUTH_REFRESH = "app_startup_auth_refresh";

    @NotNull
    public static final String TRACE_BPS_UPGRADE_FETCH = "app_startup_bps_upgrade_fetch";

    @NotNull
    public static final String TRACE_BRANCH_INIT = "app_startup_branch_session_initialization";

    @NotNull
    public static final String TRACE_CONTENT_PROVIDERS_CREATED = "app_startup_content_providers_created";

    @NotNull
    public static final String TRACE_DEEPLINK_ENDED = "app_startup_deeplink_ended";

    @NotNull
    public static final String TRACE_DEEPLINK_FAILURE = "app_startup_deeplink_failure";

    @NotNull
    public static final String TRACE_DEEPLINK_STARTED = "app_startup_deeplink_started";

    @NotNull
    public static final String TRACE_ONBOARDING = "app_startup_onboarding_fetch";

    @NotNull
    public static final String TRACE_ONEKEY_FETCH = "app_startup_one_key_fetch";

    @NotNull
    public static final String TRACE_ONE_TRUST_INIT = "app_startup_one_trust_initialization";

    @NotNull
    public static final String TRACE_PRE_LOGIN_NAV = "app_startup_prepare_login_navigation";

    @NotNull
    public static final String TRACE_SATELLITE_FEATURE_FETCH = "app_startup_feature_flag_download";

    @NotNull
    public static final String TRACE_SPLASH_SCREEN_PRESENTED = "app_startup_launch_screen_presented";

    @NotNull
    public static final String TRACE_TNL_CACHE_INIT = "app_startup_ab_test_cache";

    @NotNull
    public static final String TRACE_TNL_NETWORK_INIT = "app_startup_ab_test_download";

    @NotNull
    public static final String TRACE_VRBO_BRAND_MIGRATION = "app_startup_brand_migration";

    private AppStartupConstants() {
    }
}
