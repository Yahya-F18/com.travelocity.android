package com.expedia.legacy.search.p123vm;

import android.content.SharedPreferences;
import com.expedia.bookings.androidcommon.tooltip.TooltipViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.packages.C16389R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDateTime;

/* compiled from: FCTooltipViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\rH\u0016J\b\u0010\u0017\u001a\u00020\rH\u0016J\b\u0010\u0018\u001a\u00020\u000bH\u0016J\b\u0010\u0019\u001a\u00020\u0014H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u0014H\u0002J\b\u0010\u001e\u001a\u00020\u0014H\u0002J\b\u0010\u001f\u001a\u00020\u0014H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006 "}, m122960d2 = {"Lcom/expedia/legacy/search/vm/FCTooltipViewModel;", "Lcom/expedia/bookings/androidcommon/tooltip/TooltipViewModel;", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Landroid/content/SharedPreferences;)V", "getStringProvider", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "tooltipTimeOut", "", "maxDisplayCount", "", "updateTooltipDisplayTime", "", "time", "Lorg/joda/time/LocalDateTime;", "saveActionDoneEvent", "boolean", "", "updateTooltipDisplayCount", "count", "getTooltipDisplayCountForUser", "getTimeoutDuration", "showTooltip", "getTooltipTopText", "", "getTooltipBottomText", "isDisplayedMaxTimes", "isUserVisitingOnSameDay", "hasUserClickedOnFCTab", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FCTooltipViewModel extends TooltipViewModel {
    public static final int $stable = 8;
    private final int maxDisplayCount;

    @NotNull
    private final StringSource stringProvider;
    private final long tooltipTimeOut;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FCTooltipViewModel(@NotNull StringSource stringProvider, @NotNull SharedPreferences sharedPreferences) {
        super(stringProvider, sharedPreferences);
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.stringProvider = stringProvider;
        this.tooltipTimeOut = 5000L;
        this.maxDisplayCount = 2;
    }

    private final boolean hasUserClickedOnFCTab() {
        return getSharedPreferences().getBoolean("is_user_click", false);
    }

    private final boolean isDisplayedMaxTimes() {
        return getTooltipDisplayCountForUser() >= this.maxDisplayCount;
    }

    private final boolean isUserVisitingOnSameDay() {
        return LocalDateTime.now().getDayOfMonth() - getSharedPreferences().getInt("fc_tooltip_last_view_time", 0) < 1;
    }

    @NotNull
    public final StringSource getStringProvider() {
        return this.stringProvider;
    }

    @Override // com.expedia.bookings.androidcommon.tooltip.TooltipViewModel
    /* renamed from: getTimeoutDuration, reason: from getter */
    public long getTooltipTimeOut() {
        return this.tooltipTimeOut;
    }

    @Override // com.expedia.bookings.androidcommon.tooltip.TooltipViewModel
    @NotNull
    public String getTooltipBottomText() {
        return this.stringProvider.fetch(C16389R.string.tooltip_body_fc);
    }

    @Override // com.expedia.bookings.androidcommon.tooltip.TooltipViewModel
    public int getTooltipDisplayCountForUser() {
        return getSharedPreferences().getInt("fc_tooltip_view_count", 0);
    }

    @Override // com.expedia.bookings.androidcommon.tooltip.TooltipViewModel
    @NotNull
    public String getTooltipTopText() {
        return this.stringProvider.fetch(C16389R.string.tooltip_title_fc);
    }

    @Override // com.expedia.bookings.androidcommon.tooltip.TooltipViewModel
    public void saveActionDoneEvent(boolean z14) {
        getSharedPreferences().edit().putBoolean("is_user_click", z14).apply();
    }

    @Override // com.expedia.bookings.androidcommon.tooltip.TooltipViewModel
    public boolean showTooltip() {
        return (isDisplayedMaxTimes() || isUserVisitingOnSameDay() || hasUserClickedOnFCTab()) ? false : true;
    }

    @Override // com.expedia.bookings.androidcommon.tooltip.TooltipViewModel
    public void updateTooltipDisplayCount(int count) {
        getSharedPreferences().edit().putInt("fc_tooltip_view_count", count).apply();
    }

    @Override // com.expedia.bookings.androidcommon.tooltip.TooltipViewModel
    public void updateTooltipDisplayTime(@NotNull LocalDateTime time) {
        Intrinsics.checkNotNullParameter(time, "time");
        getSharedPreferences().edit().putInt("fc_tooltip_last_view_time", time.getDayOfMonth()).apply();
    }
}
