package com.expedia.bookings.account;

import android.app.UiModeManager;
import android.content.Context;
import android.os.Build;
import androidx.appcompat.app.AbstractC1565g;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.StorageSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tracking.ThemeTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppThemeSelectorViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eJ\u0010\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0015\u001a\u00020\u0010J\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/account/AppThemeSelectorViewModel;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "storageSource", "Lcom/expedia/bookings/androidcommon/utils/StorageSource;", "themeTracking", "Lcom/expedia/bookings/tracking/ThemeTracking;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/StorageSource;Lcom/expedia/bookings/tracking/ThemeTracking;)V", "preferenceKey", "", "getAppThemeSettingText", "getAppThemeSetting", "", "updateAppThemePreference", "", "setting", "applyThemeSetting", "context", "Landroid/content/Context;", "trackImpression", "trackDialogShown", "isAndroid12orAbove", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AppThemeSelectorViewModel {
    public static final int $stable = 8;

    @NotNull
    private final String preferenceKey;

    @NotNull
    private final StorageSource storageSource;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final ThemeTracking themeTracking;

    public AppThemeSelectorViewModel(@NotNull StringSource stringSource, @NotNull StorageSource storageSource, @NotNull ThemeTracking themeTracking) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(storageSource, "storageSource");
        Intrinsics.checkNotNullParameter(themeTracking, "themeTracking");
        this.stringSource = stringSource;
        this.storageSource = storageSource;
        this.themeTracking = themeTracking;
        this.preferenceKey = stringSource.fetch(C9869R.string.preference_dark_mode);
    }

    public final void applyThemeSetting(Context context) {
        int appThemeSetting = getAppThemeSetting();
        if (isAndroid12orAbove()) {
            Object systemService = context != null ? context.getSystemService("uimode") : null;
            Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.app.UiModeManager");
            ((UiModeManager) systemService).setApplicationNightMode(appThemeSetting);
        } else {
            AbstractC1565g.m5039S(appThemeSetting);
        }
        this.themeTracking.trackThemeSelectionUpdate(appThemeSetting);
    }

    public final int getAppThemeSetting() {
        return this.storageSource.getInt(this.preferenceKey, isAndroid12orAbove() ? 0 : -1);
    }

    @NotNull
    public final String getAppThemeSettingText() {
        int appThemeSetting = getAppThemeSetting();
        return appThemeSetting != 1 ? appThemeSetting != 2 ? this.stringSource.fetch(C9869R.string.auto_theme) : this.stringSource.fetch(C9869R.string.dark_theme) : this.stringSource.fetch(C9869R.string.light_theme);
    }

    public final boolean isAndroid12orAbove() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public final void trackDialogShown() {
        this.themeTracking.trackDialogShown();
    }

    public final void trackImpression() {
        this.themeTracking.trackImpression();
    }

    public final void updateAppThemePreference(int setting) {
        this.storageSource.putInt(this.preferenceKey, setting);
        this.themeTracking.trackThemeSelectionClick(setting);
    }
}
