package com.expedia.bookings.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThemeTracking.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/tracking/ThemeTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackThemeSelectionClick", "", "setting", "", "trackThemeSelectionUpdate", "trackImpression", "trackDialogShown", "getThemeTrackingText", "", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ThemeTracking extends OmnitureTracking {
    public static final int $stable = 0;

    @NotNull
    private static final String ACCOUNT_THEME_SETTING = "App.Account.Setting.Theme";

    @NotNull
    private static final Companion Companion = new Companion(null);

    /* compiled from: ThemeTracking.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/tracking/ThemeTracking$Companion;", "", "<init>", "()V", "ACCOUNT_THEME_SETTING", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final String getThemeTrackingText(int setting) {
        return setting != 1 ? setting != 2 ? "Auto" : "Dark" : "Light";
    }

    public final void trackDialogShown() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Account.Setting.Theme.Dialog"), "Accounts", null, false, null, 14, null);
    }

    public final void trackImpression() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(ACCOUNT_THEME_SETTING), "Accounts", null, false, null, 14, null);
    }

    public final void trackThemeSelectionClick(int setting) {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Account.Setting.Theme.Dialog." + getThemeTrackingText(setting) + ".Click"), "Accounts", null, false, null, 14, null);
    }

    public final void trackThemeSelectionUpdate(int setting) {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Account.Setting.Theme.Dialog." + getThemeTrackingText(setting) + ".Save"), "Accounts", null, false, null, 14, null);
    }
}
