package com.expedia.bookings.itin.utils;

import android.content.SharedPreferences;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.utils.AppLaunchCounter;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.RunConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.Period;
import org.joda.time.PeriodType;

/* compiled from: UserReviewDialogHelper.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\b\u0010\u0011\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/UserReviewDialogHelper;", "", "sharedPreferences", "Landroid/content/SharedPreferences;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "appLaunchCounter", "Lcom/expedia/bookings/utils/AppLaunchCounter;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "<init>", "(Landroid/content/SharedPreferences;Lcom/expedia/bookings/utils/DateTimeSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/utils/AppLaunchCounter;Lcom/expedia/bookings/features/FeatureSource;)V", "shouldShowUserReviewDialog", "", "isAppLaunch", "isLaunchCountAMultipleOfFive", "isActiveInAppLongerThanThreshold", "isReviewDialogNotSeenLongerThanThreshold", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UserReviewDialogHelper {
    public static final int $stable = 8;

    @NotNull
    private final AppLaunchCounter appLaunchCounter;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final StringSource stringProvider;

    public UserReviewDialogHelper(@NotNull SharedPreferences sharedPreferences, @NotNull DateTimeSource dateTimeSource, @NotNull StringSource stringProvider, @NotNull AppLaunchCounter appLaunchCounter, @NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(appLaunchCounter, "appLaunchCounter");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        this.sharedPreferences = sharedPreferences;
        this.dateTimeSource = dateTimeSource;
        this.stringProvider = stringProvider;
        this.appLaunchCounter = appLaunchCounter;
        this.featureSource = featureSource;
    }

    private final boolean isActiveInAppLongerThanThreshold() {
        return new Period(this.appLaunchCounter.getAppStartTimeStamp(), this.dateTimeSource.now(), PeriodType.minutes()).getMinutes() >= 5;
    }

    private final boolean isLaunchCountAMultipleOfFive() {
        return this.sharedPreferences.getInt(this.stringProvider.fetch(C9869R.string.preference_app_launch_count), -1) % 5 == 0;
    }

    private final boolean isReviewDialogNotSeenLongerThanThreshold() {
        return new Period(new DateTime(this.sharedPreferences.getLong(this.stringProvider.fetch(C10001R.string.preference_date_last_review_prompt_shown), this.dateTimeSource.now().getMillis())), this.dateTimeSource.now(), PeriodType.days()).getDays() >= 60;
    }

    public final boolean shouldShowUserReviewDialog(boolean isAppLaunch) {
        if (!RunConfiguration.INSTANCE.isInstrumentation() && !this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getShouldHideAppReviewPrompt())) {
            boolean z14 = this.sharedPreferences.getBoolean(this.stringProvider.fetch(C10001R.string.preference_user_has_seen_review_prompt), false);
            if (isAppLaunch) {
                return isLaunchCountAMultipleOfFive() && (isReviewDialogNotSeenLongerThanThreshold() || !z14);
            }
            if ((z14 && isActiveInAppLongerThanThreshold() && isReviewDialogNotSeenLongerThanThreshold()) || (!z14 && isActiveInAppLongerThanThreshold())) {
                return true;
            }
        }
        return false;
    }
}
