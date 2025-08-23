package com.expedia.bookings.launch.incentives;

import android.content.Context;
import androidx.view.AbstractC4086d1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IncentivesViewModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0006H&¢\u0006\u0004\b\u0012\u0010\u0003¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/launch/incentives/IncentivesViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Landroid/content/Context;", "context", "", "signInLauncher", "(Landroid/content/Context;)V", "", "getScenario", "()Ljava/lang/String;", "getCustomerPlacementId", "clearCustomerPlacementId", "eventName", "logEvent", "(Ljava/lang/String;)V", "logErrorEvent", "startPerformanceTracker", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class IncentivesViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    public abstract void clearCustomerPlacementId();

    @NotNull
    public abstract String getCustomerPlacementId();

    public abstract String getScenario();

    public abstract void logErrorEvent(@NotNull String eventName);

    public abstract void logEvent(@NotNull String eventName);

    public abstract void signInLauncher(@NotNull Context context);

    public abstract void startPerformanceTracker();
}
