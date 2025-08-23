package com.expedia.bookings.appupdate;

import androidx.view.result.ActivityResult;
import androidx.view.result.IntentSenderRequest;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;

/* compiled from: AppUpdater.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/appupdate/AppUpdater;", "", "Lf/b;", "Landroidx/activity/result/IntentSenderRequest;", "launcher", "", "showUpdateDialogIfEligible", "(Lf/b;)V", "resumeUpdateIfInProgress", "Landroidx/activity/result/ActivityResult;", "result", "handleUpdateResult", "(Landroidx/activity/result/ActivityResult;)V", "recommendedUpdateBannerDismissed", "()V", "", "shouldShowRecommendedUpdate", "()Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface AppUpdater {
    void handleUpdateResult(@NotNull ActivityResult result);

    void recommendedUpdateBannerDismissed();

    void resumeUpdateIfInProgress(@NotNull AbstractC26144b<IntentSenderRequest> launcher);

    boolean shouldShowRecommendedUpdate();

    void showUpdateDialogIfEligible(@NotNull AbstractC26144b<IntentSenderRequest> launcher);
}
