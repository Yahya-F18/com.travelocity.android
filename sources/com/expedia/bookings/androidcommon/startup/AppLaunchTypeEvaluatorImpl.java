package com.expedia.bookings.androidcommon.startup;

import android.content.SharedPreferences;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppLaunchTypeEvaluator.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluatorImpl;", "Lcom/expedia/bookings/androidcommon/startup/AppLaunchTypeEvaluator;", Constants.APP_VERSION_COOKIE, "", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Ljava/lang/String;Landroid/content/SharedPreferences;)V", "appLaunchPreferenceKey", "currentLaunchType", "Lcom/expedia/bookings/androidcommon/startup/AppLaunchType;", "getCurrentLaunchType", "()Lcom/expedia/bookings/androidcommon/startup/AppLaunchType;", "registerLaunch", "", "evaluateLaunchType", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AppLaunchTypeEvaluatorImpl implements AppLaunchTypeEvaluator {
    public static final int $stable = 8;

    @NotNull
    private final String appLaunchPreferenceKey;

    @NotNull
    private final String appVersion;

    @NotNull
    private final AppLaunchType currentLaunchType;

    @NotNull
    private final SharedPreferences sharedPreferences;

    public AppLaunchTypeEvaluatorImpl(@NotNull String appVersion, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.appVersion = appVersion;
        this.sharedPreferences = sharedPreferences;
        this.appLaunchPreferenceKey = "app_launch_installed_version";
        this.currentLaunchType = evaluateLaunchType();
    }

    private final AppLaunchType evaluateLaunchType() {
        String string = this.sharedPreferences.getString(this.appLaunchPreferenceKey, null);
        return string == null ? AppLaunchType.FIRST_LAUNCH : !Intrinsics.m123810e(string, this.appVersion) ? AppLaunchType.VERSION_UPDATE : AppLaunchType.NORMAL;
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppLaunchTypeEvaluator
    @NotNull
    public AppLaunchType getCurrentLaunchType() {
        return this.currentLaunchType;
    }

    @Override // com.expedia.bookings.androidcommon.startup.AppLaunchTypeEvaluator
    public void registerLaunch() {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString(this.appLaunchPreferenceKey, this.appVersion);
        editorEdit.apply();
    }
}
