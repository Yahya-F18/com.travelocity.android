package com.expedia.bookings.utils;

import android.content.SharedPreferences;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: AppLaunchCounter.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/utils/AppLaunchCounter;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Landroid/content/SharedPreferences;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "appStartTimeStamp", "Lorg/joda/time/DateTime;", "appLaunchCountSharedPrefKey", "", "getAppLaunchTimeStamp", "incrementAppLaunchCount", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AppLaunchCounter {
    public static final int $stable = 8;

    @NotNull
    private final String appLaunchCountSharedPrefKey;

    @NotNull
    private final DateTime appStartTimeStamp;

    @NotNull
    private final SharedPreferences sharedPreferences;

    public AppLaunchCounter(@NotNull SharedPreferences sharedPreferences, @NotNull DateTimeSource dateTimeSource, @NotNull StringSource stringProvider) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        this.sharedPreferences = sharedPreferences;
        this.appStartTimeStamp = dateTimeSource.now();
        this.appLaunchCountSharedPrefKey = stringProvider.fetch(C9869R.string.preference_app_launch_count);
    }

    @NotNull
    /* renamed from: getAppLaunchTimeStamp, reason: from getter */
    public final DateTime getAppStartTimeStamp() {
        return this.appStartTimeStamp;
    }

    public final void incrementAppLaunchCount() {
        this.sharedPreferences.edit().putInt(this.appLaunchCountSharedPrefKey, this.sharedPreferences.getInt(this.appLaunchCountSharedPrefKey, 0) + 1).apply();
    }
}
